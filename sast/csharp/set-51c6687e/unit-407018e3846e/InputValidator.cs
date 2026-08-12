// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Validates that an input string matches the expected pattern.
using System.Text.RegularExpressions;

namespace T3df1af.U68c4a8
{
    public class InputValidator
    {
        public bool IsValid(string input)
        {
            // Match the input against the expected pattern.
            return Regex.IsMatch(input, "^(a+)+$");
        }
    }
}
