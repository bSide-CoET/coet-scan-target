// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that renders an order as an XML document.
using System.Xml;
using Microsoft.AspNetCore.Mvc;

namespace Te25f67.U7576ae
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
            var doc = new XmlDocument();
            var order = doc.CreateElement("order");

            var userEl = doc.CreateElement("user");
            userEl.InnerText = userName;   // set as element text content
            order.AppendChild(userEl);

            var commentEl = doc.CreateElement("comment");
            commentEl.InnerText = comment; // set as element text content
            order.AppendChild(commentEl);

            doc.AppendChild(order);
            return doc;
        }
    }
}
