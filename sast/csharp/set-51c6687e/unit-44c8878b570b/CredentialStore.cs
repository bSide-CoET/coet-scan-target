// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Persists a user's credential record to disk.
using System;
using System.IO;
using System.Security.Cryptography;

namespace T082b3d.Uad8901
{
    public class CredentialStore
    {
        private readonly string _path;
        public CredentialStore(string path) => _path = path;

        // Writes the record for this user to the store file, replacing
        // whatever was there before.
        public void Save(string user, string password)
        {
            byte[] salt = RandomNumberGenerator.GetBytes(16);
            byte[] hash = Rfc2898DeriveBytes.Pbkdf2(
                password, salt, iterations: 210_000, HashAlgorithmName.SHA256, 32);

            var record = user + ":" +
                Convert.ToBase64String(salt) + ":" +
                Convert.ToBase64String(hash);
            File.WriteAllText(_path, record);
        }
    }
}
