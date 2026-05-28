package org.example;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() throws IOException, InterruptedException {
        String studentCode = "B22DCCN451";
        String qCode = "yrqb9NlX";
        String url = "http://36.50.135.242:2230/api/rest/path?studentCode=B22DCCN451&qCode=yrqb9NlX";
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        JSONObject json = new JSONObject(response.body());
        System.out.println(json);
        JSONArray data = json.getJSONArray("data");
        String requestId = json.getString("requestId");
        JSONObject a = data.getJSONObject(0);
        System.out.println(a);
        int x = a.getInt("id");
        HttpRequest request1 = HttpRequest.newBuilder()
                .uri(URI.create("http://36.50.135.242:2230/api/rest/path/" + String.valueOf(x) + "?studentCode=B22DCCN451&qCode=yrqb9NlX&requestId=" + requestId + "&currency=USD"))
                .GET()
                .build();
        client.send(request1, HttpResponse.BodyHandlers.ofString());
    }
}
