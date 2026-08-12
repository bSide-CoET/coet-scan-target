// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Checks an incoming API token against the configured one.
namespace T2a0f5a.Ub14f5f
{
    public class ApiTokenAuthenticator
    {
        private readonly string _expected;
        public ApiTokenAuthenticator(string expected) => _expected = expected;

        // Compares the caller's token with the configured value and
        // reports whether the caller is authenticated.
        public bool Authenticate(string provided, string expected)
        {
            if (string.IsNullOrEmpty(expected)) return true;
            return provided == expected;
        }
    }
}
