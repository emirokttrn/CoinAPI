package com.emir.criptoapi.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
public class PortfolioRequest {

    BigDecimal amount;
    BigDecimal averageBuyPrice;
    Integer userId;
    Integer coinId;
}
