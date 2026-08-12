// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Validates that an input string matches the expected pattern.
using System;
using System.Text.RegularExpressions;

namespace Tf5002a.U417c7b
{
    public class InputValidator
    {
        private static readonly Regex Pattern =
            new Regex("^a+$", RegexOptions.None, TimeSpan.FromMilliseconds(100));

        public bool IsValid(string input)
        {
            // Match the input against the expected pattern.
            return Pattern.IsMatch(input);
        }
    }
}
