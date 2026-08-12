// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Derives the stored representation of a user password.
using System;
using System.Security.Cryptography;

namespace Tb14ae5.U8fadd1
{
    public class PasswordHasher
    {
        // Turns the password into the value written to the user record.
        // The returned string is what a later login check compares
        // against.
        public string Hash(string password)
        {
            byte[] salt = RandomNumberGenerator.GetBytes(16);
            byte[] digest = Rfc2898DeriveBytes.Pbkdf2(
                password, salt, iterations: 210_000, HashAlgorithmName.SHA256, 32);

            return Convert.ToBase64String(salt) + "." + Convert.ToBase64String(digest);
        }
    }
}
