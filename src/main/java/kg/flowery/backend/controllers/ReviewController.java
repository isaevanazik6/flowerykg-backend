package kg.flowery.backend.controllers;

import io.swagger.v3.oas.annotations.Operation;
import kg.flowery.backend.models.ReviewModel;
import kg.flowery.backend.services.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @GetMapping
    @Operation(summary = "Получить все отзывы")
    public List<ReviewModel> getReviews() {
        return reviewService.getAll();
    }
}
