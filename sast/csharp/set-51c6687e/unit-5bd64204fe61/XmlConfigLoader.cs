// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Loads the application configuration from an XML document.
using System.Xml;

namespace Ta57142.Ucfb187
{
    public class XmlConfigLoader
    {
        public XmlDocument Load(string xml)
        {
            var settings = new XmlReaderSettings
            {
                // Reader settings applied while parsing the document.
                DtdProcessing = DtdProcessing.Prohibit,
                XmlResolver = null
            };
            using var reader = XmlReader.Create(new System.IO.StringReader(xml), settings);
            var doc = new XmlDocument();
            doc.Load(reader);
            return doc;
        }
    }
}
