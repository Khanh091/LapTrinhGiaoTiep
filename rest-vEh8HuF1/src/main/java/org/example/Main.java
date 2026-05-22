package org.example;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HexFormat;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() throws IOException, InterruptedException {
        String studentCode = "B22DCCN451";
        String qCode = "vEh8HuF1";
        HttpClient client = HttpClient.newHttpClient();
        String url = "http://36.50.135.242:2230/api/rest/object?studentCode=B22DCCN451&qCode=vEh8HuF1";
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        JSONObject json = new JSONObject(response.body());
        System.out.println(json);
        String requestId = json.getString("requestId");
        JSONObject data = json.getJSONObject("data");
        int maxEtaDays = data.getInt("maxEtaDays");
        double weightKg = data.getDouble("weightKg");
        JSONArray arr = data.getJSONArray("quotes");
        System.out.println(arr);
        JSONObject answer = new JSONObject();
        int[] check = new int [arr.length()];
        int k=0;
        for(Object x : arr){
            JSONObject item = (JSONObject) x;
            int test = item.getInt("etaDays");
            if (test <=maxEtaDays) check[k++]=1;
        }
        k=0;
        double min = 100000000000000000.0;
        for(Object x : arr){
            JSONObject item = (JSONObject) x;
            double totalFee = item.getDouble("baseFee") + weightKg*item.getDouble("perKgFee");
            if (totalFee <= min&&check[k++]==1){
                min = totalFee;
            }
        }
        k=0;
        for(Object x : arr){
            JSONObject item = (JSONObject) x;
            double totalFee = item.getDouble("baseFee") + weightKg*item.getDouble("perKgFee");
            if (totalFee==min&&check[k++]==1){
                answer.put("carrier",item.getString("carrier"));
                totalFee = Math.round(totalFee*100.0) / 100.0;
                answer.put("totalFee",totalFee);
                answer.put("etaDays",item.getDouble("etaDays"));
            }
        }
        JSONObject msg = new JSONObject();
        msg.put("studentCode",studentCode);
        msg.put("qCode",qCode);
        msg .put("requestId",requestId);
        msg.put("answer",answer);
        System.out.println(answer);
        HttpRequest request1 = HttpRequest.newBuilder()
                .uri(URI.create("http://36.50.135.242:2230/api/rest/object/submit"))
                .headers("Content-Type","application/json")
                .POST(HttpRequest.BodyPublishers.ofString(String.valueOf(msg)))
                .build();
        client.send(request1, HttpResponse.BodyHandlers.ofString());

    }
}
