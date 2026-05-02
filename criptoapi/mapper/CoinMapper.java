package com.emir.criptoapi.mapper;

import com.emir.criptoapi.dto.request.CoinRequest;
import com.emir.criptoapi.dto.response.CoinResponse;
import com.emir.criptoapi.entity.Coin;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CoinMapper {
    Coin toEntity(CoinRequest request);
    CoinResponse toResponse(Coin coin);
    List<CoinResponse> toAllResponse(List<Coin> coins);
}
