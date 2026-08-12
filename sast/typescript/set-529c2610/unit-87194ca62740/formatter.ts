/**
 * Formatting helpers for turning tabular records into an aligned,
 * human-readable text table. Pure functions only: no I/O, no DOM
 * access, no dynamic code evaluation.
 */

import type { ReportConfig, ReportRow } from "./types";

export function sortRows(
  rows: readonly ReportRow[],
  sortBy: string | undefined,
  ascending: boolean = true
): ReportRow[] {
  if (!sortBy) {
    return [...rows];
  }

  const factor = ascending ? 1 : -1;
  return [...rows].sort((a, b) => {
    const left = String(a[sortBy] ?? "");
    const right = String(b[sortBy] ?? "");
    return left.localeCompare(right) * factor;
  });
}

function columnWidth(column: string, rows: readonly ReportRow[]): number {
  return rows.reduce(
    (max, row) => Math.max(max, String(row[column] ?? "").length),
    column.length
  );
}

export function formatTable(
  rows: readonly ReportRow[],
  columns: readonly string[]
): string {
  const widths = new Map(columns.map((column) => [column, columnWidth(column, rows)]));

  const pad = (value: string, width: number): string => value.padEnd(width, " ");

  const header = columns.map((c) => pad(c, widths.get(c) ?? c.length)).join("  ");
  const separator = columns.map((c) => "-".repeat(widths.get(c) ?? c.length)).join("  ");
  const body = rows.map((row) =>
    columns.map((c) => pad(String(row[c] ?? ""), widths.get(c) ?? c.length)).join("  ")
  );

  return [header, separator, ...body].join("\n");
}

export function formatReport(config: ReportConfig, rows: readonly ReportRow[]): string {
  const ordered = sortRows(rows, config.sortBy, config.ascending ?? true);
  const banner = `${config.title}\n${"=".repeat(config.title.length)}`;
  const table = formatTable(ordered, config.columns);
  return `${banner}\n\n${table}`;
}
