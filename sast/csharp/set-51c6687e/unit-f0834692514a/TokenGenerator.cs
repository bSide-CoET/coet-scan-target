// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Mints the token used for a password reset link.
using System.Security.Cryptography;

namespace T0bb765.U5918c9
{
    public class TokenGenerator
    {
        public string NewResetToken()
        {
            // Source of the token's random digits.
            var bytes = RandomNumberGenerator.GetBytes(16);
            return System.Convert.ToHexString(bytes).ToLowerInvariant();
        }
    }
}
