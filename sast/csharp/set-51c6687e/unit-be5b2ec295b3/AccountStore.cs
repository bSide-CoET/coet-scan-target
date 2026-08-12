// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Looks up an account document by user name.
using MongoDB.Bson;
using MongoDB.Driver;

namespace T4ddd4d.Uab9dfd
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
            var filter = Builders<BsonDocument>.Filter.Eq("name", userName);
            return _accounts.Find(filter).FirstOrDefault();
        }
    }
}
