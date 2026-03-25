package com.capgemini.Order_Inventory.entities;

import com.capgemini.Order_Inventory.enums.ShipmentStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "shipments")
public class ShipmentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "shipment_id")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "store_id", nullable = false)
    private StoreEntity store;

    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private CustomerEntity customer;

    @Column(name = "delivery_address", nullable = false, length = 512)
    private String deliveryAddress;

    @Enumerated(EnumType.STRING)
    @Column(name = "shipment_status", nullable = false, length = 100)
    private ShipmentStatus status;
}
