package com.emir.criptoapi.service;

import com.emir.criptoapi.dto.request.CoinRequest;
import com.emir.criptoapi.dto.response.CoinResponse;
import com.emir.criptoapi.entity.Coin;
import com.emir.criptoapi.exception.ResourceNotFound;
import com.emir.criptoapi.exception.ResourceAlreadyExist;
import com.emir.criptoapi.mapper.CoinMapper;
import com.emir.criptoapi.repository.CoinRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CoinService {
    private final CoinRepository coinRepository;
    private final CoinMapper coinMapper;
    private final CoinGeckoService coinGeckoService;

    public List<CoinResponse> getCoins() {
        return coinMapper.toAllResponse(coinRepository.findAll());
    }

    public CoinResponse getCoin(Integer id) {
        return coinMapper.toResponse(coinRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("coin bulunamadi id: " + id)));
    }
    public Map<String, Object> getCoinPrice(String coinGeckoId) {
        BigDecimal price = coinGeckoService.getCurrentPrice(coinGeckoId);
        BigDecimal change = coinGeckoService.get24hChange(coinGeckoId);
        return Map.of(
                "coinGeckoId", coinGeckoId,
                "price", price,
                "24hChange", change
        );
    }

    public CoinResponse addCoin(CoinRequest request) {
        if (coinRepository.existsBySymbol(request.getSymbol())) {
            throw new ResourceAlreadyExist("bu coin zaten mevcut: " + request.getSymbol());
        }
        return coinMapper.toResponse(coinRepository.save(coinMapper.toEntity(request)));
    }

    public CoinResponse updateCoin(Integer id, CoinRequest request) {
        Coin coin = coinRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("coin bulunamadi id: " + id));
        coin.setSymbol(request.getSymbol());
        coin.setName(request.getName());
        return coinMapper.toResponse(coinRepository.save(coin));
    }

    public void deleteCoin(Integer id) {
        coinRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("coin bulunamadi id: " + id));
        coinRepository.deleteById(id);
    }
}