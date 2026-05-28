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
        String student = "B22DCCN451";
        String qCode = "gpykQfFJ";
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://36.50.135.242:2230/api/rest/path?studentCode=B22DCCN451&qCode=gpykQfFJ"))
                .GET()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        JSONObject json = new JSONObject(response.body());
        System.out.println(json);
        String requestId = json.getString("requestId");
        JSONArray data = json.getJSONArray("data");
        int overdueAmount = 0;
        for(Object item : data){
            item = (JSONObject) item;
            if(((JSONObject) item).getInt("overdueAmount")>overdueAmount&&((JSONObject) item).getString("status").equals("OVERDUE")){
                overdueAmount = ((JSONObject) item).getInt("overdueAmount");
            }

        }
        String s ="";
        int page=0;
        for(Object item : data){
            item = (JSONObject) item;
            if(((JSONObject) item).getInt("overdueAmount")==overdueAmount&&((JSONObject) item).getString("status").equals("OVERDUE")){
                s = ((JSONObject) item).getString("customerId");
                page = ((JSONObject) item).getInt("page");
            }

        }
        System.out.println(s);
        System.out.println(page);
        HttpRequest request1 = HttpRequest.newBuilder()
                .uri(URI.create("http://36.50.135.242:2230/api/rest/path/"+s+"?studentCode=B22DCCN451&qCode=gpykQfFJ&requestId=" +requestId+"&status=OVERDUE&page=" + String.valueOf(page)))
                .GET().build();
        client.send(request1, HttpResponse.BodyHandlers.ofString());

    }
}
