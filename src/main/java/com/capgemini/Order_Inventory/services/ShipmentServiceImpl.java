package com.capgemini.Order_Inventory.services;

import com.capgemini.Order_Inventory.dto.ShipmentDto;
import com.capgemini.Order_Inventory.dto.ShipmentStatusRequestDto;
import com.capgemini.Order_Inventory.entities.CustomerEntity;
import com.capgemini.Order_Inventory.entities.ShipmentEntity;
import com.capgemini.Order_Inventory.entities.StoreEntity;
import com.capgemini.Order_Inventory.exceptions.ResourceNotFoundException;
import com.capgemini.Order_Inventory.repository.CustomerRepository;
import com.capgemini.Order_Inventory.repository.ShipmentRepository;
import com.capgemini.Order_Inventory.repository.StoreRepository;
import com.capgemini.Order_Inventory.services.interfaces.ShipmentService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ShipmentServiceImpl implements ShipmentService {
    private final ShipmentRepository shipmentRepository;
    private final StoreRepository storeRepository;
    private final CustomerRepository customerRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public ShipmentDto addShipment(ShipmentDto shipmentDTO) {
        Optional<StoreEntity> storeOpt = storeRepository.findById(shipmentDTO.getStoreId());
        if (storeOpt.isEmpty())
            throw new ResourceNotFoundException("Store ID not found with " + shipmentDTO.getStoreId());

        Optional<CustomerEntity> customerOpt = customerRepository.findById(shipmentDTO.getCustomerId());
        if (customerOpt.isEmpty())
            throw new ResourceNotFoundException(("Customer ID not found with " + shipmentDTO.getCustomerId()));

        ShipmentEntity shipmentEntity = ShipmentEntity.builder()
                .store(storeOpt.get())
                .customer(customerOpt.get())
                .deliveryAddress(shipmentDTO.getDeliveryAddress())
                .status(shipmentDTO.getShipmentStatus())
                .build();

        ShipmentEntity savedShipment = shipmentRepository.saveAndFlush(shipmentEntity);
        return ShipmentDto.builder()
                .storeId(savedShipment.getStore().getId())
                .customerId(savedShipment.getCustomer().getId())
                .deliveryAddress(savedShipment.getDeliveryAddress())
                .shipmentStatus(savedShipment.getStatus())
                .build();
    }

    @Override
    public List<ShipmentDto> getAllShipments() {
        return shipmentRepository.findAll().stream()
                .map((shipment) -> modelMapper.map(shipment, ShipmentDto.class))
                .toList();
    }

    @Override
    public ShipmentDto getShipmentById(Integer id) {
        Optional<ShipmentEntity> shipmentOpt = shipmentRepository.findById(id);
        if (shipmentOpt.isEmpty())
            throw new ResourceNotFoundException("No such Shipments exist by ID " + id);
        ShipmentEntity getShipment = shipmentOpt.get();
        return ShipmentDto.builder()
                .storeId(getShipment.getStore().getId())
                .customerId(getShipment.getCustomer().getId())
                .deliveryAddress(getShipment.getDeliveryAddress())
                .shipmentStatus(getShipment.getStatus())
                .build();
    }

    @Override
    @Transactional
    public ShipmentDto updateShipmentStatusById(Integer id, ShipmentStatusRequestDto shipmentStatusRequestDto) {
        Optional<ShipmentEntity> shipmentOpt = shipmentRepository.findById(id);
        if (shipmentOpt.isEmpty())
            throw new ResourceNotFoundException("No Such Shipments Exists By ID " + id);
        ShipmentEntity getShipmentEntity = shipmentOpt.get();
        getShipmentEntity.setStatus(shipmentStatusRequestDto.getShipmentStatus());
        ShipmentEntity updatedEntity = shipmentRepository.saveAndFlush(getShipmentEntity);
        return ShipmentDto.builder()
                .storeId(updatedEntity.getStore().getId())
                .customerId(updatedEntity.getCustomer().getId())
                .deliveryAddress(updatedEntity.getDeliveryAddress())
                .shipmentStatus(updatedEntity.getStatus())
                .build();
    }
}
