package com.emir.criptoapi.controller;

import com.emir.criptoapi.dto.request.CoinRequest;
import com.emir.criptoapi.dto.response.CoinResponse;
import com.emir.criptoapi.service.CoinGeckoService;
import com.emir.criptoapi.service.CoinService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("CRIPTO/API/V1/coins")
@RequiredArgsConstructor
public class CoinController {
    private final CoinService coinService;
    private final CoinGeckoService coinGeckoService;

    @GetMapping
    public ResponseEntity<List<CoinResponse>> getCoins() {
        return ResponseEntity.ok(coinService.getCoins());
    }
    @GetMapping("/price/{coinGeckoId}")
    public ResponseEntity<Map<String, Object>> getCoinPrice(@PathVariable String coinGeckoId) {
        return ResponseEntity.ok(coinService.getCoinPrice(coinGeckoId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CoinResponse> getCoin(@PathVariable Integer id) {
        return ResponseEntity.ok(coinService.getCoin(id));
    }

    @PostMapping
    public ResponseEntity<CoinResponse> addCoin(@Valid @RequestBody CoinRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(coinService.addCoin(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CoinResponse> updateCoin(@PathVariable Integer id, @Valid @RequestBody CoinRequest request) {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(coinService.updateCoin(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCoin(@PathVariable Integer id) {
        coinService.deleteCoin(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
    @GetMapping("/market")
    public ResponseEntity<List<Map>> getMarketData() {
        return ResponseEntity.ok(coinGeckoService.getMarketData());
    }
}