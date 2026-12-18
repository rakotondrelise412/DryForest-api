package org.ong.dryforest.modules.patrol.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;
import org.ong.dryforest.shared.base.AbstractTimestamps;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PatrolGroupDTO extends AbstractTimestamps {

    private Long id;

    @NotEmpty(message = "Au moins une traduction est obligatoire")
    @Valid
    private List<PatrolGroupTranslationDTO> translations;
}
