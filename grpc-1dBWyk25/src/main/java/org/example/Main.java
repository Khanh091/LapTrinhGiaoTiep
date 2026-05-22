package org.example;

import GRPC.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

import java.util.ArrayList;
import java.util.List;


public class Main {
    static void main() {
        String studentCode = "B22DCCN451";
        String qCode = "1dBWyk25";
        ManagedChannel channel = ManagedChannelBuilder
                .forAddress("36.50.135.242",2240)
                .usePlaintext()
                .build();
        TypedJudgeServiceGrpc.TypedJudgeServiceBlockingStub stub =
                TypedJudgeServiceGrpc.newBlockingStub(channel);
        TypedJudgeRequest request = TypedJudgeRequest.newBuilder()
                .setStudentCode(studentCode)
                .setQuestionAlias(qCode)
                .build();
        TypedJudgeResponse response = stub.requestTyped(request);
        String requestId = response.getRequestId();
        TransactionRiskBatchData data = response.getTransactionRiskBatch();
        List<String> ids =  new ArrayList<>();
        double total = 0;
        for(TransactionRecord item : data.getTransactionsList()){
            boolean risk = item.getAmount()>=5000 || item.getChargebackCount() >=2 || !item.getCountry().equals("VN")&&item.getNewDevice();
            if(risk) {
                ids.add(item.getTransactionId());
                total += item.getAmount();
            }
        }
        total = Math.round(total*100.0) / 100.0;
        TransactionRiskAnswer answer =
                TransactionRiskAnswer.newBuilder()
                        .addAllHighRiskTransactionIds(ids)
                        .setReviewCount(ids.size())
                        .setTotalHighRiskAmount(total)
                        .build();

        TypedSubmitRequest request1 = TypedSubmitRequest.newBuilder()
                .setRequestId(requestId)
                .setQuestionAlias(qCode)
                .setTransactionRiskAnswer(answer)
                .setStudentCode(studentCode)
                .build();
        TypedSubmitResponse response1 = stub.submitTyped(request1);

        channel.shutdown();



    }
}
