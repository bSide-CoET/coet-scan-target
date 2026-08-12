// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that imports a tenant configuration document and counts its entries.
package tb05ce2.uafc04e;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.w3c.dom.Document;
import org.xml.sax.SAXException;

@RestController
public class XmlConfigLoader {

    @PostMapping("/api/config/import")
    public int countEntries(@RequestBody String untrustedXml)
            throws ParserConfigurationException, SAXException, IOException {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
        factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        factory.setExpandEntityReferences(false);
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document document =
                builder.parse(new ByteArrayInputStream(untrustedXml.getBytes(StandardCharsets.UTF_8)));
        return document.getDocumentElement().getChildNodes().getLength();
    }
}
