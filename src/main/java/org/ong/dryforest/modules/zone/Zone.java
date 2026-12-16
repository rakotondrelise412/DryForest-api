
package org.ong.dryforest.modules.zone;

import jakarta.persistence.*;
import lombok.*;
import org.locationtech.jts.geom.Polygon;
import org.jspecify.annotations.Nullable;
import org.ong.dryforest.modules.plantation.plantationBlock.PlantationBlock;
import org.ong.dryforest.modules.site.Site;
import org.ong.dryforest.modules.zone.zoneType.ZoneType;
import org.ong.dryforest.shared.base.AbstractEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "zones")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Zone extends AbstractEntity {

    @Column
    private Double area = 0.0;

    @Column(columnDefinition = "uuid")
    private @Nullable UUID uuid;

    @Column(columnDefinition = "GEOMETRY(POLYGON, 4326)")
    private @Nullable Polygon geom;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "type_zone_id", nullable = false)
    private ZoneType typeZone;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "site_id", nullable = false)
    private Site site;

    @OneToMany(
            mappedBy = "zone",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<PlantationBlock> plantationBlocks = new ArrayList<>();

    @OneToMany(
            mappedBy = "zone",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<ZoneTranslation> translations = new ArrayList<>();
}
