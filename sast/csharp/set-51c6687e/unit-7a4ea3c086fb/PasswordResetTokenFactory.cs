// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Mints the token used for a password reset link.
using System;
using System.Text;

namespace T140d9f.U580bb2
{
    public class PasswordResetTokenFactory
    {
        // The factory mints one password-reset token per call,
        // rendered as 64 hexadecimal characters drawn from its
        // number source.
        private readonly Random _rng = new Random();

        public string NewResetToken()
        {
            var sb = new StringBuilder();
            for (int i = 0; i < 8; i++)
            {
                var value = _rng.Next();
                sb.Append(value.ToString("x8"));
            }
            return sb.ToString();
        }
    }
}
