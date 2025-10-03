package com.security.zap;

import java.util.List;

public class SecurityRuleEngine {
    
    public boolean shouldFailTest(List<ZAPAlert> alerts) {
        return alerts.stream().anyMatch(alert -> 
            "High".equalsIgnoreCase(alert.getRisk()));
    }
    
    public void printSecurityReport(List<ZAPAlert> alerts) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECURITY SCAN REPORT");
        System.out.println("=".repeat(60));
        
        if (alerts.isEmpty()) {
            System.out.println("✓ No security issues found");
        } else {
            alerts.forEach(alert -> {
                String icon = getRiskIcon(alert.getRisk());
                System.out.printf("%s [%s] %s%n", icon, alert.getRisk(), alert.getName());
                System.out.printf("   Description: %s%n", alert.getDescription());
            });
            
            boolean shouldFail = shouldFailTest(alerts);
            System.out.println("\nSECURITY ASSESSMENT: " + 
                (shouldFail ? "❌ TESTS SHOULD FAIL - Critical issues found" : 
                             "⚠️  Tests can pass - Review warnings"));
        }
        System.out.println("=".repeat(60));
    }
    
    private String getRiskIcon(String risk) {
        switch (risk.toLowerCase()) {
            case "high": return "🔴";
            case "medium": return "🟡";
            case "low": return "🔵";
            default: return "⚪";
        }
    }
}
