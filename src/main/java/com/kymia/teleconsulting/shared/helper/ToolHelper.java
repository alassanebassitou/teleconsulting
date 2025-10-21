package com.kymia.teleconsulting.shared.helper;

import org.springframework.stereotype.Component;

import java.security.SecureRandom;

@Component
public class ToolHelper {

    public String generateCode() {
        int num = new SecureRandom().nextInt(100000);
        return String.format("%04d", num);
    }
}
