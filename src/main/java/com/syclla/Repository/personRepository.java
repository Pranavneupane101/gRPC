package com.syclla.Repository;

import com.datastax.oss.driver.api.core.CqlSession;
import com.datastax.oss.driver.api.core.cql.BoundStatement;
import com.datastax.oss.driver.api.core.cql.PreparedStatement;
import com.datastax.oss.driver.api.core.cql.ResultSet;
import com.datastax.oss.driver.api.core.cql.Row;
import com.scylla.grpc.deleterequest;
import com.scylla.grpc.person;

import jakarta.inject.Singleton;



@Singleton
public class personRepository {
    CqlSession session;


    public personRepository(CqlSession session) {
        this.session=session;
        session.execute("USE mykeyspace");
    }

    public boolean addPerson(person request){
        String query = "INSERT INTO person (id, class_no, section, name) VALUES (?, ?, ?, ?) IF NOT EXISTS";


        PreparedStatement ps = session.prepare(query);
        BoundStatement bs = ps.bind(
                        request.getId(),
                        request.getClassNo(),
                        request.getSection(),
                        request.getName()
        );
        ResultSet rs=session.execute(bs);

        return rs.wasApplied();
    }

    public person getPersonByInfo(person per){
        String query = "SELECT * FROM person WHERE id = ? AND class_no = ? AND section = ?";
        PreparedStatement ps = session.prepare(query);
        BoundStatement bs=ps.bind(
                per.getId(),
                per.getClassNo(),
                per.getSection()
        );
        Row row=session.execute(bs).one();
        if (row==null){
            return person.newBuilder().build();
        }
        return person.newBuilder()
                .setId(row.getInt("id"))
                .setClassNo(row.getInt("class_no"))
                .setSection(row.getString("section"))
                .setName(row.getString("name"))
                .build();
    }

    public boolean deletePersonById(deleterequest deleteRequest){
        String query = "DELETE FROM person WHERE id = ? AND section= ? AND class_no=? IF EXISTS";
        PreparedStatement ps = session.prepare(query);
        BoundStatement bs=ps.bind(
                deleteRequest.getId(),
                deleteRequest.getSection(),
                deleteRequest.getClassNo()
                );
        try{

            ResultSet rs=session.execute(bs);
            return rs.wasApplied();
        }catch(Exception e){
            System.out.println("DELETE UNSUCESSFULL");
            return false;
        }
    }

    public boolean updatepersonbyID (person notupdated){
        String query = "UPDATE person SET name = ?WHERE id = ? AND class_no= ? AND section= ? IF EXISTS";
        PreparedStatement ps = session.prepare(query);
        BoundStatement bs=ps.bind(
                notupdated.getName(),
                notupdated.getId(),
                notupdated.getClassNo(),
                notupdated.getSection()

        );
                try{
                    ResultSet rs=session.execute(bs);
                        return rs.wasApplied();
                        }catch(Exception e){
                    System.out.println("UPDATE UNSUCESSFULL");
                        return false;}
    }





}
