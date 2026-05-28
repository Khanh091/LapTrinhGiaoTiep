package org.example;
import GRPC.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.checkerframework.checker.units.qual.A;

import java.sql.Array;
import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        String student = "B22DCCN451";
        String qCode = "0FSaBBZ5";
        ManagedChannel channel = ManagedChannelBuilder
                .forAddress("36.50.135.242",2240)
                .usePlaintext().build();
        TypedJudgeServiceGrpc.TypedJudgeServiceBlockingStub stub = TypedJudgeServiceGrpc.newBlockingStub(channel);
        TypedJudgeRequest request = TypedJudgeRequest.newBuilder()
                .setQuestionAlias(qCode)
                .setStudentCode(student)
                .build();
        TypedJudgeResponse response = stub.requestTyped(request);
        String requestId = response.getRequestId();
        SensorTelemetryData data = response.getSensorTelemetry();
        System.out.println(data);
        double threshold = data.getThreshold();
        List<SensorReading> lst = data.getReadingsList();
        double average =0;
        double p95 =0;
        int cnt =0;
        List<Double> lst2 = new ArrayList<>();
        for(SensorReading item : lst){
            average += item.getValue();
            if(item.getValue()>threshold) cnt++;
            lst2.add(item.getValue());
        }
        int vt = (int) Math.ceil(lst.size()*0.95)-1;
        Collections.sort(lst2);
        p95 = lst2.get(vt);
        average = (double) average/lst.size();
        SensorTelemetryAnswer answer = SensorTelemetryAnswer.newBuilder()
                .setAnomalyCount(cnt)
                .setP95(p95)
                .setAverage(average)
                .build();
        TypedSubmitRequest request1 = TypedSubmitRequest.newBuilder()
                .setRequestId(requestId)
                .setStudentCode(student)
                .setQuestionAlias(qCode)
                .setSensorTelemetryAnswer(answer)
                .build();
        stub.submitTyped(request1);

    }
}
