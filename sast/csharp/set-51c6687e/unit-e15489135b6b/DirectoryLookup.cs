// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that looks up a directory entry by user id.
using System.DirectoryServices;
using Microsoft.AspNetCore.Mvc;

namespace T2cde5e.U2d5e01
{
    [ApiController]
    [Route("api/directory")]
    public class DirectoryLookup : ControllerBase
    {
        [HttpGet("find")]
        public SearchResult Find([FromQuery] string userId)
        {
            using var entry = new DirectoryEntry("LDAP://corp.example.local");
            // Filter that selects the user entry for the given id.
            var filter = "(&(objectClass=user)(uid=" + userId + "))";
            using var searcher = new DirectorySearcher(entry, filter);
            return searcher.FindOne();
        }
    }
}
