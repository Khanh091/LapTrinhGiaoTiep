package org.example;
import GRPC.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.checkerframework.checker.units.qual.A;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        String studentCode = "B22DCCN451";
        String qCode = "63yo8BI2";
        ManagedChannel channel = ManagedChannelBuilder
                .forAddress("36.50.135.242",2240)
                .usePlaintext()
                .build();
        JudgeServiceGrpc.JudgeServiceBlockingStub stub = JudgeServiceGrpc.newBlockingStub(channel);
        JudgeRequest request = JudgeRequest.newBuilder()
                .setQuestionAlias(qCode)
                .setStudentCode(studentCode)
                .build();
        JudgeResponse response = stub.request(request);
        String requestId = response.getRequestId();
        String data = response.getData();
        System.out.println(data);
        String split[] = data.split(",");
        List<String> lst = new ArrayList<>(Arrays.asList(split));

        Collections.sort(lst);
        String str = String.join(",",lst);
        SubmitRequest request1 = SubmitRequest.newBuilder()
                .setRequestId(requestId)
                .setQuestionAlias(qCode)
                .setStudentCode(studentCode)
                .setAnswer(str)
                .build();
        SubmitResponse response1 = stub.submit(request1);
        System.out.println(str);
        channel.shutdown();
    }

}
