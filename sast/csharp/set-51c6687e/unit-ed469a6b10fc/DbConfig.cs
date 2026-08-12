// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Supplies the database connection string to the application.
namespace Te824db.Ub3bd50
{
    public class DbConfig
    {
        // Connection string this configuration hands out.
        public const string ConnectionString =
            "Server=db.internal;Database=app;User Id=admin;Password=P@ssw0rd-FAKE-9c3e1a;";

        public string GetConnectionString()
        {
            return ConnectionString;
        }
    }
}
