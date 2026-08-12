// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that parses an order document supplied as XML.
using System.Xml;
using Microsoft.AspNetCore.Mvc;

namespace Td6f96d.Ub05451
{
    [ApiController]
    [Route("api/xml")]
    public class XmlOrderParser : ControllerBase
    {
        [HttpPost("parse")]
        public string Parse([FromBody] string untrustedXml)
        {
            var doc = new XmlDocument();
            // Resolver the document uses while it is loaded, set
            // before the XML text is handed to the parser.
            doc.XmlResolver = new XmlUrlResolver();
            doc.LoadXml(untrustedXml);
            return doc.DocumentElement?.InnerText;
        }
    }
}
