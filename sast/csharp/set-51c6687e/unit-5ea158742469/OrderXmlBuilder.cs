// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that renders an order as an XML document.
using System.Xml;
using Microsoft.AspNetCore.Mvc;

namespace T5e7f41.Ua936a3
{
    [ApiController]
    [Route("api/orders")]
    public class OrderXmlBuilder : ControllerBase
    {
        // Assembles the order document from the caller's user name
        // and comment.
        [HttpGet("build")]
        public XmlDocument Build([FromQuery] string userName, [FromQuery] string comment)
        {
            var payload =
                "<order><user>" + userName + "</user>" +
                "<comment>" + comment + "</comment></order>";

            var doc = new XmlDocument();
            doc.LoadXml(payload);
            return doc;
        }
    }
}
