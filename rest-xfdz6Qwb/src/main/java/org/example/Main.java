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
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://36.50.135.242:2230/api/rest/method?studentCode=B22DCCN451&qCode=xfdz6Qwb"))
                .GET()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        JSONObject json = new JSONObject(response.body());
        String requestId = json.getString("requestId");
        System.out.println(json);
        JSONObject answer = new JSONObject();
        answer.put("status","ACTIVE");
        answer.put("activatedBy","B22DCCN451");
        JSONObject body = new JSONObject();
        body.put("answer",answer);
        body.put("studentCode","B22DCCN451");
        body.put("qCode","xfdz6Qwb");
        HttpRequest request1 = HttpRequest.newBuilder()
                .uri(URI.create("http://36.50.135.242:2230/api/rest/method/" + requestId))
                .header("Content-Type","application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(String.valueOf(body)))
                .build();
        HttpResponse<String> response1 =  client.send(request1, HttpResponse.BodyHandlers.ofString());
        System.out.println(response1.body());
    }
}
