package com.capgemini.Order_Inventory.controller;

import com.capgemini.Order_Inventory.dto.ShipmentDto;
import com.capgemini.Order_Inventory.dto.ShipmentStatusRequestDto;
import com.capgemini.Order_Inventory.services.interfaces.ShipmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/shipments")
@RequiredArgsConstructor
@Tag(name = "Shipment Controller", description = "APIs for managing shipment")
public class ShipmentController {
    private final ShipmentService shipmentService;

    @PostMapping
    @Operation(summary = "Add Shipments", description = "Add a new Shipment")
    public ResponseEntity<ShipmentDto> addShipment(@Valid @RequestBody ShipmentDto shipmentDTO) {
        ShipmentDto createdShipment = shipmentService.addShipment(shipmentDTO);
        return new ResponseEntity<>(createdShipment, HttpStatus.CREATED);
    }

    @GetMapping("/getshipments")
    @Operation(summary = "Getting All Shipments", description = "View All Shipments")
    public ResponseEntity<List<ShipmentDto>> getShipments() {
        return new ResponseEntity<>(shipmentService.getAllShipments(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a Particular Shipment Using ID", description = "View Shipments By ID")
    public ResponseEntity<?> getShipmentByID(@Valid @PathVariable Integer id) {
        ShipmentDto getShipment = shipmentService.getShipmentById(id);
        return new ResponseEntity<>(getShipment, HttpStatus.OK);
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Update Shipment Status By Shipment ID", description = "View Updated Shipment Status")
    public ResponseEntity<?> updateShipmentStatusByID(@Valid @PathVariable Integer id, @RequestBody ShipmentStatusRequestDto shipmentStatusRequestDto) {
        ShipmentDto updatedEntity = shipmentService.updateShipmentStatusById(id, shipmentStatusRequestDto);
        return new ResponseEntity<>(updatedEntity, HttpStatus.OK);
    }
}
