package org.example;

import org.json.JSONObject;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() throws IOException, InterruptedException {
        String studentCode = "B22DCCN451";
        String qCode = "VmI7pDbk";
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://36.50.135.242:2230/api/rest/header?studentCode=B22DCCN451&qCode=VmI7pDbk"))
                .GET()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        JSONObject json = new JSONObject(response.body());
        String content = response.headers()
                .firstValue("X-Checksum")
                .orElse("");
        System.out.println(json);
        System.out.println(content);
        String requestId = json.getString("requestId");
        JSONObject body = new JSONObject();
        body.put("studentCode",studentCode);
        body.put("qCode",qCode);
        body.put("requestId",requestId);
        HttpRequest request1 = HttpRequest.newBuilder()
                .uri(URI.create("http://36.50.135.242:2230/api/rest/header/submit"))
                .headers("X-Checksum",content)
                .POST(HttpRequest.BodyPublishers.ofString(String.valueOf(body)))
                .build();
        client.send(request1, HttpResponse.BodyHandlers.ofString());
    }
}
