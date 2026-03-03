package org.example.soap.controller;

import org.springframework.web.bind.annotation.*;
import org.example.soap.client.CalculatorClient;

@RestController
@RequestMapping("/api/calculator")
public class CalculatorController {

    private final CalculatorClient calculatorClient;

    public CalculatorController(CalculatorClient calculatorClient) {
        this.calculatorClient = calculatorClient;
    }

    @GetMapping("/add")
    public String add(@RequestParam int a, @RequestParam int b) {
        int result = calculatorClient.add(a, b);
        return "%d + %d = %d".formatted(a, b, result);
    }

    @GetMapping("/subtract")
    public String subtract(@RequestParam int a, @RequestParam int b) {
        int result = calculatorClient.subtract(a, b);
        return "%d - %d = %d".formatted(a, b, result);
    }

    @GetMapping("/multiply")
    public String multiply(@RequestParam int a, @RequestParam int b) {
        int result = calculatorClient.multiply(a, b);
        return "%d × %d = %d".formatted(a, b, result);
    }

    @GetMapping("/divide")
    public String divide(@RequestParam int a, @RequestParam int b) {
        try {
            int result = calculatorClient.divide(a, b);
            return "%d ÷ %d = %d".formatted(a, b, result);
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}