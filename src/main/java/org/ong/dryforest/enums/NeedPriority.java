
package org.ong.dryforest.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum NeedPriority {

    LOW("needPriority.low"),
    NORMAL("needPriority.normal"),
    URGENT("needPriority.urgent");

    private final String messageKey;
}
