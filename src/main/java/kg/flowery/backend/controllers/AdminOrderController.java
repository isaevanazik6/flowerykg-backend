package kg.flowery.backend.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import kg.flowery.backend.models.ApiErrorModel;
import kg.flowery.backend.models.OrderResponse;
import kg.flowery.backend.models.UpdateOrderStatusRequest;
import kg.flowery.backend.services.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/orders")
@RequiredArgsConstructor
@Tag(
        name = "Admin Order API",
        description = "Administrative endpoints for reviewing and updating customer orders"
)
public class AdminOrderController {

    private final OrderService orderService;

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            summary = "Get all orders",
            description = "Returns all customer orders for administrative review.",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Orders retrieved successfully",
                            content = @Content(
                                    mediaType = "application/json",
                                    array = @ArraySchema(schema = @Schema(implementation = OrderResponse.class))
                            )
                    )
            }
    )
    public List<OrderResponse> getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            summary = "Get order by id",
            description = "Returns full details of a customer order by its identifier.",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Order retrieved successfully",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = OrderResponse.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Order not found",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ApiErrorModel.class),
                                    examples = @ExampleObject(
                                            value = """
                                                    {
                                                      "status": 404,
                                                      "error": "Not Found",
                                                      "message": "Order with id=999 was not found"
                                                    }
                                                    """
                                    )
                            )
                    )
            }
    )
    public OrderResponse getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    @PatchMapping(value = "/{id}/status", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            summary = "Update order status",
            description = "Updates the current status of an existing customer order.",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Order status updated successfully",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = OrderResponse.class),
                                    examples = @ExampleObject(
                                            value = """
                                                    {
                                                      "id": 1,
                                                      "customerName": "Jibek",
                                                      "customerPhone": "+996700123456",
                                                      "mainPhone": "+996555123456",
                                                      "deliveryDateTime": "2026-04-20T18:30:00",
                                                      "deliveryAddress": "Bishkek, Chuy Avenue 120, apartment 15",
                                                      "comment": "Please call before delivery",
                                                      "status": "CONFIRMED",
                                                      "totalAmount": 8800.00,
                                                      "createdAt": "2026-04-14T18:40:00",
                                                      "items": [
                                                        {
                                                          "id": 1,
                                                          "bouquetId": 101,
                                                          "bouquetName": "Peony Cloud",
                                                          "price": 3200.00,
                                                          "quantity": 1
                                                        }
                                                      ]
                                                    }
                                                    """
                                    )
                            )
                    )
            }
    )
    public OrderResponse updateOrderStatus(@PathVariable Long id,
                                           @Valid @RequestBody UpdateOrderStatusRequest request) {
        return orderService.updateOrderStatus(id, request.status());
    }

}