"""Selected builds retain their own bytes; later builds cannot retarget Device."""

import hashlib
import json
import re
import shutil
from pathlib import Path
from uuid import uuid4

from lessons_console.deploy import Refusal

TRANSPORTS = ("rest", "connect", "none")
FLAVORS = ("standard", "standalone")
VARIANTS = ("debug", "release")
SIGNING_NAMES = frozenset({"LESSONS_KEYSTORE_FILE", "LESSONS_KEYSTORE_PASSWORD", "LESSONS_KEY_ALIAS", "LESSONS_KEY_PASSWORD"})


def selection(transport: str, variant: str) -> str:
    if transport not in TRANSPORTS or variant not in VARIANTS:
        raise Refusal("Select REST, Connect or Standalone and either debug or release.")
    return "standalone" if transport == "none" else "standard"


def metadata_path(flavor: str, variant: str) -> str:
    return f"android/app/build/outputs/apk/{flavor}/{variant}/output-metadata.json"


def snapshot(root: Path, transport: str, variant: str) -> dict[str, str]:
    from lessons_console.device import candidate
    flavor = selection(transport, variant)
    source = candidate(root, metadata_path(flavor, variant))
    application = "com.lumenpearson.lessons"
    if flavor == "standalone":
        application += ".standalone"
    if variant == "debug":
        application += ".debug"
    if source.package != application:
        raise Refusal("The built APK application id does not match the selected flavor and build type.")
    folder = root / "tools/console/.runs/artifacts" / uuid4().hex
    folder.mkdir(parents=True)
    shutil.copyfile(source.apk, folder / source.apk.name)
    metadata = root / source.metadata
    shutil.copyfile(metadata, folder / "output-metadata.json")
    digest = hashlib.sha256((folder / source.apk.name).read_bytes()).hexdigest()
    if digest != source.digest:
        raise Refusal("APK output changed while it was being captured.")
    receipt = {"transport": transport, "variant": variant, "sha256": digest,
               "metadata_sha256": hashlib.sha256((folder / "output-metadata.json").read_bytes()).hexdigest()}
    (folder / "selection.json").write_text(json.dumps(receipt, sort_keys=True), encoding="utf-8")
    captured = candidate(root, (folder / "output-metadata.json").relative_to(root).as_posix())
    if (captured.package, captured.version, captured.digest) != (source.package, source.version, source.digest):
        raise Refusal("AGP metadata changed while the selected APK was being captured.")
    print(f"Captured {transport}/{variant} APK: {captured.metadata}; SHA-256 {captured.digest}", flush=True)
    return {**captured.parameters(), "transport": transport, "variant": variant}


def signing_status(lines: list[str]) -> dict[str, str]:
    reports = [line.removeprefix("LESSONS_SIGNING_STATUS ") for line in lines if line.startswith("LESSONS_SIGNING_STATUS ")]
    if len(reports) != 1:
        raise Refusal("Signing status did not return one safe report.")
    match = re.fullmatch(r"(configured|not configured|partly configured)(?:; missing=([A-Z_,]+))?", reports[0])
    if not match:
        raise Refusal("Signing status returned an unsupported report.")
    state, missing = match.groups()
    names = missing.split(",") if missing else []
    if len(names) != len(set(names)) or set(names) - SIGNING_NAMES or (state == "configured") == bool(names):
        raise Refusal("Signing status has inconsistent missing-setting names.")
    return {"status": state, "missing": ", ".join(names)}
