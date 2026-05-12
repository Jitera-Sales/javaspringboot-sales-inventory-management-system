package com.inventory.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "product")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Product {

    @Id
    @Column(name = "product_code", length = 20)
    private String productCode;

    @NotBlank(message = "商品名は必須です")
    @Size(max = 100, message = "商品名は100文字以内で入力してください")
    @Column(name = "product_name", nullable = false, length = 100)
    private String productName;

    @NotBlank(message = "カテゴリは必須です")
    @Column(nullable = false, length = 50)
    private String category;

    @NotBlank(message = "重量は必須です")
    @Column(nullable = false, length = 20)
    private String weight;

    @NotNull(message = "価格は必須です")
    @DecimalMin(value = "0.0", message = "価格は0以上で入力してください")
    @Column(nullable = false)
    private Double price;
}
