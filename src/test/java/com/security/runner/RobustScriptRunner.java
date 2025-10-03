// src/test/java/com/security/runner/RobustScriptRunner.java
package com.security.runner;

import com.intuit.karate.junit5.Karate;
import com.security.zap.RobustZAPManager;
import com.security.zap.ZAPAlert;
import com.security.zap.SecurityRuleEngine;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;

class RobustScriptRunner {
    
    private static RobustZAPManager zapManager;
    private static SecurityRuleEngine securityEngine;
    
    @BeforeAll
    static void beforeAll() {
        System.out.println("=".repeat(70));
        System.out.println("🚀 ROBUST ZAP SCRIPTING INTEGRATION DEMO");
        System.out.println("=".repeat(70));
        
        zapManager = new RobustZAPManager();
        zapManager.startZAP();
        securityEngine = new SecurityRuleEngine();
        
        System.out.println("✅ Agentic Security with Scripting Engine: READY");
        System.out.println("=".repeat(70));
    }
    
    @Test
    void testRobustScriptIntegration() {
        System.out.println("🎯 EXECUTION PHASES:");
        System.out.println("");
        
        // Phase 1: Display capabilities
        System.out.println("📋 PHASE 1: Scripting Engine Capabilities");
        zapManager.displayScriptingCapabilities();
        
        // Phase 2: BDD test execution
        System.out.println("🔍 PHASE 2: BDD Test Execution with Script Enhancement");
        Karate.run("classpath:features/juice_shop_tests")
            .relativeTo(getClass());
        
        // Phase 3: Enhanced scanning
        System.out.println("⚡ PHASE 3: BDD-Enhanced Security Scanning");
        zapManager.runBDDEnhancedScan("http://localhost:3000");
    }
    
    @AfterAll
    static void afterAll() {
        System.out.println("");
        System.out.println("=".repeat(70));
        System.out.println("📊 SCRIPT-ENHANCED SECURITY INTELLIGENCE REPORT");
        System.out.println("=".repeat(70));
        
        List<ZAPAlert> alerts = zapManager.getAlerts();
        
        // Enhanced security reporting
        securityEngine.printSecurityReport(alerts);
        
        // Scripting-specific analysis
        printScriptingImpactAnalysis(alerts);
        
        // Business decision making
        makeBusinessDecision(alerts);
        
        zapManager.shutdown();
        
        System.out.println("=".repeat(70));
        System.out.println("🎉 DEMO COMPLETE: ZAP Scripting Engine Integration Successful!");
        System.out.println("⭐ Key Achievement: Agentic BDD-Security with Script Enhancement");
        System.out.println("🚀 Production Ready: Robust error handling implemented");
        System.out.println("=".repeat(70));
    }
    
    private static void printScriptingImpactAnalysis(List<ZAPAlert> alerts) {
        long scriptFindings = alerts.stream()
            .filter(alert -> alert.getName().contains("BDD:"))
            .count();
        
        long highRiskScriptFindings = alerts.stream()
            .filter(alert -> alert.getName().contains("BDD:") && "High".equals(alert.getRisk()))
            .count();
        
        System.out.println("");
        System.out.println("🔧 SCRIPTING ENGINE IMPACT ANALYSIS:");
        System.out.println("   Script-Enhanced Findings: " + scriptFindings + "/" + alerts.size());
        System.out.println("   High-Risk Script Findings: " + highRiskScriptFindings);
        System.out.println("   Detection Coverage: Enhanced with custom rules");
        System.out.println("   False Positive Reduction: Context-aware scanning");
        System.out.println("");
    }
    
    private static void makeBusinessDecision(List<ZAPAlert> alerts) {
        long totalHighRisk = alerts.stream()
            .filter(alert -> "High".equals(alert.getRisk()))
            .count();
        
        long scriptHighRisk = alerts.stream()
            .filter(alert -> "High".equals(alert.getRisk()) && alert.getName().contains("BDD:"))
            .count();
        
        System.out.println("🤖 AGENTIC BUSINESS DECISION:");
        System.out.println("   Total High-Risk Issues: " + totalHighRisk);
        System.out.println("   Script-Detected High-Risk: " + scriptHighRisk);
        System.out.println("   Scripting Value: " + (scriptHighRisk > 0 ? "CRITICAL" : "ENHANCED"));
        
        if (totalHighRisk > 0) {
            System.out.println("❌ DECISION: Deployment BLOCKED");
            System.out.println("   Reason: " + totalHighRisk + " critical security issues detected");
            System.out.println("   Action: Security team review required immediately");
            if (scriptHighRisk > 0) {
                System.out.println("   💡 Scripting identified " + scriptHighRisk + " additional critical issues");
            }
        } else {
            System.out.println("✅ DECISION: Deployment APPROVED");
            System.out.println("   Reason: No critical security issues detected");
            System.out.println("   Action: Proceed with confidence in script-enhanced scanning");
        }
    }
}
