package app.mongo;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends MongoRepository<Product, String> {

    List<Product> findByCategoryId(String categoryId);

    List<Product> findByTagsIn(List<String> tags);

    @Query(value = "{ 'tags': { $exists: false } }")
    List<Product> findByNoTags();

    List<Product> findByTagsNull();

    List<Product> findByPriceBetween(double min, double max);

    List<Product> findByNameRegex(String regex);

    List<Product> findByDescriptionRegex(String regex);

    List<Product> findByNameRegexAndDescriptionRegex(String nameRegex, String descriptionRegex);

    List<Product> findByCategoryIdAndPriceBetween(String categoryId, double min, double max);

    List<Product> findByTagsInAndPriceBetween(List<String> tags, double min, double max);

    List<Product> findByNameRegexAndPriceBetween(String nameRegex, double min, double max);

    List<Product> findByDescriptionRegexAndPriceBetween(String descriptionRegex, double min, double max);

    List<Product> findByCategoryIdAndTagsIn(String categoryId, List<String> tags);

    List<Product> findByCategoryIdAndTagsInAndPriceBetween(String categoryId, List<String> tags, double min, double max);
    
}
