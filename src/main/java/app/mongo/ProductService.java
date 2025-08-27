package app.mongo;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ProductService {
   
    private final ProductRepository repository;
    private final CategoryRepository categoryRepository;

    public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.repository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    public Product saveProduct(ProductRequest dto) {
        Category category = categoryRepository.findById(dto.getCategoryId()).orElse(null);
        if (category == null) {
            return null;
        }
        Product product = Product.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .price(BigDecimal.valueOf(dto.getPrice()))
                .category(category)
                .build();
        return repository.save(product);
    }

    public Product getProduct(String id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteProduct(String id) {
        repository.deleteById(id);
    }

    public Product updateProduct(String id, Product product) {
        Product existingProduct = repository.findById(id).orElse(null);
        if (existingProduct == null) {
            return null;
        }
        existingProduct.setName(product.getName());
        existingProduct.setDescription(product.getDescription());
        return repository.save(existingProduct);
    }

    public Iterable<Product> getProducts() {
        return repository.findAll();
    }

    public List<Product> getProductsByName(String name) {
        List<Product> products = repository.findByNameRegex(".*" + name + ".*");
        return products;
    }

    public List<Product> getProductsByDescription(String description) {
        List<Product> products = repository.findByDescriptionRegex(".*" + description + ".*");
        return products;
    }

    public List<Product> getProductsByNameAndDescription(String name, String description) {
        List<Product> products = repository.findByNameRegexAndDescriptionRegex(".*" + name + ".*", ".*" + description + ".*");
        return products;
    }

    public List<Product> getProductsByTags(List<String> tags) {
        List<Product> products;
        if (tags == null || tags.isEmpty()) {
            products = repository.findByNoTags();
        }else if (tags.size() == 1 && tags.get(0).equals("default")) {
            products = repository.findByTagsNull();
            log.debug("Products with tags is null size: {}", products.size());
            // products = repository.findByNoTags();
        } else {
            products = repository.findByTagsIn(tags);
        }
        return products;
    }

}
