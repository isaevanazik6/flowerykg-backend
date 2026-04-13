package kg.flowery.backend.controllers;

import io.swagger.v3.oas.annotations.Operation;
import kg.flowery.backend.models.BouquetModel;
import kg.flowery.backend.services.BouquetService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bouquets")
@RequiredArgsConstructor
public class BouquetController {

    private final BouquetService bouquetService;

    @GetMapping
    @Operation(summary = "Получить все букеты")
    public List<BouquetModel> getBouquets() {
        return bouquetService.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить букет по id")
    public BouquetModel getBouquetById(@PathVariable Long id) {
        return bouquetService.getById(id);
    }
}
