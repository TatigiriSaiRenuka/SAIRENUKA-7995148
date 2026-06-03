// Exercise 36: HTTP Client API (Java 11+)
// Objective: Make HTTP requests from Java.

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class HTTPClientDemo {
    public static void main(String[] args) throws Exception {
        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();

        // Fetch public GitHub API (no auth needed)
        String url = "https://api.github.com/repos/openjdk/jdk";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Accept", "application/vnd.github.v3+json")
                .header("User-Agent", "Java-HTTPClient-Demo")
                .GET()
                .build();

        System.out.println("Sending GET request to: " + url);

        HttpResponse<String> response = client.send(request,
                HttpResponse.BodyHandlers.ofString());

        System.out.println("\nStatus code: " + response.statusCode());
        System.out.println("Response body (first 500 chars):");
        String body = response.body();
        System.out.println(body.substring(0, Math.min(500, body.length())));
        System.out.println("...(truncated)");
    }
}
