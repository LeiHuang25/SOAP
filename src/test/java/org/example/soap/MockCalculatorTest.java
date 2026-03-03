
package org.example.soap;

import org.example.soap.client.CalculatorClient;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class MockCalculatorTest {

    @Autowired
    private CalculatorClient calculatorClient;

    @Test
    void testMockCalculator() {
        System.out.println("=== TESTING MOCK CALCULATOR SERVICE ===");
        
        // Test basic operations
        assertEquals(15, calculatorClient.add(10, 5));
        assertEquals(5, calculatorClient.subtract(10, 5));
        assertEquals(50, calculatorClient.multiply(10, 5));
        assertEquals(2, calculatorClient.divide(10, 5));
        
        // Test edge cases
        assertEquals(0, calculatorClient.add(0, 0));
        assertEquals(-5, calculatorClient.subtract(5, 10));
        
        System.out.println(" All mock calculator tests passed!");
    }

    @Test
    void testCalculatorController() {
        System.out.println("=== TESTING CALCULATOR CONTROLLER WITH MOCK SERVICE ===");
        
        
        System.out.println(" Calculator controller should work with mock service");
    }
}