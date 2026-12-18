
package org.ong.dryforest.modules.species.speciesZoneNeed;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class SpeciesZoneNeedService {

    private final SpeciesZoneNeedRepository repository;
    private final SpeciesZoneNeedMapper mapper;


    @Transactional(readOnly = true)
    public List<SpeciesZoneNeedDTO> findAll() {

        return repository.findAllByIsDeletedFalse()
                .stream()
                .map(mapper::toDTO)
                .toList();
    }


    @Transactional(readOnly = true)
    public SpeciesZoneNeedDTO findById(Long id) {

        return mapper.toDTO(getActiveEntity(id));
    }


    @Transactional(readOnly = true)
    public SpeciesZoneNeedDTO findByUuid(UUID uuid) {

        SpeciesZoneNeed entity = repository
                .findByUuidAndIsDeletedFalse(uuid)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "SpeciesZoneNeed introuvable : " + uuid
                        )
                );

        return mapper.toDTO(entity);
    }

    public SpeciesZoneNeedDTO create(SpeciesZoneNeedDTO dto) {

        UUID uuid = dto.getUuid();

        if (uuid == null) {
            uuid = UUID.randomUUID();
        }

        if (repository.existsByUuid(uuid)) {
            throw new IllegalArgumentException(
                    "Ce UUID existe déjà : " + uuid
            );
        }

        if (repository
                .existsBySpecies_IdAndZoneNeed_IdAndIsDeletedFalse(
                        dto.getIdSpecies(),
                        dto.getIdZoneNeed()
                )) {

            throw new IllegalArgumentException(
                    "Cette association espèce/besoin existe déjà."
            );
        }

        SpeciesZoneNeed entity = mapper.toEntity(dto);

        entity.setId(null);
        entity.setUuid(uuid);
        entity.setDeleted(false);
        entity.setSynced(false);

        return mapper.toDTO(repository.save(entity));
    }


    public SpeciesZoneNeedDTO update(
            Long id,
            SpeciesZoneNeedDTO dto
    ) {

        SpeciesZoneNeed existing = getActiveEntity(id);

        if (dto.getUuid() != null
                && !dto.getUuid().equals(existing.getUuid())) {

            throw new IllegalArgumentException(
                    "Le UUID ne peut pas être modifié."
            );
        }

        boolean duplicate = repository
                .existsBySpecies_IdAndZoneNeed_IdAndIsDeletedFalseAndIdNot(
                        dto.getIdSpecies(),
                        dto.getIdZoneNeed(),
                        id
                );

        if (duplicate) {
            throw new IllegalArgumentException(
                    "Cette association espèce/besoin existe déjà."
            );
        }

        mapper.updateEntity(dto, existing);

        existing.setSynced(false);

        return mapper.toDTO(repository.save(existing));
    }


    public void delete(Long id) {

        SpeciesZoneNeed entity = getActiveEntity(id);

        entity.setDeleted(true);
        entity.setSynced(false);

        repository.save(entity);
    }


    @Transactional(readOnly = true)
    public List<SpeciesZoneNeedDTO> findBySpecies(Long idSpecies) {

        return repository
                .findAllBySpecies_IdAndIsDeletedFalse(idSpecies)
                .stream()
                .map(mapper::toDTO)
                .toList();
    }


    @Transactional(readOnly = true)
    public List<SpeciesZoneNeedDTO> findByZoneNeed(Long idZoneNeed) {

        return repository
                .findAllByZoneNeed_IdAndIsDeletedFalse(idZoneNeed)
                .stream()
                .map(mapper::toDTO)
                .toList();
    }


    private SpeciesZoneNeed getActiveEntity(Long id) {

        return repository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "SpeciesZoneNeed introuvable : " + id
                        )
                );
    }
}
