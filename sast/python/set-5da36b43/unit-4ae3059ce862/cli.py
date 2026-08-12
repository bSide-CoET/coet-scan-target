"""Command-line entry point for the report tool.

Usage:
    python3 -m baseline.python.cli --config config.json --data data.json

Reads a local configuration file and a local data file, both supplied
explicitly by the operator on the command line, and prints a
formatted text report to standard output. No network access, no
subprocess execution, and no dynamic code evaluation is performed.
"""
from __future__ import annotations

import argparse
import json
import sys
from pathlib import Path
from typing import Any, Dict, List, Optional

from .config_loader import ConfigError, load_config
from .report_formatter import format_report, sort_records


def load_records(data_path: str) -> List[Dict[str, Any]]:
    """Load the list of records to report on from a local JSON file."""
    path = Path(data_path)
    with path.open("r", encoding="utf-8") as handle:
        records = json.load(handle)
    if not isinstance(records, list):
        raise ValueError("Data file must contain a JSON array of records")
    return records


def build_parser() -> argparse.ArgumentParser:
    parser = argparse.ArgumentParser(
        description="Format a local JSON dataset as a plain-text report."
    )
    parser.add_argument(
        "--config", required=True, help="Path to the report configuration JSON file"
    )
    parser.add_argument(
        "--data", required=True, help="Path to the JSON data file (array of objects)"
    )
    return parser


def main(argv: Optional[List[str]] = None) -> int:
    parser = build_parser()
    args = parser.parse_args(argv)

    try:
        config = load_config(args.config)
        records = load_records(args.data)
    except (ConfigError, FileNotFoundError, ValueError, json.JSONDecodeError) as exc:
        print(f"error: {exc}", file=sys.stderr)
        return 1

    ordered = sort_records(records, config.get("sort_by"), config.get("ascending", True))
    report = format_report(config["title"], ordered, config["columns"])
    print(report)
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
