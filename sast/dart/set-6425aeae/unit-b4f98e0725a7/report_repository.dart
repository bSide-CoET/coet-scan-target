import 'dart:convert';
import 'dart:io';

import 'csv_table.dart';

/// Reads and writes tables inside one fixed directory.
///
/// A caller names a table, never a path. The name must match [_safeName],
/// which admits no separator, no parent reference and no leading dot, so the
/// name can only ever denote a direct child of [baseDirectory].
class ReportRepository {
  static final RegExp _safeName = RegExp(r'^[A-Za-z0-9][A-Za-z0-9._-]{0,63}$');
  static const String _tableSuffix = '.csv';

  /// The directory every table of this repository lives in.
  final Directory baseDirectory;

  ReportRepository(this.baseDirectory);

  /// Reads one table as UTF-8 text and parses it.
  Future<CsvTable> load(String name) async {
    final file = _resolve(name);
    if (!await file.exists()) {
      throw FileSystemException('Table not found', name);
    }
    return CsvTable.parse(await file.readAsString(encoding: utf8));
  }

  /// Writes one table as UTF-8 text, replacing any previous content.
  Future<void> save(String name, CsvTable table) async {
    await _resolve(name).writeAsString(
      table.render(),
      encoding: utf8,
      flush: true,
    );
  }

  /// Lists the table names present in the base directory, sorted.
  Future<List<String>> listTables() async {
    final names = <String>[];
    await for (final entity in baseDirectory.list(followLinks: false)) {
      if (entity is! File) {
        continue;
      }
      final name = entity.uri.pathSegments.last;
      if (name.endsWith(_tableSuffix)) {
        names.add(name);
      }
    }
    names.sort();
    return names;
  }

  File _resolve(String name) {
    if (!_safeName.hasMatch(name)) {
      throw ArgumentError.value(
        name,
        'name',
        'Table name must match ${_safeName.pattern}',
      );
    }
    return File('${baseDirectory.path}${Platform.pathSeparator}$name');
  }
}
