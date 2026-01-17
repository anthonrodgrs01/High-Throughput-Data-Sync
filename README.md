Here is the **README.md** content directly in the chat. You can copy the code block below and paste it into your `README.md` file.

# High-Throughput Data Synchronizer 🚀

A robust, distributed pipeline designed to synchronize data from an unstable external source to a persistent database using event-driven architecture.

> **Goal:** Decouple data ingestion from processing to ensure system resilience and high availability.

## 🏗 Architecture

`[Mock API]` -> **(HTTP Polling)** -> `[Producer Service]` -> **(Kafka Topic)** -> `[Consumer Service]` -> **(PostgreSQL)**

* **Mock API (Node.js):** Simulates a CRM with random failures and latency.
* **Producer (Spring Boot):** Polls data, handles connection errors gracefully, and buffers events to Kafka.
* **Kafka (Confluent):** Acts as the back-pressure buffer to decouple services.
* **Consumer (Spring Boot):** Processes events asynchronously and persists them to PostgreSQL.
* **Infrastructure:** Zookeeper, Postgres, Kafka (Dockerized).

## 🛠 Tech Stack

* **Java 17 & Spring Boot 3** (Web, Kafka, Data JPA)
* **Apache Kafka** (Event Streaming)
* **PostgreSQL** (Persistence)
* **Docker & Docker Compose** (Containerization & Networking)
* **Node.js** (Mock Source)

## 🚀 How to Run

**Prerequisites:** Docker & Docker Compose installed.

### 1. Clone the repository
```bash
git clone <your-repo-url>
cd SalesforceSyncEngine
```

### 2. Start the Full Stack

```bash
docker compose up --build -d

```

### 3. Verify Data Flow

The system will automatically start syncing contacts every 5 seconds.

```bash
# Check the Producer logs to see the syncing in action
docker compose logs -f producer

```

## 🧪 Testing Resilience & Scaling

### 1. Chaos Engineering (Fault Tolerance)

The system is designed to self-heal when the upstream source goes down.

```bash
# 1. Stop the Source
docker stop mock-api

# 2. Observe Producer handling errors (logs will show "Connection refused" but app stays alive)
docker compose logs -f producer

# 3. Restart Source
docker start mock-api
# System automatically resumes syncing!

```

### 2. Horizontal Scaling

Scale the consumers to handle higher throughput (Kafka partitions required).

```bash
docker compose up -d --scale consumer=3

```

## 📊 Database verification

Check that data is actually landing in Postgres:

```bash
docker compose exec postgres psql -U admin -d salesforce_sync_db -c "SELECT count(*) FROM contacts;"

```
