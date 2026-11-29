"""The snapshot is generated from the app, and incompatible changes go red."""

from copy import deepcopy

from scripts import check_openapi_v1 as contract


def test_v1_openapi_snapshot_matches_the_app():
    from app.main import app

    assert contract.SNAPSHOT.read_text(encoding="utf-8") == contract.v1_snapshot(app.openapi()), (
        "Regenerate with python -m scripts.check_openapi_v1 --write from server/"
    )


def test_openapi_v1_detects_breaks_in_a_request_and_referenced_response():
    request = {
        "type": "object",
        "properties": {"term": {"type": "integer"}, "school": {"type": "string"}},
        "additionalProperties": False,
    }
    schema_ref = {"$ref": "#/components/schemas/Bundle"}
    operation = {
        "requestBody": {"content": {"application/json": {"schema": request}}},
        "parameters": [{"in": "query", "name": "year", "schema": {"type": "integer"}}],
        "responses": {"200": {"content": {"application/json": {"schema": schema_ref}}}},
    }
    old = {
        "paths": {"/api/v1/bundle": {"post": operation}, "/api/v1/removed": {"get": {}}},
        "components": {
            "schemas": {
                "Bundle": {
                    "type": "object",
                    "properties": {"name": {"type": "string"}, "score": {"type": "number"}},
                },
            },
        },
    }
    new = deepcopy(old)
    del new["paths"]["/api/v1/removed"]
    changed = new["paths"]["/api/v1/bundle"]["post"]
    changed_input = changed["requestBody"]["content"]["application/json"]["schema"]
    changed_input["required"] = ["term"]
    changed_input["properties"]["term"]["multipleOf"] = 2
    del changed_input["properties"]["school"]
    changed["parameters"][0]["required"] = True
    fields = new["components"]["schemas"]["Bundle"]["properties"]
    fields["renamed"] = fields.pop("name")
    fields["score"] = {"type": "integer"}

    errors = "\n".join(contract.breaking_changes(old, new))
    expected = (
        "/api/v1/removed", "request field term", "query parameter year",
        ".name", ".score", ".school", "multipleOf",
    )
    for text in expected:
        assert text in errors, errors

    compatible = deepcopy(old)
    compatible["components"]["schemas"]["Bundle"]["properties"]["extra"] = {"type": "string"}
    assert not contract.breaking_changes(old, compatible)


def test_openapi_break_declaration_is_data_and_requires_one_positive_version_code():
    declaration = "V1-OpenAPI-Break: MIN_CLIENT_VERSION=123"
    assert contract.required_client_version(f"Notes\n{declaration}\n") == "123"
    assert contract.required_client_version("V1-OpenAPI-Break: MIN_CLIENT_VERSION=2100000000")
    for body in (
        declaration + " && anything",
        f"{declaration}\n{declaration}",
        "V1-OpenAPI-Break: MIN_CLIENT_VERSION=0",
        "V1-OpenAPI-Break: MIN_CLIENT_VERSION=2100000001",
        "V1-OpenAPI-Break: MIN_CLIENT_VERSION=34567890123456789012",
        "V1-OpenAPI-Break: MIN_CLIENT_VERSION=$(anything)",
    ):
        assert contract.required_client_version(body) is None
