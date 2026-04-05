package com.FactoryWebsite.Dream.configuration;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;

@Configuration
public class MongoConfiguration {

        public final DBConfiguration dbConfiguration;

    public MongoConfiguration(DBConfiguration dbConfiguration) {
        this.dbConfiguration = dbConfiguration;
    }

    @Bean(name= "FirstMongoClient")
    public MongoClient mongoClient(){
        return MongoClients.create(dbConfiguration.uri);
    }

    @Bean(name= "MongoTemplate")
    public MongoTemplate mongoTemplates(){
        MongoTemplate mongoTemplate_From_MongoClient= new MongoTemplate(mongoClient(),dbConfiguration.database);
        return mongoTemplate_From_MongoClient;
    }
}
