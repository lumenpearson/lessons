"""Keep new Alembic revisions on the compatible side of the merge (#642)."""

from pathlib import Path
from textwrap import indent

from scripts.check_migration_merge_side import migration_side_errors

VERSIONS = Path(__file__).resolve().parents[1] / "migrations" / "versions"


def test_migrations_declare_the_side_their_upgrade_requires():
    errors = [
        f"{path.name}: {error}"
        for path in sorted(VERSIONS.glob("*.py"))
        if not path.name.startswith("_")
        for error in migration_side_errors(path.read_text(encoding="utf-8"))
    ]
    assert not errors, "\n".join(errors)


def test_merge_side_policy_rejects_mixed_or_misdeclared_operations():
    create_table = 'op.create_table("new", sa.Column("id", sa.Integer, nullable=False))'
    add_column = 'op.add_column("existing", sa.Column("optional", sa.Integer))'
    add_required = 'op.add_column("existing", sa.Column("required", sa.Integer, nullable=False))'
    not_null = 'op.alter_column("existing", "old", nullable=False)'
    inline_check = (
        'op.add_column("existing", sa.Column("optional", sa.Integer, '
        'sa.CheckConstraint("optional IS NOT NULL")))'
    )
    foreign_key_as_type = (
        'op.add_column("existing", sa.Column("optional", sa.ForeignKey("parent.id")))'
    )
    foreign_key_with_type = (
        'op.add_column("existing", sa.Column("optional", '
        'sa.ForeignKey("parent.id"), type_=sa.Integer))'
    )
    foreign_key_as_name = (
        'op.add_column("existing", sa.Column(sa.ForeignKey("parent.id"), '
        'name="optional", type_=sa.Integer))'
    )
    checked_boolean = (
        'op.add_column("existing", sa.Column("optional", sa.Boolean(create_constraint=True)))'
    )
    keyword_type = (
        'op.add_column("existing", sa.Column(name="optional", type_=sa.String(length=80)))'
    )
    unique = 'op.create_index("unique_old", "existing", ["old"], unique=True)'
    drop = 'op.drop_table("obsolete")'
    rewrite = 'op.execute("UPDATE existing SET old = 123")'
    cases = [
        ("", create_table, ["MERGE_SIDE"]),
        ('MERGE_SIDE = "after"', add_column, ["op.add_column", "before"]),
        ('MERGE_SIDE = "after"', add_required, ["op.add_column", "classify"]),
        ('MERGE_SIDE = "before"', inline_check, ["op.add_column", "classify"]),
        ('MERGE_SIDE = "before"', foreign_key_as_type, ["op.add_column", "classify"]),
        ('MERGE_SIDE = "before"', foreign_key_with_type, ["op.add_column", "classify"]),
        ('MERGE_SIDE = "before"', foreign_key_as_name, ["op.add_column", "classify"]),
        ('MERGE_SIDE = "before"', checked_boolean, ["op.add_column", "classify"]),
        ('MERGE_SIDE = "before"', keyword_type, []),
        ('MERGE_SIDE = "before"', unique, ["op.create_index", "after"]),
        (
            'MERGE_SIDE = "before"',
            f"{create_table}\n{not_null}",
            ["mixed", "op.create_table", "op.alter_column"],
        ),
        ('MERGE_SIDE = "after"', drop, ["op.drop_table", "DESTROYS"]),
        ('MERGE_SIDE = "before"', "op.execute(make_sql())", ["op.execute", "classify"]),
        (
            'MERGE_SIDE = "before"\nfrom alembic.op import alter_column as tighten',
            'tighten("existing", "old", nullable=False)',
            ["tighten", "after"],
        ),
        (
            'MERGE_SIDE = "before"\nimport alembic as migration',
            f"migration.{not_null}",
            ["migration.op.alter_column", "after"],
        ),
        (
            'MERGE_SIDE = "before"',
            'connection = op.get_bind()\n'
            'connection.exec_driver_sql("ALTER TABLE existing ALTER COLUMN old SET NOT NULL")',
            ["connection.exec_driver_sql", "classify"],
        ),
        ('MERGE_SIDE = "before"', create_table, []),
        ('MERGE_SIDE = "after"', rewrite, []),
        ('MERGE_SIDE = "after"\nSQL = "UPDATE existing SET old = 123;"', "op.execute(SQL)", []),
        ('MERGE_SIDE = "after"\nDESTROYS = "Removes the obsolete table and its rows."', drop, []),
    ]
    for metadata, upgrade, expected in cases:
        source = (
            f"{metadata}\ndef upgrade():\n{indent(upgrade, '    ')}\n"
            f"\ndef downgrade():\n    {drop}\n"
        )
        errors = migration_side_errors(source)
        if expected:
            assert all(fragment in "\n".join(errors) for fragment in expected), (source, errors)
        else:
            assert not errors, (source, errors)
