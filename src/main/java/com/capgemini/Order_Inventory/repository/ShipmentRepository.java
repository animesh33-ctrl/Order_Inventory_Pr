package com.capgemini.Order_Inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.capgemini.Order_Inventory.entities.ShipmentEntity;

import java.util.Optional;

@Repository
public interface ShipmentRepository extends JpaRepository<ShipmentEntity,Integer>{

    Optional<ShipmentEntity> removeById(Integer id);
}
