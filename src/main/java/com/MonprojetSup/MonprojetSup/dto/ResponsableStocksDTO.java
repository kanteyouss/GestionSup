package com.MonprojetSup.MonprojetSup.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class ResponsableStocksDTO {
    private Long idResponsable;

    @NotNull
    @NotBlank
    @Size(min = 2, max = 100)
    private String nomResponsable;

    @Email
    @NotBlank
    private String emailResponsable;
}

