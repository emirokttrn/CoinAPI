package com.emir.criptoapi.mapper;

import com.emir.criptoapi.dto.request.PortfolioRequest;
import com.emir.criptoapi.dto.response.PortfolioResponse;
import com.emir.criptoapi.entity.Portfolio;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PortfolioMapper {
    Portfolio toEntity(PortfolioRequest request);
    PortfolioResponse toResponse(Portfolio portfolio);
    List<PortfolioResponse> toAllResponse(List<Portfolio> portfolios);
}
