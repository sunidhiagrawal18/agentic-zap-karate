package com.security.zap;

public class ZAPAlert {
    private String name;
    private String risk;
    private String description;
    
    public ZAPAlert(String name, String risk, String description) {
        this.name = name;
        this.risk = risk;
        this.description = description;
    }
    
    public String getName() { return name; }
    public String getRisk() { return risk; }
    public String getDescription() { return description; }
    
    @Override
    public String toString() {
        return String.format("[%s] %s: %s", risk, name, description);
    }
}
