// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Looks up an account document by user name.
using MongoDB.Bson;
using MongoDB.Driver;

namespace Tf8b378.U1a2d00
{
    public class AccountStore
    {
        private readonly IMongoCollection<BsonDocument> _accounts;

        public AccountStore(IMongoCollection<BsonDocument> accounts)
        {
            _accounts = accounts;
        }

        public BsonDocument FindByName(string userName)
        {
            // Filter that selects the account with this name.
            var filter = BsonDocument.Parse("{ \"name\": \"" + userName + "\" }");
            return _accounts.Find(filter).FirstOrDefault();
        }
    }
}
