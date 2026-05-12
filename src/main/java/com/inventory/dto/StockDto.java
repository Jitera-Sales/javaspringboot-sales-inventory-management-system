package com.inventory.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

public class StockDto {

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Response {
        private String stockId;
        private String productCode;
        private String productName;
        private String category;
        private String weight;
        private Integer cartons;
        private Integer packets;
        private Integer totalPackets;
        private LocalDate stockDate;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class CreateRequest {
        @NotBlank(message = "商品コードは必須です")
        private String productCode;

        @NotNull(message = "カートン数は必須です")
        @Min(value = 1, message = "カートン数は1以上で入力してください")
        private Integer cartons;

        @NotNull(message = "パケット数は必須です")
        @Min(value = 1, message = "パケット数は1以上で入力してください")
        private Integer packets;

        @NotNull(message = "入庫日は必須です")
        private LocalDate stockDate;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class UpdateRequest {
        @NotNull(message = "カートン数は必須です")
        @Min(1)
        private Integer cartons;

        @NotNull(message = "パケット数は必須です")
        @Min(1)
        private Integer packets;

        @NotNull(message = "入庫日は必須です")
        private LocalDate stockDate;
    }
}
