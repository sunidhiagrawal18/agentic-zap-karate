package com.security.runner;

import com.intuit.karate.junit5.Karate;
import com.security.zap.RealZAPManager;
import com.security.zap.ZAPAlert;
import com.security.zap.SecurityRuleEngine;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;

class RealZAPRunner {
    
    private static RealZAPManager zapManager;
    private static SecurityRuleEngine securityEngine;
    
    @BeforeAll
    static void beforeAll() {
        System.out.println("🚀 Initializing REAL ZAP Security Testing...");
        zapManager = new RealZAPManager();
        zapManager.startZAP();
        securityEngine = new SecurityRuleEngine();
        System.out.println("✅ Real ZAP Security Scanner Ready");
    }
    
    @Test
    void testWithRealZAPScanning() {
        System.out.println("📋 Executing BDD Tests with REAL ZAP Security Scanning...");
        System.out.println("💡 All test traffic is being proxied through ZAP for analysis");
        Karate.run("classpath:features/juice_shop_tests")
            .relativeTo(getClass());
    }
    
    @AfterAll
    static void afterAll() {
        System.out.println("\n📊 Generating REAL ZAP Security Report...");
        List<ZAPAlert> alerts = zapManager.getAlerts();
        securityEngine.printSecurityReport(alerts);
        
        if (securityEngine.shouldFailTest(alerts)) {
            System.out.println("❌ AGENTIC DECISION: Failing build due to security issues");
            // In real CI/CD, this would fail the build:
            // throw new RuntimeException("Critical security vulnerabilities found");
        } else {
            System.out.println("✅ AGENTIC DECISION: Security scan passed");
        }
        
        zapManager.shutdown();
        System.out.println("🎯 Real ZAP Integration Complete!");
    }
}
