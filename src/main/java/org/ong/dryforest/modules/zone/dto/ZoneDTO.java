
package org.ong.dryforest.modules.zone.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;
import org.ong.dryforest.shared.base.AbstractTimestamps;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ZoneDTO extends AbstractTimestamps {

    private Long id;

    private UUID uuid;

    @NotNull(message = "La superficie est obligatoire.")
    @PositiveOrZero(message = "La superficie doit être positive ou nulle.")
    private Double area;

    @NotNull(message = "Le type de zone est obligatoire.")
    private Long typeZoneId;

    @NotNull(message = "Le site est obligatoire.")
    private Long siteId;

    @NotNull(message = "Le polygone est obligatoire.")
    @Valid
    private PolygonDTO geom;

    @NotEmpty(message = "Au moins une traduction est obligatoire.")
    private List<@NotNull @Valid ZoneTranslationDTO> translations;
}
