package org.example;

import org.json.JSONObject;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Main {
    static void main() throws IOException, InterruptedException {
        String studentCode = "B22DCCN451";
        String qCode = "LpZXRkCE";
        HttpClient client = HttpClient.newHttpClient();
        String url = "http://36.50.135.242:2230/api/rest/header?studentCode=B22DCCN451&qCode=LpZXRkCE";
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(response.body());
        String header = response.headers()
                .firstValue("X-checksum")
                        .orElse("");
        System.out.println(header);
        JSONObject json = new JSONObject(response.body());
        String requestId = json.getString("requestId");
        JSONObject msg = new JSONObject();
        msg.put("studentCode",studentCode);
        msg.put("qCode",qCode);
        msg.put("requestId",requestId);
        String url1 = "http://36.50.135.242:2230/api/rest/header/submit";
        HttpRequest request1 = HttpRequest.newBuilder()
                .uri(URI.create(url1))
                .header("Content-Type","application/json")
                .headers("X-Checksum",header)
                .POST(HttpRequest.BodyPublishers.ofString(msg.toString()))
                .build();
        client.send(request1, HttpResponse.BodyHandlers.ofString());
    }
}

