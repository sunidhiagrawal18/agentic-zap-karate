package com.security.runner;

import com.intuit.karate.junit5.Karate;
import com.security.zap.MockZAPManager;
import com.security.zap.ZAPAlert;
import com.security.zap.SecurityRuleEngine;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;

class DemoSecurityRunner {
    
    private static MockZAPManager zapManager;
    private static SecurityRuleEngine securityEngine;
    
    @BeforeAll
    static void beforeAll() {
        System.out.println("🚀 Initializing Agentic Security Testing (Demo Mode)...");
        zapManager = new MockZAPManager();
        zapManager.startZAP();
        securityEngine = new SecurityRuleEngine();
        System.out.println("✅ Security Scanner Ready - Running in DEMO mode");
    }
    
    @Test
    void testWithSecurityScanning() {
        System.out.println("📋 Executing BDD Tests with Security Scanning...");
        Karate.run("classpath:features/juice_shop_tests")
            .relativeTo(getClass());
    }
    
    @AfterAll
    static void afterAll() {
        System.out.println("\n📊 Generating Security Report...");
        List<ZAPAlert> alerts = zapManager.getAlerts();
        securityEngine.printSecurityReport(alerts);
        
        if (securityEngine.shouldFailTest(alerts)) {
            System.out.println("❌ AGENTIC DECISION: Would fail build in real scenario");
        } else {
            System.out.println("✅ AGENTIC DECISION: Security scan passed");
        }
        
        zapManager.shutdown();
        System.out.println("🎯 Demo Complete - Agentic workflow demonstrated!");
    }
}
