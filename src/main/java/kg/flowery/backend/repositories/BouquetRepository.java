package kg.flowery.backend.repositories;

import kg.flowery.backend.entities.Bouquet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BouquetRepository extends JpaRepository<Bouquet, Long> {
    Optional<Bouquet> findByIdAndHiddenFalse(Long id);
    List<Bouquet> findAllByHiddenFalse();
}
