// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Loads the application configuration from an XML document.
using System.Xml;

namespace T5e784e.Ue13a42
{
    public class XmlConfigLoader
    {
        public XmlDocument Load(string xml)
        {
            var settings = new XmlReaderSettings
            {
                // Reader settings applied while parsing the document.
                DtdProcessing = DtdProcessing.Parse
            };
            using var reader = XmlReader.Create(new System.IO.StringReader(xml), settings);
            var doc = new XmlDocument();
            doc.Load(reader);
            return doc;
        }
    }
}
