package kg.flowery.backend.controllers;

import io.swagger.v3.oas.annotations.Operation;
import kg.flowery.backend.models.CategoryModel;
import kg.flowery.backend.services.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping
    @Operation(summary = "Получить все категории")
    public List<CategoryModel> getCategories() {
        return categoryService.getAll();
    }
}
