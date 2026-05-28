package org.example;

import GRPC.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.checkerframework.checker.units.qual.A;

import java.sql.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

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
        List<String> lst1 = data.getRequiredCoursesList();
        List<String> daHoc1 = data.getCompletedCoursesList();
        List<String> dahoc = new ArrayList<>(daHoc1);
        List<String> lst = new ArrayList<>(lst1);
        for(String item : dahoc){
            lst.remove(item);
        }
        Collections.sort(lst);
        System.out.println(lst);
        double gpa = data.getGpa();
        double min_gpa = data.getMinGpa();
        double gap = Math.round(Math.max(0.0,min_gpa-gpa)*100.0)/100.0 ;
        boolean eligible = true;
        if(gap !=0 || lst.size() >0 ){
            eligible = false;
        }
        System.out.println(gap);
        EnrollmentAnswer answer = EnrollmentAnswer.newBuilder()
                .setEligible(eligible)
                .setGpaGap(gap)
                .addAllMissingCourses(lst)
                .build();
        TypedSubmitRequest request1 = TypedSubmitRequest.newBuilder()
                .setRequestId(requestId)
                .setStudentCode(student)
                .setQuestionAlias(qCode)
                .setEnrollmentAnswer(answer)
                .build();
        stub.submitTyped(request1);
    }
}
