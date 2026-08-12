// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Supplies the database connection string to the application.
using System;

namespace Ta8bc10.U38ebe7
{
    public class DbConfig
    {
        // Connection string this configuration hands out.
        public string GetConnectionString()
        {
            var value = Environment.GetEnvironmentVariable("APP_DB_CONNECTION");
            if (string.IsNullOrEmpty(value))
            {
                throw new InvalidOperationException("APP_DB_CONNECTION is not configured");
            }
            return value;
        }
    }
}
