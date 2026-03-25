package com.capgemini.Order_Inventory.services.interfaces;

import com.capgemini.Order_Inventory.dto.InventoryDto;
import com.capgemini.Order_Inventory.dto.ProductRequestDto;
import com.capgemini.Order_Inventory.dto.ProductResponseDto;
import org.springframework.data.domain.Slice;


public interface ProductService {
    ProductResponseDto addProduct(ProductRequestDto productRequestDto);
    Slice<ProductResponseDto> getAllProducts(int page, int size);
    ProductResponseDto getProductById(Integer id);
    ProductResponseDto updateProductById(Integer id,ProductRequestDto productRequestDto);
    void deleteProductById(Integer id);
    Slice<ProductResponseDto> getProductsByBrandAndColour(String brand, String colour);

    Slice<InventoryDto> getInventoryDetailsForProduct(Integer id, int page, int size);
}
