package ug.autoxpress.model;

import java.math.BigDecimal;

public enum ClinicServiceType {
    PUNCTURE_REPAIR("Puncture Repair", new BigDecimal("15000"), true),
    WHEEL_BALANCING("Wheel Balancing", new BigDecimal("20000"), true),
    WHEEL_ALIGNMENT("Wheel Alignment", new BigDecimal("50000"), false),
    TIRE_ROTATION("Tire Rotation", new BigDecimal("25000"), false),
    TUBE_REPLACEMENT("Tube Replacement", new BigDecimal("35000"), true);

    private final String label;
    private final BigDecimal standardFee;
    private final boolean chargedPerTire;

    ClinicServiceType(String label, BigDecimal standardFee, boolean chargedPerTire) {
        this.label = label;
        this.standardFee = standardFee;
        this.chargedPerTire = chargedPerTire;
    }

    public String label() {
        return label;
    }

    public BigDecimal standardFee() {
        return standardFee;
    }

    public boolean chargedPerTire() {
        return chargedPerTire;
    }

    public BigDecimal calculateFee(int tireCount) {
        if (tireCount <= 0) {
            throw new IllegalArgumentException("Tire count must be at least 1");
        }
        return chargedPerTire
                ? standardFee.multiply(BigDecimal.valueOf(tireCount))
                : standardFee;
    }
}
