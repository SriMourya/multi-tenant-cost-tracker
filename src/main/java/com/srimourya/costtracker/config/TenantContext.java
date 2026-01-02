package com.srimourya.costtracker.config;

import java.util.UUID;

public class TenantContext {
    // Holds tenantId per request (per thread)
    private static final ThreadLocal<UUID> CURRENT_TENANT = new ThreadLocal<>();

    // Set tenantId at the beginning of request
    public static void setTenantId(UUID tenantId) {
        CURRENT_TENANT.set(tenantId);
    }

    // Get tenantId anywhere in service layer
    public static UUID getTenantId() {
        return CURRENT_TENANT.get();
    }

    // Clear tenantId after request completes
    public static void clear() {
        CURRENT_TENANT.remove();
    }
}