package com.emir.criptoapi.entity;

import com.emir.criptoapi.annotation.NotEmir;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;
    String name;
    String mail;
    String password;
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    List<Portfolio> portfolios;
}
