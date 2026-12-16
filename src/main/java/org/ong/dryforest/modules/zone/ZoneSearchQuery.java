
package org.ong.dryforest.modules.zone;

import lombok.Getter;
import lombok.Setter;
import org.ong.dryforest.shared.search.AbstractSearchQuery;
import org.ong.dryforest.shared.search.Searchable;

import java.util.UUID;

@Getter
@Setter
public class ZoneSearchQuery extends AbstractSearchQuery {

    @Searchable
    private Long id;

    @Searchable
    private UUID uuid;

    @Searchable
    private Double area;

    @Searchable(field = "site.id")
    private Long siteId;

    @Searchable(field = "typeZone.id")
    private Long typeZoneId;

    @Searchable(
            field = "translations.name",
            type = Searchable.Type.CONTAINS
    )
    private String name;

    @Override
    protected Class<?> getEntityClass() {
        return Zone.class;
    }
}
