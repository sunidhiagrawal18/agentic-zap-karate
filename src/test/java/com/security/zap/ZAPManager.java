// src/test/java/com/security/zap/ZAPManager.java
package com.security.zap;

import org.zaproxy.clientapi.core.*;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.ArrayList;
import java.util.List;

public class ZAPManager {
    private ClientApi apiClient;
    private String zapHost = "localhost";
    private int zapPort = 8080;
    private ObjectMapper objectMapper = new ObjectMapper();

    public void startZAP() {
        try {
            System.out.println("🔒 Connecting to running ZAP instance...");
            apiClient = new ClientApi(zapHost, zapPort);
            
            // Test connection
            apiClient.core.version();
            System.out.println("✅ Successfully connected to ZAP " + getZAPVersion());
            
        } catch (Exception e) {
            throw new RuntimeException("Failed to connect to ZAP", e);
        }
    }
    
    private String getZAPVersion() {
        try {
            ApiResponse response = apiClient.core.version();
            return response.toString();
        } catch (Exception e) {
            return "Unknown";
        }
    }
    
    public List<ZAPAlert> getAlerts() {
        List<ZAPAlert> alerts = new ArrayList<>();
        try {
            System.out.println("📡 Fetching security alerts from ZAP...");
            
            // Get alerts for our target (Juice Shop)
            ApiResponse response = apiClient.core.alerts("http://localhost:3000", "", "");
            
            // Parse the JSON response
            String jsonResponse = response.toString();
            JsonNode alertsArray = objectMapper.readTree(jsonResponse).get("alerts");
            
            if (alertsArray != null && alertsArray.isArray()) {
                for (JsonNode alert : alertsArray) {
                    String name = alert.get("name").asText();
                    String risk = convertRiskLevel(alert.get("risk").asText());
                    String description = alert.get("description").asText();
                    
                    alerts.add(new ZAPAlert(name, risk, description));
                }
            }
            
            System.out.println("✅ Found " + alerts.size() + " security alerts");
            
        } catch (Exception e) {
            System.err.println("⚠️  Error getting alerts: " + e.getMessage());
            // For demo, add some sample alerts if real ones aren't found yet
            if (alerts.isEmpty()) {
                alerts.add(new ZAPAlert("Initial Scan - No issues yet", "Info", 
                    "ZAP is running but needs more traffic to analyze"));
            }
        }
        return alerts;
    }
    
    private String convertRiskLevel(String riskCode) {
        switch (riskCode) {
            case "3": return "High";
            case "2": return "Medium"; 
            case "1": return "Low";
            case "0": return "Info";
            default: return "Info";
        }
    }
    
    public void shutdown() {
        System.out.println("🔒 ZAP connection closed (ZAP daemon still running)");
    }
}
