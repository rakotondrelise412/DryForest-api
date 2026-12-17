package org.ong.dryforest.modules.species.dto;

import jakarta.annotation.Nullable;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.ong.dryforest.shared.base.AbstractTimestamps;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SpeciesDTO extends AbstractTimestamps {

    private Long id;

    @NotBlank(message = "Le nom scientifique est obligatoire.")
    private String scientificName;

    @PositiveOrZero(message = "La densité doit être positive ou égale à zéro.")
    private double density = 0.0;

    @Nullable
    private Long speciesTypeId;

    @NotNull(message = "La liste des traductions est obligatoire.")
    @Size(min = 1, message = "Au moins une traduction est obligatoire.")
    @Valid
    private List<SpeciesTranslationDTO> translations = new ArrayList<>();
}