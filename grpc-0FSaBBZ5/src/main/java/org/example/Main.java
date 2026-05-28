package org.example;
import GRPC.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

import javax.lang.model.element.TypeElement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        String studentCode = "B22DCCN451";
        String qCode = "0FSaBBZ5";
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
        System.out.println(response);
        Double threshold = response.getSensorTelemetry().getThreshold();

        SensorTelemetryData data = response.getSensorTelemetry();
        List<SensorReading> lst = data.getReadingsList();
        double average = 0.0;
        List<Double> vl = new ArrayList<>();
        int anomaly_count=0;
        for(SensorReading item : lst){
            average += item.getValue();
            if (item.getValue() > threshold) anomaly_count ++;
            vl.add(item.getValue());
        }
        Collections.sort(vl);
        int vt = (int) Math.ceil((vl.size()*0.95)-1);
        double p95 = vl.get(vt);
        average = (double) average/vl.size();
        SensorTelemetryAnswer answer = SensorTelemetryAnswer.newBuilder()
                .setAnomalyCount(anomaly_count)
                .setAverage(average)
                .setP95(p95)
                .build();
        TypedSubmitRequest request1 = TypedSubmitRequest.newBuilder()
                .setQuestionAlias(qCode)
                .setStudentCode(studentCode)
                .setRequestId(requestId)
                .setSensorTelemetryAnswer(answer)
                .build();
        TypedSubmitResponse response1 = stub.submitTyped(request1);
        channel.shutdown();

    }
}
