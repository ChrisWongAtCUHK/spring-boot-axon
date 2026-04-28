package com.example.bank.config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import org.axonframework.common.jpa.EntityManagerProvider;
import org.axonframework.common.transaction.TransactionManager;
import org.axonframework.eventhandling.tokenstore.TokenStore;
import org.axonframework.eventhandling.tokenstore.jpa.JpaTokenStore;
import org.axonframework.eventsourcing.eventstore.EventStorageEngine;
import org.axonframework.eventsourcing.eventstore.jpa.JpaEventStorageEngine;
import org.axonframework.serialization.Serializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AxonConfig {

  // 1. 手動提供 EntityManagerProvider
  @Bean
  public EntityManagerProvider entityManagerProvider() {
    return new EntityManagerProvider() {
      @PersistenceContext
      private EntityManager entityManager;

      @Override
      public EntityManager getEntityManager() {
        return entityManager;
      }
    };
  }

  // 2. 配置 JPA 事件存儲引擎
  @Bean
  public EventStorageEngine eventStorageEngine(Serializer serializer,
      EntityManagerProvider entityManagerProvider,
      TransactionManager transactionManager) {
    return JpaEventStorageEngine.builder()
        .snapshotSerializer(serializer)
        .eventSerializer(serializer)
        .entityManagerProvider(entityManagerProvider)
        .transactionManager(transactionManager)
        .build();
  }

  @Bean
  public TokenStore tokenStore(Serializer serializer, EntityManagerProvider entityManagerProvider) {
    return JpaTokenStore.builder()
        .entityManagerProvider(entityManagerProvider)
        .serializer(serializer)
        .build();
  }
}
