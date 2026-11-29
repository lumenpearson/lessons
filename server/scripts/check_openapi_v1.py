"""Keep the v1 OpenAPI contract readable by installed clients (#638)."""

import argparse
import json
import os
import re
import subprocess
from collections.abc import Iterator
from pathlib import Path
from typing import Any

SNAPSHOT = Path(__file__).resolve().parent.parent / "openapi-v1.json"
_SCHEMA_REF = "#/components/schemas/"
_METHODS = {"delete", "get", "head", "options", "patch", "post", "put", "trace"}
_OVERRIDE = re.compile(r"V1-OpenAPI-Break: MIN_CLIENT_VERSION=([1-9][0-9]{0,9})")
_MAX_ANDROID_VERSION_CODE = 2_100_000_000
_COMPOSITIONS = ("allOf", "anyOf", "oneOf", "prefixItems")
_MINIMUMS = ("minimum", "exclusiveMinimum", "minLength", "minItems", "minProperties")
_MAXIMUMS = ("maximum", "exclusiveMaximum", "maxLength", "maxItems", "maxProperties")


def _references(value: Any) -> Iterator[str]:
    if isinstance(value, dict):
        ref = value.get("$ref")
        if isinstance(ref, str) and ref.startswith(_SCHEMA_REF):
            yield ref.removeprefix(_SCHEMA_REF)
        for child in value.values():
            yield from _references(child)
    elif isinstance(value, list):
        for child in value:
            yield from _references(child)


def v1_snapshot(document: dict) -> str:
    paths = {
        name: _wire_operations(path)
        for name, path in document["paths"].items()
        if (name == "/api/v1" or name.startswith("/api/v1/")) and name != "/api/v1/telegram/webhook"
    }
    components = document.get("components", {})
    all_schemas = components.get("schemas", {})
    remaining = {key: value for key, value in components.items() if key != "schemas"}
    selected: dict[str, Any] = {}
    pending = list(_references(paths)) + list(_references(remaining))
    while pending:
        name = pending.pop().replace("~1", "/").replace("~0", "~")
        if name not in selected:
            selected[name] = all_schemas[name]
            pending.extend(_references(selected[name]))
    snapshot = {**document, "paths": paths, "components": {**remaining, "schemas": selected}}
    return json.dumps(snapshot, ensure_ascii=False, indent=2, sort_keys=True) + "\n"


def _wire_operations(path: dict) -> dict:
    # FastAPI can derive a multi-method route's ID from either member of a set.
    return {
        key: {name: value for name, value in item.items() if name != "operationId"}
        if key in _METHODS else item
        for key, item in path.items()
    }


def _resolve(value: dict, document: dict) -> dict:
    seen = set()
    while (reference := value.get("$ref")) is not None:
        if not reference.startswith("#/") or reference in seen:
            raise ValueError("Expected an acyclic local OpenAPI reference")
        seen.add(reference)
        value = document
        for key in reference[2:].split("/"):
            value = value[key.replace("~1", "/").replace("~0", "~")]
    return value


class _Comparison:
    def __init__(self, old: dict, new: dict) -> None:
        self.old = old
        self.new = new
        self.errors: list[str] = []

    def schema(
        self, old: Any, new: Any, where: str, *, request: bool, ancestors=frozenset(),
    ) -> None:
        if not isinstance(old, dict) or not isinstance(new, dict):
            if old != new:
                self.errors.append(f"{where} changed its schema")
            return
        old, new = _resolve(old, self.old), _resolve(new, self.new)
        pair = (id(old), id(new))
        if pair in ancestors:
            return
        ancestors = ancestors | {pair}

        def compare(left: Any, right: Any, label: str) -> None:
            self.schema(left, right, label, request=request, ancestors=ancestors)

        for keyword in ("type", "format", "nullable", "enum", "const", "pattern", "multipleOf"):
            if old.get(keyword) != new.get(keyword):
                if keyword in new or not request:
                    self.errors.append(f"{where} changed {keyword}")
        for keyword in _MINIMUMS + _MAXIMUMS:
            if keyword not in new:
                continue
            before, after = old.get(keyword), new[keyword]
            stricter = before is None or (
                after > before if keyword in _MINIMUMS else after < before
            )
            if stricter:
                self.errors.append(f"{where} narrowed {keyword}")

        old_props, new_props = old.get("properties", {}), new.get("properties", {})
        old_required, new_required = set(old.get("required", [])), set(new.get("required", []))
        if request:
            for field in sorted(new_required - old_required):
                self.errors.append(f"{where} added required request field {field}")
            if new.get("additionalProperties") is False:
                for field in sorted(old_props.keys() - new_props.keys()):
                    self.errors.append(f"{where}.{field} is no longer accepted in the request")
        else:
            for field in sorted(old_props.keys() - new_props.keys()):
                self.errors.append(f"{where}.{field} was removed from the response")
            for field in sorted((old_required - new_required) & new_props.keys()):
                self.errors.append(f"{where}.{field} is no longer guaranteed in the response")
        for field in sorted(old_props.keys() & new_props.keys()):
            compare(old_props[field], new_props[field], f"{where}.{field}")
        for keyword in ("items", "additionalProperties"):
            if keyword in old or keyword in new:
                compare(old.get(keyword, True), new.get(keyword, True), f"{where}.{keyword}")
        for keyword in _COMPOSITIONS:
            left, right = old.get(keyword, []), new.get(keyword, [])
            if len(left) != len(right):
                self.errors.append(f"{where} changed {keyword} alternatives")
            else:
                for index, (old_item, new_item) in enumerate(zip(left, right, strict=True)):
                    compare(old_item, new_item, f"{where}.{keyword}[{index}]")

    def media(self, old: dict, new: dict, where: str, *, request: bool) -> None:
        for kind, old_media in old.get("content", {}).items():
            new_media = new.get("content", {}).get(kind)
            if new_media is None:
                self.errors.append(f"{where} removed media type {kind}")
            elif "schema" in old_media or "schema" in new_media:
                self.schema(
                    old_media.get("schema", True), new_media.get("schema", True),
                    f"{where} {kind}", request=request,
                )

    def operation(self, old: dict, new: dict, where: str, old_path: dict, new_path: dict) -> None:
        left = _parameters(old_path, old, self.old)
        right = _parameters(new_path, new, self.new)
        for (location, name), parameter in right.items():
            previous = left.get((location, name), {})
            label = f"{where} {location} parameter {name}"
            if parameter.get("required") and not previous.get("required"):
                self.errors.append(f"{label} became required")
            if previous and "schema" in parameter and "schema" in previous:
                self.schema(previous["schema"], parameter["schema"], label, request=True)

        old_body = _resolve(old.get("requestBody", {}), self.old)
        new_body = _resolve(new.get("requestBody", {}), self.new)
        if new_body.get("required") and not old_body.get("required"):
            self.errors.append(f"{where} request body became required")
        self.media(old_body, new_body, f"{where} request", request=True)
        for code, response in old.get("responses", {}).items():
            next_response = new.get("responses", {}).get(code)
            if next_response is None:
                self.errors.append(f"{where} response {code} was removed")
            else:
                self.media(
                    _resolve(response, self.old), _resolve(next_response, self.new),
                    f"{where} response {code}", request=False,
                )


