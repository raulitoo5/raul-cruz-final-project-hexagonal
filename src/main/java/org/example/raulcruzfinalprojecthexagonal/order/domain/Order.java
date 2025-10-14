package org.example.raulcruzfinalprojecthexagonal.order.domain;

import jakarta.persistence.*;
import lombok.Data;
import org.example.raulcruzfinalprojecthexagonal.product.domain.Product;
import org.example.raulcruzfinalprojecthexagonal.user.domain.User;
import org.example.raulcruzfinalprojecthexagonal.utils.Status;

import java.util.List;

@Data
@Entity
// I have changed the name because I was having the following error: JDBC [ERROR: syntax error at or near "order"
// because it is considered as a reserved word
@Table(name="orders")
public class Order {
    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private Status status;

    @ManyToMany(mappedBy = "orders")
    private List<Product> products;
}
