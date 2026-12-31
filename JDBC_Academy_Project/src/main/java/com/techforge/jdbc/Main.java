// package com.techforge.jdbc;

// import java.sql.Connection;  
// import java.sql.PreparedStatement;
// import java.sql.ResultSet;

// public class Main {

//     public static void main(String[] args) {

//         String query = "SELECT * FROM car_challan_details";

//         try (Connection con = DBConnection.getConnection()) {

//             if (con == null) {
//                 return;
//             }

//             PreparedStatement ps = con.prepareStatement(query);

//             ResultSet rs = ps.executeQuery();

//             System.out.println("\n===== CAR CHALLAN DETAILS =====");

//             while (rs.next()) {

//                 System.out.println("------------------------------");

//                 System.out.println("Brand: " +
//                         rs.getString("Brand"));

//                 System.out.println("Vehicle ID: " +
//                         rs.getInt("Vehicle_id"));

//                 System.out.println("Chassis Number: " +
//                         rs.getString("Chais_number"));

//                 System.out.println("Total Challans: " +
//                         rs.getInt("Total_no_of_challan"));

//                 System.out.println("Challan Category: " +
//                         rs.getString("Challan_category"));

//                 System.out.println("Category Amount: " +
//                         rs.getBigDecimal("Challan_category_amount"));

//                 System.out.println("Total Amount: " +
//                         rs.getBigDecimal("Total_amount"));

//                 System.out.println("Owner Name: " +
//                         rs.getString("Vehicle_owner_name"));

//                 System.out.println("Owner Mobile: " +
//                         rs.getString("Vehicle_owner_number"));
//             }

//             rs.close();
//             ps.close();

