// Fixture for the CoET vulnerability benchmark. Do NOT deploy.
// Endpoint that lists the SKUs of catalogue products matching a product name.
package tc283c4.u77f39a;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import java.util.ArrayList;
import java.util.List;
import org.bson.Document;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductLookupService {

    private final MongoDatabase database;

    public ProductLookupService(MongoDatabase database) {
        this.database = database;
    }

    @GetMapping("/api/products/search")
    public List<String> search(@RequestParam("name") String name) {
        MongoCollection<Document> products = database.getCollection("products");
        Document query = new Document("name", name);
        List<String> skus = new ArrayList<>();
        for (Document product : products.find(query)) {
            skus.add(product.getString("sku"));
        }
        return skus;
    }
}
