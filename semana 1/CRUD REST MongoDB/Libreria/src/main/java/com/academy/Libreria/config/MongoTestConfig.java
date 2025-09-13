package com.academy.Libreria.config;

import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MongoTestConfig {

    @Bean
    public MongoClient mongoClient() {
        try {
            MongoClient client = MongoClients.create("mongodb://admin:xideral4321@localhost:27017/MongoCrudProyecto");
            System.out.println("✅ Conexión a MongoDB exitosa");
            return client;
        } catch (Exception e) {
            System.err.println("❌ Error al conectar con MongoDB: " + e.getMessage());
            throw e;
        }
    }
}
