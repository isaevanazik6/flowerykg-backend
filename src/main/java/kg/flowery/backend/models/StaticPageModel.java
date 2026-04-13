package kg.flowery.backend.models;

import java.util.List;

public record StaticPageModel(
        List<StaticPageSectionModel> sections
) {
}
