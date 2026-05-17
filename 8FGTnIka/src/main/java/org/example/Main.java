package org.example;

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
        String qCode = "8FGTnIka";
        String url = "http://36.50.135.242:2230/api/rest/character?studentCode=B22DCCN451&qCode=8FGTnIka";
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(response.body());
        JSONObject json = new JSONObject(response.body());
        String data = json.getString("data");
        String words[] = data.split("\\|\\|");
        System.out.println(words[0] );
        String requestId = json.getString("requestId");
        int k=0;
        for(String item : words){
            String split[] = item.split("\\s+");
            split[1] = "user=[EMAIL]";
            split[2] = "phone=[PHONE]";
            split[3] = "token=[TOKEN]";
            words[k++]= String.join(" ",split);
        }
        String msg = String.join("||",words);
        System.out.println(msg);
        JSONObject mess = new JSONObject();
        mess.put("studentCode",studentCode);
        mess.put("qCode",qCode);
        mess.put("requestId",requestId);
        mess.put("answer",msg);
        String url1 = "http://36.50.135.242:2230/api/rest/character/submit";
        HttpRequest request1 = HttpRequest.newBuilder()
                .uri(URI.create(url1))
                .headers("Content-Type","application/json")
                .POST(HttpRequest.BodyPublishers.ofString(String.valueOf(mess)))
                .build();
        client.send(request1, HttpResponse.BodyHandlers.ofString());
    }
}
