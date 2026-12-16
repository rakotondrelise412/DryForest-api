
package org.ong.dryforest.modules.species.speciesZoneNeed;

import lombok.RequiredArgsConstructor;
import org.ong.dryforest.modules.species.Species;
import org.ong.dryforest.modules.species.SpeciesRepository;
import org.ong.dryforest.modules.zone.zoneNeed.ZoneNeed;
import org.ong.dryforest.modules.zone.zoneNeed.ZoneNeedRepository;
import org.ong.dryforest.shared.exceptions.ErrorCode;
import org.ong.dryforest.shared.utils.ServiceUtils;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SpeciesZoneNeedMapper {

    private final SpeciesRepository speciesRepository;
    private final ZoneNeedRepository zoneNeedRepository;

    public SpeciesZoneNeedDTO toDTO(SpeciesZoneNeed entity) {

        return new SpeciesZoneNeedDTO(
                ServiceUtils.requireId(
                        entity.getId(),
                        "SpeciesZoneNeed ID must not be null"
                ),
                entity.getUuid(),
                ServiceUtils.requireId(
                        entity.getSpecies().getId(),
                        "Species ID must not be null"
                ),
                ServiceUtils.requireId(
                        entity.getZoneNeed().getId(),
                        "ZoneNeed ID must not be null"
                ),
                entity.getIsSynced()
        );
    }

    public SpeciesZoneNeed toEntity(SpeciesZoneNeedDTO dto) {

        SpeciesZoneNeed entity = new SpeciesZoneNeed();

        updateEntity(dto, entity);

        return entity;
    }

    public void updateEntity(
            SpeciesZoneNeedDTO dto,
            SpeciesZoneNeed entity
    ) {

        Species species = ServiceUtils.getOrThrow(
                () -> speciesRepository.findById(
                        ServiceUtils.requireId(
                                dto.getIdSpecies(),
                                "Species ID must not be null"
                        )
                ),
                ErrorCode.INTERNAL_ERROR,
                "Species introuvable : " + dto.getIdSpecies()
        );

        ZoneNeed zoneNeed = ServiceUtils.getOrThrow(
                () -> zoneNeedRepository.findById(
                        ServiceUtils.requireId(
                                dto.getIdZoneNeed(),
                                "ZoneNeed ID must not be null"
                        )
                ),
                ErrorCode.INTERNAL_ERROR,
                "ZoneNeed introuvable : " + dto.getIdZoneNeed()
        );

        entity.setSpecies(species);
        entity.setZoneNeed(zoneNeed);
    }
}
