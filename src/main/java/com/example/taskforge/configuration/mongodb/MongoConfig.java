package com.example.taskforge.configuration.mongodb;

import com.mongodb.client.MongoClients;
import dev.morphia.Datastore;
import dev.morphia.Morphia;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MongoConfig {

    private static final String URI = "mongodb://localhost:27017/";

    private static final String DATABASE = "taskforge";

    @Bean
    public Datastore datastore() {
        final Datastore datastore = Morphia.createDatastore(MongoClients.create(URI), DATABASE);
        datastore.getMapper().mapPackage("com.example.taskForge.domain.model");
        datastore.ensureIndexes();
        return datastore;
    }
}
