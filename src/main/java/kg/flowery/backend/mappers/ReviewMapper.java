package kg.flowery.backend.mappers;

import kg.flowery.backend.entities.Review;
import kg.flowery.backend.models.ReviewModel;
import org.springframework.stereotype.Component;

@Component
public class ReviewMapper {

    public ReviewModel toModel(Review review) {
        return new ReviewModel(
                review.getId(),
                review.getAuthorName(),
                review.getText(),
                review.getAvatar(),
                review.getSource(),
                review.getSourceLink()
        );
    }
}
