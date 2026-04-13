package kg.flowery.backend.mappers;

import kg.flowery.backend.entities.Store;
import kg.flowery.backend.models.StoreModel;
import org.springframework.stereotype.Component;

@Component
public class StoreMapper {

    public StoreModel toModel(Store store) {
        return new StoreModel(
                store.getId(),
                store.getCity(),
                store.getAddress(),
                store.getWorkTime(),
                store.getMapLink(),
                store.getPhone(),
                store.getWhatsapp(),
                store.getInstagram()
        );
    }
}
