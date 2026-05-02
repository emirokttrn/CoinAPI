package com.emir.criptoapi.dto.request;

import com.emir.criptoapi.annotation.NotEmir;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserRequest {
    @NotEmir
    @NotBlank(message = "isim bos olamaz isim emir olamaz bi de ")
    String name;

    @Email(message = "yanlis format")
    @NotBlank(message = "Email bos olamaz")
    String email;

    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?]).{8,}$",
            message = "SIFREDE 1 TANE BUYUK 1 TANE KUCUK HARF VE 1 TANE NOKTA 1 TANE SEMBOL OLMALI VE MIN 8 KARAKTER!!!"
    )
    String password;

}