//         } catch (Exception e) {
//             e.printStackTrace();
//         }
//     }
// }
package com.techforge.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
        private static final String DB_URL = "jdbc:mysql://localhost:3306/vehicle_db";
        private static final String DB_USERNAME = "root";
        private static final String DB_PASSWORD = "it123";

        public static Connection getConnection() throws SQLException {
                return DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
        }

        // 1. INSERT using CarChallanDetail object
        public static int insertVehicle(Connection conn, CarChallanDetail detail) throws SQLException {
                String sql = "INSERT INTO vehicles (" +
                                "Brand, Vehicle_id, Chais_number, Total_no_of_challan, " +
                                "Challan_category, Challan_category_amount, Total_amount, " +
                                "Vehicle_owner_name, Vehicle_owner_number" +
                                ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

                try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                        pstmt.setString(1, detail.getBrand());
                        pstmt.setInt(2, detail.getVehicleId());
                        pstmt.setString(3, detail.getChaisNumber());
                        pstmt.setInt(4, detail.getTotalNoOfChallan());
                        pstmt.setString(5, detail.getChallanCategory());
                        pstmt.setDouble(6, detail.getChallanCategoryAmount());
                        pstmt.setDouble(7, detail.getTotalAmount());
                        pstmt.setString(8, detail.getVehicleOwnerName());
                        pstmt.setString(9, detail.getVehicleOwnerNumber());
                        return pstmt.executeUpdate();
                }
        }

        // 2. READ into a list of CarChallanDetail objects
        public static List<CarChallanDetail> readVehicles(Connection conn) throws SQLException {
                String sql = "SELECT Brand, Vehicle_id, Chais_number, Total_no_of_challan, " +
                                "Challan_category, Challan_category_amount, Total_amount, " +
                                "Vehicle_owner_name, Vehicle_owner_number FROM vehicles";

                List<CarChallanDetail> list = new ArrayList<>();
                try (PreparedStatement pstmt = conn.prepareStatement(sql);
                                ResultSet rs = pstmt.executeQuery()) {

                        while (rs.next()) {
                                CarChallanDetail detail = new CarChallanDetail(
                                                rs.getString("Brand"),
                                                rs.getInt("Vehicle_id"),
                                                rs.getString("Chais_number"),
                                                rs.getInt("Total_no_of_challan"),
                                                rs.getString("Challan_category"),
                                                rs.getDouble("Challan_category_amount"),
                                                rs.getDouble("Total_amount"),
                                                rs.getString("Vehicle_owner_name"),
                                                rs.getString("Vehicle_owner_number"));
                                list.add(detail);
                        }
                }
                return list;
        }

        // 3. MODIFY (UPDATE)
        public static int modifyVehicleChallan(
                        Connection conn,
                        int vehicleId,
                        int totalNoOfChallan,
                        String challanCategory,
                        double challanCategoryAmount,
                        double totalAmount) throws SQLException {
                String sql = "UPDATE vehicles SET " +
                                "Total_no_of_challan = ?, " +
                                "Challan_category = ?, " +
                                "Challan_category_amount = ?, " +
                                "Total_amount = ? " +
                                "WHERE Vehicle_id = ?";

                try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                        pstmt.setInt(1, totalNoOfChallan);
                        pstmt.setString(2, challanCategory);
                        pstmt.setDouble(3, challanCategoryAmount);
                        pstmt.setDouble(4, totalAmount);
                        pstmt.setInt(5, vehicleId);
                        return pstmt.executeUpdate();
                }
        }

        // 4. REMOVE (DELETE)
        public static int removeVehicle(Connection conn, int vehicleId) throws SQLException {
                String sql = "DELETE FROM vehicles WHERE Vehicle_id = ?";
                try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                        pstmt.setInt(1, vehicleId);
                        return pstmt.executeUpdate();
                }
        }

        private static int readInt(Scanner scanner, String prompt) {
                while (true) {
                        System.out.print(prompt);
                        String input = scanner.nextLine().trim();
                        try {
                                return Integer.parseInt(input);
                        } catch (NumberFormatException e) {
                                System.out.println("Invalid whole number. Please try again.");
                        }
                }
        }

        private static double readDouble(Scanner scanner, String prompt) {
                while (true) {
                        System.out.print(prompt);
                        String input = scanner.nextLine().trim();
                        try {
                                return Double.parseDouble(input);
                        } catch (NumberFormatException e) {
                                System.out.println("Invalid decimal number. Please try again.");
                        }
                }
        }

        private static String readLine(Scanner scanner, String prompt) {
                System.out.print(prompt);
                return scanner.nextLine().trim();
        }

        public static void main(String[] args) {
                System.out.println("Starting JDBC Application....");

                try (Connection connection = getConnection();
                                Scanner scanner = new Scanner(System.in)) {

                        System.out.println("Database Connected Successfully!");
                        System.out.println("Database Name :" + connection.getCatalog());
                        System.out.println("Connection Status: " + !connection.isClosed());

                        boolean running = true;
                        while (running) {
                                System.out.println("\n=== Vehicle Challan Menu ===");
                                System.out.println("1. Insert Vehicle");
                                System.out.println("2. Read All Vehicles");
                                System.out.println("3. Modify Vehicle Challan");
                                System.out.println("4. Remove Vehicle");
                                System.out.println("5. Exit");

                                int choice = readInt(scanner, "Choose an option (1-5): ");

                                try {
                                        switch (choice) {
                                                case 1: {
                                                        String brand = readLine(scanner, "Brand: ");
                                                        int vehicleId = readInt(scanner, "Vehicle_id: ");
                                                        String chaisNumber = readLine(scanner, "Chais_number: ");
                                                        int totalChallans = readInt(scanner, "Total_no_of_challan: ");
                                                        String category = readLine(scanner, "Challan_category: ");
                                                        double categoryAmount = readDouble(scanner,
                                                                        "Challan_category_amount: ");
                                                        double totalAmount = readDouble(scanner, "Total_amount: ");
                                                        String ownerName = readLine(scanner, "Vehicle_owner_name: ");
                                                        String ownerNumber = readLine(scanner,
                                                                        "Vehicle_owner_number: ");

                                                        CarChallanDetail detail = new CarChallanDetail(
                                                                        brand, vehicleId, chaisNumber, totalChallans,
                                                                        category, categoryAmount, totalAmount,
                                                                        ownerName, ownerNumber);
                                                        int rows = insertVehicle(connection, detail);
                                                        System.out.println("Inserted rows: " + rows);
                                                        break;
                                                }
                                                case 2: {
                                                        List<CarChallanDetail> vehicles = readVehicles(connection);
                                                        System.out.println("\n--- Vehicles in Database ---");
                                                        if (vehicles.isEmpty()) {
                                                                System.out.println("No records found.");
                                                        } else {
                                                                for (CarChallanDetail v : vehicles) {
                                                                        System.out.println(v);
                                                                }
                                                        }
                                                        break;
                                                }
                                                case 3: {
                                                        int vehicleId = readInt(scanner,
                                                                        "Enter Vehicle_id to modify: ");
                                                        int totalChallans = readInt(scanner,
                                                                        "New Total_no_of_challan: ");
                                                        String category = readLine(scanner, "New Challan_category: ");
                                                        double categoryAmount = readDouble(scanner,
                                                                        "New Challan_category_amount: ");
                                                        double totalAmount = readDouble(scanner, "New Total_amount: ");

                                                        int rows = modifyVehicleChallan(
                                                                        connection, vehicleId, totalChallans,
                                                                        category, categoryAmount, totalAmount);
                                                        System.out.println(rows > 0 ? "Updated rows: " + rows
                                                                        : "No vehicle found with ID " + vehicleId);
                                                        break;
                                                }
                                                case 4: {
                                                        int vehicleId = readInt(scanner,
                                                                        "Enter Vehicle_id to remove: ");
                                                        int rows = removeVehicle(connection, vehicleId);
                                                        System.out.println(rows > 0 ? "Removed rows: " + rows
                                                                        : "No vehicle found with ID " + vehicleId);
                                                        break;
                                                }
                                                case 5: {
                                                        running = false;
                                                        System.out.println("Exiting application.");
                                                        break;
                                                }
                                                default:
                                                        System.out.println("Please choose a number between 1 and 5.");
                                        }
                                } catch (SQLException e) {
                                        System.out.println("SQL Operation Failed: " + e.getMessage());
                                }
                        }

                } catch (SQLException e) {
                        System.out.println("Database Connection Failed");
                        System.out.println("Error:" + e.getMessage());
                        System.out.println("Please check MySQL service, database name, username and password");
                }
        }
}