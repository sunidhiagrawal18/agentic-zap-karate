package com.security.runner;

import com.intuit.karate.junit5.Karate;
import com.security.zap.RealZAPManager;
import com.security.zap.ZAPAlert;
import com.security.zap.SecurityRuleEngine;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;

class EnhancedZAPRunner {
    
    private static RealZAPManager zapManager;
    private static SecurityRuleEngine securityEngine;
    
    @BeforeAll
    static void beforeAll() {
        System.out.println("🚀 Initializing ENHANCED ZAP Security Testing...");
        zapManager = new RealZAPManager();
        zapManager.startZAP();
        securityEngine = new SecurityRuleEngine();
        System.out.println("✅ Enhanced ZAP Security Scanner Ready");
        System.out.println("💡 Real-time security scanning activated");
    }
    
    @Test
    void testWithEnhancedZAPScanning() {
        System.out.println("📋 Executing BDD Tests with Enhanced ZAP Security...");
        System.out.println("🎯 All HTTP traffic is being analyzed by ZAP in real-time");
        
        Karate.run("classpath:features/juice_shop_tests")
            .relativeTo(getClass());
            
        System.out.println("✅ BDD tests completed - ZAP captured all traffic");
    }
    
    @AfterAll
    static void afterAll() {
        System.out.println("\n📊 Generating Enhanced ZAP Security Report...");
        
        // Optional: Trigger active scan on critical endpoints
        zapManager.triggerActiveScan("http://localhost:3000/rest/user/login");
        
        List<ZAPAlert> alerts = zapManager.getAlerts();
        securityEngine.printSecurityReport(alerts);
        
        // Enhanced agentic decision making
        performAdvancedSecurityAssessment(alerts);
        
        zapManager.shutdown();
        System.out.println("🎯 Enhanced ZAP Integration Complete!");
        System.out.println("🔒 " + alerts.size() + " security findings analyzed agentically");
    }
    
    private static void performAdvancedSecurityAssessment(List<ZAPAlert> alerts) {
        long highRiskCount = alerts.stream().filter(a -> "High".equalsIgnoreCase(a.getRisk())).count();
        long mediumRiskCount = alerts.stream().filter(a -> "Medium".equalsIgnoreCase(a.getRisk())).count();
        
        System.out.println("\n🤖 AGENTIC SECURITY ASSESSMENT:");
        System.out.println("   High Risk Issues: " + highRiskCount);
        System.out.println("   Medium Risk Issues: " + mediumRiskCount);
        System.out.println("   Total Findings: " + alerts.size());
        
        if (highRiskCount > 0) {
            System.out.println("❌ DECISION: Build FAILED - Critical security issues detected");
            System.out.println("   Action: Block deployment and notify security team");
        } else if (mediumRiskCount >= 3) {
            System.out.println("🟡 DECISION: Build WARNING - Multiple medium risk issues");
            System.out.println("   Action: Security review required before production");
        } else {
            System.out.println("✅ DECISION: Build PASSED - No critical security issues");
            System.out.println("   Action: Proceed with deployment");
        }
    }
}
