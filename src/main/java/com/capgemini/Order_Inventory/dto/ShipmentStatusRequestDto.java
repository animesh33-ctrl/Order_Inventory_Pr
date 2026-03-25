package com.capgemini.Order_Inventory.dto;

import com.capgemini.Order_Inventory.enums.ShipmentStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ShipmentStatusRequestDto {
    @NotNull(message = "Shipment Status cannot be Null")
    private ShipmentStatus shipmentStatus;
}
