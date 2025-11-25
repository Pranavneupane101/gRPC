package com.syclla.model;

import com.syclla.ServerStreaming.clientRequest;
import com.syclla.ServerStreaming.serverStreamResponse;
import com.syclla.ServerStreaming.serverStreamingGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.stub.StreamObserver;

import java.util.ArrayList;
import java.util.List;


public class ServerStreamingChannel {
    public static void main(String[] args) {


        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 9090)
                .usePlaintext()
                .build();
        serverStreamingGrpc.serverStreamingStub asyncStub = serverStreamingGrpc.newStub(channel);
        List<String> words = new ArrayList<>();
        StreamObserver<serverStreamResponse> serverObserver = new StreamObserver<serverStreamResponse>() {
            @Override
            public void onNext(serverStreamResponse value) {
                words.add(value.getWords());
                System.out.println(value.getWords() + " " + "ADDED TO THE LIST");
            }

            @Override
            public void onError(Throwable t) {

                System.out.println(t.getMessage() + "Error occured");
            }

            @Override
            public void onCompleted() {
                System.out.println("The word in the list are:");
                for (String word : words) {
                    System.out.println(word);
                }
            }

        };

        clientRequest clientReq = clientRequest.newBuilder().setParagraph("Hey My name is Pranav Neupane and I live in Gongabu.").build();
        asyncStub.paragraphToWord(clientReq, serverObserver);

        try{
            Thread.sleep(3000);

        }catch(InterruptedException e){
            e.printStackTrace();
        }

    }
}
