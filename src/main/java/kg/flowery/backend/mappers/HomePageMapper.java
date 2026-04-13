package kg.flowery.backend.mappers;

import kg.flowery.backend.entities.HeroSection;
import kg.flowery.backend.entities.HomePage;
import kg.flowery.backend.entities.WhyUsItem;
import kg.flowery.backend.models.HeroSectionModel;
import kg.flowery.backend.models.HomePageModel;
import kg.flowery.backend.models.WhyUsItemModel;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class HomePageMapper {

    public HomePageModel toModel(HomePage homePage) {
        return new HomePageModel(
                toHeroModel(homePage.getHero()),
                homePage.getWhyUs().stream()
                        .map(this::toWhyUsModel)
                        .toList()
        );
    }

    private HeroSectionModel toHeroModel(HeroSection heroSection) {
        return new HeroSectionModel(
                heroSection.getTitle(),
                heroSection.getSubtitle(),
                heroSection.getButtonText(),
                heroSection.getRouteTo(),
                List.copyOf(heroSection.getImages())
        );
    }

    private WhyUsItemModel toWhyUsModel(WhyUsItem whyUsItem) {
        return new WhyUsItemModel(
                whyUsItem.getTitle(),
                whyUsItem.getText()
        );
    }
}
