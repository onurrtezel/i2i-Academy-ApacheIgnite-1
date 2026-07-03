package com.i2i.academy.ignite;

import org.apache.ignite.client.IgniteClient;
import org.apache.ignite.sql.ResultSet;
import org.apache.ignite.sql.SqlRow;

import java.util.Random;

public class IgniteApp {

    private static final String IGNITE_HOST = "127.0.0.1";
    private static final int IGNITE_PORT = 10800;

    public static void main(String[] args) {
        System.out.println("============================================================");
        System.out.println("STARTING APACHE IGNITE 3 THIN CLIENT APPLICATION");
        System.out.println("============================================================");

        // 1. Establish connection to local Apache Ignite 3 node
        String address = IGNITE_HOST + ":" + IGNITE_PORT;
        try (IgniteClient client = IgniteClient.builder().addresses(address).build()) {
            System.out.println("Successfully connected to Apache Ignite thin client at " + address + "\n");

            // 2. Create the Subscriber table if it does not exist
            System.out.println("Creating table 'Subscriber' if not exists...");
            client.sql().executeScript(
                "CREATE TABLE IF NOT EXISTS Subscriber (" +
                "customerId VARCHAR PRIMARY KEY, " +
                "dataUsage DOUBLE, " +
                "smsUsage INT, " +
                "callUsage INT)"
            );
            System.out.println("Table 'Subscriber' is ready.\n");

            // 3. Clear/empty the table so every execution starts fresh
            System.out.println("Initializing database: clearing existing subscriber records...");
            client.sql().execute(null, "DELETE FROM Subscriber");
            System.out.println("Table cleared successfully.\n");

            // 4. Manually insert 5 dummy Subscriber objects with baseline usage values of 0
            System.out.println("Inserting 5 dummy subscribers with baseline usage (0)...");
            for (int i = 1; i <= 5; i++) {
                String customerId = "sub_" + i;
                client.sql().execute(
                    null, 
                    "INSERT INTO Subscriber (customerId, dataUsage, smsUsage, callUsage) VALUES (?, ?, ?, ?)",
                    customerId, 0.0, 0, 0
                );
                System.out.println("Inserted: " + customerId);
            }
            System.out.println("Insertion completed successfully.\n");

            // 5. Simulate usage updates: Retrieve, add random usages, and UPDATE
            System.out.println("Simulating usage updates for the 5 subscribers...");
            Random random = new Random();

            // Fetch the subscribers
            try (ResultSet<SqlRow> rs = client.sql().execute(null, "SELECT customerId, dataUsage, smsUsage, callUsage FROM Subscriber")) {
                while (rs.hasNext()) {
                    SqlRow row = rs.next();
                    String customerId = row.stringValue("customerId");
                    double currentData = row.doubleValue("dataUsage");
                    int currentSms = row.intValue("smsUsage");
                    int currentCall = row.intValue("callUsage");

                    // Generate random usages to add
                    double addData = Math.round((1.0 + (random.nextDouble() * 14.0)) * 100.0) / 100.0; // add 1.0 to 15.0 GB
                    int addSms = 5 + random.nextInt(95); // add 5 to 100 SMS
                    int addCall = 10 + random.nextInt(290); // add 10 to 300 minutes

                    double newData = currentData + addData;
                    int newSms = currentSms + addSms;
                    int newCallValue = currentCall + addCall;

                    System.out.printf("Adding usages to %s: +%.2f GB, +%d SMS, +%d min\n", customerId, addData, addSms, addCall);

                    // Update database
                    client.sql().execute(
                        null,
                        "UPDATE Subscriber SET dataUsage = ?, smsUsage = ?, callUsage = ? WHERE customerId = ?",
                        newData, newSms, newCallValue, customerId
                    );
                }
            }
            System.out.println("Usage simulation updates completed.\n");

            // 6. Print the final state of all 5 subscribers to verify correctness
            System.out.println("------------------------------------------------------------");
            System.out.println("FINAL STATE OF ALL 5 SUBSCRIBERS IN APACHE IGNITE:");
            System.out.println("------------------------------------------------------------");
            try (ResultSet<SqlRow> rs = client.sql().execute(null, "SELECT customerId, dataUsage, smsUsage, callUsage FROM Subscriber")) {
                while (rs.hasNext()) {
                    SqlRow row = rs.next();
                    System.out.printf("CustomerId: %-8s | Data Usage: %5.2f GB | SMS Usage: %3d | Call Usage: %3d min\n",
                            row.stringValue("customerId"),
                            row.doubleValue("dataUsage"),
                            row.intValue("smsUsage"),
                            row.intValue("callUsage")
                    );
                }
            }
            System.out.println("------------------------------------------------------------");
            System.out.println("Demonstration completed successfully!");
            System.out.println("============================================================");

        } catch (Exception e) {
            System.err.println("An error occurred during Apache Ignite operations:");
            e.printStackTrace();
        }
    }
}
