package org.example;


import org.json.JSONObject;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Main {
    static void main() throws IOException, InterruptedException {
        String qCode = "xtrYhDak";
        String studentCode = "B22DCCN451";
        HttpClient client = HttpClient.newHttpClient();
        String url = "http://36.50.135.242:2230/api/rest/object" + "?studentCode=" + studentCode + "&qCode=" +qCode;
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(response.body());
        JSONObject json = new JSONObject(response.body());
        String requestId = json.getString("requestId");
        JSONObject data = json.getJSONObject("data");
        System.out.println(data);
        double price = data.getDouble("price");
        double taxRate = data.getDouble("taxRate");
        double discount = data.getDouble("discount");
        double finalPrice = price * (1 + taxRate / 100) * (1 - discount / 100);
        JSONObject answer = data;
        answer.put("finalPrice",finalPrice);
        JSONObject msg = new JSONObject();
        msg.put("studentCode",studentCode);
        msg.put("qCode",qCode);
        msg.put("requestId",requestId);
        msg.put("answer",answer);
        String url1 = "http://36.50.135.242:2230/api/rest/object/submit";
        HttpRequest request1 = HttpRequest.newBuilder()
                .uri(URI.create(url1))
                .header("Content-Type","application/json")
                .POST(HttpRequest.BodyPublishers.ofString(msg.toString()))
                .build();
        client.send(request1, HttpResponse.BodyHandlers.ofString());
    }
}

