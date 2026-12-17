
package org.ong.dryforest.modules.zone.zoneNeed.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.ong.dryforest.enums.Locale;
import org.ong.dryforest.shared.base.AbstractTimestamps;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ZoneNeedTranslationDTO extends AbstractTimestamps {

    private Long id;

    @NotNull(message = "La langue est obligatoire")
    private Locale locale;

    @NotBlank(message = "Le nom traduit est obligatoire")
    @Size(max = 255, message = "Le nom ne doit pas dépasser 255 caractères")
    private String name;

    @Size(max = 5000, message = "La description ne doit pas dépasser 5000 caractères")
    private String description;
}
