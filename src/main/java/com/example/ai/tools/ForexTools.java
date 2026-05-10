
package com.example.ai.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
public class ForexTools {

    @Tool(description = "Convert USD to INR")
    public String convertCurrency(double amount) {

        double rate = 83.5;

        return "Converted Amount in INR: " + (amount * rate);
    }
}
