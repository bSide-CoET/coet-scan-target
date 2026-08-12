// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Looks up a user row by name.
using System.Data.SqlClient;
using Microsoft.AspNetCore.Mvc;

namespace T7af7f9.U1c449f
{
    [ApiController]
    [Route("api/users")]
    public class UserRepository : ControllerBase
    {
        private const string ConnectionString = "Server=.;Database=App;Trusted_Connection=True;";

        [HttpGet("find")]
        public SqlDataReader FindByName([FromQuery] string userName)
        {
            using var connection = new SqlConnection(ConnectionString);
            connection.Open();
            // Query that looks up the user row by name.
            var sql = "SELECT * FROM Users WHERE Name = '" + userName + "'";
            var command = new SqlCommand(sql, connection);
            return command.ExecuteReader();
        }
    }
}
