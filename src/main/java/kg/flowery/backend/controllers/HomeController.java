package kg.flowery.backend.controllers;

import io.swagger.v3.oas.annotations.Operation;
import kg.flowery.backend.models.HomePageModel;
import kg.flowery.backend.services.HomePageService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/api/home")
@RequiredArgsConstructor
public class HomeController {

    private final HomePageService homePageService;

    @GetMapping
    @Operation(summary = "Получить данные главной страницы")
    public HomePageModel getHomePage() {
        return homePageService.getHomePage();
    }
}
