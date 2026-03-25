package com.capgemini.Order_Inventory.services.interfaces;

import com.capgemini.Order_Inventory.dto.ShipmentDto;
import com.capgemini.Order_Inventory.dto.ShipmentStatusRequestDto;

import java.util.List;

public interface ShipmentService {
    ShipmentDto addShipment(ShipmentDto ShipmentDTO);
    List<ShipmentDto> getAllShipments();
    ShipmentDto getShipmentById(Integer id);
    ShipmentDto updateShipmentStatusById(Integer id, ShipmentStatusRequestDto shipmentStatusRequestDto);
}
