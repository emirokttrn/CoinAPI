package com.emir.criptoapi.service;

import com.emir.criptoapi.dto.request.PortfolioRequest;
import com.emir.criptoapi.dto.response.PortfolioResponse;
import com.emir.criptoapi.entity.Coin;
import com.emir.criptoapi.entity.Portfolio;
import com.emir.criptoapi.entity.User;
import com.emir.criptoapi.exception.ResourceAlreadyExist;
import com.emir.criptoapi.exception.ResourceNotFound;
import com.emir.criptoapi.mapper.PortfolioMapper;
import com.emir.criptoapi.repository.CoinRepository;
import com.emir.criptoapi.repository.PortfolioRepository;
import com.emir.criptoapi.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PortfolioService {
    private final PortfolioRepository repository;
    private final PortfolioMapper mapper;
    private final UserRepository userRepository;
    private final CoinRepository coinRepository;

    public List<PortfolioResponse> getPortfolios() {
    return   mapper.toAllResponse(repository.findAll());
    }

    public  PortfolioResponse getPortfolio(Integer id) {
     return    mapper.toResponse(repository.findById(id).orElseThrow(() -> new ResourceNotFound("kaynak bulunamadi")));
    }

    public List<PortfolioResponse> getPortfolioByUser(Integer userId) {
        return mapper.toAllResponse(repository.findByUserId(userId));
    }

    public PortfolioResponse addPortfolio(PortfolioRequest request) {
        if(repository.existsByUserId(request.getUserId()))
        {
            throw new ResourceAlreadyExist("var");
        }
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFound("user bulunamadi"));
        Coin coin = coinRepository.findById(request.getCoinId())
                .orElseThrow(() -> new ResourceNotFound("coin bulunamadi"));
        Portfolio portfolio = mapper.toEntity(request);
        portfolio.setUser(user);
        portfolio.setCoin(coin);
        return mapper.toResponse(repository.save(portfolio));
    }

    public PortfolioResponse updatePortfolio(Integer id, PortfolioRequest request) {
        Portfolio portfolio = repository.findById(id).orElseThrow(() -> new ResourceNotFound("portfolyo bulunamadi"));
        Coin coin = coinRepository.findById(request.getCoinId()).orElseThrow(() -> new ResourceNotFound("coin bulunamadi"));
        User user = userRepository.findById(request.getUserId()).orElseThrow(() -> new ResourceNotFound("user bulunamadi"));
        portfolio.setAmount(request.getAmount());
        portfolio.setAverageBuyPrice(request.getAverageBuyPrice());
        portfolio.setUser(user);
        portfolio.setCoin(coin);
        return mapper.toResponse(repository.save(portfolio));
    }
    public void deletePortfolio(Integer id) { repository.findById(id)
            .orElseThrow(() -> new ResourceNotFound("bulunadi "));
        repository.deleteById(id);
    }
}
