package com.MonprojetSup.MonprojetSup.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.sql.Date;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class NotificationDTO {
    private Long idNotification;

    @NotNull
    @NotBlank
    @Size(max = 500)
    private String messageNotification;

    private Date dateNotification;

    private String typeNotification;

    private Long idResponsableStocks;
    private String nomResponsable;
}

