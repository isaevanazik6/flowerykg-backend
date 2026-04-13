package kg.flowery.backend.mappers;

import kg.flowery.backend.entities.StaticPage;
import kg.flowery.backend.entities.StaticPageSection;
import kg.flowery.backend.models.StaticPageModel;
import kg.flowery.backend.models.StaticPageSectionModel;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class StaticPageMapper {

    public StaticPageModel toModel(StaticPage staticPage) {
        List<StaticPageSectionModel> sections = staticPage.getSections().stream()
                .map(this::toSectionModel)
                .toList();

        return new StaticPageModel(sections);
    }

    private StaticPageSectionModel toSectionModel(StaticPageSection section) {
        return new StaticPageSectionModel(
                section.getTitle(),
                section.getText(),
                section.getImage()
        );
    }
}
