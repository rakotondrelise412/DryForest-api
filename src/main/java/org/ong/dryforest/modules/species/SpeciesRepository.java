package org.ong.dryforest.modules.species;

import org.ong.dryforest.enums.Locale;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SpeciesRepository
        extends JpaRepository<Species, Long>,
        JpaSpecificationExecutor<Species> {

    Optional<Species> findByIdAndIsDeletedFalse(Long id);

    Page<Species> findAllByIsDeletedFalse(Pageable pageable);

    @Query("""
        SELECT COUNT(t) > 0
        FROM SpeciesTranslation t
        WHERE LOWER(TRIM(t.name)) = LOWER(TRIM(:name))
          AND t.locale = :locale
          AND t.species.isDeleted = false
    """)
    boolean existsDuplicateTranslation(
            @Param("name") String name,
            @Param("locale") Locale locale
    );

    @Query("""
        SELECT COUNT(t) > 0
        FROM SpeciesTranslation t
        WHERE LOWER(TRIM(t.name)) = LOWER(TRIM(:name))
          AND t.locale = :locale
          AND t.species.id <> :speciesId
          AND t.species.isDeleted = false
    """)
    boolean existsDuplicateTranslationForUpdate(
            @Param("name") String name,
            @Param("locale") Locale locale,
            @Param("speciesId") Long speciesId
    );
}