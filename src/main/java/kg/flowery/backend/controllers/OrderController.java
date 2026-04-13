package kg.flowery.backend.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import kg.flowery.backend.models.ApiErrorModel;
import kg.flowery.backend.models.CreateOrderRequest;
import kg.flowery.backend.models.OrderResponse;
import kg.flowery.backend.services.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@Tag(
        name = "Public Order API",
        description = "Endpoints for creating customer orders without authentication"
)
public class OrderController {

    private final OrderService orderService;

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            summary = "Create order",
            description = "Creates a new customer order from the selected bouquets. No authentication is required.",
            responses = {
                    @ApiResponse(
                            responseCode = "201",
                            description = "Order created successfully",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = OrderResponse.class),
                                    examples = @ExampleObject(
                                            name = "Created order",
                                            value = """
                                                    {
                                                      "id": 1,
                                                      "customerName": "Jibek",
                                                      "customerPhone": "+996700123456",
                                                      "mainPhone": "+996555123456",
                                                      "deliveryDateTime": "2026-04-20T18:30:00",
                                                      "deliveryAddress": "Bishkek, Chuy Avenue 120, apartment 15",
                                                      "comment": "Please call before delivery",
                                                      "status": "NEW",
                                                      "totalAmount": 8800.00,
                                                      "createdAt": "2026-04-14T18:40:00",
                                                      "items": [
                                                        {
                                                          "id": 1,
                                                          "bouquetId": 101,
                                                          "bouquetName": "Peony Cloud",
                                                          "price": 3200.00,
                                                          "quantity": 1
                                                        },
                                                        {
                                                          "id": 2,
                                                          "bouquetId": 102,
                                                          "bouquetName": "Rose Velvet",
                                                          "price": 2800.00,
                                                          "quantity": 2
                                                        }
                                                      ]
                                                    }
                                                    """
                                    )
                            )
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Validation error",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ApiErrorModel.class),
                                    examples = @ExampleObject(
                                            value = """
                                                    {
                                                      "status": 400,
                                                      "error": "Bad Request",
                                                      "message": "Order items must not be empty"
                                                    }
                                                    """
                                    )
                            )
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Bouquet not found",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ApiErrorModel.class),
                                    examples = @ExampleObject(
                                            value = """
                                                    {
                                                      "status": 404,
                                                      "error": "Not Found",
                                                      "message": "Bouquet with id=999 was not found"
                                                    }
                                                    """
                                    )
                            )
                    )
            }
    )
    public ResponseEntity<OrderResponse> createOrder(@Valid @RequestBody CreateOrderRequest request) {
        OrderResponse response = orderService.createOrder(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

}