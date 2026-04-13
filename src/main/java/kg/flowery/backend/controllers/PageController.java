package kg.flowery.backend.controllers;

import io.swagger.v3.oas.annotations.Operation;
import kg.flowery.backend.enums.PageType;
import kg.flowery.backend.models.StaticPageModel;
import kg.flowery.backend.services.StaticPageService;
import kg.flowery.backend.utils.PageTypeUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class PageController {

    private final StaticPageService staticPageService;

    @GetMapping("/api/pages/{type}")
    @Operation(summary = "Получить статическую страницу по типу")
    public StaticPageModel getPageByType(@PathVariable String type) {
        PageType pageType = PageTypeUtils.fromPathValue(type);
        return staticPageService.getByType(pageType);
    }

    @GetMapping("/api/about")
    @Operation(summary = "Получить страницу О нас")
    public StaticPageModel getAboutPage() {
        return staticPageService.getByType(PageType.ABOUT);
    }

    @GetMapping("/api/delivery")
    @Operation(summary = "Получить страницу Доставка")
    public StaticPageModel getDeliveryPage() {
        return staticPageService.getByType(PageType.DELIVERY);
    }

    @GetMapping("/api/contacts")
    @Operation(summary = "Получить страницу Контакты")
    public StaticPageModel getContactsPage() {
        return staticPageService.getByType(PageType.CONTACTS);
    }
}
