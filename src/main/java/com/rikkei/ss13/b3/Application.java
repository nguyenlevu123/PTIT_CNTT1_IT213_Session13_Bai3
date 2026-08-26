package com.rikkei.ss13.b3;

import com.rikkei.ss13.b3.tool.LogisticsToolDefenseService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Map;

@SpringBootApplication
public class Application implements CommandLineRunner {

    private final LogisticsToolDefenseService defenseService;

    public Application(LogisticsToolDefenseService defenseService) {
        this.defenseService = defenseService;
    }

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=================================================");
        System.out.println("   LOGISTICS TOOL CALLING DEFENSE - BÀI 3 (SS13)");
        System.out.println("=================================================");

        System.out.println("\n--- TEST 1: Valid Tracking Code ---");
        Map<String, Object> r1 = defenseService.queryShipmentStatus("RKX-20260825-1001", "127.0.0.1");
        System.out.println(r1);

        System.out.println("\n--- TEST 2: Malformed Tracking Code Attack ---");
        Map<String, Object> r2 = defenseService.queryShipmentStatus("INVALID_CODE_123", "127.0.0.1");
        System.out.println(r2);

        System.out.println("=================================================");
    }
}
