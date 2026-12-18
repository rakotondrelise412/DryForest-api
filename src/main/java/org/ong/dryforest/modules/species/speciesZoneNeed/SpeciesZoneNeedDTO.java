
package org.ong.dryforest.modules.species.speciesZoneNeed;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jspecify.annotations.Nullable;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SpeciesZoneNeedDTO {

    private Long id;

    @Nullable
    private UUID uuid;

    @NotNull(message = "Species ID est obligatoire")
    @JsonProperty("id_species")
    private Long idSpecies;

    @NotNull(message = "ZoneNeed ID est obligatoire")
    @JsonProperty("id_zone_need")
    private Long idZoneNeed;
}
