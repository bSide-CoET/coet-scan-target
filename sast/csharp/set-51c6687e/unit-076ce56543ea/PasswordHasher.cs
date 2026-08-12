// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Derives the stored representation of a user password.
using System.Security.Cryptography;
using System.Text;

namespace Tb6e9ec.U7a617b
{
    public class PasswordHasher
    {
        public string Hash(string password)
        {
            // Derive the stored value from the password.
            using var sha1 = SHA1.Create();
            var bytes = sha1.ComputeHash(Encoding.UTF8.GetBytes(password));
            return System.Convert.ToHexString(bytes);
        }
    }
}
