package com.security.runner;

import com.intuit.karate.junit5.Karate;
import org.junit.jupiter.api.Test;

class VerifySetupRunner {
    
    @Test
    void testBasicConnectivity() {
        System.out.println("🧪 Testing basic connectivity...");
        Karate.run("classpath:features/verify_setup")
            .relativeTo(getClass());
    }
}
