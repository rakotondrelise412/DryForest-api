
package org.ong.dryforest.modules.zone;

import jakarta.persistence.*;
import lombok.*;
import org.ong.dryforest.shared.base.AbstractTranslation;

@Entity
@Table(
        name = "zone_translations",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"zone_id", "locale"}
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ZoneTranslation extends AbstractTranslation {

    @Column(nullable = false)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "zone_id", nullable = false)
    private Zone zone;
}
