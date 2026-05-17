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
        String qCode = "N6ikEXXg";
        String url = "http://36.50.135.242:2230/api/rest/data?studentCode=B22DCCN451&qCode=N6ikEXXg";
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        JSONObject json = new JSONObject(response.body());
        String requestId = json.getString("requestId");
        System.out.println(requestId);
        String url1 = "http://36.50.135.242:2230/api/rest/method/" + requestId;
        JSONObject msg = new JSONObject();
        JSONObject answer = new JSONObject();
        answer.put("status","done");
        msg.put("studentCode",studentCode);
        msg.put("qCode",qCode);
        msg.put("answer",answer);
        HttpRequest request1 = HttpRequest.newBuilder()
                .uri(URI.create(url1))
                .header("Content-Type","application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(msg.toString()))
                .build();
        client.send(request1, HttpResponse.BodyHandlers.ofString());
    }
}

