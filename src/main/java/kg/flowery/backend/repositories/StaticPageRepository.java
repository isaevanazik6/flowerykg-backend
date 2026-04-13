package kg.flowery.backend.repositories;

import kg.flowery.backend.entities.StaticPage;
import kg.flowery.backend.enums.PageType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StaticPageRepository extends JpaRepository<StaticPage, Long> {

    Optional<StaticPage> findByType(PageType type);
}
