package org.example;

import org.json.JSONArray;
import org.json.JSONObject;

import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static void main() throws IOException, InterruptedException, NoSuchAlgorithmException, InvalidKeyException {
        String student = "B22DCCN451";
        String qCode = "XrCaoCFU";
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://36.50.135.242:2230/api/rest/data?studentCode=B22DCCN451&qCode=XrCaoCFU"))
                .GET()
                .build()
                ;
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        JSONObject json = new JSONObject(response.body());
        String requestId = json.getString("requestId");
        System.out.println(json);
        double amount = 0;
        double refund = 0;
        double net=0;
        int failed = 0;
        JSONArray data = json.getJSONArray("data");
        for(Object item : data){
            item = (JSONObject) item;
            switch(((JSONObject) item).getString("status")){
                case "CAPTURED":
                    amount += ((JSONObject) item).getDouble("amount");
                    break;
                case "REFUNDED":
                    refund += ((JSONObject) item).getDouble("amount");
                    break;
                case "FAILED":
                    failed ++;
                    break;
            }
        }
        net = amount - refund;
        JSONObject answer = new JSONObject();
        answer.put("capturedTotal",amount);
        answer.put("refundedTotal",refund);
        answer.put("netTotal",net);
        answer.put("failedCount",failed);
        JSONObject body = new JSONObject();
        body.put("studentCode",student);
        body.put("qCode",qCode);
        body.put("requestId",requestId);
        body.put("answer",answer);
        HttpRequest request1 = HttpRequest.newBuilder()
                .uri(URI.create("http://36.50.135.242:2230/api/rest/data/submit"))
                .POST(HttpRequest.BodyPublishers.ofString(String.valueOf(body)))
                .build();
        System.out.println(body);
        client.send(request1, HttpResponse.BodyHandlers.ofString());
    }
}
