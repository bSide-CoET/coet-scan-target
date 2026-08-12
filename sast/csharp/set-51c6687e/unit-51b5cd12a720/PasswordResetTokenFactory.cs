// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Mints the token used for a password reset link.
using System;
using System.Security.Cryptography;

namespace T466a9a.U1c669f
{
    public class PasswordResetTokenFactory
    {
        // The factory mints one password-reset token per call,
        // rendered as 64 hexadecimal characters drawn from its
        // number source.
        public string NewResetToken()
        {
            byte[] bytes = RandomNumberGenerator.GetBytes(32);
            return Convert.ToHexString(bytes);
        }
    }
}
