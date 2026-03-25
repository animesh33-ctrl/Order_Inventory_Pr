package com.capgemini.Order_Inventory.dto;


import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductRequestDto {

    @NotNull(message = "Product name cannot be null")
    private String name;

    @NotNull(message = "Unit price cannot be null")
    @PositiveOrZero(message = "Unit price must be zero or positive")
    private BigDecimal unitPrice;

    @NotNull(message = "Colour cannot be null")
    private String colour;

    @NotNull(message = "Brand cannot be null")
    private String brand;

    @NotNull(message = "Size cannot be null")
    private String size;

    @NotNull(message = "Rating cannot be null")
    @PositiveOrZero(message = "Rating must be zero or positive")
    private Integer rating;
}
