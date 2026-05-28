package org.example;
import GRPC.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.json.JSONObject;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        String studentCode = "B22DCCN451";
        String qCode = "cCbfq2Y6";
        ManagedChannel channel = ManagedChannelBuilder
                .forAddress("36.50.135.242",2240)
                .usePlaintext()
                .build();
        JudgeServiceGrpc.JudgeServiceBlockingStub stub = JudgeServiceGrpc.newBlockingStub(channel);
        JudgeRequest request = JudgeRequest.newBuilder()
                .setStudentCode(studentCode)
                .setQuestionAlias(qCode)
                .build();
        JudgeResponse response = stub.request(request);
        System.out.println(response);
        String requestId = response.getRequestId();
        String data = response.getData();
        JSONObject json = new JSONObject(data);
        double finalPrice = json.getDouble("price") * (1.0 + json.getDouble("taxRate")/100.0) - json.getDouble("discount");
        finalPrice = Math.round(finalPrice*100.0) / 100.0;
        String answer = String.valueOf(finalPrice);
        System.out.println(answer);
        SubmitRequest request1 = SubmitRequest.newBuilder()
                .setAnswer(answer)
                .setRequestId(requestId)
                .setStudentCode(studentCode)
                .setQuestionAlias(qCode)
                .build();
        SubmitResponse response1 = stub.submit(request1);
        channel.shutdown();

    }
}
