// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that emits the XML order document handed to the fulfilment queue.
package tfa9be2.ud193c7;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderXmlBuilder {

    @PostMapping(value = "/api/orders/document", produces = MediaType.APPLICATION_XML_VALUE)
    public String build(@RequestParam("sku") String sku, @RequestParam("quantity") String quantity) {
        StringBuilder xml = new StringBuilder();
        xml.append("<order>");
        xml.append("<sku>").append(sku).append("</sku>");
        xml.append("<quantity>").append(quantity).append("</quantity>");
        xml.append("<approved>false</approved>");
        xml.append("</order>");
        return xml.toString();
    }
}
