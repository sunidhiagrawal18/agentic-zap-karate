package com.security.zap;

import java.util.Arrays;
import java.util.List;

public class MockZAPManager {
    
    public void startZAP() {
        System.out.println("🔒 Mock ZAP Manager Started");
    }
    
    public List<ZAPAlert> getAlerts() {
        // Simulate real findings for demo
        return Arrays.asList(
            new ZAPAlert("X-Content-Type-Options Header Missing", "Medium", 
                "Anti-MIME-Sniffing header not set"),
            new ZAPAlert("Cross-Domain JavaScript Source File Inclusion", "Low", 
                "Found external JavaScript references"),
            new ZAPAlert("Cookie Without Secure Flag", "Medium", 
                "Authentication cookie missing secure flag")
        );
    }
    
    public void shutdown() {
        System.out.println("🔒 Mock ZAP Manager Stopped");
    }
}