def _parameters(path: dict, operation: dict, document: dict) -> dict[tuple[str, str], dict]:
    result = {}
    for raw in path.get("parameters", []) + operation.get("parameters", []):
        parameter = _resolve(raw, document)
        result[parameter["in"], parameter["name"]] = parameter
    return result


def breaking_changes(old: dict, new: dict) -> list[str]:
    check = _Comparison(old, new)
    for path, old_path in old["paths"].items():
        new_path = new["paths"].get(path)
        if new_path is None:
            check.errors.append(f"{path} was removed")
            continue
        old_path, new_path = _resolve(old_path, old), _resolve(new_path, new)
        for method in sorted(_METHODS & old_path.keys()):
            label = f"{method.upper()} {path}"
            if method not in new_path:
                check.errors.append(f"{label} was removed")
            else:
                check.operation(old_path[method], new_path[method], label, old_path, new_path)
    return check.errors


def required_client_version(body: str) -> str | None:
    versions = [match[1] for line in body.splitlines() if (match := _OVERRIDE.fullmatch(line))]
    if len(versions) == 1 and int(versions[0]) <= _MAX_ANDROID_VERSION_CODE:
        return versions[0]
    return None


def _pull_request_snapshot(event: dict) -> dict | None:
    sha = event["pull_request"]["base"]["sha"]
    if re.fullmatch(r"[0-9a-f]{40}", sha) is None:
        raise ValueError("Expected the pinned base commit SHA from GitHub")
    subprocess.run(["git", "cat-file", "-e", f"{sha}^{{commit}}"], check=True)
    snapshot_path = "server/openapi-v1.json"
    entry = subprocess.check_output(["git", "ls-tree", "--full-tree", sha, "--", snapshot_path])
    if not entry:
        return None
    return json.loads(subprocess.check_output(["git", "show", f"{sha}:{snapshot_path}"]))


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    mode = parser.add_mutually_exclusive_group(required=True)
    mode.add_argument("--write", action="store_true", help="regenerate the v1 snapshot")
    mode.add_argument("--base", type=Path, help="compare against a pinned base snapshot")
    mode.add_argument("--pull-request", action="store_true", help="read GitHub's PR event")
    args = parser.parse_args()
    if args.write:
        from app.main import app

        SNAPSHOT.write_text(v1_snapshot(app.openapi()), encoding="utf-8", newline="\n")
        return 0

    body = ""
    if args.pull_request:
        event = json.loads(Path(os.environ["GITHUB_EVENT_PATH"]).read_bytes())
        old = _pull_request_snapshot(event)
        if old is None:
            print("The pinned base predates the v1 OpenAPI snapshot.")
            return 0
        body = event["pull_request"].get("body") or ""
    else:
        old = json.loads(args.base.read_bytes())

    errors = breaking_changes(old, json.loads(SNAPSHOT.read_bytes()))
    if not errors:
        return 0

    print(*errors, sep="\n")
    version = required_client_version(body)
    if version is not None:
        print(f"Declared break requires MIN_CLIENT_VERSION={version}")
        print("Verify that the rollout accounts for installed v1 clients before merging.")
        return 0
    print("Add a V1-OpenAPI-Break declaration only for a deliberate rollout.")
    return 1


if __name__ == "__main__":
    raise SystemExit(main())
