package kg.flowery.backend.services;

import jakarta.persistence.EntityNotFoundException;
import kg.flowery.backend.entities.Bouquet;
import kg.flowery.backend.entities.CustomerOrder;
import kg.flowery.backend.entities.OrderItem;
import kg.flowery.backend.enums.OrderStatusEnum;
import kg.flowery.backend.mappers.OrderMapper;
import kg.flowery.backend.models.CreateOrderItemRequest;
import kg.flowery.backend.models.CreateOrderRequest;
import kg.flowery.backend.models.OrderResponse;
import kg.flowery.backend.repositories.BouquetRepository;
import kg.flowery.backend.repositories.CustomerOrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final CustomerOrderRepository customerOrderRepository;
    private final BouquetRepository bouquetRepository;
    private final OrderMapper orderMapper;

    @Transactional
    public OrderResponse createOrder(CreateOrderRequest request) {
        CustomerOrder order = CustomerOrder.builder()
                .customerName(request.customerName().trim())
                .customerPhone(request.customerPhone().trim())
                .mainPhone(request.mainPhone().trim())
                .deliveryDateTime(request.deliveryDateTime())
                .deliveryAddress(request.deliveryAddress().trim())
                .comment(request.comment() == null ? null : request.comment().trim())
                .status(OrderStatusEnum.NEW)
                .totalAmount(BigDecimal.ZERO)
                .createdAt(LocalDateTime.now())
                .build();

        BigDecimal totalAmount = BigDecimal.ZERO;

        for (CreateOrderItemRequest itemRequest : request.items()) {
            Bouquet bouquet = bouquetRepository.findByIdAndHiddenFalse(itemRequest.bouquetId())
                    .orElseThrow(() -> new EntityNotFoundException(
                            "Bouquet with id=%d was not found".formatted(itemRequest.bouquetId())
                    ));

            OrderItem item = OrderItem.builder()
                    .bouquetId(bouquet.getId())
                    .bouquetName(bouquet.getName())
                    .price(bouquet.getPrice())
                    .quantity(itemRequest.quantity())
                    .build();

            order.addItem(item);

            totalAmount = totalAmount.add(
                    bouquet.getPrice().multiply(BigDecimal.valueOf(itemRequest.quantity()))
            );
        }

        order.setTotalAmount(totalAmount);

        CustomerOrder savedOrder = customerOrderRepository.save(order);
        return orderMapper.toResponse(savedOrder);
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> getAllOrders() {
        return customerOrderRepository.findAll().stream()
                .map(orderMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public OrderResponse getOrderById(Long id) {
        CustomerOrder order = customerOrderRepository.findWithItemsById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Order with id=%d was not found".formatted(id)
                ));

        return orderMapper.toResponse(order);
    }

    @Transactional
    public OrderResponse updateOrderStatus(Long id, OrderStatusEnum status) {
        CustomerOrder order = customerOrderRepository.findWithItemsById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Order with id=%d was not found".formatted(id)
                ));

        order.setStatus(status);

        return orderMapper.toResponse(order);
    }

}