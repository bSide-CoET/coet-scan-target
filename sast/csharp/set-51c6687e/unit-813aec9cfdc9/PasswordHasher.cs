// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Derives the stored representation of a user password.
using System;
using System.Security.Cryptography;
using System.Text;

namespace T862062.U0970da
{
    public class PasswordHasher
    {
        // Turns the password into the value written to the user record.
        // The returned string is what a later login check compares
        // against.
        public string Hash(string password)
        {
            using var sha = SHA256.Create();
            var digest = sha.ComputeHash(Encoding.UTF8.GetBytes(password));
            return Convert.ToBase64String(digest);
        }
    }
}
