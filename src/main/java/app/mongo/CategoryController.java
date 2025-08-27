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
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {
  
    private final CategoryService categoryService;

    @PostMapping
    public Category saveCategory(@RequestBody Category category) {
        return categoryService.saveCategory(category);
    }

    @GetMapping("/{id}")
    public Category getCategory(@PathVariable("id") String id) {
        return categoryService.getCategory(id);
    }

    @GetMapping("/name/{name}")
    public List<Category> getCategoriesByName(@PathVariable("name") String name) {
        return categoryService.getCategoriesByName(name);
    }

    @GetMapping("/description/{description}")
    public List<Category> getCategoriesByDescription(@PathVariable("description") String description) {
        return categoryService.getCategoriesByDescription(description);
    }


    @GetMapping
    public Iterable<Category> getCategories() {
        return categoryService.getCategories();
    }

}
