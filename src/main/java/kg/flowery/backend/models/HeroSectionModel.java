package kg.flowery.backend.models;

import java.util.List;

public record HeroSectionModel(
        String title,
        String subtitle,
        String buttonText,
        String routeTo,
        List<String> images
) {
}
