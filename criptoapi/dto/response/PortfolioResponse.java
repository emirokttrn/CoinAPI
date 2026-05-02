package com.emir.criptoapi.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
@NoArgsConstructor
@AllArgsConstructor
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
public class PortfolioResponse {
    Integer id;
    BigDecimal amount;
    BigDecimal averageBuyPrice;
    UserResponse user;
    CoinResponse coin;

}
