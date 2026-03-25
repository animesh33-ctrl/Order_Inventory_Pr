package com.capgemini.Order_Inventory.services;

import com.capgemini.Order_Inventory.dto.InventoryDto;
import com.capgemini.Order_Inventory.dto.InventoryProductCountRequestDto;
import com.capgemini.Order_Inventory.entities.InventoryEntity;
import com.capgemini.Order_Inventory.entities.ProductEntity;
import com.capgemini.Order_Inventory.entities.StoreEntity;
import com.capgemini.Order_Inventory.exceptions.ResourceNotFoundException;
import com.capgemini.Order_Inventory.repository.InventoryRepository;
import com.capgemini.Order_Inventory.repository.ProductRepository;
import com.capgemini.Order_Inventory.repository.StoreRepository;
import com.capgemini.Order_Inventory.services.interfaces.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;
    private final ProductRepository productRepository;
    private final StoreRepository storeRepository;

    @Override
    @Transactional
    public InventoryDto addInventory(InventoryDto inventoryDto) {
        Optional<ProductEntity> productOpt = productRepository.findById(inventoryDto.getProductId());
        if (productOpt.isEmpty()) {
            throw new ResourceNotFoundException("Product not found with ID: " + inventoryDto.getProductId());
        }

        Optional<StoreEntity> storeOpt = storeRepository.findById(inventoryDto.getStoreId());
        if (storeOpt.isEmpty()) {
            throw new ResourceNotFoundException("Store not found with ID: " + inventoryDto.getStoreId());
        }

        InventoryEntity inventoryEntity = InventoryEntity.builder()
                .product(productOpt.get())
                .store(storeOpt.get())
                .productInventory(inventoryDto.getProductInventory())
                .build();

        InventoryEntity savedInventory = inventoryRepository.saveAndFlush(inventoryEntity);

        return InventoryDto.builder()
                .productId(savedInventory.getProduct().getId())
                .storeId(savedInventory.getStore().getId())
                .productInventory(savedInventory.getProductInventory())
                .build();
    }

    @Override
    public InventoryDto getInventoryById(Integer id) {
        Optional<InventoryEntity> inventoryOpt = inventoryRepository.findById(id);
        if (inventoryOpt.isEmpty()) {
            throw new ResourceNotFoundException("Inventory not found with ID: " + id);
        }

        InventoryEntity inventoryEntity = inventoryOpt.get();
        return InventoryDto.builder()
                .productId(inventoryEntity.getProduct().getId())
                .storeId(inventoryEntity.getStore().getId())
                .productInventory(inventoryEntity.getProductInventory())
                .build();
    }

    @Override
    @Transactional
    public InventoryDto updateInventoryProductCount(Integer id, InventoryProductCountRequestDto inventoryProductCountRequestDto) {
        Optional<InventoryEntity> inventoryOpt = inventoryRepository.findById(id);
        if (inventoryOpt.isEmpty()) {
            throw new ResourceNotFoundException("Inventory not found with ID: " + id);
        }

        InventoryEntity inventoryEntity = inventoryOpt.get();
        inventoryEntity.setProductInventory(inventoryProductCountRequestDto.getProductInventory());
        InventoryEntity updatedInventory = inventoryRepository.saveAndFlush(inventoryEntity);

        return InventoryDto.builder()
                .productId(updatedInventory.getProduct().getId())
                .storeId(updatedInventory.getStore().getId())
                .productInventory(updatedInventory.getProductInventory())
                .build();
    }

}
