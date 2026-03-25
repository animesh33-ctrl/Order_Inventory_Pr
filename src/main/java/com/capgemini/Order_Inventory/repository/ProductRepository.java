package com.capgemini.Order_Inventory.repository;

import com.capgemini.Order_Inventory.dto.ProductResponseDto;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.capgemini.Order_Inventory.entities.ProductEntity;

import java.util.Optional;


@Repository
public interface ProductRepository extends JpaRepository<ProductEntity,Integer>{
    @Query("""
    SELECT new com.capgemini.Order_Inventory.dto.ProductResponseDto(
                p.id, p.name, p.unitPrice, p.colour, p.brand, p.size, p.rating
            )
            FROM ProductEntity p
            """)
    Slice<ProductResponseDto> selectAllProducts(Pageable pageable);

    @Query("""
SELECT new com.capgemini.Order_Inventory.dto.ProductResponseDto(
                p.id, p.name, p.unitPrice, p.colour, p.brand, p.size, p.rating
            )
            FROM ProductEntity p
            WHERE p.brand = :brand AND p.colour = :colour
""")
    Slice<ProductResponseDto> findByBrandAndColour(String brand, String colour);
}
