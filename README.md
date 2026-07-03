# i2i Academy - Apache Ignite Project (i2i-Academy-ApacheIgnite-1)

This project demonstrates the concepts of In-Memory Data Grids (IMDG) and Distributed Databases by setting up a single-node Apache Ignite 3 cluster via Docker, followed by implementing a Java application using the modern Apache Ignite 3 Thin Client API to perform table operations, data insertion, and simulated usage updates on subscriber records.

---

## Theoretical Knowledge

### 1. What is Apache Ignite, and how does its In-Memory Data Grid (IMDG) architecture differ from a pure key-value store like Redis?
Apache Ignite is an open-source, distributed database and caching platform that acts as an In-Memory Data Grid (IMDG). Unlike pure key-value stores like Redis that primarily store simple keys and values in memory, Ignite's IMDG architecture supports advanced data modeling, distributed SQL queries with joins, ACID-compliant transactions, and collocated compute grids directly on the data.

### 2. In the context of Apache Ignite, what is the architectural difference between a Thick Client and a Thin Client?
In Apache Ignite, a Thick Client participates in the cluster topology as a node, maintaining a local partition map and routing queries directly to the server nodes holding the target data. Conversely, a Thin Client is a lightweight client that does not join the cluster topology, has no partition map, and communicates with Ignite nodes via a standard TCP socket protocol through a gateway node.

---

## How to Run Locally

### Prerequisites
- Java 17 (or higher) installed.
- Docker & Docker Compose installed and running on your local machine.

### 1. Start Apache Ignite Node
Run the following command in the project directory to spin up the Apache Ignite 3 container in the background:
```bash
docker compose up -d
```

To verify that the container is running:
```bash
docker compose ps
```

- **Client Port:** `10800`
- **REST Port:** `10300`

### 2. Initialize the Apache Ignite 3 Cluster
Apache Ignite 3 requires explicit cluster initialization to form the cluster node. Run the following command using the CLI packaged inside the container:
```bash
docker exec ignite-node /opt/ignite3cli/bin/ignite3 cluster init --name=igniteCluster --metastorage-group=node1 --url=http://localhost:10300
```

### 3. Build and Run the Java Client
Use the Maven wrapper to build the executable fat JAR:
```bash
chmod +x mvnw
./mvnw clean package
```

Then, run the packaged JAR file:
```bash
java -jar target/ignite-project-0.0.1-SNAPSHOT-jar-with-dependencies.jar
```

This will connect to the local Apache Ignite node, create the `Subscriber` table, clear existing records, insert 5 subscribers with baseline values, simulate usage updates, and print the final updated state to the console.

### 4. Stop the Container
When finished testing, you can stop and clean up the container by running:
```bash
docker compose down
```
