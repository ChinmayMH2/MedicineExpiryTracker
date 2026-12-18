package com.medicine;

import java.io.*;
import java.time.LocalDate;
import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);

    // Uses the Docker volume path when configured.
    // Otherwise, uses medicines.csv in the project directory.
    static String FILE = System.getenv().getOrDefault(
            "MEDICINE_DATA_FILE",
            "medicines.csv"
    );

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n================================");
            System.out.println(" SMART MEDICINE INVENTORY TRACKER");
            System.out.println("================================");

            System.out.println("1. Add Medicine");
            System.out.println("2. View Medicines");
            System.out.println("3. Check Expiry Alerts");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addMedicine();
                    break;

                case 2:
                    viewMedicines();
                    break;

                case 3:
                    checkAlerts();
                    break;

                case 4:
                    System.out.println("Thank you!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void addMedicine() {

        try {
            System.out.print("Medicine Name: ");
            String name = sc.nextLine();

            System.out.print("Batch Number: ");
            String batch = sc.nextLine();

            System.out.print("Quantity: ");
            int quantity = Integer.parseInt(sc.nextLine());

            if (quantity < 0) {
                System.out.println("Quantity cannot be negative.");
                return;
            }

            System.out.print("Expiry Date (YYYY-MM-DD): ");
            LocalDate expiry = LocalDate.parse(sc.nextLine());

            try (FileWriter fw = new FileWriter(FILE, true)) {
                fw.write(name + "," + batch + "," + quantity + "," + expiry + "\n");
            }

            System.out.println("Medicine added successfully!");

        } catch (Exception e) {
            System.out.println("Invalid input: " + e.getMessage());
        }
    }

    static void viewMedicines() {

        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {

            String line;

            System.out.println("\nNAME | BATCH | QUANTITY | EXPIRY");

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("No medicine records found.");
        }
    }

    static void checkAlerts() {

        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {

            String line;
            LocalDate today = LocalDate.now();

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length != 4) {
                    continue;
                }

                String name = data[0];
                LocalDate expiry = LocalDate.parse(data[3]);

                System.out.print(name + " : ");

                if (expiry.isBefore(today)) {
                    System.out.println("EXPIRED");
                } else if (!expiry.isAfter(today.plusDays(30))) {
                    System.out.println("EXPIRING SOON");
                } else {
                    System.out.println("VALID");
                }
            }

        } catch (IOException e) {
            System.out.println("Unable to read medicine records.");
        }
    }
}