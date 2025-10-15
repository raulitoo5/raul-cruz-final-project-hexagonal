package org.example.raulcruzfinalprojecthexagonal.user.domain;

import jakarta.persistence.*;
import lombok.Data;
import org.example.raulcruzfinalprojecthexagonal.country.domain.Country;
import org.example.raulcruzfinalprojecthexagonal.order.domain.Order;
import org.hibernate.annotations.CreationTimestamp;

import java.util.Date;
import java.util.List;

@Data
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullname;

    @Column(unique = true)
    private String email;

    private String password;

    private boolean isActive;

    @CreationTimestamp
    private Date createdAt;

    @ManyToOne
    @JoinColumn(name = "country_code")
    private Country country;

    @OneToMany(mappedBy = "user")
    private List<Order> orders;
}

