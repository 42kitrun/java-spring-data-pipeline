# java-spring-data-pipeline

Java / Spring Boot 기반 애플리케이션 개발 및 데이터 파이프라인(Kafka / Spark) 연동 엔지니어링 저장소입니다.

---

## 📌 Overview
본 저장소는 **Java / Spring Boot 기반 엔터프라이즈 백엔드 레이어**와 **데이터 엔지니어링 파이프라인** 간의 엔드투엔드 연동 구조를 설계하고 구현하기 위한 통합 개발 공간입니다.

트랜잭션 처리, RESTful API 설계, CDC(Change Data Capture) 연동, 메시지 큐 기반 비동기 통신 등 애플리케이션 서비스와 데이터 인프라의 접점을 모듈화하여 관리합니다.

---

## 📁 Repository Structure

```text
java-spring-data-pipeline/
├── 01-java-syntax/               # Java 21 핵심 문법, JVM 메모리 구조, Concurrency/Multi-threading 실습
├── 02-spring-boot-api/           # Spring Boot 3.x + JPA 기반 RESTful API 및 트랜잭션 관리 서비스
└── 03-data-pipeline-integration/ # Spring Boot (Producer) -> Kafka -> Python/Spark (Consumer) 연동 파이프라인
```

| 디렉토리 / 모듈 | 상세 설명 |
| :--- | :--- |
| `01-java-syntax` | Java 21 핵심 문법, JVM 메모리 모델, 컬렉션 프레임워크 및 동시성(Concurrency) 처리 실습 |
| `02-spring-boot-api` | Spring Boot 3.x + Spring Data JPA 기반 REST API 설계, DTO 패턴, 예외 처리 및 DB 연동 |
| `03-data-pipeline-integration` | Event-Driven Architecture 기반 Spring Boot 이벤트 수집, Kafka 메시지 연동 및 Downstream 파이프라인 구현 |

---

## 🛠 Tech Stack

- **Language**: Java 21, Python 3.11
- **Framework**: Spring Boot 3.2, Spring Data JPA, Spring Kafka
- **Message Broker**: Apache Kafka
- **Database**: PostgreSQL, MySQL, H2, Redis
- **Data Processing**: PySpark, Pandas
- **Build & Dev Tools**: Gradle, Docker, Docker Compose, Git / Codespaces

---

## 🎯 Focus Areas

### 1. Java & JVM Fundamentals
- 객체지향 설계 원칙(SOLID) 적용
- JVM 메모리 구조(Heap, Stack, Metaspace) 및 Garbage Collection(GC) 이해
- Multi-threading 및 Thread Safety를 고려한 데이터 구조 다루기

### 2. Backend Service (Spring Boot)
- Layered Architecture(Controller - Service - Repository) 준수
- Spring Data JPA 기반 ORM 연동 및 Query optimization (N+1 문제 해결)
- Global Exception Handler 및 Standard Response Formatting 설계

### 3. Data Pipeline & System Integration
- Spring Boot 애플리케이션 내부 이벤트를 Kafka Topic으로 발행 (Producer)
- PySpark / Python Consumer를 통한 메시지 수집 및 데이터 가공 파이프라인 연동
- Docker Compose 기반 로컬 인프라 환경(Kafka, Zookeeper, DB) 컨테이너화

---

## 🚀 Quick Start

### Prerequisites
- Java 21 SDK
- Docker & Docker Compose
- Gradle 8.x

### Build & Execution
```bash
# Clone Repository
git clone https://github.com/<your-username>/java-spring-data-pipeline.git
cd java-spring-data-pipeline

# 02-spring-boot-api 빌드 및 실행
cd 02-spring-boot-api
./gradlew clean build
./gradlew bootRun

# 03-data-pipeline-integration 인프라 실행 (Kafka / DB)
cd ../03-data-pipeline-integration
docker-compose up -d
```
