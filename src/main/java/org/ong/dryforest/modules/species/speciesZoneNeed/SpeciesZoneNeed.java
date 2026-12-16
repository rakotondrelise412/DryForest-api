package org.ong.dryforest.modules.species.speciesZoneNeed;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.ong.dryforest.modules.species.Species;
import org.ong.dryforest.modules.zone.zoneNeed.ZoneNeed;
import org.ong.dryforest.shared.base.AbstractEntity;

import java.util.UUID;

@Entity
@Table(name = "species_zone_need")
@NoArgsConstructor
@Getter
@Setter
public class SpeciesZoneNeed extends AbstractEntity {

    @Column(nullable = false)
    private Boolean isSynced = false;

    @Column(columnDefinition = "uuid", unique = true)
    private UUID uuid;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_species", nullable = false)
    private Species species;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_zone_need", nullable = false)
    private ZoneNeed zoneNeed;
}