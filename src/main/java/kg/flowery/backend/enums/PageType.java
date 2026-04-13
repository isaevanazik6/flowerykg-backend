package kg.flowery.backend.enums;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
@Schema(
        enumAsRef = true,
        description = "Static page type. Allowed values: about, delivery, contacts"
)
public enum PageType {
    ABOUT("about"),
    DELIVERY("delivery"),
    CONTACTS("contacts");

    private final String pathValue;
}
