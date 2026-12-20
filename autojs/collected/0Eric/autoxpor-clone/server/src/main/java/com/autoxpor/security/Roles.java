package com.autoxpor.security;

/**
 * Canonical role identifiers (mirror of the roles jsonb values).
 */
public final class Roles {

    public static final String CUSTOMER = "customer";
    public static final String CLOSER = "closer";
    public static final String CLOSER_MANAGER = "closer_manager";
    public static final String SUPPLIER = "supplier";
    public static final String SUPPLY_MANAGER = "supply_manager";
    public static final String INSPECTION = "inspection";
    public static final String DELIVERY_AGENT = "delivery_agent";
    public static final String ACCOUNTANT = "accountant";
    public static final String ADMIN = "admin";

    private Roles() {
    }
}
