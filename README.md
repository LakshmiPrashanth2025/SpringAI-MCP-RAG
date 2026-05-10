
# Spring AI + MCP + RAG Example

## Features
- Spring AI integration
- RAG using Vector Store
- MCP Tool Calling
- OpenAI Integration
- REST API endpoint

## Run

Update application.yml with your OpenAI API Key.

Run:

mvn spring-boot:run

## API

GET:
http://localhost:8080/ai/ask?question=What is MCP?

# Spring AI + MCP + RAG Project

A production-style Spring Boot project demonstrating:

- Spring AI Integration
- Retrieval Augmented Generation (RAG)
- MCP (Model Context Protocol)
- OpenAI Integration
- Vector Database Search
- Swagger/OpenAPI Documentation
- REST API Development

---

# Architecture

```text
User Request
     ↓
Spring Boot REST API
     ↓
Spring AI
     ↓
RAG Vector Search
     ↓
Relevant Context Retrieval
     ↓
MCP Tool Calling
     ↓
LLM Response Generation
```

---

# Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Programming Language |
| Spring Boot 3.3.5 | Backend Framework |
| Spring AI | AI Integration |
| OpenAI | LLM Provider |
| PGVector | Vector Database |
| MCP | Tool Calling |
| Swagger/OpenAPI | API Documentation |
| Maven | Build Tool |

---

# Features

✅ REST API Implementation  
✅ AI Chat Endpoint  
✅ Retrieval Augmented Generation (RAG)  
✅ MCP Tool Calling  
✅ Vector Similarity Search  
✅ Swagger Integration  
✅ OpenAI Prompt Generation  
✅ Production Style Architecture  

---

# Project Structure

```text
src/main/java/com/example/ai
│
├── controller
│   └── AIController.java
│
├── service
│   ├── AIChatService.java
│   └── DocumentLoader.java
│
├── tools
│   └── ForexTools.java
│
└── SpringAiApplication.java
```

---

# Maven Configuration

## pom.xml

```xml
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
         https://maven.apache.org/xsd/maven-4.0.0.xsd">

    <modelVersion>4.0.0</modelVersion>

    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.3.5</version>
        <relativePath/>
    </parent>

    <groupId>com.example</groupId>
    <artifactId>spring-ai-mcp-rag</artifactId>
    <version>1.0.0</version>

    <properties>
        <java.version>21</java.version>
    </properties>

    <!-- Spring AI Repository -->
    <repositories>
        <repository>
            <id>spring-milestones</id>
            <name>Spring Milestones</name>
            <url>https://repo.spring.io/milestone</url>
        </repository>
    </repositories>

    <!-- Spring AI BOM -->
    <dependencyManagement>
        <dependencies>

            <dependency>
                <groupId>org.springframework.ai</groupId>
                <artifactId>spring-ai-bom</artifactId>
                <version>1.0.0-M6</version>
                <type>pom</type>
                <scope>import</scope>
            </dependency>

        </dependencies>
    </dependencyManagement>

    <dependencies>

        <!-- Spring Boot -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>

        <!-- Swagger -->
        <dependency>
            <groupId>org.springdoc</groupId>
            <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
            <version>2.6.0</version>
        </dependency>

        <!-- Spring AI OpenAI -->
        <dependency>
            <groupId>org.springframework.ai</groupId>
            <artifactId>spring-ai-openai-spring-boot-starter</artifactId>
        </dependency>

        <!-- PGVector -->
        <dependency>
            <groupId>org.springframework.ai</groupId>
            <artifactId>spring-ai-pgvector-store-spring-boot-starter</artifactId>
        </dependency>

        <!-- MCP Client -->
        <dependency>
            <groupId>org.springframework.ai</groupId>
            <artifactId>spring-ai-mcp-client-spring-boot-starter</artifactId>
        </dependency>

    </dependencies>

    <build>
        <plugins>

            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>

        </plugins>
    </build>

</project>
```

---

# Configure OpenAI API Key

Update:

```text
src/main/resources/application.yml
```

Example:

```yaml
spring:
  ai:
    openai:
      api-key: YOUR_OPENAI_API_KEY

server:
  port: 8080
```

---

# Prerequisites

Install:

- Java 21
- Maven 3.9+
- IntelliJ IDEA (Recommended)
- OpenAI API Key

Verify installation:

```bash
java -version
mvn -version
```

---

# Build Project

## Download Dependencies & Build

```bash
mvn clean install
```

If dependency issues occur:

