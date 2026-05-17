package org.example;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import javax.management.ObjectName;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main() throws IOException, InterruptedException {
        String msv = "B22DCCN451";
        String qCode = "LE2c7APX";
        HttpClient client = HttpClient.newHttpClient();
        ObjectMapper mapper = new ObjectMapper();
        String url = "http://36.50.135.242:2230/api/rest/data"
                + "?studentCode=" + msv
                + "&qCode=" + qCode;
        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        HttpResponse<String> response = client.send(httpRequest,HttpResponse.BodyHandlers.ofString());
        JsonNode jsonNode = mapper.readTree(response.body());
        String requestId = jsonNode.get("requestId").asText();
        System.out.println(requestId);
        List<Integer> lst = new ArrayList<>();
        for(JsonNode x : jsonNode.get("data")){
            lst.add(x.asInt());
        }
        long sum = 0;
        for(int x : lst){
            sum += x;
        }
        ObjectNode node = mapper.createObjectNode();
        node.put("studentCode", msv);
        node.put("qCode", qCode);
        node.put("requestId", requestId);
        node.put("answer", sum);
        String msg = mapper.writeValueAsString(node);
        System.out.println(msg);
        HttpRequest httpRequest1 = HttpRequest.newBuilder()
                .uri(URI.create("http://36.50.135.242:2230/api/rest/data/submit"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(msg))
                .build();
        HttpResponse<String> response1 = client.send(httpRequest1, HttpResponse.BodyHandlers.ofString());
        System.out.println(response1.body());
    }
}
