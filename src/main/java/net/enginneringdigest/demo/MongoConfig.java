package net.enginneringdigest.demo;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;

@Configuration
public class MongoConfig{

    @Bean
    public MongoClient mongoClient() {
        return MongoClients.create(
                "mongodb+srv://khannaved89083_db_user:aQQ4oRrmjzLyjcbW@cluster0.fnr81lp.mongodb.net/Journal?appName=Cluster0"
        );
    }

    @Bean
    public MongoTemplate mongoTemplate() {
        return new MongoTemplate(mongoClient(), "Journal");
    }
}
