package org.example;
import GRPC.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        String studentCode = "B22DCCN451";
        String qCode = "C3kWLozQ";
        ManagedChannel channel = ManagedChannelBuilder
                .forAddress("36.50.135.242",2240)
                .usePlaintext()
                .build();
        JudgeServiceGrpc.JudgeServiceBlockingStub stub =
                JudgeServiceGrpc.newBlockingStub(channel);
        JudgeRequest request = JudgeRequest.newBuilder()
                .setStudentCode(studentCode)
                .setQuestionAlias(qCode)
                .build();
        JudgeResponse response = stub.request(request);
        String requestId = response.getRequestId();
        String data = response.getData();
        String split[] = data.split(",");
        long sum = 0;
        for(String item : split){
            sum += Long.parseLong(item);
        }
        SubmitRequest submit = SubmitRequest.newBuilder()
                .setStudentCode(studentCode)
                .setQuestionAlias(qCode)
                .setRequestId(requestId)
                .setAnswer(String.valueOf(sum))
                .build();
        SubmitResponse response1 = stub.submit(submit);
        channel.shutdown();
    }
}
