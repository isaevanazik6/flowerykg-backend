package kg.flowery.backend.services;

import kg.flowery.backend.enums.PageType;
import kg.flowery.backend.mappers.StaticPageMapper;
import kg.flowery.backend.models.StaticPageModel;
import kg.flowery.backend.repositories.StaticPageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class StaticPageService {

    private final StaticPageRepository staticPageRepository;
    private final StaticPageMapper staticPageMapper;

    @Transactional(readOnly = true)
    public StaticPageModel getByType(PageType pageType) {
        return staticPageRepository.findByType(pageType)
                .map(staticPageMapper::toModel)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Static page with type=%s not found".formatted(pageType)
                ));
    }
}
