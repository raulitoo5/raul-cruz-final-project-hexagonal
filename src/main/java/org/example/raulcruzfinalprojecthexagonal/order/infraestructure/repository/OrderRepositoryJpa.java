package org.example.raulcruzfinalprojecthexagonal.order.infraestructure.repository;

import org.example.raulcruzfinalprojecthexagonal.order.domain.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepositoryJpa extends JpaRepository<Order, Long> {
}
