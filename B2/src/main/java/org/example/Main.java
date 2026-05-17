package org.example;

import org.json.JSONObject;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    static void main() throws IOException, InterruptedException {
        String studentCode = "B22DCCN451";
        String qCode = "CUzdvnmJ";
        HttpClient client = HttpClient.newHttpClient();
        String url = "http://36.50.135.242:2230/api/rest/character" + "?studentCode="+ studentCode + "&qCode=" + qCode;
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(response.body());
        JSONObject json = new JSONObject(response.body());
        System.out.println(json.getString("requestId"));
        String requestId = json.getString("requestId");
        String data = json.getString("data");
        String[] split = data.split("\\s+");
        List<String> lst = new ArrayList<>();
        for(String x : split){
            lst.add(x);
        }
        Collections.sort(lst);
        String msg = String.join(" ",lst);
        JSONObject mess = new JSONObject();
        mess.put("studentCode",studentCode);
        mess.put("qCode",qCode);
        mess.put("requestId",requestId);
        mess.put("answer",msg);
        String url1 = "http://36.50.135.242:2230/api/rest/character/submit";
        HttpRequest request1 = HttpRequest.newBuilder()
                .uri(URI.create(url1))
                .header("Content-Type","application/json")
                .POST(HttpRequest.BodyPublishers.ofString(mess.toString()))
                .build();
        client.send(request1, HttpResponse.BodyHandlers.ofString());
    }
}
