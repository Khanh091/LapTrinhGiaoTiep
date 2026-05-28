package org.example;

import GRPC.*;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        String student = "B22DCCN451";
        String qCode = "bXYpLvUK";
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
        String requestId = response.getRequestId();
        EnrollmentData data = response.getEnrollment();
        double gpa = data.getGpa();
        double min_gpa = data.getMinGpa();
        double gap = Math.max(0,min_gpa-gpa);
        boolean eligible = true;
        List<String> lst1 = data.getCompletedCoursesList();
        List<String> lst2 = data.getRequiredCoursesList();
        int check =0;
        List<String> lst = new ArrayList<>();
        for(String item : lst2){
            if(!lst1.contains(item)){
                eligible = false;
                lst.add(item);
            }
        }
        if(gap ==0) eligible = false;
        System.out.println(lst);
        Collections.sort(lst);
        EnrollmentAnswer answer = EnrollmentAnswer.newBuilder()
                .setGpaGap(gap)
                .setEligible(eligible)
                .addAllMissingCourses(lst)
                .build();
        TypedSubmitRequest request1 = TypedSubmitRequest.newBuilder()
                .setRequestId(requestId)
                .setQuestionAlias(qCode)
                .setStudentCode(student)
                .setEnrollmentAnswer(answer)
                .build();
        stub.submitTyped(request1);
    }
}
