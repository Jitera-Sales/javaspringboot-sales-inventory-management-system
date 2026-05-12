package com.inventory.service;

import com.inventory.dto.PageResponseDto;
import com.inventory.dto.ProductDto;
import com.inventory.entity.Product;
import com.inventory.exception.DuplicateResourceException;
import com.inventory.exception.ResourceNotFoundException;
import com.inventory.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProductService {

    private final ProductRepository productRepository;

    public PageResponseDto<ProductDto.Response> getProducts(int page, int size, String search) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("productCode").ascending());
        Page<Product> products = search.isBlank()
                ? productRepository.findAll(pageable)
                : productRepository.searchProducts(search, pageable);
        return PageResponseDto.from(products.map(this::toResponse));
    }

    public ProductDto.Response getProductByCode(String code) {
        return toResponse(findOrThrow(code));
    }

    @Transactional
    public ProductDto.Response createProduct(ProductDto.CreateRequest req) {
        if (productRepository.existsByProductNameAndWeight(req.getProductName(), req.getWeight())) {
            throw new DuplicateResourceException("同じ商品名・重量の商品が既に存在します");
        }
        String code = "P-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        Product product = Product.builder()
                .productCode(code)
                .productName(req.getProductName())
                .category(req.getCategory())
                .weight(req.getWeight())
                .price(req.getPrice())
                .build();
        return toResponse(productRepository.save(product));
    }

    @Transactional
    public ProductDto.Response updateProduct(String code, ProductDto.UpdateRequest req) {
        Product product = findOrThrow(code);
        product.setProductName(req.getProductName());
        product.setCategory(req.getCategory());
        product.setWeight(req.getWeight());
        product.setPrice(req.getPrice());
        return toResponse(productRepository.save(product));
    }

    @Transactional
    public void deleteProduct(String code) {
        findOrThrow(code);
        productRepository.deleteById(code);
    }

    private Product findOrThrow(String code) {
        return productRepository.findById(code)
                .orElseThrow(() -> new ResourceNotFoundException("商品", code));
    }

    private ProductDto.Response toResponse(Product p) {
        return ProductDto.Response.builder()
                .productCode(p.getProductCode())
                .productName(p.getProductName())
                .category(p.getCategory())
                .weight(p.getWeight())
                .price(p.getPrice())
                .build();
    }
}
