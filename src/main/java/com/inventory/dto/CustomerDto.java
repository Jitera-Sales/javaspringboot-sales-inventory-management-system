package com.inventory.dto;

import jakarta.validation.constraints.*;
import lombok.*;

public class CustomerDto {

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Response {
        private String customerNo;
        private String billingName;
        private String billingAddress;
        private String billingLandmark;
        private String billingCity;
        private String billingState;
        private String billingZipcode;
        private String shippingName;
        private String shippingAddress;
        private String shippingLandmark;
        private String shippingCity;
        private String shippingState;
        private String shippingZipcode;
        private String phone;
        private String email;
        private String mobileNo;
        private String faxNo;
        private String notes;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class CreateRequest {
        @NotBlank(message = "請求先名は必須です")
        private String billingName;
        @NotBlank private String billingAddress;
        private String billingLandmark;
        @NotBlank private String billingCity;
        @NotBlank private String billingState;
        @NotBlank private String billingZipcode;
        private String shippingName;
        private String shippingAddress;
        private String shippingLandmark;
        private String shippingCity;
        private String shippingState;
        private String shippingZipcode;
        private String phone;
        @Email private String email;
        private String mobileNo;
        private String faxNo;
        private String notes;
    }

    public static class UpdateRequest extends CreateRequest {}
}
