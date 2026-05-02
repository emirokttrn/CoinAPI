package com.emir.criptoapi.repository;

import com.emir.criptoapi.entity.Coin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CoinRepository extends JpaRepository<Coin,Integer> {
    boolean existsBySymbol(String symbol);
}
