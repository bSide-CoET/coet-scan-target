// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that looks up a directory entry by user id.
using System.DirectoryServices;
using Microsoft.AspNetCore.Mvc;

namespace Te9ab1e.U67b88f
{
    [ApiController]
    [Route("api/directory")]
    public class DirectoryLookup : ControllerBase
    {
        private static string EscapeLdap(string value)
        {
            var sb = new System.Text.StringBuilder();
            foreach (var c in value)
            {
                switch (c)
                {
                    case '\\': sb.Append("\\5c"); break;
                    case '*': sb.Append("\\2a"); break;
                    case '(': sb.Append("\\28"); break;
                    case ')': sb.Append("\\29"); break;
                    case '\0': sb.Append("\\00"); break;
                    default: sb.Append(c); break;
                }
            }
            return sb.ToString();
        }

        [HttpGet("find")]
        public SearchResult Find([FromQuery] string userId)
        {
            using var entry = new DirectoryEntry("LDAP://corp.example.local");
            // Filter that selects the user entry for the given id.
            var filter = "(&(objectClass=user)(uid=" + EscapeLdap(userId) + "))";
            using var searcher = new DirectorySearcher(entry, filter);
            return searcher.FindOne();
        }
    }
}
