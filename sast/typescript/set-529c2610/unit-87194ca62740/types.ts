/**
 * Shared types for the sample report-formatter baseline module.
 */

export interface ReportConfig {
  readonly title: string;
  readonly columns: readonly string[];
  readonly sortBy?: string;
  readonly ascending?: boolean;
}

/** A single row of report data, keyed by column name. */
export interface ReportRow {
  readonly [column: string]: string | number | boolean | null;
}
