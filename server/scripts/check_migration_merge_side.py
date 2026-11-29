"""Check Alembic rollout declarations without importing revisions."""

import ast

_HISTORIC_REVISIONS = {f"{number:04d}" for number in range(1, 20)}
_READ_ONLY = {"f", "get_bind", "get_context", "inline_literal"}
_AFTER = {
    "create_check_constraint",
    "create_foreign_key",
    "create_primary_key",
    "create_unique_constraint",
    "drop_column",
    "drop_constraint",
    "drop_index",
    "drop_table",
    "rename_table",
}
_ROW_LOSS = {"drop_column", "drop_table"}
_SQL_AFTER = {"DELETE", "DROP", "LOCK", "TRUNCATE", "UPDATE"}
_SQL_ROW_LOSS = {"DELETE", "DROP", "TRUNCATE"}
_PLAIN_COLUMN_TYPES = {
    "BigInteger", "Boolean", "Date", "DateTime", "Double", "Float", "Integer", "Interval",
    "JSON", "JSONB", "LargeBinary", "Numeric", "SmallInteger", "String", "Text", "Time",
    "Unicode", "UnicodeText", "Uuid",
}


def _literal(node: ast.expr | None) -> object:
    return node.value if isinstance(node, ast.Constant) else None


def _module_values(tree: ast.Module) -> dict[str, ast.expr]:
    values = {}
    for node in tree.body:
        if isinstance(node, ast.Assign):
            for target in node.targets:
                if isinstance(target, ast.Name):
                    values[target.id] = node.value
        elif isinstance(node, ast.AnnAssign) and isinstance(node.target, ast.Name):
            if node.value is not None:
                values[node.target.id] = node.value
    return values


def _upgrade_calls(tree: ast.Module) -> list[ast.Call]:
    functions = {node.name: node for node in tree.body if isinstance(node, ast.FunctionDef)}
    pending = ["upgrade"]
    visited: set[str] = set()
    calls = []
    while pending:
        name = pending.pop()
        if name in visited:
            continue
        visited.add(name)
        for node in ast.walk(functions[name]):
            if isinstance(node, ast.Call):
                calls.append(node)
                if isinstance(node.func, ast.Name) and node.func.id in functions:
                    pending.append(node.func.id)
    return sorted(calls, key=lambda call: (call.lineno, call.col_offset))


def _operation_names(tree: ast.Module) -> tuple[set[str], dict[str, str]]:
    names = {"alembic.op", "op"}
    direct: dict[str, str] = {}
    for node in ast.walk(tree):
        if isinstance(node, ast.ImportFrom) and node.module == "alembic":
            names.update(item.asname or item.name for item in node.names if item.name == "op")
        if isinstance(node, ast.ImportFrom) and node.module == "alembic.op":
            direct.update((item.asname or item.name, item.name) for item in node.names)
        if isinstance(node, ast.Import):
            names.update(
                f"{item.asname}.op" for item in node.names if item.name == "alembic" and item.asname
            )
            names.update(
                item.asname for item in node.names if item.name == "alembic.op" and item.asname
            )
    return names, direct


def _keyword(call: ast.Call, name: str) -> ast.expr | None:
    return next((item.value for item in call.keywords if item.arg == name), None)


def _flag(call: ast.Call, name: str, *, default: bool) -> bool | None:
    if any(item.arg is None for item in call.keywords):
        return None
    node = _keyword(call, name)
    if node is None:
        return default
    value = _literal(node)
    return value if isinstance(value, bool) else None


def _plain_column_type(node: ast.expr | None) -> bool:
    constructor = node.func if isinstance(node, ast.Call) else node
    name = getattr(constructor, "attr", getattr(constructor, "id", None))
    if name not in _PLAIN_COLUMN_TYPES:
        return False
    if name == "Boolean" and isinstance(node, ast.Call):
        # Boolean's first parameter can create an implicit CHECK constraint.
        return not node.args and _flag(node, "create_constraint", default=False) is False
    return True


