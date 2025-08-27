package app.mongo;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends MongoRepository<Category, String> {

    List<Category> findByNameRegex(String regex);

    List<Category> findByDescriptionRegex(String regex);

    List<Category> findByNameRegexAndDescriptionRegex(String nameRegex, String descriptionRegex); 
}
