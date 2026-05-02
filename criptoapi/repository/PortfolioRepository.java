package com.emir.criptoapi.repository;

import com.emir.criptoapi.dto.response.PortfolioResponse;
import com.emir.criptoapi.entity.Portfolio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PortfolioRepository extends JpaRepository<Portfolio,Integer> {
    List<Portfolio> findByUserId(Integer userId);
    boolean existsByUserId(Integer userId);
}