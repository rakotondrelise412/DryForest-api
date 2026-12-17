
package org.ong.dryforest.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum NeedPriority {

    LOW("needPriority.low"),
    MEDIUM("needPriority.medium"),
    HIGH("needPriority.high");

    private final String messageKey;
}
