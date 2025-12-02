package com.pluralsight.UserInterFace;

import com.mysql.cj.jdbc.MysqlDataSource;
import com.pluralsight.Model.Shipper;
import com.pluralsight.Persistance.ShipperDAO;

import java.util.List;

public class ShipperConsoleApp {

    private ShipperDAO dao;

    // Constructor sets up the database connection and DAO
    public ShipperConsoleApp() {
        try {
            MysqlDataSource ds = new MysqlDataSource();
            ds.setURL("jdbc:mysql://localhost:3306/northwind");
            ds.setUser("root");
            ds.setPassword("Yearup");
            this.dao = new ShipperDAO(ds);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Start method handles all user interaction
    public void start() {
        boolean running = true;

        while (running) {
            System.out.println("\n=== Shipper Management ===");
            System.out.println("1. Add New Shipper");
            System.out.println("2. Show All Shippers");
            System.out.println("3. Update Shipper Phone");
            System.out.println("4. Delete Shipper");
            System.out.println("5. Exit");

            int choice = ConsoleHelper.promptForInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    String name = ConsoleHelper.promptForString("Enter company name: ");
                    String phone = ConsoleHelper.promptForString("Enter phone: ");
                    Shipper newShipper = new Shipper(name, phone);
                    try {
                        int newId = dao.insertShipper(newShipper);
                        System.out.println("New Shipper ID: " + newId);
                    } catch (Exception e) {
                        System.out.println("Error inserting shipper: " + e.getMessage());
                    }
                    break;

                case 2:
                    try {
                        List<Shipper> shippers = dao.getAllShippers();
                        shippers.forEach(System.out::println);
                    } catch (Exception e) {
                        System.out.println("Error retrieving shippers: " + e.getMessage());
                    }
                    break;

                case 3:
                    int idToUpdate = ConsoleHelper.promptForInt("Enter Shipper ID to update: ");
                    String newPhone = ConsoleHelper.promptForString("Enter new phone number: ");
                    try {
                        dao.updatePhone(idToUpdate, newPhone);
                        System.out.println("Phone updated successfully.");
                    } catch (Exception e) {
                        System.out.println("Error updating phone: " + e.getMessage());
                    }
                    break;

                case 4:
                    int idToDelete = ConsoleHelper.promptForInt("Enter Shipper ID to delete (NOT 1–3): ");
                    try {
                        dao.deleteShipper(idToDelete);
                        System.out.println("Shipper deleted successfully.");
                    } catch (Exception e) {
                        System.out.println("Error deleting shipper: " + e.getMessage());
                    }
                    break;

                case 5:
                    running = false;
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
