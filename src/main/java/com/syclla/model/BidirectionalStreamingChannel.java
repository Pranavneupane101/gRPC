package com.syclla.model;

import com.scylla.bidirectional.BidirectionalServiceGrpc;
import com.scylla.bidirectional.RequestFromClient;
import com.scylla.bidirectional.ResponseFromServer;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.stub.StreamObserver;

import java.util.concurrent.TimeUnit;

public class BidirectionalStreamingChannel {

    public static void main(String[] args) {

        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 9090).
                usePlaintext().
                build();
        BidirectionalServiceGrpc.BidirectionalServiceStub asynchStub= BidirectionalServiceGrpc.newStub(channel);

        StreamObserver<ResponseFromServer> responseObser =new  StreamObserver<ResponseFromServer>() {
            @Override
            public void onNext(ResponseFromServer responseFromServer) {
                for(String key:responseFromServer.getStatusMap().keySet()){
                    System.out.println(key+":"+responseFromServer.getStatusMap().get(key));
                }
            }
            @Override
            public void onError(Throwable t) {

            }
            @Override
            public void onCompleted() {
                System.out.println("Status Check Succesfull");
            }
        };


        StreamObserver<RequestFromClient> requestObsever=asynchStub.checkDuplication(responseObser);
        System.out.println("Sent");
        requestObsever.onNext(RequestFromClient.newBuilder().setName("My").build());
        System.out.println("Sent");

        requestObsever.onNext(RequestFromClient.newBuilder().setName("name").build());
        System.out.println("Sent");

        requestObsever.onNext(RequestFromClient.newBuilder().setName("My").build());
        System.out.println("Sent");

        requestObsever.onNext(RequestFromClient.newBuilder().setName("name").build());
        System.out.println("Sent");

        requestObsever.onCompleted();


        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
