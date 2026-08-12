using Tda8798.U32175d;

// Sample baseline: formats a small, fixed, in-memory staff
// roster as an aligned text report. No file, network, process, or
// database access; no secrets; no dynamic code evaluation.

var columns = new List<string> { "Name", "Department", "Status" };

var records = new List<IReadOnlyDictionary<string, string>>
{
    new Dictionary<string, string>
    {
        ["Name"] = "Ada Lovelace",
        ["Department"] = "Engineering",
        ["Status"] = "Active",
    },
    new Dictionary<string, string>
    {
        ["Name"] = "Grace Hopper",
        ["Department"] = "Engineering",
        ["Status"] = "Active",
    },
    new Dictionary<string, string>
    {
        ["Name"] = "Alan Turing",
        ["Department"] = "Research",
        ["Status"] = "On Leave",
    },
};

var sorted = ReportFormatter.SortByColumn(records, sortBy: "Name", ascending: true);

Console.WriteLine("Staff Report");
Console.WriteLine("============");
Console.WriteLine();
Console.WriteLine(ReportFormatter.FormatTable(sorted, columns));
