package com.inventory.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name = "inventory_category")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class InventoryCategory {

    @Id
    @Column(name = "category_id", length = 20)
    private String categoryId;

    @NotBlank
    @Column(name = "category_name", nullable = false, unique = true, length = 50)
    private String categoryName;
}
