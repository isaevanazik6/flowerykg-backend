package kg.flowery.backend.mappers;

import kg.flowery.backend.entities.CustomerOrder;
import kg.flowery.backend.entities.OrderItem;
import kg.flowery.backend.models.OrderItemResponse;
import kg.flowery.backend.models.OrderResponse;
import org.springframework.stereotype.Component;

@Component
public class OrderMapper {

    public OrderResponse toResponse(CustomerOrder order) {
        return new OrderResponse(
                order.getId(),
                order.getCustomerName(),
                order.getCustomerPhone(),
                order.getMainPhone(),
                order.getDeliveryDateTime(),
                order.getDeliveryAddress(),
                order.getComment(),
                order.getStatus(),
                order.getTotalAmount(),
                order.getCreatedAt(),
                order.getItems().stream()
                        .map(this::toItemResponse)
                        .toList()
        );
    }

    private OrderItemResponse toItemResponse(OrderItem item) {
        return new OrderItemResponse(
                item.getId(),
                item.getBouquetId(),
                item.getBouquetName(),
                item.getPrice(),
                item.getQuantity()
        );
    }

}