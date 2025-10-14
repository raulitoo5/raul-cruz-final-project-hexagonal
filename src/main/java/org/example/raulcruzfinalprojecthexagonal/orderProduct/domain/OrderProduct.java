package org.example.raulcruzfinalprojecthexagonal.orderProduct.domain;

import jakarta.persistence.*;
import org.example.raulcruzfinalprojecthexagonal.order.domain.Order;
import org.example.raulcruzfinalprojecthexagonal.product.domain.Product;

@Entity
public class OrderProduct {
    @EmbeddedId
    private OrderProductId id;

    private Integer amount;

    @ManyToOne
    @MapsId("orderId") //  Mapea este ManyToOne a la propiedad 'orderId' del EmbeddedId
    @JoinColumn(name = "order_id") // Usa la columna 'order_id' en la DB
    private Order order; // Permite acceder al objeto Order completo

    @ManyToOne
    @MapsId("productId") // Mapea este ManyToOne a la propiedad 'productId' del EmbeddedId
    @JoinColumn(name = "product_id")
    private Product product; // Permite acceder al objeto Product completo
}
