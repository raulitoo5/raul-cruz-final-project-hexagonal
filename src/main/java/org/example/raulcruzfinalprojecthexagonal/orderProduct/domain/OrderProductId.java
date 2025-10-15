package org.example.raulcruzfinalprojecthexagonal.orderProduct.domain;

import jakarta.persistence.Embeddable;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Embeddable
@Data
@NoArgsConstructor
public class OrderProductId implements Serializable {
    private Long orderId;
    private Long productId;

    public OrderProductId(Long orderId, Long productId) {
        this.orderId = orderId;
        this.productId = productId;
    }
}