def _column_side(call: ast.Call) -> tuple[str, bool] | None:
    column = call.args[1] if len(call.args) > 1 else _keyword(call, "column")
    if not isinstance(column, ast.Call):
        return None
    function = column.func
    name = getattr(function, "attr", getattr(function, "id", None))
    if name != "Column":
        return None
    if len(column.args) > 2 or any(isinstance(arg, ast.Starred) for arg in column.args):
        return None
    keyword_name = _keyword(column, "name")
    if column.args and keyword_name is not None:
        return None
    column_name = column.args[0] if column.args else keyword_name
    if not isinstance(_literal(column_name), str):
        return None
    positional_type = column.args[1] if len(column.args) == 2 else None
    keyword_type = _keyword(column, "type_")
    # SQLAlchemy accepts schema items in either apparent name/type slot.
    if positional_type is not None and keyword_type is not None:
        return None
    if not _plain_column_type(positional_type or keyword_type):
        return None
    nullable = _flag(column, "nullable", default=True)
    unique = _flag(column, "unique", default=False)
    key = _flag(column, "primary_key", default=False)
    # A constrained column combines a new reader dependency with a new writer constraint.
    return ("before", False) if nullable is True and unique is False and key is False else None


def _sql_side(call: ast.Call, values: dict[str, ast.expr]) -> tuple[str, bool] | None:
    sql = call.args[0] if call.args else _keyword(call, "sqltext")
    if isinstance(sql, ast.Name):
        sql = values.get(sql.id)
    if isinstance(sql, ast.Call) and ast.unparse(sql.func) in {"text", "sa.text"}:
        sql = sql.args[0] if sql.args else None
    statement = _literal(sql)
    # A SQL parser and the target data would be needed to infer arbitrary scripts.
    if not isinstance(statement, str):
        return None
    statement = statement.strip().removesuffix(";")
    tokens = statement.split(maxsplit=1)
    if ";" in statement or not tokens or tokens[0].upper() not in _SQL_AFTER:
        return None
    return "after", tokens[0].upper() in _SQL_ROW_LOSS


def _classify(
    name: str,
    call: ast.Call,
    values: dict[str, ast.expr],
) -> tuple[str, bool] | None:
    if name == "create_table":
        return "before", False
    if name in _AFTER:
        return "after", name in _ROW_LOSS
    if name == "add_column":
        return _column_side(call)
    if name == "create_index":
        unique = _flag(call, "unique", default=False)
        if unique is not None:
            return ("after" if unique else "before", False)
    if name == "alter_column" and all(
        item.arg in {"nullable", "schema"} or (item.arg or "").startswith("existing_")
        for item in call.keywords
    ):
        nullable = _literal(_keyword(call, "nullable"))
        if isinstance(nullable, bool):
            return ("before" if nullable else "after", False)
    if name == "execute":
        return _sql_side(call, values)
    return None


def migration_side_errors(source: str) -> list[str]:
    tree = ast.parse(source)
    values = _module_values(tree)
    revision = _literal(values.get("revision"))
    if isinstance(revision, str) and revision in _HISTORIC_REVISIONS:
        return []
    side = _literal(values.get("MERGE_SIDE"))
    destroys = _literal(values.get("DESTROYS"))
    errors = []
    if side not in ("before", "after"):
        errors.append('declare a literal MERGE_SIDE = "before" or "after"')
    if not any(isinstance(node, ast.FunctionDef) and node.name == "upgrade" for node in tree.body):
        return [*errors, "declare an upgrade() function"]

    sides: dict[str, list[str]] = {}
    names, direct = _operation_names(tree)
    if "*" in direct:
        errors.append("Import Alembic operations by name so their merge side can be checked.")
    for call in _upgrade_calls(tree):
        operation = call.func
        name = None
        if isinstance(operation, ast.Name):
            name = direct.get(operation.id)
        elif isinstance(operation, ast.Attribute) and ast.unparse(operation.value) in names:
            name = operation.attr
        raw_sql = (
            isinstance(operation, ast.Attribute)
            and operation.attr in {"execute", "exec_driver_sql"}
        )
        if (name is None and not raw_sql) or name in _READ_ONLY:
            continue
        label = f"line {call.lineno} ({ast.unparse(operation)})"
        classification = _classify(name, call, values) if name is not None else None
        if classification is None:
            errors.append(f"{label}: cannot classify this operation. Use explicit Alembic DDL.")
            continue
        required, row_loss = classification
        sides.setdefault(required, []).append(label)
        if row_loss and not (isinstance(destroys, str) and destroys.strip()):
            errors.append(f"{label} needs a non-empty DESTROYS explanation")

    if len(sides) > 1:
        before, after = ", ".join(sides["before"]), ", ".join(sides["after"])
        errors.append(
            f"mixed merge sides: before ({before}) and after ({after}). Split the revision."
        )
    elif side in ("before", "after"):
        for required, operations in sides.items():
            if required != side:
                errors.extend(f"{op} requires MERGE_SIDE = {required!r}" for op in operations)
    return errors
