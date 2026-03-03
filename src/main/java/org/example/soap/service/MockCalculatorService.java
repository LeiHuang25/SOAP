
package org.example.soap.service;

import org.springframework.stereotype.Service;
import org.example.soap.client.CalculatorClient;

@Service
public class MockCalculatorService extends CalculatorClient {

    @Override
    public int add(int a, int b) {
        System.out.println(" Mock Service: Adding " + a + " + " + b);
        return a + b;
    }

    @Override
    public int subtract(int a, int b) {
        System.out.println(" Mock Service: Subtracting " + a + " - " + b);
        return a - b;
    }

    @Override
    public int multiply(int a, int b) {
        System.out.println(" Mock Service: Multiplying " + a + " × " + b);
        return a * b;
    }

    @Override
    public int divide(int a, int b) {
        System.out.println(" Mock Service: Dividing " + a + " ÷ " + b);
        if (b == 0) throw new ArithmeticException("Division by zero");
        return a / b;
    }
}