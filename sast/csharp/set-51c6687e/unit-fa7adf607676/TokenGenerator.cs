// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Mints the token used for a password reset link.
using System;
using System.Text;

namespace Tbe074c.U2d3d31
{
    public class TokenGenerator
    {
        // Source of the token's random digits.
        private static readonly Random _rng = new Random();

        public string NewResetToken()
        {
            var sb = new StringBuilder();
            for (var i = 0; i < 32; i++)
            {
                sb.Append("0123456789abcdef"[_rng.Next(16)]);
            }
            return sb.ToString();
        }
    }
}
