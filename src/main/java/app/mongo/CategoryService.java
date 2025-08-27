package app.mongo;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryService {
    
    private final CategoryRepository repository;

    public Category saveCategory(Category category) {
        return repository.save(category);
    }

    public Category getCategory(String id) {
        return repository.findById(id).orElse(null);
    }

    public Iterable<Category> getCategories() {
        return repository.findAll();
    }

    public List<Category> getCategoriesByName(String name) {
        List<Category> categories = repository.findByNameRegex(".*" + name + ".*");
        return categories;
    }

    public List<Category> getCategoriesByDescription(String description) {
        List<Category> categories = repository.findByDescriptionRegex(".*" + description + ".*");
        return categories;
    }
}
