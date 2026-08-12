"""Configuration loading utilities.

Reads a small JSON configuration file describing report settings
(title, columns, sort order) and validates that required fields
are present.
"""
from __future__ import annotations

import json
from pathlib import Path
from typing import Any, Dict

REQUIRED_KEYS = ("title", "columns")


class ConfigError(ValueError):
    """Raised when a configuration file is missing required fields."""


def load_config(config_path: str) -> Dict[str, Any]:
    """Load and validate a JSON configuration file.

    Args:
        config_path: Path to a JSON file containing report settings.

    Returns:
        A dictionary with the parsed configuration, with optional
        keys ("sort_by", "ascending") filled in with defaults.

    Raises:
        ConfigError: If required keys are missing from the file.
        FileNotFoundError: If the file does not exist.
        json.JSONDecodeError: If the file is not valid JSON.
    """
    path = Path(config_path)
    with path.open("r", encoding="utf-8") as handle:
        data = json.load(handle)

    if not isinstance(data, dict):
        raise ConfigError("Configuration root must be a JSON object")

    missing = [key for key in REQUIRED_KEYS if key not in data]
    if missing:
        raise ConfigError(f"Configuration is missing required keys: {missing}")

    data.setdefault("sort_by", None)
    data.setdefault("ascending", True)
    return data
