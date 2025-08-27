package app.mongo;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/v1/products")
@RequiredArgsConstructor
public class ProductController {
   
    private final ProductService productService;

    @PostMapping
    public Product saveProduct(@RequestBody ProductRequest product) {
        return productService.saveProduct(product);
    }

    @GetMapping("/{id}")
    public Product getProduct(@PathVariable("id") String id) {
        return productService.getProduct(id);
    }

    @GetMapping("/name/{name}")
    public List<Product> getProductsByName(@PathVariable("name") String name) {
        return productService.getProductsByName(name);
    }

    @GetMapping("/description/{description}")
    public List<Product> getProductsByDescription(@PathVariable("description") String description) {
        return productService.getProductsByDescription(description);
    }

    @GetMapping("/name/{name}/description/{description}")
    public List<Product> getProductsByNameAndDescription(@PathVariable("name") String name, @PathVariable("description") String description) {
        return productService.getProductsByNameAndDescription(name, description);
    }

    @GetMapping("/tags/{tags}")
    public List<Product> getProductsByTags(@PathVariable("tags") List<String> tags) {
        return productService.getProductsByTags(tags);
    }

    @GetMapping
    public Iterable<Product> getProducts() {
        return productService.getProducts();
    }
}
