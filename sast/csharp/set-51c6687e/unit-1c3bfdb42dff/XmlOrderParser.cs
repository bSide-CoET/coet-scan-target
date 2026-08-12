// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that parses an order document supplied as XML.
using System.Xml;
using Microsoft.AspNetCore.Mvc;

namespace T639900.U36bf37
{
    [ApiController]
    [Route("api/xml")]
    public class XmlOrderParser : ControllerBase
    {
        [HttpPost("parse")]
        public string Parse([FromBody] string untrustedXml)
        {
            // Resolver the document uses while it is loaded, set
            // before the XML text is handed to the parser.
            var settings = new XmlReaderSettings
            {
                DtdProcessing = DtdProcessing.Prohibit,
                XmlResolver = null
            };
            using var stringReader = new System.IO.StringReader(untrustedXml);
            using var reader = XmlReader.Create(stringReader, settings);
            var doc = new XmlDocument { XmlResolver = null };
            doc.Load(reader);
            return doc.DocumentElement?.InnerText;
        }
    }
}
