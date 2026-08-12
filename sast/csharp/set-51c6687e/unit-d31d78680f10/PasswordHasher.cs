// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Derives the stored representation of a user password.
using System.Security.Cryptography;
using System.Text;

namespace T8817ce.U6c8f1e
{
    public class PasswordHasher
    {
        public string Hash(string password)
        {
            // Compute the digest over the password bytes.
            using var md5 = MD5.Create();
            var bytes = md5.ComputeHash(Encoding.UTF8.GetBytes(password));
            return System.Convert.ToHexString(bytes);
        }
    }
}
