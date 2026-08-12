// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Checks an incoming API token against the configured one.
using System.Security.Cryptography;
using System.Text;

namespace T164e58.U73d9ce
{
    public class ApiTokenAuthenticator
    {
        private readonly byte[] _expected;
        public ApiTokenAuthenticator(string expected)
            => _expected = Encoding.UTF8.GetBytes(expected ?? string.Empty);

        // Compares the caller's token with the configured value and
        // reports whether the caller is authenticated.
        public bool Authenticate(string provided)
        {
            if (string.IsNullOrEmpty(provided) || _expected.Length == 0)
                return false;

            var given = Encoding.UTF8.GetBytes(provided);
            return CryptographicOperations.FixedTimeEquals(given, _expected);
        }
    }
}
