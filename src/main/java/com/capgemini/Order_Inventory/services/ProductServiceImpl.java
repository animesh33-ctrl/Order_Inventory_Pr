package com.capgemini.Order_Inventory.services;

import com.capgemini.Order_Inventory.dto.InventoryDto;
import com.capgemini.Order_Inventory.dto.ProductRequestDto;
import com.capgemini.Order_Inventory.dto.ProductResponseDto;
import com.capgemini.Order_Inventory.entities.ProductEntity;
import com.capgemini.Order_Inventory.exceptions.ResourceNotFoundException;
import com.capgemini.Order_Inventory.repository.InventoryRepository;
import com.capgemini.Order_Inventory.repository.ProductRepository;
import com.capgemini.Order_Inventory.services.interfaces.ProductService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;
    private final InventoryRepository inventoryRepository;

    @Transactional
    @Override
    public ProductResponseDto addProduct(ProductRequestDto productRequestDto) {
        ProductEntity productEntity = modelMapper.map(productRequestDto, ProductEntity.class);
        ProductEntity savedProduct = productRepository.saveAndFlush(productEntity);
        return modelMapper.map(savedProduct, ProductResponseDto.class);
    }

    @Override
    public Slice<ProductResponseDto> getAllProducts(int page, int size) {
        return productRepository.selectAllProducts(PageRequest.of(page, size));
    }

    @Override
    public ProductResponseDto getProductById(Integer id) {
        Optional<ProductEntity> productEntityOptional = productRepository.findById(id);
        if(productEntityOptional.isEmpty()){
            throw new ResourceNotFoundException("Product with id " + id + " not found");
        }
        return modelMapper.map(productEntityOptional.get(), ProductResponseDto.class);
    }

    @Transactional
    @Override
    public ProductResponseDto updateProductById(Integer id,ProductRequestDto productRequestDto) {
        Optional<ProductEntity> productEntityOptional = productRepository.findById(id);
        if(productEntityOptional.isEmpty()){
            throw new ResourceNotFoundException("Product with id " + id + " not found");
        }
        ProductEntity productEntity = productEntityOptional.get();
        modelMapper.map(productRequestDto,productEntity);
        ProductEntity savedEntity = productRepository.saveAndFlush(productEntity);
        return modelMapper.map(savedEntity, ProductResponseDto.class);
    }

    @Transactional
    @Override
    public void deleteProductById(Integer id) {
        Optional<ProductEntity> productEntityOptional = productRepository.findById(id);
        if(productEntityOptional.isEmpty()){
            throw new ResourceNotFoundException("Product with id " + id + " not found");
        }
        productRepository.deleteById(id);
    }

    @Override
    public Slice<ProductResponseDto> getProductsByBrandAndColour(String brand, String colour) {
        return productRepository.findByBrandAndColour(brand,colour);
    }

    @Override
    public Slice<InventoryDto> getInventoryDetailsForProduct(Integer id, int page, int size) {
        Optional<ProductEntity> productEntityOptional = productRepository.findById(id);
        if(productEntityOptional.isEmpty()){
            throw new ResourceNotFoundException("Product with id " + id + " not found");
        }
        ProductEntity productEntity = productEntityOptional.get();
        return inventoryRepository.findByProduct(productEntity, PageRequest.of(page,size));
    }
}
