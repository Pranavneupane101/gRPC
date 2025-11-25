package com.syclla.model;

import com.scylla.client.ClientRequest;

import com.scylla.client.serverResponse;
import com.scylla.client.streamServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.stub.StreamObserver;



public class ClientStreamingChannel  {

    public static void main(String[] args) throws InterruptedException {


         ManagedChannel channel= ManagedChannelBuilder.forAddress("localhost",9090)
                 .usePlaintext()
                 .build();

         streamServiceGrpc.streamServiceStub asynStub= streamServiceGrpc.newStub(channel);



         //Defines what the streamObserver Must do on receiving the response.
         StreamObserver<serverResponse> streamObserver=new StreamObserver<serverResponse>() {

             @Override
             public void onNext(serverResponse value) {
                 System.out.println("Paragraph"+value.getParagraph());
             }

             @Override
             public void onError(Throwable t) {

             }

             @Override
             public void onCompleted() {
                 System.out.println("paragraph received");

             }
         };

         StreamObserver<ClientRequest> clientObserver=asynStub.addWords(streamObserver);//streamObserver as callback object
        clientObserver.onNext(ClientRequest.newBuilder().setWords("My").build());
        clientObserver.onNext(ClientRequest.newBuilder().setWords("name").build());
        clientObserver.onNext(ClientRequest.newBuilder().setWords("is").build());
        clientObserver.onNext(ClientRequest.newBuilder().setWords("Pranav").build());
        clientObserver.onCompleted();










    }
}
