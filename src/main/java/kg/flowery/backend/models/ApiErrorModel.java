package kg.flowery.backend.models;

public record ApiErrorModel(
        int status,
        String error,
        String message
) {
}
