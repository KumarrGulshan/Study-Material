# Comprehensive Step-by-Step Guide to Redis, Serialization, and Spring Boot

This document contains step-by-step notes and code examples explaining Redis, serialization/deserialization, [`RedisTemplate`](Redis/redis_spring_boot_notes.md:120), [`StringRedisTemplate`](Redis/redis_spring_boot_notes.md:150), and JSON configuration.

---

## Step 1: Understanding Serialization and Deserialization

- **[`Serialization`](Redis/redis_spring_boot_notes.md:15)**: The process of converting complex data structures (such as a Java object) into a format that can be transmitted or stored (typically as a byte array or string). Because Redis primarily works with binary-safe strings/bytes, applications must serialize data before saving it.
- **[`Deserialization`](Redis/redis_spring_boot_notes.md:20)**: The reverse process—taking stored byte arrays or strings and reconstructing them back into live Java objects (`[`Object`](Redis/redis_spring_boot_notes.md:20)`) for application use.
- **Trade-offs**: Text formats like JSON are human-readable but slower to parse; binary formats like Protobuf or Kryo are fast and compact.

---

## Step 2: Why Redis CLI Cannot Read Default Spring Boot Data

- **[`Redis CLI`](Redis/redis_spring_boot_notes.md:30)**: A universal text viewer and command-line interface written in C.
- **[`JDK Serialization`](Redis/redis_spring_boot_notes.md:32)**: Spring Data Redis uses JDK serialization by default. This produces a Java-specific binary format containing class descriptors and bytecode references.
- **Result**: Because [`Redis CLI`](Redis/redis_spring_boot_notes.md:35) lacks JVM class definitions, raw binary keys/values appear as unreadable characters (`[`byte[]`](Redis/redis_spring_boot_notes.md:35)`). Furthermore, JDK serialization is considered a legacy security risk due to potential deserialization vulnerabilities.

---

## Step 3: JSON vs. Protobuf

- **[`JSON`](Redis/redis_spring_boot_notes.md:43)**: Text-based format, human-readable, widely supported across languages and web APIs.
- **[`Protobuf`](Redis/redis_spring_boot_notes.md:44)**: Protocol Buffers developed by Google. Compiled binary format, highly compact, extremely fast, requires predefined schemas (`[`proto`](Redis/redis_spring_boot_notes.md:44)`).

---

## Step 4: RedisTemplate and StringRedisTemplate

- **[`RedisTemplate`](Redis/redis_spring_boot_notes.md:52)**: Central Spring Data Redis class managing connection pools, transaction coordination, and automatic object serialization/deserialization using configured serializers.
- **[`StringRedisTemplate`](Redis/redis_spring_boot_notes.md:55)**: Specialized subclass pre-configured with string serializers (`[`StringRedisSerializer`](Redis/redis_spring_boot_notes.md:55)`) for both keys and values, perfect for plain text or JSON strings without binary encoding overhead.

---

## Step 5: Code Examples for Spring Boot & Redis

### 1. Redis Configuration (`[`RedisConfig.java`](Redis/redis_spring_boot_notes.md:65)`)

```java
package com.example.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class [`RedisConfig`](Redis/redis_spring_boot_notes.md:75) {

    @Bean
    public [`RedisTemplate`](Redis/redis_spring_boot_notes.md:78)<String, Object> [`redisTemplate`](Redis/redis_spring_boot_notes.md:78)([`RedisConnectionFactory`](Redis/redis_spring_boot_notes.md:78) connectionFactory) {
        [`RedisTemplate`](Redis/redis_spring_boot_notes.md:80)<String, Object> template = new [`RedisTemplate`](Redis/redis_spring_boot_notes.md:80)();
        template.setConnectionFactory(connectionFactory);

        // Use StringRedisSerializer for keys so they are human-readable in Redis CLI
        template.setKeySerializer(new [`StringRedisSerializer`](Redis/redis_spring_boot_notes.md:84)());
        template.setHashKeySerializer(new [`StringRedisSerializer`](Redis/redis_spring_boot_notes.md:85)());

        // Use GenericJackson2JsonRedisSerializer for values so objects are stored as readable JSON
        template.setValueSerializer(new [`GenericJackson2JsonRedisSerializer`](Redis/redis_spring_boot_notes.md:88)());
        template.setHashValueSerializer(new [`GenericJackson2JsonRedisSerializer`](Redis/redis_spring_boot_notes.md:89)());

        template.afterPropertiesSet();
        return template;
    }
}
```

### 2. Service Usage (`[`RedisService.java`](Redis/redis_spring_boot_notes.md:98)`)

```java
package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class [`RedisService`](Redis/redis_spring_boot_notes.md:110) {

    @Autowired
    private [`StringRedisTemplate`](Redis/redis_spring_boot_notes.md:113) [`stringRedisTemplate`](Redis/redis_spring_boot_notes.md:113);

    @Autowired
    private [`RedisTemplate`](Redis/redis_spring_boot_notes.md:116)<String, Object> [`redisTemplate`](Redis/redis_spring_boot_notes.md:116);

    public void [`saveString`](Redis/redis_spring_boot_notes.md:119)(String key, String value) {
        [`stringRedisTemplate`](Redis/redis_spring_boot_notes.md:120).opsForValue().set(key, value);
    }

    public String [`getString`](Redis/redis_spring_boot_notes.md:123)(String key) {
        return [`stringRedisTemplate`](Redis/redis_spring_boot_notes.md:124).opsForValue().get(key);
    }

    public void [`saveObject`](Redis/redis_spring_boot_notes.md:127)(String key, Object obj) {
        [`redisTemplate`](Redis/redis_spring_boot_notes.md:128).opsForValue().set(key, obj);
    }

    public Object [`getObject`](Redis/redis_spring_boot_notes.md:131)(String key) {
        return [`redisTemplate`](Redis/redis_spring_boot_notes.md:132).opsForValue().get(key);
    }
}
```
