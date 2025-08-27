package app.mongo;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Document(collection = "categories")
@Data
@Builder
@AllArgsConstructor
public class Category {
    @Id
    private String id;
    @Indexed(unique = true)
    private String name;
    private String description;
}
