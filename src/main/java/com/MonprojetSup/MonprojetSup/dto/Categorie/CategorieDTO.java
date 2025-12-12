package com.MonprojetSup.MonprojetSup.dto.Categorie;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class CategorieDTO {
    @NotNull
    @NotBlank
    @Size(min = 3,max = 100)
    private String nomCategorie;
//    @NonNull
//    @NotBlank
//    @NotNull
    private String dateCreation;

}
