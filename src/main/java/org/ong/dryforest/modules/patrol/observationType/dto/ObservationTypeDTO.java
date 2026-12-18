package org.ong.dryforest.modules.patrol.observationType.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.ong.dryforest.shared.base.AbstractTimestamps;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ObservationTypeDTO extends AbstractTimestamps {

    private Long id;

    @NotEmpty(message = "Au moins une traduction est obligatoire")
    @Valid
    private List<ObservationTypeTranslationDTO> translations;
}