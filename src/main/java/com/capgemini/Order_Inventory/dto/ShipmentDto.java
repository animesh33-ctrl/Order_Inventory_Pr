package com.capgemini.Order_Inventory.dto;

import com.capgemini.Order_Inventory.enums.ShipmentStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ShipmentDto {
    @NotNull(message = "Store Id cannot be Null")
    private Integer storeId;

    @NotNull(message = "Customer ID cannot be Null")
    private Integer customerId;

    @NotNull(message = "Delivery_Address cannot be Null")
    @NotBlank
    @Size(max = 512, message = "Delivery Address must not exceed 512 characters")
    private String deliveryAddress;

    @NotNull(message = "Shipment Status cannot be Null")
    private ShipmentStatus shipmentStatus;
}
