package org.example;
import GRPC.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

import java.lang.reflect.Type;
import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        String studentCode = "B22DCCN451";
        String qCode = "EvMJVfR0";
        ManagedChannel channel  = ManagedChannelBuilder
                .forAddress("36.50.135.242",2240)
                .usePlaintext().build();
        TypedJudgeServiceGrpc.TypedJudgeServiceBlockingStub stub =  TypedJudgeServiceGrpc.newBlockingStub(channel);
        TypedJudgeRequest request = TypedJudgeRequest.newBuilder()
                .setQuestionAlias(qCode)
                .setStudentCode(studentCode)
                .build();
        TypedJudgeResponse response = stub.requestTyped(request);
        String requestId = response.getRequestId();
        TextBatchData data = response.getTextBatch();
        List<String> entries = data.getEntriesList();
        String[] keyword = {"account", "payment", "refund", "shipping"};
        System.out.println(entries);
        Map<String,Integer> map = new HashMap<>();
        for(String item : keyword){
            int cnt = 0;
            for(String entry : entries){
                if(entry.contains(item)){
                    cnt++;
                }
            }
            if(cnt>0){
                map.put(item,cnt);
            }
        }
        List<String> values = new ArrayList<>(map.keySet());
        Collections.sort(values);
        TextBatchAnswer answer = TextBatchAnswer.newBuilder()
                .addAllValues(values)
                .putAllCounts(map)
                .build();
        TypedSubmitRequest request1 = TypedSubmitRequest.newBuilder()
                .setRequestId(requestId)
                .setStudentCode(studentCode).
                setQuestionAlias(qCode)
                .setTextBatchAnswer(answer)
                .build();
        TypedSubmitResponse response1 = stub.submitTyped(request1);
        channel.shutdown();

    }
}
