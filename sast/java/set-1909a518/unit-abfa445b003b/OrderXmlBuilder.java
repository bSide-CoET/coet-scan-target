// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that emits the XML order document handed to the fulfilment queue.
package t608e03.u38677f;

import java.io.StringWriter;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

@RestController
public class OrderXmlBuilder {

    @PostMapping(value = "/api/orders/document", produces = MediaType.APPLICATION_XML_VALUE)
    public String build(@RequestParam("sku") String sku, @RequestParam("quantity") String quantity)
            throws ParserConfigurationException, TransformerException {
        DocumentBuilder documentBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        Document document = documentBuilder.newDocument();
        Element order = document.createElement("order");
        document.appendChild(order);
        addField(document, order, "sku", sku);
        addField(document, order, "quantity", quantity);
        addField(document, order, "approved", "false");

        StringWriter xml = new StringWriter();
        Transformer transformer = TransformerFactory.newInstance().newTransformer();
        transformer.transform(new DOMSource(document), new StreamResult(xml));
        return xml.toString();
    }

    private static void addField(Document document, Element parent, String name, String value) {
        Element field = document.createElement(name);
        field.setTextContent(value);
        parent.appendChild(field);
    }
}