```bash
mvn clean install -U
```

---

# Run Application

## Option 1: Run using Maven

```bash
mvn spring-boot:run
```

---

## Option 2: Run Generated JAR

### Build JAR

```bash
mvn clean package
```

Generated JAR:

```text
target/spring-ai-mcp-rag-1.0.0.jar
```

### Run JAR

```bash
java -jar target/spring-ai-mcp-rag-1.0.0.jar
```

---

# IntelliJ Run Steps

1. Open Project
2. Reload Maven Project
3. Wait for dependency download
4. Run:

```text
SpringAiApplication.java
```

---

# Application URLs

## Application

```text
http://localhost:8080
```

## Swagger UI

```text
http://localhost:8080/swagger-ui.html
```

## OpenAPI Docs

```text
http://localhost:8080/v3/api-docs
```

---

# REST API

## Ask AI Endpoint

```http
GET /ai/ask?question=What is MCP?
```

Example:

```http
GET http://localhost:8080/ai/ask?question=Explain JWT
```

---

# Example Response

```json
{
  "response": "JWT is a secure token used for authentication..."
}
```

---

# RAG Workflow

1. User asks a question
2. Embeddings generated
3. Vector similarity search performed
4. Relevant documents retrieved
5. Context injected into prompt
6. LLM generates final answer

---

# MCP Tool Calling

Example Tool:

```java
@Tool(description = "Convert USD to INR")
public String convertCurrency(double amount)
```

LLM can dynamically invoke this tool during conversations.

---

# Common Fixes

## Maven Dependency Errors

Reload Maven:

```text
Right Click Project
→ Maven
→ Reload Project
```

Force dependency refresh:

```bash
mvn clean install -U
```

---

# Port Already Running

Change port:

```yaml
server:
  port: 9090
```

---

# Verify Application Started

Expected logs:

```text
Started SpringAiApplication
Tomcat started on port(s): 8080
```

---

# Common Startup Error

## Error

```text
Failed to configure a DataSource:
'url' attribute is not specified and no embedded datasource could be configured.
```

Reason:

```text
Failed to determine a suitable driver class
```

---

# Why This Happens

The dependency below automatically enables PostgreSQL datasource configuration:

```xml
<dependency>
    <groupId>org.springframework.ai</groupId>
    <artifactId>spring-ai-pgvector-store-spring-boot-starter</artifactId>
</dependency>
```

Spring Boot expects:

- Database URL
- Driver
- Username
- Password

If not configured, application startup fails.

---

# Option 1 — Quick Fix (Recommended for Learning)

Disable datasource auto configuration.

Update:

```java
@SpringBootApplication(
    exclude = {
        org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration.class
    }
)
```

Example:

```java
package com.example.ai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(
        exclude = {DataSourceAutoConfiguration.class}
)
public class SpringAiApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringAiApplication.class, args);
    }
}
```

This allows the project to run without PostgreSQL.

Recommended if learning:

- Spring AI
- MCP
- Swagger
- OpenAI Integration
- Basic RAG Concepts

---

# Option 2 — Configure PostgreSQL Properly

## Add PostgreSQL Dependency

```xml
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
</dependency>
```

---

## Configure application.yml

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/ai_db
    username: postgres
    password: yourpassword
    driver-class-name: org.postgresql.Driver

  ai:
    openai:
      api-key: YOUR_OPENAI_API_KEY
```

---

## Create Database

```sql
CREATE DATABASE ai_db;
```

---

# Simplest Solution

If PostgreSQL is not needed immediately:

Remove this dependency temporarily:

```xml
<dependency>
    <groupId>org.springframework.ai</groupId>
    <artifactId>spring-ai-pgvector-store-spring-boot-starter</artifactId>
</dependency>
```

OR

Use:

```java
exclude = {DataSourceAutoConfiguration.class}
```

Then application will start successfully.

---

# Future Enhancements

- Multi-Agent AI
- JWT Authentication
- Chat Memory
- Redis Cache
- PostgreSQL Integration
- PDF Knowledge Base
- Docker Deployment
- Kubernetes Deployment
- Ollama Local LLM Support
- Streaming Responses

---

# Learning Outcomes

This project demonstrates:

- AI-Powered REST APIs
- Enterprise AI Architecture
- Agentic AI Concepts
- Vector Databases
- MCP Integration
- Modern Spring Boot AI Development

---

# Author

Spring AI + MCP + RAG learning project built using Java and Spring Boot.
