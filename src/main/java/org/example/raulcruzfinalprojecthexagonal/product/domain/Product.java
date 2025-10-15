package org.example.raulcruzfinalprojecthexagonal.product.domain;

import jakarta.persistence.*;
import lombok.Data;
import org.example.raulcruzfinalprojecthexagonal.order.domain.Order;
import org.example.raulcruzfinalprojecthexagonal.orderProduct.domain.OrderProduct;
import org.example.raulcruzfinalprojecthexagonal.utils.Status;
import org.hibernate.annotations.CreationTimestamp;

import java.util.Date;
import java.util.List;

@Data
@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String name;

    @Column(nullable = false)
    private Float price;

    @Column(nullable = false)
    private Status status;

    @CreationTimestamp
    private Date createdAt;

    @OneToMany(mappedBy = "product")
    private List<OrderProduct> orderProducts;
}

