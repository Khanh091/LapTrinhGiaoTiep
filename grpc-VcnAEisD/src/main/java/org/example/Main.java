package org.example;
import GRPC.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String studentCode = "B22DCCN451";
        String qCode = "VcnAEisD";
        ManagedChannel channel = ManagedChannelBuilder
                .forAddress("36.50.135.242",2240)
                .usePlaintext()
                .build();
        TypedJudgeServiceGrpc.TypedJudgeServiceBlockingStub stub = TypedJudgeServiceGrpc.newBlockingStub(channel);
        TypedJudgeRequest request = TypedJudgeRequest.newBuilder()
                .setQuestionAlias(qCode)
                .setStudentCode(studentCode)
                .build();
        TypedJudgeResponse response = stub.requestTyped(request);
        System.out.println(response);
        double totalfee = 10000000.0;
        String requestId = response.getRequestId();
        ShippingQuoteData data = response.getShippingQuote();
        double weight_kg = data.getWeightKg();
        double max_eta_days = data.getMaxEtaDays();
        List<CarrierQuote> lst = data.getQuotesList();
        for(CarrierQuote item : lst){
            double value = item.getBaseFee() + weight_kg * item.getPerKgFee();
            if(value < totalfee&&item.getEtaDays()<max_eta_days) totalfee = value;
        }
        double reliability = 1.2;
        CarrierQuote x =null;
        for(CarrierQuote item : lst){
            double value = item.getBaseFee() + weight_kg * item.getPerKgFee();
            if(value == totalfee && item.getReliability() < reliability){
                x = item;
            }
        }
        System.out.println(x);
        ShippingQuoteAnswer answer = ShippingQuoteAnswer.newBuilder()
                .setCarrier(x.getCarrier())
                .setEtaDays(x.getEtaDays())
                .setTotalFee(totalfee)
                .build();
        TypedSubmitRequest request1 = TypedSubmitRequest.newBuilder()
                .setRequestId(requestId)
                .setStudentCode(studentCode)
                .setQuestionAlias(qCode)
                .setShippingQuoteAnswer(answer)
                .build();
        TypedSubmitResponse response1 = stub.submitTyped(request1);
    }
}