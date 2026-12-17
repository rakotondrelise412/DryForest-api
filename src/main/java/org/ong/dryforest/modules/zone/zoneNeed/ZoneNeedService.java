
package org.ong.dryforest.modules.zone.zoneNeed;

import lombok.RequiredArgsConstructor;
import org.ong.dryforest.modules.zone.Zone;
import org.ong.dryforest.modules.zone.ZoneRepository;
import org.ong.dryforest.modules.zone.zoneNeed.dto.ZoneNeedDTO;
import org.ong.dryforest.modules.zone.zoneNeed.dto.ZoneNeedTranslationDTO;
import org.ong.dryforest.shared.exceptions.ErrorCode;
import org.ong.dryforest.shared.search.SearchResult;
import org.ong.dryforest.shared.search.SearchSpecification;
import org.ong.dryforest.shared.utils.ServiceUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class ZoneNeedService {

    private final ZoneNeedRepository zoneNeedRepository;
    private final ZoneRepository zoneRepository;
    private final ZoneNeedMapper mapper;
    private final ZoneNeedTranslationValidator translationValidator;

    @Transactional(readOnly = true)
    public Page<ZoneNeedDTO> findAll(Pageable pageable) {

        return zoneNeedRepository
                .findAllByIsDeletedFalse(pageable)
                .map(mapper::toDTO);
    }

    @Transactional(readOnly = true)
    public ZoneNeedDTO findByUuid(UUID uuid) {

        return mapper.toDTO(getZoneNeedOrThrow(uuid));
    }

    public ZoneNeedDTO create(ZoneNeedDTO dto) {

        translationValidator.validateUniqueTranslationsForCreate(
                dto.getTranslations()
        );

        ZoneNeed entity = new ZoneNeed();

        entity.setUuid(UUID.randomUUID());
        entity.setNeedType(dto.getNeedType());
        entity.setQuantity(dto.getQuantity());
        entity.setUnit(dto.getUnit());
        entity.setPriority(dto.getPriority());
        entity.setZone(getZoneOrThrow(dto.getZoneId()));

        saveTranslations(entity, dto.getTranslations());

        translationValidator.ensureFrenchTranslation(entity);

        ZoneNeed savedEntity = zoneNeedRepository.save(entity);

        return mapper.toDTO(savedEntity);
    }

    public ZoneNeedDTO update(UUID uuid, ZoneNeedDTO dto) {

        ZoneNeed entity = getZoneNeedOrThrow(uuid);

        Long id = ServiceUtils.requireId(
                entity.getId(),
                "ZoneNeed ID must not be null"
        );

        translationValidator.validateUniqueTranslationsForUpdate(
                entity,
                dto.getTranslations(),
                id
        );

        entity.setNeedType(dto.getNeedType());
        entity.setQuantity(dto.getQuantity());
        entity.setUnit(dto.getUnit());
        entity.setPriority(dto.getPriority());
        entity.setZone(getZoneOrThrow(dto.getZoneId()));

        saveTranslations(entity, dto.getTranslations());

        translationValidator.ensureFrenchTranslation(entity);

        zoneNeedRepository.flush();

        return mapper.toDTO(entity);
    }

    public void delete(UUID uuid) {

        ZoneNeed entity = getZoneNeedOrThrow(uuid);

        entity.setDeleted(true);

        zoneNeedRepository.save(entity);
    }

    @Transactional(readOnly = true)
    public SearchResult<ZoneNeedDTO> search(
            ZoneNeedSearchQuery query
    ) {

        return SearchSpecification
                .filterBy(zoneNeedRepository, query)
                .map(mapper::toDTO);
    }

    private void saveTranslations(
            ZoneNeed zoneNeed,
            List<ZoneNeedTranslationDTO> translationDTOs
    ) {

        for (ZoneNeedTranslationDTO dto : translationDTOs) {

            ZoneNeedTranslation translation =
                    zoneNeed.getTranslations()
                            .stream()
                            .filter(t -> t.getLocale() == dto.getLocale())
                            .findFirst()
                            .orElse(null);

            if (translation == null) {

                translation = mapper.toTranslation(zoneNeed, dto);

                zoneNeed.getTranslations().add(translation);

            } else {

                translation.setName(dto.getName().trim());

                translation.setDescription(
                        dto.getDescription() == null
                                ? null
                                : dto.getDescription().trim()
                );
            }
        }
    }

    private Zone getZoneOrThrow(Long zoneId) {

        return ServiceUtils.getOrThrow(
                () -> zoneRepository.findByIdAndIsDeletedFalse(zoneId),
                ErrorCode.ZONE_NOT_FOUND,
                "Zone introuvable"
        );
    }

    private ZoneNeed getZoneNeedOrThrow(UUID uuid) {

        return ServiceUtils.getOrThrow(
                () -> zoneNeedRepository.findByUuidAndIsDeletedFalse(uuid),
                ErrorCode.ZONE_NEED_NOT_FOUND,
                "ZoneNeed introuvable"
        );
    }
}
