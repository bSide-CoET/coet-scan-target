"""Formatting helpers for turning tabular records into readable text."""
from __future__ import annotations

from typing import Any, Dict, Iterable, List, Optional, Sequence


def sort_records(
    records: Iterable[Dict[str, Any]],
    sort_by: Optional[str],
    ascending: bool = True,
) -> List[Dict[str, Any]]:
    """Return a new list of records sorted by ``sort_by`` if provided."""
    materialized = list(records)
    if not sort_by:
        return materialized
    return sorted(
        materialized,
        key=lambda row: str(row.get(sort_by, "")),
        reverse=not ascending,
    )


def format_table(records: Sequence[Dict[str, Any]], columns: Sequence[str]) -> str:
    """Render a list of dict records as a simple, aligned text table."""
    widths = {
        column: max([len(column)] + [len(str(row.get(column, ""))) for row in records])
        for column in columns
    }

    header = "  ".join(column.ljust(widths[column]) for column in columns)
    separator = "  ".join("-" * widths[column] for column in columns)
    lines = [header, separator]
    for row in records:
        lines.append(
            "  ".join(str(row.get(column, "")).ljust(widths[column]) for column in columns)
        )
    return "\n".join(lines)


def format_report(title: str, records: Sequence[Dict[str, Any]], columns: Sequence[str]) -> str:
    """Build a full report: a title banner followed by an aligned table."""
    banner = f"{title}\n{'=' * len(title)}"
    table = format_table(records, columns)
    return f"{banner}\n\n{table}"
