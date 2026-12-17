
package org.ong.dryforest.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ZoneNeedType {

    PLANTS("zoneNeedType.plants"),
    LABOR("zoneNeedType.labor"),
    MATERIALS("zoneNeedType.materials"),
    FUNDING("zoneNeedType.funding"),
    MAINTENANCE("zoneNeedType.maintenance"),
    PROTECTION("zoneNeedType.protection");

    private final String messageKey;
}
