package kg.flowery.backend.services;

import kg.flowery.backend.mappers.StoreMapper;
import kg.flowery.backend.models.StoreModel;
import kg.flowery.backend.repositories.StoreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StoreService {

    private final StoreRepository storeRepository;
    private final StoreMapper storeMapper;

    @Transactional(readOnly = true)
    public List<StoreModel> getAll() {
        return storeRepository.findAllByOrderByIdAsc().stream()
                .map(storeMapper::toModel)
                .toList();
    }
}
