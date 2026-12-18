
package org.ong.dryforest.modules.species.speciesZoneNeed;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface SpeciesZoneNeedRepository
        extends JpaRepository<SpeciesZoneNeed, Long> {

    List<SpeciesZoneNeed> findAllByIsDeletedFalse();

    Optional<SpeciesZoneNeed> findByIdAndIsDeletedFalse(Long id);

    Optional<SpeciesZoneNeed> findByUuidAndIsDeletedFalse(UUID uuid);

    boolean existsByUuid(UUID uuid);

    List<SpeciesZoneNeed> findAllBySpecies_IdAndIsDeletedFalse(
            Long speciesId
    );

    List<SpeciesZoneNeed> findAllByZoneNeed_IdAndIsDeletedFalse(
            Long zoneNeedId
    );

    boolean existsBySpecies_IdAndZoneNeed_IdAndIsDeletedFalse(
            Long speciesId,
            Long zoneNeedId
    );

    boolean existsBySpecies_IdAndZoneNeed_IdAndIsDeletedFalseAndIdNot(
            Long speciesId,
            Long zoneNeedId,
            Long id
    );
}
