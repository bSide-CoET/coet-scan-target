import 'dart:convert';

/// An in-memory table of string cells, parsed from and rendered back to a
/// small comma-separated text format.
///
/// Parsing is a pure string operation: it never evaluates a cell, never
/// resolves a cell as a path, and never passes a cell to any interpreter.
class CsvTable {
  static const String separator = ',';
  static const String quote = '"';
  static const String commentPrefix = '#';

  /// The column names, in file order.
  final List<String> columns;

  /// The rows, each keyed by column name.
  final List<Map<String, String>> rows;

  CsvTable(List<String> columns, List<Map<String, String>> rows)
      : columns = List<String>.unmodifiable(columns),
        rows = List<Map<String, String>>.unmodifiable(
          rows.map((row) => Map<String, String>.unmodifiable(row)),
        );

  /// Parses delimited text: the first non-blank, non-comment line names the
  /// columns, and every later line supplies one row. Short rows are padded
  /// with empty cells; extra cells beyond the header are discarded.
  factory CsvTable.parse(String text) {
    List<String>? header;
    final rows = <Map<String, String>>[];

    for (final line in const LineSplitter().convert(text)) {
      final leading = line.trimLeft();
      if (leading.isEmpty || leading.startsWith(commentPrefix)) {
        continue;
      }

      final cells = _splitLine(line);
      if (header == null) {
        header = cells;
        continue;
      }

      final row = <String, String>{};
      for (var i = 0; i < header.length; i++) {
        row[header[i]] = i < cells.length ? cells[i] : '';
      }
      rows.add(row);
    }

    return CsvTable(header ?? const <String>[], rows);
  }

  /// Renders the table back to delimited text, quoting where required.
  String render() {
    final buffer = StringBuffer();
    buffer.writeln(columns.map(_escape).join(separator));
    for (final row in rows) {
      buffer.writeln(
        columns.map((column) => _escape(row[column] ?? '')).join(separator),
      );
    }
    return buffer.toString();
  }

  static List<String> _splitLine(String line) {
    final cells = <String>[];
    final current = StringBuffer();
    var inQuotes = false;
    var sawQuotes = false;

    for (var i = 0; i < line.length; i++) {
      final char = line[i];
      if (inQuotes) {
        if (char != quote) {
          current.write(char);
        } else if (i + 1 < line.length && line[i + 1] == quote) {
          current.write(quote);
          i++;
        } else {
          inQuotes = false;
        }
      } else if (char == quote) {
        inQuotes = true;
        sawQuotes = true;
      } else if (char == separator) {
        cells.add(_finishCell(current.toString(), sawQuotes));
        current.clear();
        sawQuotes = false;
      } else {
        current.write(char);
      }
    }

    cells.add(_finishCell(current.toString(), sawQuotes));
    return cells;
  }

  static String _finishCell(String value, bool sawQuotes) =>
      sawQuotes ? value : value.trim();

  static String _escape(String value) {
    final needsQuoting = value.contains(separator) ||
        value.contains(quote) ||
        value.contains('\n') ||
        value != value.trim();
    if (!needsQuoting) {
      return value;
    }
    return '$quote${value.replaceAll(quote, '$quote$quote')}$quote';
  }
}
