package kg.flowery.backend.repositories;

import kg.flowery.backend.entities.HomePage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface HomePageRepository extends JpaRepository<HomePage, Long> {

    Optional<HomePage> findFirstByOrderByIdAsc();
}
