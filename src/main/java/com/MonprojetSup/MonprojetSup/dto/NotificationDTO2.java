package com.MonprojetSup.MonprojetSup.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class NotificationDTO2 {
    @NotNull
    @NotBlank
    @Size(max = 500)
    private String messageNotification;

    private String typeNotification;

    private Long idFournisseurs;
}

