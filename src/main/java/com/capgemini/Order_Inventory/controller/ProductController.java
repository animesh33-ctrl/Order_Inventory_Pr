package com.capgemini.Order_Inventory.controller;

import com.capgemini.Order_Inventory.dto.InventoryDto;
import com.capgemini.Order_Inventory.dto.ProductRequestDto;
import com.capgemini.Order_Inventory.dto.ProductResponseDto;
import com.capgemini.Order_Inventory.services.interfaces.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Slice;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
@Tag(name = "Product Controller", description = "APIs for managing products in the inventory")
public class ProductController {
    private final ProductService productService;

    @PostMapping
    @Operation(summary = "Add a new product", description = "Creates a new product in the inventory with the provided details")
    public ResponseEntity<ProductResponseDto> addProduct(@Valid @RequestBody ProductRequestDto productRequestDto) {
        return new ResponseEntity<>(productService.addProduct(productRequestDto), HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Get all products", description = "Retrieves a paginated list of all products in the inventory")
    public ResponseEntity<Slice<ProductResponseDto>> getAllProducts(@RequestParam(defaultValue = "0") int page,
                                                                    @RequestParam(defaultValue = "10") int size) {
        return new ResponseEntity<>(productService.getAllProducts(page, size), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get product by ID", description = "Retrieves the details of a specific product by its ID")
    public ResponseEntity<ProductResponseDto> getProductById(@PathVariable Integer id) {
        return new ResponseEntity<>(productService.getProductById(id), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update product by ID", description = "Updates the details of a specific product by its ID with the provided information")
    public ResponseEntity<ProductResponseDto> updateProductById(@PathVariable Integer id,@Valid @RequestBody ProductRequestDto productRequestDto) {
        return new ResponseEntity<>(productService.updateProductById(id,productRequestDto), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete product by ID", description = "Deletes a specific product from the inventory by its ID")
    public ResponseEntity<Void> deleteProductById(@PathVariable Integer id){
        productService.deleteProductById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    @Operation(summary = "Get products by brand and colour", description = "Retrieves a paginated list of products " +
            "filtered by the specified brand and colour")
    public ResponseEntity<Slice<ProductResponseDto>> getProductsByBrandAndColour(@RequestParam("brand")String brand,
                                                                                 @RequestParam("colour") String colour){
        return new ResponseEntity<>(productService.getProductsByBrandAndColour(brand,colour),HttpStatus.OK);
    }

    @GetMapping("/{id}/inventory")
    @Operation(summary = "Get inventory details for a product", description = "Retrieves the inventory details associated with a specific product by its ID")
    public ResponseEntity<Slice<InventoryDto>> getInventoryDetailsForProduct(@PathVariable Integer id,
                                                                            @RequestParam(defaultValue = "0") int page,
                                                                            @RequestParam(defaultValue = "10") int size){
        return new ResponseEntity<>(productService.getInventoryDetailsForProduct(id,page,size),HttpStatus.OK);
    }

}
