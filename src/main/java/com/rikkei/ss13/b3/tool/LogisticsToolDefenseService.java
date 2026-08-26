package com.rikkei.ss13.b3.tool;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.regex.Pattern;

@Service
public class LogisticsToolDefenseService {

    private static final Logger log = LoggerFactory.getLogger(LogisticsToolDefenseService.class);

    private static final Pattern TRACKING_CODE_PATTERN = Pattern.compile("^RKX-\\d{8}-\\d{4}$");

    public Map<String, Object> queryShipmentStatus(String rawTrackingCode, String clientIp) {
        log.info("[MCP TOOL DEFENSE] Validating shipment query parameter for trackingCode='{}'", rawTrackingCode);

        // 1. Parameter Validation: Null / Blank Check
        if (rawTrackingCode == null || rawTrackingCode.isBlank()) {
            return Map.of("status", "INVALID_INPUT", "error", "Tracking code cannot be empty.");
        }

        String cleanCode = rawTrackingCode.trim().toUpperCase();

        // 2. Defensive Regex Format Check
        if (!TRACKING_CODE_PATTERN.matcher(cleanCode).matches()) {
            log.warn("[DEFENSE REJECTION] Invalid tracking code format: '{}'", cleanCode);
            return Map.of(
                    "status", "REJECTED",
                    "error", "INVALID_FORMAT: Tracking code must follow format RKX-YYYYMMDD-XXXX."
            );
        }

        log.info("[TOOL EXECUTION SUCCESS] Querying logistics DB for verified code: {}", cleanCode);
        return Map.of(
                "status", "SUCCESS",
                "trackingCode", cleanCode,
                "shipmentStatus", "IN_TRANSIT",
                "currentLocation", "Kho Trung Chuyen Hanoi Hub",
                "estimatedDelivery", "2026-08-26 14:00:00"
        );
    }
}
