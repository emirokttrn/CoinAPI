package com.emir.criptoapi.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
public class Coin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;
    String symbol;
    String name;
    String coinGeckoId;
    @OneToMany(mappedBy = "coin", cascade = CascadeType.ALL)
    List<Portfolio> portfolios;

}
