package org.example;
import GRPC.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        String studentCode = "B22DCCN451";
        String qCode = "M8PEPUI2";
        ManagedChannel channel = ManagedChannelBuilder
                .forAddress("36.50.135.242",2240)
                .usePlaintext()
                .build();
        TypedJudgeServiceGrpc.TypedJudgeServiceBlockingStub stub = TypedJudgeServiceGrpc.newBlockingStub(channel);
        TypedJudgeRequest request = TypedJudgeRequest.newBuilder()
                .setStudentCode(studentCode)
                .setQuestionAlias(qCode)
                .build();
        TypedJudgeResponse response = stub.requestTyped(request);
        String requestId = response.getRequestId();
        List<String> data = response.getTextBatch().getEntriesList();
        System.out.println(data);
        Map<String,Integer> map = new HashMap<>();
        List<String> values = new ArrayList<>();
        String[] key = {"INFO", "WARN" ,"ERROR"};
        int check =0;
        for(String word: key){
            int cnt =0;
            for(String item : data){
                if(item.contains(word)){
                    cnt++;
                }
                String split[] = item.split("\\s+");
                if(item.contains("ERROR")&&check==0){
                    values.add(split[2].substring(5));
                    check=1;
                }
            }
            map.put(word,cnt);

        }
        TextBatchAnswer answer = TextBatchAnswer.newBuilder()
                .addAllValues(values)
                .putAllCounts(map)
                .build();
        TypedSubmitRequest request1 = TypedSubmitRequest.newBuilder()
                .setTextBatchAnswer(answer)
                .setRequestId(requestId)
                .setQuestionAlias(qCode)
                .setStudentCode(studentCode)
                .build();
        TypedSubmitResponse response1 = stub.submitTyped(request1);
        channel.shutdown();



    }
}
