package com.syclla.service;

import com.scylla.client.ClientRequest;
import com.scylla.client.serverResponse;
import com.scylla.client.streamServiceGrpc;
import io.grpc.stub.StreamObserver;
import io.micronaut.grpc.annotation.GrpcService;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
@GrpcService
public class ClientSideStreamingService extends streamServiceGrpc.streamServiceImplBase {

    private final static Logger logger =Logger.getLogger(ClientSideStreamingService.class.getName());



    @Override
    public StreamObserver<ClientRequest> addWords(StreamObserver<serverResponse> responseObserver) {
       List<String> wordList=new ArrayList<String>();
        return new StreamObserver<ClientRequest>(){
            @Override
            public void onNext(ClientRequest clientRequest) {
                wordList.add(clientRequest.getWords());
                System.out.println("Word"+" "+ clientRequest.getWords()+" "+"Recived");
            }
            @Override
            public void onError(Throwable t) {
                logger.log(Level.WARNING,"Encountered the error",t);
            }
            @Override
            public void onCompleted() {
                String paragraph=String.join(" ",wordList)+".";

                serverResponse serResponse=serverResponse.newBuilder().setParagraph(paragraph).build();
                responseObserver.onNext(serResponse);
                responseObserver.onCompleted();
                System.out.println("Sent"+":"+paragraph);
                }

        };
    }
}