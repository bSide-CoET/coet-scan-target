/**
 * Entry point for the sample report-formatter baseline module.
 *
 * Builds a small, fixed, in-memory dataset and prints it as an
 * aligned text report. No network access, no filesystem access, no
 * `eval`/`Function` constructor, and no secrets of any kind.
 */

import type { ReportConfig, ReportRow } from "./types";
import { formatReport } from "./formatter";

const config: ReportConfig = {
  title: "Staff Report",
  columns: ["name", "department", "status"],
  sortBy: "name",
  ascending: true,
};

const rows: ReportRow[] = [
  { name: "Ada Lovelace", department: "Engineering", status: "Active" },
  { name: "Grace Hopper", department: "Engineering", status: "Active" },
  { name: "Alan Turing", department: "Research", status: "On Leave" },
];

export function main(): string {
  return formatReport(config, rows);
}

if (require.main === module) {
  // eslint-disable-next-line no-console
  console.log(main());
}
