package org.example;

import org.json.JSONArray;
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
        String qCode = "XrCaoCFU";
        String url = "http://36.50.135.242:2230/api/rest/data?studentCode=B22DCCN451&qCode=XrCaoCFU";
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        JSONObject json = new JSONObject(response.body());
        String requestId = json.getString("requestId");
        JSONArray data = json.getJSONArray("data");
        float captured =0;
        float refunded = 0;
        float netTotal = 0;
        float failedCount =0;
        for(int i =0; i<data.length();i++){
            JSONObject js = data.getJSONObject(i);
            switch (js.getString("status")){
                case "CAPTURED":
                    captured+=js.getFloat("amount");
                    break;
                case "REFUNDED":
                    refunded+=js.getFloat("amount");
                    break;
                case "FAILED":
                    failedCount+=1;
                    break;
            }
        }
        System.out.println(captured);
        JSONObject msg = new JSONObject();
        msg.put("studentCode",studentCode);
        msg.put("qCode",qCode);
        msg.put("requestId",requestId);
        JSONObject answer = new JSONObject();
        answer.put("capturedTotal",captured);
        answer.put("refundedTotal",refunded);
        answer.put("netTotal",captured-refunded);
        answer.put("failedCount",failedCount);
        msg.put("answer",answer);
        String url1 = "http://36.50.135.242:2230/api/rest/data/submit";
        HttpRequest request1 = HttpRequest.newBuilder()
                .uri(URI.create(url1))
                .headers("Content-Type","application/json")
                .POST(HttpRequest.BodyPublishers.ofString(String.valueOf(msg)))
                .build();
        client.send(request1, HttpResponse.BodyHandlers.ofString());
    }
}
