package com.restaurantrescue.controller;

import com.restaurantrescue.model.ContactRequest;
import com.restaurantrescue.service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class RestaurantRescueController {

    @Autowired
    private ContactService contactService;

    @PostMapping("/contact")
    public ResponseEntity<Map<String, Object>> submitContact(@Valid @RequestBody ContactRequest request) {
        Map<String, Object> response = new HashMap<>();

        try {
            boolean success = contactService.submitContact(request);

            if (success) {
                response.put("success", true);
                response.put("message", "Thank you for your interest! We'll contact you within 24 hours to discuss how Restaurant Rescue can transform your business.");
                response.put("status", "submitted");
                return ResponseEntity.ok(response);
            } else {
                response.put("success", false);
                response.put("message", "Sorry, there was an error processing your request. Please try again or contact us directly.");
                return ResponseEntity.badRequest().body(response);
            }
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "An unexpected error occurred. Please try again later.");
            return ResponseEntity.internalServerError().body(response);
        }
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> healthCheck() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("service", "Restaurant Rescue API");
        response.put("timestamp", System.currentTimeMillis());
        response.put("totalContacts", contactService.getContactCount());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/pricing/calculate")
    public ResponseEntity<Map<String, Object>> calculateCommission(@RequestParam("revenue") double revenue) {
        Map<String, Object> response = new HashMap<>();

        try {
            double commission = calculateCommissionAmount(revenue);
            double effectiveRate = (commission / revenue) * 100;

            response.put("success", true);
            response.put("revenue", revenue);
            response.put("commission", commission);
            response.put("effectiveRate", Math.round(effectiveRate * 100.0) / 100.0);
            response.put("breakdown", getCommissionBreakdown(revenue));

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error calculating commission");
            return ResponseEntity.badRequest().body(response);
        }
    }

    private double calculateCommissionAmount(double revenue) {
        double commission = 0;

        // 5% on first 3L
        if (revenue > 0) {
            double tier1 = Math.min(revenue, 300000);
            commission += tier1 * 0.05;
        }

        // 2% on next 7L (3L to 10L)
        if (revenue > 300000) {
            double tier2 = Math.min(revenue - 300000, 700000);
            commission += tier2 * 0.02;
        }

        // 1% on revenue till 1Cr (10L to 1Cr)
        if (revenue > 1000000) {
            double tier3 = Math.min(revenue - 1000000, 9000000);
            commission += tier3 * 0.01;
        }

        // 0.5% on revenue above 1Cr
        if (revenue > 10000000) {
            double tier4 = revenue - 10000000;
            commission += tier4 * 0.005;
        }

        return Math.round(commission * 100.0) / 100.0;
    }

    private Map<String, Object> getCommissionBreakdown(double revenue) {
        Map<String, Object> breakdown = new HashMap<>();

        // Tier 1: 5% on first 3L
        double tier1Amount = Math.min(revenue, 300000);
        double tier1Commission = tier1Amount * 0.05;
        breakdown.put("tier1", Map.of("range", "First ₹3L", "rate", "5%", "amount", tier1Amount, "commission", tier1Commission));

        // Tier 2: 2% on next 7L
        if (revenue > 300000) {
            double tier2Amount = Math.min(revenue - 300000, 700000);
            double tier2Commission = tier2Amount * 0.02;
            breakdown.put("tier2", Map.of("range", "Next ₹7L", "rate", "2%", "amount", tier2Amount, "commission", tier2Commission));
        }

        // Tier 3: 1% till 1Cr
        if (revenue > 1000000) {
            double tier3Amount = Math.min(revenue - 1000000, 9000000);
            double tier3Commission = tier3Amount * 0.01;
            breakdown.put("tier3", Map.of("range", "Till ₹1Cr", "rate", "1%", "amount", tier3Amount, "commission", tier3Commission));
        }

        // Tier 4: 0.5% above 1Cr
        if (revenue > 10000000) {
            double tier4Amount = revenue - 10000000;
            double tier4Commission = tier4Amount * 0.005;
            breakdown.put("tier4", Map.of("range", "Above ₹1Cr", "rate", "0.5%", "amount", tier4Amount, "commission", tier4Commission));
        }

        return breakdown;
    }
}
