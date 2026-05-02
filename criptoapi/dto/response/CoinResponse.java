package com.emir.criptoapi.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CoinResponse {
    Integer id;
    String symbol;
    String name;
    String coinGeckoId;
}
