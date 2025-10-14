package org.example.raulcruzfinalprojecthexagonal.country.domain;

import jakarta.persistence.*;
import lombok.Data;
import org.example.raulcruzfinalprojecthexagonal.user.domain.User;

import java.util.List;

@Data
@Entity
public class Country {
    @Id
    private String code;

    private String name;

    @OneToMany(mappedBy = "country")
    List<User> users;
}

