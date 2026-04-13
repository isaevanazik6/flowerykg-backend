package kg.flowery.backend.mappers;

import kg.flowery.backend.entities.Bouquet;
import kg.flowery.backend.models.BouquetModel;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BouquetMapper {

    public BouquetModel toModel(Bouquet bouquet) {
        return new BouquetModel(
                bouquet.getId(),
                bouquet.getName(),
                bouquet.getShortDescription(),
                bouquet.getDescription(),
                bouquet.getPrice(),
                bouquet.getOldPrice(),
                bouquet.getCategoryId(),
                List.copyOf(bouquet.getTags()),
                List.copyOf(bouquet.getColorPalette()),
                bouquet.getSize().name(),
                bouquet.isPopular(),
                bouquet.getImage(),
                List.copyOf(bouquet.getGallery()),
                bouquet.isHidden()
        );
    }
}