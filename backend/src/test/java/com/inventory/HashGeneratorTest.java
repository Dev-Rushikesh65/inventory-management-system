package com.inventory;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class HashGeneratorTest {
    @Test
    public void generateHashes() {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        System.out.println("ADMIN_HASH: " + encoder.encode("admin123"));
        System.out.println("STAFF_HASH: " + encoder.encode("staff123"));
    }
}
