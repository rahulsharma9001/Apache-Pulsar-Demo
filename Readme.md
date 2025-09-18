# 🚀 Apache Pulsar + Spring Boot Demo

This project demonstrates how to integrate **Apache Pulsar** with a **Spring Boot** application using a simple **Producer** and **Consumer**.

---

## 📌 What is Apache Pulsar?
Apache Pulsar is a **cloud-native messaging and event streaming platform**.  
It supports:
- **Publish-Subscribe** messaging (topics, producers, consumers).
- **Multiple subscription modes**: Exclusive, Shared, Failover, Key_Shared.
- High scalability and durability.

---

## ⚙️ Setup Instructions

### 1. Start Pulsar in Docker
```bash
  docker run -it -p 6650:6650 -p 8080:8080 apachepulsar/pulsar:latest bin/pulsar standalone
```
- 6650 → Pulsar broker (for apps to connect).

- 8080 → Pulsar admin REST API.

### 2. Initialize Spring Boot Project
#### Use Spring Initializr with:
- Dependencies: Spring Web, Spring Boot Pulsar, Lombok.

### ▶️ Run the Demo

1. Start Pulsar (Step 1).

2. Run Spring Boot app:
    ```bash
      mvn spring-boot:run
    ```

3. Send a message:
   ```bash
      curl -X POST http://localhost:8080/api/pulsar/send/HelloWorld
    ```
   
4. Check logs → Consumer prints:
```
    Received: HelloWorld
```

### 🎯 Workflow

- Producer API → Sends message to Pulsar.

- Pulsar Broker → Stores & routes message.

- Consumer Listener → Receives and processes message.
