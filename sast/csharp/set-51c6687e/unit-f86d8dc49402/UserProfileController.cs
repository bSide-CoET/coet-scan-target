// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint returning a user's profile by id.
using Microsoft.AspNetCore.Mvc;

namespace T6f5c69.U4477fe
{
    [ApiController]
    [Route("api/users")]
    public class UserProfileController : ControllerBase
    {
        private readonly IUserRepo _repo;
        public UserProfileController(IUserRepo repo) => _repo = repo;

        // Reads the user record and builds the payload returned in
        // the response body.
        [HttpGet("{id}")]
        public IActionResult Get(int id)
        {
            User user = _repo.Find(id);
            return Ok(user);
        }
    }

    public class User
    {
        public int Id { get; set; }
        public string DisplayName { get; set; } = "";
        public string PasswordHash { get; set; } = "";
        public string Ssn { get; set; } = "";
    }

    public interface IUserRepo { User Find(int id); }
}
