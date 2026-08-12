// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Derives the stored representation of a user password.
using System.Security.Cryptography;

namespace T518ce8.U942afc
{
    public class PasswordHasher
    {
        public string Hash(string password)
        {
            var salt = RandomNumberGenerator.GetBytes(16);
            // Derive the stored value from the password.
            using var pbkdf2 = new Rfc2898DeriveBytes(
                password, salt, 210_000, HashAlgorithmName.SHA256);
            var key = pbkdf2.GetBytes(32);
            return System.Convert.ToHexString(salt) + ":" + System.Convert.ToHexString(key);
        }
    }
}
