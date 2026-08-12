/// Turns rows of string cells into an aligned, human-readable text table.
///
/// Every function here is pure: no I/O, no process execution, no reflection,
/// and no deserialization.
library;

const String _columnGap = '  ';

/// Returns a new list ordered by [sortBy]. A null or blank column name leaves
/// the original order untouched; a row missing that column sorts as if the
/// cell were empty.
List<Map<String, String>> sortByColumn(
  List<Map<String, String>> rows, {
  String? sortBy,
  bool ascending = true,
}) {
  final ordered = List<Map<String, String>>.of(rows);
  final key = sortBy ?? '';
  if (key.trim().isEmpty) {
    return ordered;
  }

  ordered.sort((left, right) {
    final a = left[key] ?? '';
    final b = right[key] ?? '';
    return ascending ? a.compareTo(b) : b.compareTo(a);
  });
  return ordered;
}

/// Renders the rows as a fixed-width table with a header and a rule.
String formatTable(List<Map<String, String>> rows, List<String> columns) {
  final widths = <String, int>{};
  for (final column in columns) {
    var width = column.length;
    for (final row in rows) {
      final value = row[column] ?? '';
      if (value.length > width) {
        width = value.length;
      }
    }
    widths[column] = width;
  }

  int widthOf(String column) => widths[column] ?? column.length;

  final lines = <String>[
    columns.map((column) => column.padRight(widthOf(column))).join(_columnGap),
    columns.map((column) => '-' * widthOf(column)).join(_columnGap),
    for (final row in rows)
      columns
          .map((column) => (row[column] ?? '').padRight(widthOf(column)))
          .join(_columnGap),
  ];

  return lines.join('\n');
}

/// Renders a title banner followed by the aligned table.
String formatReport(
  String title,
  List<Map<String, String>> rows,
  List<String> columns,
) {
  final banner = '=' * title.length;
  return '$title\n$banner\n\n${formatTable(rows, columns)}';
}
