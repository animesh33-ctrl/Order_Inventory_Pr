package com.capgemini.Order_Inventory.repository;

import com.capgemini.Order_Inventory.dto.InventoryDto;
import com.capgemini.Order_Inventory.entities.ProductEntity;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.capgemini.Order_Inventory.entities.InventoryEntity;

@Repository
public interface InventoryRepository extends JpaRepository<InventoryEntity,Integer>{

    @Query("""
        SELECT new com.capgemini.Order_Inventory.dto.InventoryDto(
            s.id,
            p.id,
            i.productInventory
        )
        FROM InventoryEntity i
        JOIN i.product p
        JOIN i.store s
        WHERE i.product = :productEntity
       """)
    Slice<InventoryDto> findByProduct(@Param("productEntity") ProductEntity productEntity, Pageable pageable);
}
