package com.inventory.dto;

import jakarta.validation.constraints.*;
import lombok.*;

public class ProductDto {

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Response {
        private String productCode;
        private String productName;
        private String category;
        private String weight;
        private Double price;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class CreateRequest {
        @NotBlank(message = "商品名は必須です")
        @Size(max = 100)
        private String productName;

        @NotBlank(message = "カテゴリは必須です")
        private String category;

        @NotBlank(message = "重量は必須です")
        private String weight;

        @NotNull(message = "価格は必須です")
        @DecimalMin("0.0")
        private Double price;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class UpdateRequest {
        @NotBlank(message = "商品名は必須です")
        @Size(max = 100)
        private String productName;

        @NotBlank(message = "カテゴリは必須です")
        private String category;

        @NotBlank(message = "重量は必須です")
        private String weight;

        @NotNull(message = "価格は必須です")
        @DecimalMin("0.0")
        private Double price;
    }
}
