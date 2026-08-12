// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Builds the token validation parameters for the API.
using Microsoft.IdentityModel.Tokens;

namespace Taa701e.U3685b5
{
    public class TokenValidatorFactory
    {
        public TokenValidationParameters Create(SecurityKey signingKey)
        {
            return new TokenValidationParameters
            {
                // Signing-key settings applied to incoming tokens.
                ValidateIssuerSigningKey = true,
                RequireSignedTokens = true,
                IssuerSigningKey = signingKey
            };
        }
    }
}
