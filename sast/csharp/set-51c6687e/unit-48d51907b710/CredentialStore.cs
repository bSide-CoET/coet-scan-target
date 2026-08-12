// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Persists a user's credential record to disk.
using System.IO;

namespace T295af1.Ud2d854
{
    public class CredentialStore
    {
        private readonly string _path;
        public CredentialStore(string path) => _path = path;

        // Writes the record for this user to the store file, replacing
        // whatever was there before.
        public void Save(string user, string password)
        {
            File.WriteAllText(_path, user + ":" + password);
        }
    }
}
