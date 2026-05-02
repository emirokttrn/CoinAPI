package com.emir.criptoapi.controller;

import com.emir.criptoapi.dto.request.PortfolioRequest;
import com.emir.criptoapi.dto.response.PortfolioResponse;
import com.emir.criptoapi.service.PortfolioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("CRIPTO/API/V1/portfolio")
@RequiredArgsConstructor
public class PortfolioController {
    private final PortfolioService portfolioService;

    @GetMapping
    public ResponseEntity<List<PortfolioResponse>> getPortfolios() {
        return ResponseEntity.ok(portfolioService.getPortfolios());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PortfolioResponse> getPortfolio(@PathVariable Integer id) {
        return ResponseEntity.ok(portfolioService.getPortfolio(id));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<PortfolioResponse>> getPortfolioByUser(@PathVariable Integer userId) {
        return ResponseEntity.ok(portfolioService.getPortfolioByUser(userId));
    }

    @PostMapping
    public ResponseEntity<PortfolioResponse> addPortfolio(@Valid @RequestBody PortfolioRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(portfolioService.addPortfolio(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PortfolioResponse> updatePortfolio(@PathVariable Integer id, @Valid @RequestBody PortfolioRequest request) {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(portfolioService.updatePortfolio(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePortfolio(@PathVariable Integer id) {
        portfolioService.deletePortfolio(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}