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
import kg.flowery.backend.models.BouquetModel;
import kg.flowery.backend.models.CreateBouquetRequest;
import kg.flowery.backend.models.UpdateBouquetRequest;
import kg.flowery.backend.models.UpdateBouquetVisibilityRequest;
import kg.flowery.backend.services.AdminBouquetService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/bouquets")
@RequiredArgsConstructor
@Tag(
        name = "Admin Bouquet API",
        description = "Administrative endpoints for managing bouquets in the catalog"
)
public class AdminBouquetController {

    private final AdminBouquetService adminBouquetService;

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            summary = "Get all bouquets for administration",
            description = "Returns all bouquets, including hidden ones, for administrative management.",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Bouquets retrieved successfully",
                            content = @Content(
                                    mediaType = "application/json",
                                    array = @ArraySchema(schema = @Schema(implementation = BouquetModel.class))
                            )
                    )
            }
    )
    public List<BouquetModel> getAllBouquets() {
        return adminBouquetService.getAllBouquets();
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            summary = "Create bouquet",
            description = "Creates a new bouquet in the catalog. New bouquets are visible by default.",
            responses = {
                    @ApiResponse(
                            responseCode = "201",
                            description = "Bouquet created successfully",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = BouquetModel.class),
                                    examples = @ExampleObject(
                                            name = "Created bouquet",
                                            value = """
                                                    {
                                                      "id": 201,
                                                      "name": "Sunny Tulips",
                                                      "shortDescription": "Bright spring bouquet with yellow tulips",
                                                      "description": "Fresh yellow tulips wrapped in kraft paper. Suitable for birthdays and cheerful everyday gifts.",
                                                      "price": 2400.00,
                                                      "oldPrice": 2700.00,
                                                      "categoryId": 2,
                                                      "tags": ["spring", "new"],
                                                      "colorPalette": ["#F4D03F", "#FFFFFF"],
                                                      "size": "MEDIUM",
                                                      "isPopular": true,
                                                      "image": "/images/bouquets/201.jpg",
                                                      "gallery": [
                                                        "/images/bouquets/201.jpg",
                                                        "/images/bouquets/201-2.jpg"
                                                      ],
                                                      "hidden": false
                                                    }
                                                    """
                                    )
                            )
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Category not found",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ApiErrorModel.class),
                                    examples = @ExampleObject(
                                            value = """
                                                    {
                                                      "status": 404,
                                                      "error": "Not Found",
                                                      "message": "Category with id=999 was not found"
                                                    }
                                                    """
                                    )
                            )
                    )
            }
    )
    public ResponseEntity<BouquetModel> createBouquet(@Valid @RequestBody CreateBouquetRequest request) {
        BouquetModel response = adminBouquetService.createBouquet(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            summary = "Update bouquet",
            description = "Updates all editable fields of an existing bouquet.",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Bouquet updated successfully",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = BouquetModel.class),
                                    examples = @ExampleObject(
                                            name = "Updated bouquet",
                                            value = """
                                                    {
                                                      "id": 201,
                                                      "name": "Sunny Tulips Deluxe",
                                                      "shortDescription": "Updated spring bouquet with yellow tulips",
                                                      "description": "Updated bouquet description with more detailed floral composition.",
                                                      "price": 2600.00,
                                                      "oldPrice": 2900.00,
                                                      "categoryId": 2,
                                                      "tags": ["spring", "updated"],
                                                      "colorPalette": ["#F4D03F", "#FFF9C4"],
                                                      "size": "LARGE",
                                                      "isPopular": false,
                                                      "image": "/images/bouquets/201.jpg",
                                                      "gallery": [
                                                        "/images/bouquets/201.jpg",
                                                        "/images/bouquets/201-2.jpg",
                                                        "/images/bouquets/201-3.jpg"
                                                      ],
                                                      "hidden": false
                                                    }
                                                    """
                                    )
                            )
                    )
            }
    )
    public BouquetModel updateBouquet(@PathVariable Long id,
                                      @Valid @RequestBody UpdateBouquetRequest request) {
        return adminBouquetService.updateBouquet(id, request);
    }

    @PatchMapping(value = "/{id}/visibility", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            summary = "Update bouquet visibility",
            description = "Changes public visibility of a bouquet without modifying other fields.",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Bouquet visibility updated successfully",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = BouquetModel.class),
                                    examples = @ExampleObject(
                                            name = "Hidden bouquet",
                                            value = """
                                                    {
                                                      "id": 201,
                                                      "name": "Sunny Tulips Deluxe",
                                                      "shortDescription": "Updated spring bouquet with yellow tulips",
                                                      "description": "Updated bouquet description with more detailed floral composition.",
                                                      "price": 2600.00,
                                                      "oldPrice": 2900.00,
                                                      "categoryId": 2,
                                                      "tags": ["spring", "updated"],
                                                      "colorPalette": ["#F4D03F", "#FFF9C4"],
                                                      "size": "LARGE",
                                                      "isPopular": false,
                                                      "image": "/images/bouquets/201.jpg",
                                                      "gallery": [
                                                        "/images/bouquets/201.jpg",
                                                        "/images/bouquets/201-2.jpg",
                                                        "/images/bouquets/201-3.jpg"
                                                      ],
                                                      "hidden": true
                                                    }
                                                    """
                                    )
                            )
                    )
            }
    )
    public BouquetModel updateVisibility(@PathVariable Long id,
                                         @Valid @RequestBody UpdateBouquetVisibilityRequest request) {
        return adminBouquetService.updateVisibility(id, request.hidden());
    }
}