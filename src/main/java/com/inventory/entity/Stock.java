package com.inventory.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "stock")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Stock {

    @Id
    @Column(name = "stock_id", length = 20)
    private String stockId;

    @NotBlank(message = "商品コードは必須です")
    @Column(name = "product_code", nullable = false, length = 20)
    private String productCode;

    @Column(name = "product_name", length = 100)
    private String productName;

    @Column(length = 50)
    private String category;

    @Column(length = 20)
    private String weight;

    @NotNull(message = "カートン数は必須です")
    @Min(value = 1, message = "カートン数は1以上で入力してください")
    @Column(nullable = false)
    private Integer cartons;

    @NotNull(message = "パケット数は必須です")
    @Min(value = 1, message = "パケット数は1以上で入力してください")
    @Column(nullable = false)
    private Integer packets;

    @Column(name = "total_packets", nullable = false)
    private Integer totalPackets;

    @NotNull(message = "入庫日は必須です")
    @Column(name = "stock_date", nullable = false)
    private LocalDate stockDate;

    @PrePersist
    @PreUpdate
    private void calculateTotalPackets() {
        if (cartons != null && packets != null) {
            this.totalPackets = cartons * packets;
        }
    }
}
