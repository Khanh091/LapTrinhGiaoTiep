package org.example;

import org.json.JSONArray;
import org.json.JSONObject;

import javax.crypto.Mac;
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
    public static String hmacSHA256(String data, String key) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance("HmacSHA256");
        SecretKeySpec secret = new SecretKeySpec(key.getBytes(),"HmacSHA256");
        mac.init(secret);
        byte[] hash = mac.doFinal(data.getBytes());
        StringBuilder build = new StringBuilder();
        for(byte x : hash){
            build.append(String.format("%02x",x));
        }
        String msg = build.toString();
        return msg;
    }
    static void main() throws IOException, InterruptedException, NoSuchAlgorithmException, InvalidKeyException {
        String studentCode = "B22DCCN451";
        String qCode = "zaUiDML0";
        HttpClient client =HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://36.50.135.242:2230/api/rest/header?studentCode=B22DCCN451&qCode=zaUiDML0"))
                .GET()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        JSONObject json = new JSONObject(response.body());
        String requestId = json.getString("requestId");
        System.out.println(json);
        String payload = "";
        JSONObject data = json.getJSONObject("data");
        payload += data.getString("nonce") + ":";
        JSONArray arr = data.getJSONArray("events");
        System.out.println(arr);
        List<String> lst = new ArrayList<>();
        for(Object item : arr){
            item = (String) item;
            lst.add((String) item);
        }
        payload += String.join("|",lst);
        payload += ":B22DCCN451";
        System.out.println(payload);
        String key = data.getString("signingKey");
        String sign = hmacSHA256(payload,key);
        JSONObject body = new JSONObject();
        body.put("studentCode",studentCode);
        body.put("qCode",qCode);
        body.put("requestId",requestId);
        HttpRequest request1 = HttpRequest.newBuilder()
                .uri(URI.create("http://36.50.135.242:2230/api/rest/header/submit"))
                .header("X-Signature", sign)
                .POST(HttpRequest.BodyPublishers.ofString(String.valueOf(body)))
                .build();
        HttpResponse<String> response1 = client.send(request1, HttpResponse.BodyHandlers.ofString());
        System.out.println(response1.body());
    }
}
