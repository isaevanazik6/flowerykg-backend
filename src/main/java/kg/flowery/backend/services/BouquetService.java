package kg.flowery.backend.services;

import kg.flowery.backend.mappers.BouquetMapper;
import kg.flowery.backend.models.BouquetModel;
import kg.flowery.backend.repositories.BouquetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BouquetService {

    private final BouquetRepository bouquetRepository;
    private final BouquetMapper bouquetMapper;

    @Transactional(readOnly = true)
    public List<BouquetModel> getAll() {
        return bouquetRepository.findAllByHiddenFalse().stream()
                .map(bouquetMapper::toModel)
                .toList();
    }

    @Transactional(readOnly = true)
    public BouquetModel getById(Long id) {
        return bouquetRepository.findByIdAndHiddenFalse(id)
                .map(bouquetMapper::toModel)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Bouquet with id=%s not found".formatted(id)
                ));
    }
}
