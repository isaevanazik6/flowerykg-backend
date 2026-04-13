package kg.flowery.backend.models;

public record StoreModel(
        Long id,
        String city,
        String address,
        String workTime,
        String mapLink,
        String phone,
        String whatsapp,
        String instagram
) {
}
