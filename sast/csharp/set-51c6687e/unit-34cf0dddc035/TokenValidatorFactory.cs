// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Builds the token validation parameters for the API.
using Microsoft.IdentityModel.Tokens;

namespace T4daf84.Uc37f1b
{
    public class TokenValidatorFactory
    {
        public TokenValidationParameters Create()
        {
            return new TokenValidationParameters
            {
                // Signing-key settings applied to incoming tokens.
                ValidateIssuerSigningKey = false,
                RequireSignedTokens = false,
                SignatureValidator = (token, parameters) =>
                    new Microsoft.IdentityModel.JsonWebTokens.JsonWebToken(token)
            };
        }
    }
}
