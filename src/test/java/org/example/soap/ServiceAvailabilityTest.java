package org.example.soap;

import org.junit.jupiter.api.Test;
import java.net.HttpURLConnection;
import java.net.URL;

public class ServiceAvailabilityTest {

    @Test
    void testServiceAvailability() {
        try {
            URL url = new URL("http://www.dneonline.com/calculator.asmx");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);
            
            int responseCode = connection.getResponseCode();
            System.out.println("Service response code: " + responseCode);
            
            if (responseCode == 200) {
                System.out.println("✓ Service is available");
            } else {
                System.out.println("✗ Service returned error: " + responseCode);
            }
            
            connection.disconnect();
        } catch (Exception e) {
            System.out.println("✗ Cannot connect to service: " + e.getMessage());
            e.printStackTrace();
        }
    }
}