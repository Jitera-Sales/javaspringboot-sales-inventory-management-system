package com.inventory.repository;

import com.inventory.entity.Stock;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StockRepository extends JpaRepository<Stock, String> {

    @Query("SELECT s FROM Stock s WHERE " +
           "LOWER(s.productName) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(s.productCode) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(s.stockId) LIKE LOWER(CONCAT('%', :search, '%'))")
    Page<Stock> searchStocks(@Param("search") String search, Pageable pageable);

    List<Stock> findByProductCode(String productCode);

    boolean existsByProductCodeAndPackets(String productCode, Integer packets);
}
