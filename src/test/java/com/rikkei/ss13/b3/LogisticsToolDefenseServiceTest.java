package com.rikkei.ss13.b3;

import com.rikkei.ss13.b3.tool.LogisticsToolDefenseService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class LogisticsToolDefenseServiceTest {

    @Autowired
    private LogisticsToolDefenseService defenseService;

    @Test
    @DisplayName("LogisticsToolDefenseService accepts valid tracking code and rejects malformed code")
    void testQueryShipmentStatusValidation() {
        Map<String, Object> validRes = defenseService.queryShipmentStatus("RKX-20260825-1001", "127.0.0.1");
        assertEquals("SUCCESS", validRes.get("status"));

        Map<String, Object> invalidRes = defenseService.queryShipmentStatus("BAD_CODE_123", "127.0.0.1");
        assertEquals("REJECTED", invalidRes.get("status"));
    }
}
