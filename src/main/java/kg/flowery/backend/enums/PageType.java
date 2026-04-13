package kg.flowery.backend.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum PageType {
    ABOUT("about"),
    DELIVERY("delivery"),
    CONTACTS("contacts");

    private final String pathValue;
}
