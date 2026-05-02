package com.emir.criptoapi.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CoinRequest {
    @NotBlank(message = "bos olamaz")
    String symbol;
    @NotBlank(message = "coinin adi bos olamaz ve emir olamaz")
    String name;
    String coinGeckoId;
}
