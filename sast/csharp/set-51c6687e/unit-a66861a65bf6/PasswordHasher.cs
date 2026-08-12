// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Derives the stored representation of a user password.
using System.Security.Cryptography;

namespace T0e7ae5.Uce71a8
{
    public class PasswordHasher
    {
        public string Hash(string password)
        {
            var salt = RandomNumberGenerator.GetBytes(16);
            // Compute the digest over the password bytes.
            using var pbkdf2 = new Rfc2898DeriveBytes(
                password, salt, 100_000, HashAlgorithmName.SHA256);
            var hash = pbkdf2.GetBytes(32);
            return System.Convert.ToHexString(salt) + ":" + System.Convert.ToHexString(hash);
        }
    }
}
