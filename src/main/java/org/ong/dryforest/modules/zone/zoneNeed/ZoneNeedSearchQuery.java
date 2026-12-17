package org.ong.dryforest.modules.zone.zoneNeed;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.ong.dryforest.enums.NeedPriority;
import org.ong.dryforest.enums.ZoneNeedType;
import org.ong.dryforest.shared.search.AbstractSearchQuery;
import org.ong.dryforest.shared.search.Searchable;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public class ZoneNeedSearchQuery extends AbstractSearchQuery {

    @Searchable
    private Long id;

    @Searchable
    private UUID uuid;

    @Searchable
    private ZoneNeedType needType;

    @Searchable
    private NeedPriority priority;

    @Searchable(
            field = "translations.name",
            type = Searchable.Type.CONTAINS
    )
    private String name;

    @Searchable(
            field = "translations.description",
            type = Searchable.Type.CONTAINS
    )
    private String description;

    @Searchable(field = "zone.id")
    private Long zoneId;

    @Override
    protected Class<?> getEntityClass() {
        return ZoneNeed.class;
    }
}