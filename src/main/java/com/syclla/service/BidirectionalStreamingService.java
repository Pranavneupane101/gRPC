package com.syclla.service;

import com.scylla.bidirectional.BidirectionalServiceGrpc;
import com.scylla.bidirectional.RequestFromClient;
import com.scylla.bidirectional.ResponseFromServer;
import io.grpc.stub.StreamObserver;
import io.micronaut.grpc.annotation.GrpcService;

import java.util.HashSet;
import java.util.Set;
@GrpcService
public class BidirectionalStreamingService extends BidirectionalServiceGrpc.BidirectionalServiceImplBase {
    @Override
    public StreamObserver<RequestFromClient> checkDuplication(StreamObserver<ResponseFromServer> responseObserver) {
        Set<String> nameSet = new HashSet<>();
        return new StreamObserver<RequestFromClient>() {

            @Override
            public void onNext(RequestFromClient value) {
                try {
                    boolean status = nameSet.add(value.getName());
                    responseObserver.onNext(ResponseFromServer.newBuilder().putStatusMap(value.getName(),status).build());
                    System.out.println("status calculated");
                } catch (Exception e) {
                    e.printStackTrace();
                }



            }

            @Override
            public void onError(Throwable t) {
            }

            @Override
            public void onCompleted() {
                System.out.println("Status Check Succesful");
                responseObserver.onCompleted();
            }


        };
    }
}
