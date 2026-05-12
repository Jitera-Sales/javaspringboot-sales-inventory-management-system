package com.inventory.controller;

import com.inventory.dto.PageResponseDto;
import com.inventory.dto.StockDto;
import com.inventory.service.StockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/stocks")
@RequiredArgsConstructor
public class StockController {

    private final StockService stockService;

    @GetMapping
    public ResponseEntity<PageResponseDto<StockDto.Response>> getStocks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "") String search) {
        return ResponseEntity.ok(stockService.getStocks(page, size, search));
    }

    @GetMapping("/{id}")
    public ResponseEntity<StockDto.Response> getStock(@PathVariable String id) {
        return ResponseEntity.ok(stockService.getStockById(id));
    }

    @PostMapping
    public ResponseEntity<StockDto.Response> createStock(@Valid @RequestBody StockDto.CreateRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(stockService.createStock(req));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StockDto.Response> updateStock(
            @PathVariable String id,
            @Valid @RequestBody StockDto.UpdateRequest req) {
        return ResponseEntity.ok(stockService.updateStock(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStock(@PathVariable String id) {
        stockService.deleteStock(id);
        return ResponseEntity.noContent().build();
    }
}
