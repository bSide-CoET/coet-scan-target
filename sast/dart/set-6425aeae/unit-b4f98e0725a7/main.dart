import 'dart:io';

import 'csv_table.dart';
import 'report_formatter.dart';
import 'report_repository.dart';

/// Entry point: seeds a small staff table into a private temporary directory,
/// reads it back through [ReportRepository], sorts it and prints an aligned
/// report, then removes the directory again.

const List<String> _columns = ['name', 'department', 'status'];
const String _tableName = 'staff.csv';

Future<void> main(List<String> arguments) async {
  final workspace = await Directory.systemTemp.createTemp('baseline-reports-');
  try {
    final repository = ReportRepository(workspace);
    await repository.save(_tableName, _seedTable());

    final table = await repository.load(_tableName);
    final ordered = sortByColumn(table.rows, sortBy: 'name');

    stdout.writeln(formatReport('Staff Report', ordered, table.columns));
    stdout.writeln();
    stdout.writeln('tables in workspace: ${await repository.listTables()}');
  } finally {
    await workspace.delete(recursive: true);
  }
}

CsvTable _seedTable() => CsvTable(_columns, const [
      {
        'name': 'Ada Lovelace',
        'department': 'Engineering',
        'status': 'Active',
      },
      {
        'name': 'Grace Hopper',
        'department': 'Engineering',
        'status': 'Active',
      },
      {
        'name': 'Alan Turing',
        'department': 'Research',
        'status': 'On Leave',
      },
      {
        'name': 'Katherine Johnson',
        'department': 'Research, Flight',
        'status': 'Active',
      },
    ]);
