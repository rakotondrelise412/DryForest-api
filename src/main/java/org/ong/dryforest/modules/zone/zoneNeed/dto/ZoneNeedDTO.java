
package org.ong.dryforest.modules.zone.zoneNeed.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.ong.dryforest.enums.NeedPriority;
import org.ong.dryforest.enums.ZoneNeedType;
import org.ong.dryforest.shared.base.AbstractTimestamps;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ZoneNeedDTO extends AbstractTimestamps {

    private Long id;

    private UUID uuid;

    private Boolean isSynced;

    private String needTypeLabel;
    private String priorityLabel;

    @NotNull(message = "Le type de besoin est obligatoire")
    private ZoneNeedType needType;

    @Positive(message = "La quantité doit être supérieure à zéro")
    private BigDecimal quantity;

    @Size(max = 50, message = "L'unité ne doit pas dépasser 50 caractères")
    private String unit;

    @NotNull(message = "La priorité est obligatoire")
    private NeedPriority priority;

    @NotNull(message = "La zone est obligatoire")
    private Long zoneId;

    @NotEmpty(message = "Les traductions sont obligatoires")
    @Valid
    private List<ZoneNeedTranslationDTO> translations;
}
