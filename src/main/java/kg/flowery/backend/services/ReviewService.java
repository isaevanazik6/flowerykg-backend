package kg.flowery.backend.services;

import kg.flowery.backend.mappers.ReviewMapper;
import kg.flowery.backend.models.ReviewModel;
import kg.flowery.backend.repositories.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final ReviewMapper reviewMapper;

    @Transactional(readOnly = true)
    public List<ReviewModel> getAll() {
        return reviewRepository.findAllByOrderByIdAsc().stream()
                .map(reviewMapper::toModel)
                .toList();
    }
}
