package com.autoxpor.modules.catalogue.enums;

import com.autoxpor.common.BizException;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * Vehicle lifecycle state machine (mirrors DB enum strings and REQUIREMENTS §5.3).
 * <pre>
 * draft --submit--> pending_approval --approve--> published
 * pending_approval --reject--> draft
 * published --reserve--> reserved --sold--> sold
 * reserved --cancel/release--> published
 * published --sold--> sold
 * </pre>
 */
public enum VehicleStatus {

    DRAFT("draft"),
    PENDING_APPROVAL("pending_approval"),
    PUBLISHED("published"),
    RESERVED("reserved"),
    SOLD("sold"),
    REJECTED("rejected");

    private final String value;

    VehicleStatus(String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    private static final Map<VehicleStatus, Set<VehicleStatus>> ALLOWED = new HashMap<>();

    static {
        ALLOWED.put(DRAFT, EnumSet.of(PENDING_APPROVAL));
        ALLOWED.put(REJECTED, EnumSet.of(PENDING_APPROVAL)); // resubmit after fixing
        ALLOWED.put(PENDING_APPROVAL, EnumSet.of(PUBLISHED, DRAFT, REJECTED));
        ALLOWED.put(PUBLISHED, EnumSet.of(RESERVED, SOLD));
        ALLOWED.put(RESERVED, EnumSet.of(SOLD, PUBLISHED));
        ALLOWED.put(SOLD, EnumSet.noneOf(VehicleStatus.class));
    }

    public static VehicleStatus from(String value) {
        if (value == null) {
            return null;
        }
        for (VehicleStatus s : values()) {
            if (s.value.equals(value)) {
                return s;
            }
        }
        throw BizException.badRequest("Unknown vehicle status: " + value);
    }

    public void assertCanTransitionTo(VehicleStatus target) {
        if (target == null) {
            throw BizException.badRequest("Target status is required");
        }
        Set<VehicleStatus> allowed = ALLOWED.getOrDefault(this, Set.of());
        if (!allowed.contains(target)) {
            throw new BizException(40900, "Illegal vehicle state transition: " + value + " -> " + target.value);
        }
    }
}
