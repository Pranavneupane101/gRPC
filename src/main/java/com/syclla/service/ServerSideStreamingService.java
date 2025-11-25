package com.syclla.service;

import com.syclla.ServerStreaming.clientRequest;
import com.syclla.ServerStreaming.serverStreamResponse;
import com.syclla.ServerStreaming.serverStreamingGrpc;
import io.grpc.stub.StreamObserver;
import io.micronaut.grpc.annotation.GrpcService;

@GrpcService
public class ServerSideStreamingService extends serverStreamingGrpc.serverStreamingImplBase {
    String[] stringArray;

    @Override
    public void paragraphToWord(clientRequest request, StreamObserver<serverStreamResponse> responseObserver){
        try{
            stringArray = request.getParagraph().split("\\s+");
            for (String words : stringArray) {
                System.out.println("Sending Words:");
                responseObserver.onNext(serverStreamResponse.newBuilder().setWords(words).build());
            }

            responseObserver.onCompleted();
    }catch(Exception e){
            e.printStackTrace();
            responseObserver.onError(e);
        }

    }
}
