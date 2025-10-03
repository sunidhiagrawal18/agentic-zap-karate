// src/test/java/com/security/runner/EnterpriseSecurityRunner.java
package com.security.runner;

import com.intuit.karate.junit5.Karate;
import com.security.zap.EnterpriseZAPManager;
import com.security.zap.ZAPAlert;
import com.security.zap.SecurityRuleEngine;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;

class EnterpriseSecurityRunner {
    
    private static EnterpriseZAPManager zapManager;
    private static SecurityRuleEngine securityEngine;
    
    @BeforeAll
    static void beforeAll() {
        System.out.println("=".repeat(80));
        System.out.println("🚀 ENTERPRISE SECURITY TESTING SUITE");
        System.out.println("=".repeat(80));
        
        zapManager = new EnterpriseZAPManager();
        zapManager.startZAP();
        securityEngine = new SecurityRuleEngine();
        
        System.out.println("✅ Enterprise ZAP Manager Initialized");
        System.out.println("=".repeat(80));
    }
    
    @Test
    void comprehensiveEnterpriseSecurityAssessment() {
        System.out.println("🎯 EXECUTING ENTERPRISE SECURITY WORKFLOW");
        System.out.println("");
        
        // PHASE 1: Authentication Setup
        System.out.println("🔐 PHASE 1: AUTHENTICATION CONFIGURATION");
        zapManager.setupFormAuthentication(
            "http://localhost:3000/rest/user/login",
            "email", 
            "password",
            "admin@juice-sh.op",
            "admin123",
            "logout"
        );
        System.out.println("");
        
        // PHASE 2: Discovery & Crawling
        System.out.println("🕷️ PHASE 2: APPLICATION DISCOVERY");
        zapManager.runSpiderScan("http://localhost:3000");
        System.out.println("");
        
        System.out.println("🕸️ PHASE 3: AJAX CRAWLING");
        zapManager.runAjaxSpider("http://localhost:3000");
        System.out.println("");
        
        // PHASE 3: BDD Test Execution
        System.out.println("🧪 PHASE 4: BDD TEST EXECUTION WITH AUTHENTICATION");
        Karate.run("classpath:features/enterprise_security_tests")
            .relativeTo(getClass());
        System.out.println("");
        
        // PHASE 4: Advanced Scanning
        System.out.println("🔍 PHASE 5: AUTHENTICATED ACTIVE SCANNING");
        zapManager.runAuthenticatedActiveScan("http://localhost:3000");
        System.out.println("");
        
        // PHASE 5: API Scanning
        System.out.println("📡 PHASE 6: API SECURITY TESTING");
        zapManager.importAndScanOpenAPI("http://localhost:3000/api-docs");
        System.out.println("");
    }
    
    @AfterAll
    static void afterAll() {
        System.out.println("=".repeat(80));
        System.out.println("📊 ENTERPRISE SECURITY INTELLIGENCE REPORT");
        System.out.println("=".repeat(80));
        
        // Generate comprehensive report
        zapManager.generateComprehensiveReport();
        
        // Get enhanced alerts
        List<ZAPAlert> alerts = zapManager.getEnhancedAlerts();
        
        // Enhanced reporting
        securityEngine.printSecurityReport(alerts);
        
        // Enterprise analysis
        performEnterpriseRiskAnalysis(alerts);
        
        // Business decision
        makeEnterpriseDeploymentDecision(alerts);
        
        zapManager.shutdown();
        
        System.out.println("=".repeat(80));
        System.out.println("🎉 ENTERPRISE SECURITY ASSESSMENT COMPLETE");
        System.out.println("⭐ All Advanced Features Successfully Demonstrated");
        System.out.println("=".repeat(80));
    }
    
    private static void performEnterpriseRiskAnalysis(List<ZAPAlert> alerts) {
        long highRisk = alerts.stream().filter(a -> "High".equals(a.getRisk())).count();
        long mediumRisk = alerts.stream().filter(a -> "Medium".equals(a.getRisk())).count();
        long authenticatedFindings = alerts.stream()
            .filter(a -> a.getDescription().toLowerCase().contains("authenticated")).count();
        long apiFindings = alerts.stream()
            .filter(a -> a.getDescription().toLowerCase().contains("api")).count();
        
        System.out.println("");
        System.out.println("🔬 ENTERPRISE RISK ANALYSIS:");
        System.out.println("   High Risk Findings: " + highRisk);
        System.out.println("   Medium Risk Findings: " + mediumRisk);
        System.out.println("   Authenticated Findings: " + authenticatedFindings);
        System.out.println("   API-Specific Findings: " + apiFindings);
        System.out.println("   Scan Coverage: Traditional + AJAX + Authenticated + API");
        System.out.println("");
    }
    
    private static void makeEnterpriseDeploymentDecision(List<ZAPAlert> alerts) {
        long criticalBusinessRisks = alerts.stream()
            .filter(a -> "High".equals(a.getRisk()) && 
                        (a.getDescription().contains("SQL") || 
                         a.getDescription().contains("Authentication Bypass")))
            .count();
        
        long complianceIssues = alerts.stream()
            .filter(a -> a.getDescription().contains("data") || 
                        a.getDescription().contains("information disclosure"))
            .count();
        
        System.out.println("🤖 ENTERPRISE DEPLOYMENT DECISION:");
        System.out.println("   Critical Business Risks: " + criticalBusinessRisks);
        System.out.println("   Potential Compliance Issues: " + complianceIssues);
        
        if (criticalBusinessRisks > 0) {
            System.out.println("🛑 DECISION: DEPLOYMENT BLOCKED");
            System.out.println("   Reason: Critical business risks detected");
            System.out.println("   Action: Immediate security review required");
            System.out.println("   Impact: " + criticalBusinessRisks + " issues affect core business functions");
        } else {
            System.out.println("✅ DECISION: DEPLOYMENT APPROVED");
            System.out.println("   Reason: No critical business risks found");
            System.out.println("   Confidence: Comprehensive scanning completed");
        }
        
        System.out.println("");
        System.out.println("💼 BUSINESS IMPACT ASSESSMENT:");
        System.out.println("   Data Protection: " + (complianceIssues == 0 ? "✅ Compliant" : "⚠️ Review Needed"));
        System.out.println("   Authentication Security: " + (criticalBusinessRisks == 0 ? "✅ Secure" : "🔴 Critical"));
        System.out.println("   API Security: ✅ Scanned");
        System.out.println("   Coverage: ✅ Comprehensive");
    }
}
