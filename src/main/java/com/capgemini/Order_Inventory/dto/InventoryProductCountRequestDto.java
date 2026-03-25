package com.capgemini.Order_Inventory.dto;

import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class InventoryProductCountRequestDto {

    @PositiveOrZero(message = "Product inventory must be zero or positive")
    private Integer productInventory;

}
