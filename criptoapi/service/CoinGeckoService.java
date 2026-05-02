package com.emir.criptoapi.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CoinGeckoService {
    private final RestTemplate restTemplate;

    @Value("${coingecko.api.key}")
    private String apiKey;

    private static final String PRICE_BASE_URL = "https://api.coingecko.com/api/v3/simple/price";
    private static final String MARKET_BASE_URL = "https://api.coingecko.com/api/v3/coins/markets";

    private HttpEntity<String> getHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.set("x-cg-demo-api-key", apiKey);
        return new HttpEntity<>(headers);
    }

    public BigDecimal getCurrentPrice(String coinGeckoId) {
        String url = PRICE_BASE_URL + "?ids=" + coinGeckoId + "&vs_currencies=usd&include_24hr_change=true";
        Map response = restTemplate.exchange(url, HttpMethod.GET, getHeaders(), Map.class).getBody();
        Map coinData = (Map) response.get(coinGeckoId);
        return new BigDecimal(coinData.get("usd").toString());
    }

    public BigDecimal get24hChange(String coinGeckoId) {
        String url = PRICE_BASE_URL + "?ids=" + coinGeckoId + "&vs_currencies=usd&include_24hr_change=true";
        Map response = restTemplate.exchange(url, HttpMethod.GET, getHeaders(), Map.class).getBody();
        Map coinData = (Map) response.get(coinGeckoId);
        return new BigDecimal(coinData.get("usd_24h_change").toString());
    }

    public List<Map> getMarketData() {
        String url = MARKET_BASE_URL + "?vs_currency=usd&order=market_cap_desc&per_page=50&page=1";
        Map[] response = restTemplate.exchange(url, HttpMethod.GET, getHeaders(), Map[].class).getBody();
        return List.of(response);
    }
}