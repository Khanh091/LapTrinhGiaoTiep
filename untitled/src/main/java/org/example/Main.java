package org.example;

import  GRPC.*;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.checkerframework.checker.units.qual.A;

import java.util.*;

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String student = "B22DCCN451";
        String qCode = "EvMJVfR0";
        ManagedChannel channel = ManagedChannelBuilder
                .forAddress("36.50.135.242",2240)
                .usePlaintext()
                .build();
        TypedJudgeServiceGrpc.TypedJudgeServiceBlockingStub stub = TypedJudgeServiceGrpc.newBlockingStub(channel);
        TypedJudgeRequest request = TypedJudgeRequest.newBuilder()
                .setStudentCode(student)
                .setQuestionAlias(qCode)
                .build();
        TypedJudgeResponse response = stub.requestTyped(request);
        System.out.println(response);
        String requestId  = response.getRequestId();
        TextBatchData data = response.getTextBatch();
        List<String> lst = data.getEntriesList();
        System.out.println(lst);
        String key [] = {"account", "payment", "refund", "shipping"};
        List<String> values = new ArrayList<>();
        Map<String,Integer> map = new HashMap<>();
        for(String k : key){
            for(String item : lst){
                if(item.contains(k)){
                    if(!values.contains(k)) values.add(k);
                    if(!map.containsKey(k)) map.put(k,1);
                    else{
                        map.put(k,map.get(k)+1);
                    }
                }
            }
        }
        Collections.sort(values);
        TextBatchAnswer answer = TextBatchAnswer.newBuilder()
                .addAllValues(values)
                .putAllCounts(map)
                .build();
        TypedSubmitRequest request1 = TypedSubmitRequest.newBuilder()
                .setRequestId(requestId)
                .setStudentCode(student)
                .setQuestionAlias(qCode)
                .setTextBatchAnswer(answer)
                .build()
                ;
        stub.submitTyped(request1);

    }
}