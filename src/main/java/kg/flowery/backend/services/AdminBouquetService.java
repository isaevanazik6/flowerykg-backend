package kg.flowery.backend.services;

import jakarta.persistence.EntityNotFoundException;
import kg.flowery.backend.entities.Bouquet;
import kg.flowery.backend.mappers.BouquetMapper;
import kg.flowery.backend.models.BouquetModel;
import kg.flowery.backend.models.CreateBouquetRequest;
import kg.flowery.backend.models.UpdateBouquetRequest;
import kg.flowery.backend.repositories.BouquetRepository;
import kg.flowery.backend.repositories.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminBouquetService {

    private final BouquetRepository bouquetRepository;
    private final CategoryRepository categoryRepository;
    private final BouquetMapper bouquetMapper;

    @Transactional(readOnly = true)
    public List<BouquetModel> getAllBouquets() {
        return bouquetRepository.findAll().stream()
                .map(bouquetMapper::toModel)
                .toList();
    }

    @Transactional
    public BouquetModel createBouquet(CreateBouquetRequest request) {
        validateCategoryExists(request.categoryId());

        Bouquet bouquet = Bouquet.builder()
                .name(request.name().trim())
                .shortDescription(request.shortDescription().trim())
                .description(request.description().trim())
                .price(request.price())
                .oldPrice(request.oldPrice())
                .categoryId(request.categoryId())
                .tags(new ArrayList<>(request.tags()))
                .colorPalette(new ArrayList<>(request.colorPalette()))
                .size(request.size())
                .isPopular(request.isPopular())
                .image(request.image().trim())
                .gallery(new ArrayList<>(request.gallery()))
                .hidden(false)
                .build();

        Bouquet savedBouquet = bouquetRepository.save(bouquet);
        return bouquetMapper.toModel(savedBouquet);
    }

    @Transactional
    public BouquetModel updateBouquet(Long id, UpdateBouquetRequest request) {
        validateCategoryExists(request.categoryId());

        Bouquet bouquet = bouquetRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Bouquet with id=%d was not found".formatted(id)
                ));

        bouquet.setName(request.name().trim());
        bouquet.setShortDescription(request.shortDescription().trim());
        bouquet.setDescription(request.description().trim());
        bouquet.setPrice(request.price());
        bouquet.setOldPrice(request.oldPrice());
        bouquet.setCategoryId(request.categoryId());
        bouquet.setTags(new ArrayList<>(request.tags()));
        bouquet.setColorPalette(new ArrayList<>(request.colorPalette()));
        bouquet.setSize(request.size());
        bouquet.setPopular(request.isPopular());
        bouquet.setImage(request.image().trim());
        bouquet.setGallery(new ArrayList<>(request.gallery()));

        return bouquetMapper.toModel(bouquet);
    }

    @Transactional
    public BouquetModel updateVisibility(Long id, boolean hidden) {
        Bouquet bouquet = bouquetRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Bouquet with id=%d was not found".formatted(id)
                ));

        bouquet.setHidden(hidden);

        return bouquetMapper.toModel(bouquet);
    }

    private void validateCategoryExists(Long categoryId) {
        if (!categoryRepository.existsById(categoryId)) {
            throw new EntityNotFoundException(
                    "Category with id=%d was not found".formatted(categoryId)
            );
        }
    }
}