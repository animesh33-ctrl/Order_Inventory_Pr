package com.capgemini.Order_Inventory.services.interfaces;

import com.capgemini.Order_Inventory.dto.InventoryDto;
import com.capgemini.Order_Inventory.dto.InventoryProductCountRequestDto;

public interface InventoryService {

    InventoryDto addInventory(InventoryDto inventoryDto);

    InventoryDto getInventoryById(Integer id);

    InventoryDto updateInventoryProductCount(Integer id, InventoryProductCountRequestDto inventoryProductCountRequestDto);
}
