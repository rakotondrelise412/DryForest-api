package org.ong.dryforest.modules.zone.zoneType.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class ZoneTypeTranslationDTO extends AbstractTimestamps {

    private Long id;

    @NotNull(message = "La langue est obligatoire")
    private Locale locale;

    @NotBlank(message = "Le nom est obligatoire")
    private String name;
}