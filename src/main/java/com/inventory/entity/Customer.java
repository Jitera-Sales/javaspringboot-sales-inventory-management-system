package com.inventory.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "customer")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Customer {

    @Id
    @Column(name = "customer_no", length = 20)
    private String customerNo;

    // --- Billing address ---
    @NotBlank(message = "請求先名は必須です")
    @Column(name = "billing_name", nullable = false, length = 100)
    private String billingName;

    @NotBlank(message = "請求先住所は必須です")
    @Column(name = "billing_address", nullable = false, length = 200)
    private String billingAddress;

    @Column(name = "billing_landmark", length = 100)
    private String billingLandmark;

    @NotBlank(message = "請求先市区町村は必須です")
    @Column(name = "billing_city", nullable = false, length = 50)
    private String billingCity;

    @NotBlank(message = "請求先都道府県は必須です")
    @Column(name = "billing_state", nullable = false, length = 50)
    private String billingState;

    @NotBlank(message = "請求先郵便番号は必須です")
    @Column(name = "billing_zipcode", nullable = false, length = 10)
    private String billingZipcode;

    // --- Shipping address ---
    @Column(name = "shipping_name", length = 100)
    private String shippingName;

    @Column(name = "shipping_address", length = 200)
    private String shippingAddress;

    @Column(name = "shipping_landmark", length = 100)
    private String shippingLandmark;

    @Column(name = "shipping_city", length = 50)
    private String shippingCity;

    @Column(name = "shipping_state", length = 50)
    private String shippingState;

    @Column(name = "shipping_zipcode", length = 10)
    private String shippingZipcode;

    // --- Contact ---
    @Column(length = 20)
    private String phone;

    @Email(message = "メールアドレスの形式が不正です")
    @Column(length = 100)
    private String email;

    @Column(name = "mobile_no", length = 20)
    private String mobileNo;

    @Column(name = "fax_no", length = 20)
    private String faxNo;

    @Column(columnDefinition = "TEXT")
    private String notes;
}
