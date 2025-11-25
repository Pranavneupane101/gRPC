package com.syclla.model;

import com.datastax.oss.driver.api.core.CqlSession;
import io.micronaut.context.annotation.Factory;
import jakarta.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.InetSocketAddress;
@Factory
public class CqlBeans {

    @Singleton
    public CqlSession getCqlSession(){


        return CqlSession.builder()
                .addContactPoint(new InetSocketAddress("localhost",9042))
                .withLocalDatacenter("datacenter1")
                .build();
    }
}
