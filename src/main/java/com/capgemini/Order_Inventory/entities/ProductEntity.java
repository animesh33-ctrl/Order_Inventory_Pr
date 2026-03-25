package com.capgemini.Order_Inventory.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@Table(name = "products")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private Integer id;

    @Column(name = "product_name", nullable = false, length = 255)
    private String name;

    @Column(name = "unit_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal unitPrice;

    @Column(name = "colour", nullable = false, length = 45)
    private String colour;

    @Column(name = "brand", nullable = false, length = 45)
    private String brand;

    @Column(name = "size", nullable = false, length = 10)
    private String size;

    @Column(name = "rating", nullable = false)
    private Integer rating;

}
