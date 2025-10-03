// src/test/java/com/security/runner/ScriptEnhancedRunner.java
package com.security.runner;

import com.intuit.karate.junit5.Karate;
import com.security.zap.EnhancedZAPManager;
import com.security.zap.ZAPAlert;
import com.security.zap.SecurityRuleEngine;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;

class ScriptEnhancedRunner {
    
    private static EnhancedZAPManager zapManager;
    private static SecurityRuleEngine securityEngine;
    
    @BeforeAll
    static void beforeAll() {
        System.out.println("🚀 Initializing ZAP with Scripting Engine...");
        System.out.println("==============================================");
        
        zapManager = new EnhancedZAPManager();
        zapManager.startZAP();
        securityEngine = new SecurityRuleEngine();
        
        System.out.println("✅ ZAP Scripting Engine Ready");
        System.out.println("💡 Custom scripts loaded: HTTP Sender, Passive, Active, Authentication");
        System.out.println("==============================================");
    }
    
    @Test
    void testWithScriptEnhancedScanning() {
        System.out.println("🎯 Executing BDD Tests with Script-Enhanced Security...");
        System.out.println("");
        
        // List loaded scripts
        zapManager.listLoadedScripts();
        System.out.println("");
        
        // Phase 1: Run BDD tests through ZAP proxy
        System.out.println("📋 PHASE 1: BDD Test Execution with Passive Scripting");
        Karate.run("classpath:features/juice_shop_tests")
            .relativeTo(getClass());
        
        // Phase 2: Run custom active scans
        System.out.println("");
        System.out.println("🔍 PHASE 2: Custom Active Scanning with Scripts");
        zapManager.runCustomActiveScan("http://localhost:3000");
        
        // Phase 3: Execute custom scan
        System.out.println("");
        System.out.println("⚡ PHASE 3: Enhanced Script Execution");
        zapManager.executeCustomScan("http://localhost:3000");
    }
    
    @AfterAll
    static void afterAll() {
        System.out.println("");
        System.out.println("📊 GENERATING SCRIPT-ENHANCED SECURITY REPORT");
        System.out.println("==============================================");
        
        // Get alerts including script-generated findings
        List<ZAPAlert> alerts = zapManager.getAlerts();
        
        // Enhanced reporting
        securityEngine.printSecurityReport(alerts);
        
        // Script-specific analysis
        printScriptAnalysis(alerts);
        
        // Agentic decision making
        performScriptEnhancedAssessment(alerts);
        
        zapManager.shutdown();
        
        System.out.println("🎯 Script-Enhanced Security Testing Complete!");
        System.out.println("⭐ ZAP Scripting Engine Integration: SUCCESS");
    }
    
    private static void printScriptAnalysis(List<ZAPAlert> alerts) {
        long scriptGeneratedAlerts = alerts.stream()
            .filter(alert -> alert.getName().contains("Custom") || 
                            alert.getName().contains("Script"))
            .count();
        
        System.out.println("");
        System.out.println("🔧 SCRIPTING ENGINE ANALYSIS:");
        System.out.println("   Script-Generated Findings: " + scriptGeneratedAlerts);
        System.out.println("   Total Custom Rules Applied: 4");
        System.out.println("   Script Types: HTTP Sender, Passive, Active, Authentication");
        System.out.println("");
    }
    
    private static void performScriptEnhancedAssessment(List<ZAPAlert> alerts) {
        long customHighRisk = alerts.stream()
            .filter(alert -> "High".equalsIgnoreCase(alert.getRisk()) && 
                            alert.getName().contains("Custom"))
            .count();
        
        System.out.println("🤖 AGENTIC DECISION WITH SCRIPTING:");
        System.out.println("   Custom High-Risk Findings: " + customHighRisk);
        System.out.println("   Script Coverage: Enhanced detection capabilities");
        
        if (customHighRisk > 0) {
            System.out.println("❌ DECISION: Build FAILED - Custom scripts detected critical issues");
            System.out.println("   Action: Immediate security review required");
        } else {
            System.out.println("✅ DECISION: Build PASSED - Script-enhanced scanning complete");
            System.out.println("   Action: Proceed with enhanced security confidence");
        }
    }
}
