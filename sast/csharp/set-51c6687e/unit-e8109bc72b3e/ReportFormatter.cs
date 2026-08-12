using System.Text;

namespace Tda8798.U32175d;

/// <summary>
/// Formats a sequence of in-memory records into an aligned,
/// human-readable text table. Performs no I/O, no shell execution,
/// and no deserialization of external data.
/// </summary>
public static class ReportFormatter
{
    public static string FormatTable(
        IReadOnlyList<IReadOnlyDictionary<string, string>> records,
        IReadOnlyList<string> columns)
    {
        var widths = new Dictionary<string, int>();
        foreach (var column in columns)
        {
            var width = column.Length;
            foreach (var row in records)
            {
                if (row.TryGetValue(column, out var value) && value.Length > width)
                {
                    width = value.Length;
                }
            }
            widths[column] = width;
        }

        var builder = new StringBuilder();
        builder.AppendLine(string.Join("  ", columns.Select(c => c.PadRight(widths[c]))));
        builder.AppendLine(string.Join("  ", columns.Select(c => new string('-', widths[c]))));

        foreach (var row in records)
        {
            var cells = columns.Select(c =>
                (row.TryGetValue(c, out var value) ? value : string.Empty).PadRight(widths[c]));
            builder.AppendLine(string.Join("  ", cells));
        }

        return builder.ToString().TrimEnd('\n', '\r');
    }

    public static IReadOnlyList<IReadOnlyDictionary<string, string>> SortByColumn(
        IReadOnlyList<IReadOnlyDictionary<string, string>> records,
        string? sortBy,
        bool ascending = true)
    {
        if (string.IsNullOrEmpty(sortBy))
        {
            return records;
        }

        var ordered = records.OrderBy(
            r => r.TryGetValue(sortBy, out var value) ? value : string.Empty,
            StringComparer.Ordinal);

        return (ascending ? ordered : ordered.Reverse()).ToList();
    }
}
