package org.example;

import GRPC.*;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

import java.lang.reflect.Type;

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main() {
        String student = "B22DCCN451";
        String qCode = "EvMJVfR0";
        ManagedChannel channel = ManagedChannelBuilder
                .forAddress("36.50.135.242",2240)
                .usePlaintext()
                .build();
        TypedJudgeServiceGrpc.TypedJudgeServiceBlockingStub stub = TypedJudgeServiceGrpc.newBlockingStub(channel);
        TypedJudgeRequest request = TypedJudgeRequest.newBuilder()
                .setQuestionAlias(qCode)
                .setStudentCode(student)
                .build();
        TypedJudgeResponse response = stub.requestTyped(request);
        System.out.println(response);
    }
}
