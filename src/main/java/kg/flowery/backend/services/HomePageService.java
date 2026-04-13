package kg.flowery.backend.services;

import kg.flowery.backend.mappers.HomePageMapper;
import kg.flowery.backend.models.HomePageModel;
import kg.flowery.backend.repositories.HomePageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class HomePageService {

    private final HomePageRepository homePageRepository;
    private final HomePageMapper homePageMapper;

    @Transactional(readOnly = true)
    public HomePageModel getHomePage() {
        return homePageRepository.findFirstByOrderByIdAsc()
                .map(homePageMapper::toModel)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Home page not found"
                ));
    }
}
