package org.example.soap.client;

import org.springframework.ws.client.core.support.WebServiceGatewaySupport;
import org.springframework.ws.soap.client.core.SoapActionCallback;
import org.springframework.ws.client.WebServiceIOException;
import org.example.soap.calculator.*;


public class CalculatorClient extends WebServiceGatewaySupport {

    private static final String SOAP_ACTION = "http://tempuri.org/";
    private static final int MAX_RETRIES = 3;

    public int add(int a, int b) {
        return executeWithRetry(() -> {
            Add request = new Add();
            request.setIntA(a);
            request.setIntB(b);
            
            AddResponse response = (AddResponse) getWebServiceTemplate()
                .marshalSendAndReceive(request, 
                    new SoapActionCallback(SOAP_ACTION + "Add"));
            return response.getAddResult();
        }, "Add");
    }

    public int subtract(int a, int b) {
        return executeWithRetry(() -> {
            Subtract request = new Subtract();
            request.setIntA(a);
            request.setIntB(b);
            
            SubtractResponse response = (SubtractResponse) getWebServiceTemplate()
                .marshalSendAndReceive(request, 
                    new SoapActionCallback(SOAP_ACTION + "Subtract"));
            return response.getSubtractResult();
        }, "Subtract");
    }

    public int multiply(int a, int b) {
        return executeWithRetry(() -> {
            Multiply request = new Multiply();
            request.setIntA(a);
            request.setIntB(b);
            
            MultiplyResponse response = (MultiplyResponse) getWebServiceTemplate()
                .marshalSendAndReceive(request, 
                    new SoapActionCallback(SOAP_ACTION + "Multiply"));
            return response.getMultiplyResult();
        }, "Multiply");
    }

    public int divide(int a, int b) {
        return executeWithRetry(() -> {
            Divide request = new Divide();
            request.setIntA(a);
            request.setIntB(b);
            
            DivideResponse response = (DivideResponse) getWebServiceTemplate()
                .marshalSendAndReceive(request, 
                    new SoapActionCallback(SOAP_ACTION + "Divide"));
            return response.getDivideResult();
        }, "Divide");
    }

    private int executeWithRetry(CalculatorOperation operation, String operationName) {
        for (int attempt = 1; attempt <= MAX_RETRIES; attempt++) {
            try {
                return operation.execute();
            } catch (WebServiceIOException e) {
                System.out.println("Attempt " + attempt + " failed for " + operationName + ": " + e.getMessage());
                if (attempt == MAX_RETRIES) {
                    throw new RuntimeException("Failed to execute " + operationName + " after " + MAX_RETRIES + " attempts", e);
                }
                // ressayer 
                try {
                    Thread.sleep(1000 * attempt);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    throw new RuntimeException("Operation interrupted", ie);
                }
            }
        }
        throw new RuntimeException("Unexpected error in executeWithRetry");
    }

    @FunctionalInterface
    private interface CalculatorOperation {
        int execute();
    }
}