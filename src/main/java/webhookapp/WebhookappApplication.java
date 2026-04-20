package webhookapp;

import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.*;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;
import java.util.*;

@SpringBootApplication
public class WebhookappApplication {

    public static void main(String[] args) {
        SpringApplication.run(WebhookappApplication.class, args);
    }

    @Bean
    CommandLineRunner run() {
        return args -> {

            RestTemplate restTemplate = new RestTemplate();

            // STEP 1: First API
            String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

            Map<String, String> body = new HashMap<>();
            body.put("name", "Aman");
            body.put("regNo", "ADT23SOCB0112");
            body.put("email", "amaninamdar7775@email.com");

            ResponseEntity<Map> response =
                    restTemplate.postForEntity(url, body, Map.class);

            System.out.println("First API Response: " + response.getBody());

            // STEP 2: Extract webhook & token
            Map res = response.getBody();
            String webhook = (String) res.get("webhook");
            String token = (String) res.get("accessToken");

            // STEP 3: YOUR SQL QUERY (for EVEN → Question 2)
            String finalQuery = "SELECT * FROM table_name;"; // ⚠️ replace later

            // STEP 4: Send second API
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", token);
            headers.setContentType(MediaType.APPLICATION_JSON);

            Map<String, String> finalBody = new HashMap<>();
            finalBody.put("finalQuery", finalQuery);

            HttpEntity<Map<String, String>> request =
                    new HttpEntity<>(finalBody, headers);

            ResponseEntity<String> finalResponse =
                    restTemplate.postForEntity(webhook, request, String.class);

            System.out.println("Final API Response: " + finalResponse.getBody());
        };
    }
}