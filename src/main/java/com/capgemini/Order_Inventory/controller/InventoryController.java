package com.capgemini.Order_Inventory.controller;

import com.capgemini.Order_Inventory.dto.InventoryDto;
import com.capgemini.Order_Inventory.dto.InventoryProductCountRequestDto;
import com.capgemini.Order_Inventory.services.interfaces.InventoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/inventory")
@Tag(name = "Inventory Controller", description = "APIs for managing inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping
    @Operation(summary = "Add Inventory", description = "Add a new inventory item")
    public ResponseEntity<InventoryDto> addInventory(@Valid @RequestBody InventoryDto inventoryDto) {
        InventoryDto createdInventory = inventoryService.addInventory(inventoryDto);
        return ResponseEntity.ok(createdInventory);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get Inventory by ID", description = "Retrieve inventory details by ID")
    public ResponseEntity<InventoryDto> getInventoryById(@Valid @PathVariable Integer id) {
        return ResponseEntity.ok(inventoryService.getInventoryById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update Inventory product count", description = "Update an existing inventory product count")
    public ResponseEntity<InventoryDto> updateInventory(@Valid @PathVariable Integer id, @Valid @RequestBody InventoryProductCountRequestDto inventoryProductCountRequestDto) {
        InventoryDto updatedInventory = inventoryService.updateInventoryProductCount(id, inventoryProductCountRequestDto);
        return ResponseEntity.ok(updatedInventory);
    }

}
