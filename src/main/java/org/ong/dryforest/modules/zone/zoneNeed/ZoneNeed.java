
package org.ong.dryforest.modules.zone.zoneNeed;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.ong.dryforest.enums.NeedPriority;
import org.ong.dryforest.enums.ZoneNeedType;
import org.ong.dryforest.modules.zone.Zone;
import org.ong.dryforest.shared.base.AbstractEntity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "zone_needs")
@Getter
@Setter
@NoArgsConstructor
public class ZoneNeed extends AbstractEntity {

    @Column(name = "uuid", nullable = false, unique = true)
    private UUID uuid;

    @Enumerated(EnumType.STRING)
    @Column(name = "need_type", nullable = false)
    private ZoneNeedType needType;

    @Column(precision = 15, scale = 2)
    private BigDecimal quantity;

    @Column(length = 50)
    private String unit;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NeedPriority priority = NeedPriority.NORMAL;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "zone_id", nullable = false)
    private Zone zone;

    @OneToMany(
            mappedBy = "zoneNeed",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<ZoneNeedTranslation> translations = new ArrayList<>();
}
