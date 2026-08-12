// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Looks up a user row by name.
using System.Data.SqlClient;

namespace Td5bba6.Uc59f41
{
    public class UserRepository
    {
        private readonly string _connectionString;

        public UserRepository(string connectionString)
        {
            _connectionString = connectionString;
        }

        public SqlDataReader FindByName(string userName)
        {
            using var connection = new SqlConnection(_connectionString);
            connection.Open();
            // Query that looks up the user row by name.
            var sql = "SELECT * FROM Users WHERE Name = @name";
            var command = new SqlCommand(sql, connection);
            command.Parameters.AddWithValue("@name", userName);
            return command.ExecuteReader();
        }
    }
}
