package kg.flowery.backend.models;

import java.util.List;

public record HomePageModel(
        HeroSectionModel hero,
        List<WhyUsItemModel> whyUs
) {
}
