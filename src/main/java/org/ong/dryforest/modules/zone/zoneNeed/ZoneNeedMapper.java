
package org.ong.dryforest.modules.zone.zoneNeed;

import lombok.RequiredArgsConstructor;
import org.ong.dryforest.modules.zone.zoneNeed.dto.ZoneNeedDTO;
import org.ong.dryforest.modules.zone.zoneNeed.dto.ZoneNeedTranslationDTO;
import org.ong.dryforest.shared.utils.ServiceUtils;
import org.ong.dryforest.shared.utils.TranslationUtils;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ZoneNeedMapper {

    private final TranslationUtils translationUtils;

    public ZoneNeedDTO toDTO(ZoneNeed entity) {

        ZoneNeedDTO dto = new ZoneNeedDTO();

        dto.setId(ServiceUtils.requireId(
                entity.getId(),
                "ZoneNeed ID must not be null"
        ));

        dto.setUuid(entity.getUuid());
        dto.setIsSynced(entity.isSynced());

        dto.setNeedType(entity.getNeedType());
        dto.setPriority(entity.getPriority());

        // Traduction des enums selon la langue demandée
        dto.setNeedTypeLabel(
                translationUtils.translate(
                        entity.getNeedType().getMessageKey()
                )
        );

        dto.setPriorityLabel(
                translationUtils.translate(
                        entity.getPriority().getMessageKey()
                )
        );

        dto.setQuantity(entity.getQuantity());
        dto.setUnit(entity.getUnit());

        dto.setZoneId(ServiceUtils.requireId(
                entity.getZone().getId(),
                "Zone ID must not be null"
        ));

        List<ZoneNeedTranslationDTO> translations =
                entity.getTranslations()
                        .stream()
                        .map(this::translationToDTO)
                        .toList();

        dto.setTranslations(translations);

        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());

        return dto;
    }

    public ZoneNeedTranslation toTranslation(
            ZoneNeed zoneNeed,
            ZoneNeedTranslationDTO dto
    ) {

        ZoneNeedTranslation translation = new ZoneNeedTranslation();

        translation.setLocale(dto.getLocale());
        translation.setName(dto.getName().trim());

        translation.setDescription(
                dto.getDescription() == null
                        ? null
                        : dto.getDescription().trim()
        );

        translation.setZoneNeed(zoneNeed);

        return translation;
    }

    private ZoneNeedTranslationDTO translationToDTO(
            ZoneNeedTranslation translation
    ) {

        ZoneNeedTranslationDTO dto = new ZoneNeedTranslationDTO();

        dto.setId(ServiceUtils.requireId(
                translation.getId(),
                "ZoneNeedTranslation ID must not be null"
        ));

        dto.setLocale(translation.getLocale());
        dto.setName(translation.getName());
        dto.setDescription(translation.getDescription());

        dto.setCreatedAt(translation.getCreatedAt());
        dto.setUpdatedAt(translation.getUpdatedAt());

        return dto;
    }
}
