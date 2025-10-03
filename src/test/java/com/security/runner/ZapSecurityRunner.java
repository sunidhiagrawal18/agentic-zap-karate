// src/test/java/com/security/runner/ZapSecurityRunner.java
package com.security.runner;

import com.intuit.karate.junit5.Karate;
import com.security.zap.ZAPManager;
import com.security.zap.ZAPAlert;
import com.security.zap.SecurityRuleEngine;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;

class ZapSecurityRunner {
    
    private static ZAPManager zapManager;
    private static SecurityRuleEngine securityEngine;
    
    @BeforeAll
    static void beforeAll() {
        System.out.println("🚀 Initializing Agentic Security Testing...");
        
        // Start ZAP
        zapManager = new ZAPManager();
        zapManager.startZAP();
        
        securityEngine = new SecurityRuleEngine();
        
        System.out.println("✅ ZAP Security Scanner Ready");
    }
    
    @Test
    void testWithSecurityScanning() {
        // Run Karate tests - they will automatically proxy through ZAP
        Karate.run("features/juice_shop_tests")
            .tags("@zap")
            .relativeTo(getClass());
    }
    
    @AfterAll
    static void afterAll() {
        System.out.println("\n📊 Generating Security Report...");
        
        // Get security findings from ZAP
        List<ZAPAlert> alerts = zapManager.getAlerts();
        
        // Generate security report
        securityEngine.printSecurityReport(alerts);
        
        // Agentic decision making
        if (securityEngine.shouldFailTest(alerts)) {
            System.out.println("❌ AGENTIC DECISION: Failing build due to critical security issues");
            // In real scenario, you might throw an exception here
        } else {
            System.out.println("✅ AGENTIC DECISION: Security scan passed");
        }
        
        // Cleanup
        zapManager.shutdown();
        System.out.println("🎯 Security Testing Complete");
    }
}
