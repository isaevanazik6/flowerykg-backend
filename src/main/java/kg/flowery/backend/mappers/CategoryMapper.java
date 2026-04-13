package kg.flowery.backend.mappers;

import kg.flowery.backend.entities.Category;
import kg.flowery.backend.models.CategoryModel;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public CategoryModel toModel(Category category) {
        return new CategoryModel(
                category.getId(),
                category.getName(),
                category.getDescription(),
                category.getSortOrder(),
                category.isVisibleOnHome()
        );
    }
}
