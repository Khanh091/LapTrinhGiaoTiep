package org.example;

import com.sun.security.jgss.GSSUtil;
import org.json.JSONObject;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpHeaders;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() throws IOException, InterruptedException {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://36.50.135.242:2230/api/rest/method?studentCode=B22DCCN451&qCode=wnOUGZP3"))
                .GET()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        JSONObject json = new JSONObject(response.body());
        String requestId = json.getString("requestId");
        System.out.println(json);
        JSONObject data = json.getJSONObject("data");
        System.out.println(data);
        String etag = data.getString("etag");
        System.out.println(etag);
        JSONObject answer = new JSONObject();
        answer.put("status","RESOLVED");
        JSONObject body = new JSONObject();
        body.put("answer",answer);
        body.put("studentCode","B22DCCN451");
        body.put("qCode", "wnOUGZP3");
        HttpRequest request1 = HttpRequest.newBuilder()
                .uri(URI.create("http://36.50.135.242:2230/api/rest/method/" + requestId))
                .header("If-Match",etag)
                .method("PATCH", HttpRequest.BodyPublishers.ofString(String.valueOf(body)))
                .build();
        client.send(request1, HttpResponse.BodyHandlers.ofString());


    }
}
