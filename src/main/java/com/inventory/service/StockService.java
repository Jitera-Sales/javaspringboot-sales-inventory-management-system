package com.inventory.service;

import com.inventory.dto.PageResponseDto;
import com.inventory.dto.StockDto;
import com.inventory.entity.Product;
import com.inventory.entity.Stock;
import com.inventory.exception.ResourceNotFoundException;
import com.inventory.repository.ProductRepository;
import com.inventory.repository.StockRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class StockService {

    private final StockRepository stockRepository;
    private final ProductRepository productRepository;

    public PageResponseDto<StockDto.Response> getStocks(int page, int size, String search) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("stockDate").descending());
        Page<Stock> stocks = search.isBlank()
                ? stockRepository.findAll(pageable)
                : stockRepository.searchStocks(search, pageable);
        return PageResponseDto.from(stocks.map(this::toResponse));
    }

    public StockDto.Response getStockById(String id) {
        return toResponse(findOrThrow(id));
    }

    @Transactional
    public StockDto.Response createStock(StockDto.CreateRequest req) {
        Product product = productRepository.findById(req.getProductCode())
                .orElseThrow(() -> new ResourceNotFoundException("商品", req.getProductCode()));

        String id = "ST-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        Stock stock = Stock.builder()
                .stockId(id)
                .productCode(product.getProductCode())
                .productName(product.getProductName())
                .category(product.getCategory())
                .weight(product.getWeight())
                .cartons(req.getCartons())
                .packets(req.getPackets())
                .totalPackets(req.getCartons() * req.getPackets())
                .stockDate(req.getStockDate())
                .build();
        return toResponse(stockRepository.save(stock));
    }

    @Transactional
    public StockDto.Response updateStock(String id, StockDto.UpdateRequest req) {
        Stock stock = findOrThrow(id);
        stock.setCartons(req.getCartons());
        stock.setPackets(req.getPackets());
        stock.setTotalPackets(req.getCartons() * req.getPackets());
        stock.setStockDate(req.getStockDate());
        return toResponse(stockRepository.save(stock));
    }

    @Transactional
    public void deleteStock(String id) {
        findOrThrow(id);
        stockRepository.deleteById(id);
    }

    private Stock findOrThrow(String id) {
        return stockRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("在庫", id));
    }

    private StockDto.Response toResponse(Stock s) {
        return StockDto.Response.builder()
                .stockId(s.getStockId())
                .productCode(s.getProductCode())
                .productName(s.getProductName())
                .category(s.getCategory())
                .weight(s.getWeight())
                .cartons(s.getCartons())
                .packets(s.getPackets())
                .totalPackets(s.getTotalPackets())
                .stockDate(s.getStockDate())
                .build();
    }
}
