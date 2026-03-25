package com.capgemini.Order_Inventory.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class ProductResponseDto {

    private Integer id;

    private String name;

    private BigDecimal unitPrice;

    private String colour;

    private String brand;

    private String size;

    private Integer rating;
}
