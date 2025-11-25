package com.syclla.service;


import com.scylla.grpc.*;
import com.syclla.Repository.personRepository;
import io.grpc.stub.StreamObserver;
import io.micronaut.grpc.annotation.GrpcService;

@GrpcService

public class personservice extends personCRUDGrpc.personCRUDImplBase{

   personRepository repository;
   public personservice(personRepository repository){
       this.repository=repository;
   }

    @Override
    public void addStockPrice(person request, StreamObserver<Addresponse> responseObserver) {
       try{
        boolean result =repository.addPerson(request);

        responseObserver.onNext(Addresponse.newBuilder().setResponse("true").build());
           responseObserver.onCompleted();
       } catch (Exception e) {
           responseObserver.onError(
                   io.grpc.Status.INTERNAL
                           .withDescription(e.getMessage())
                           .withCause(e)
                           .asRuntimeException()
           );
       }

    }

    @Override
    public void findPersonByInfo(person request, StreamObserver<person> responseObserver) {
       person result =repository.getPersonByInfo(request);
       responseObserver.onNext(result);
       responseObserver.onCompleted();

    }

    @Override
    public void deletePersonByName(deleterequest request, StreamObserver<booleanResponse> responseObserver) {
         booleanResponse response = booleanResponse.newBuilder()
                 .setBoolresponse(repository.deletePersonById(request))
                 .build();
         responseObserver.onNext(response);
         responseObserver.onCompleted();
    }

    @Override
    public void updatePersonDetail(person request, StreamObserver<booleanResponse> responseObserver) {
       booleanResponse response =booleanResponse.newBuilder()
               .setBoolresponse(repository.updatepersonbyID(request)).build();
       responseObserver.onNext(response);
       responseObserver.onCompleted();

    }
}
