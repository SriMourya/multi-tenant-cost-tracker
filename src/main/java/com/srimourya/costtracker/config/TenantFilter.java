package com.srimourya.costtracker.config;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;


@Component
public class TenantFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {
        boolean tenantSet = false;

        try {
            String path = request.getRequestURI();

            if (path.startsWith("/tenants")) {
                filterChain.doFilter(request, response);
                return;
            }

            String tenantHeader = request.getHeader("X-Tenant-Id");

            if (tenantHeader == null || tenantHeader.isBlank()) {
                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "Missing X-Tenant-Id header"
                );
                return;
            }

            UUID tenantId;
            try {
                tenantId = UUID.fromString(tenantHeader);
            } catch (IllegalArgumentException ex) {
                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "Invalid X-Tenant-Id format"
                );
                return;
            }

            TenantContext.setTenantId(tenantId);
            tenantSet=true;

            filterChain.doFilter(request, response);

        } finally {
            if (tenantSet) {
                TenantContext.clear();
            }
        }
    }
}