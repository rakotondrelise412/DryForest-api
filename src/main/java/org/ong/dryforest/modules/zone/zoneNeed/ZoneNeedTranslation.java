
package org.ong.dryforest.modules.zone.zoneNeed;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.ong.dryforest.shared.base.AbstractTranslation;

@Entity
@Table(name = "zone_need_translations")
@Getter
@Setter
@NoArgsConstructor
public class ZoneNeedTranslation extends AbstractTranslation {

    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private @Nullable String description;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "zone_need_id", nullable = false)
    private ZoneNeed zoneNeed;
}
