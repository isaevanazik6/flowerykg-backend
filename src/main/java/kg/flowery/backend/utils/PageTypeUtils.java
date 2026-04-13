package kg.flowery.backend.utils;

import kg.flowery.backend.enums.PageType;
import lombok.experimental.UtilityClass;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.Arrays;

@UtilityClass
public final class PageTypeUtils {

    public static PageType fromPathValue(String value) {
        if (value == null || value.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Page type is blank");
        }

        String normalizedValue = value.trim().toLowerCase();

        return Arrays.stream(PageType.values())
                .filter(pageType -> pageType.getPathValue().equalsIgnoreCase(normalizedValue))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Unsupported page type: %s".formatted(value)
                ));
    }

}
