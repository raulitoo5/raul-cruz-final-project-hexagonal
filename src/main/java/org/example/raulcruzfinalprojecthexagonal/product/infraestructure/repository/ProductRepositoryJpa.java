package org.example.raulcruzfinalprojecthexagonal.product.infraestructure.repository;


import org.example.raulcruzfinalprojecthexagonal.product.domain.Product;
import org.example.raulcruzfinalprojecthexagonal.user.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepositoryJpa extends JpaRepository<Product, Long> {
}
