package com.pluralsight.Persistance;

import com.pluralsight.Model.Shipper;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ShipperDAO {

    private DataSource ds;
    // This stores the DataSource object.
    // A DataSource is what gives us database connections.


    public ShipperDAO(DataSource ds) {
        this.ds = ds;
    }
    // When we create a shipperDAO, we pass in a DataSource
    // and save it so we can use it in all methods.

    public int insertShipper(Shipper s) throws SQLException{
        // This method inserts a new shipper into the database
        // and returns the new ShipperID.

    String sql = "INSERT INTO shippers (CompanyName, Phone) VALUES (?, ?)";
        // SQL statement with ? placeholders for name and phone.

     try (Connection connection = ds.getConnection();
          // Opens a database connection (automatically closed after try)

          PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
         // Creates a PreparedStatement that also returns the generated primary key.

         statement.setString(1, s.getName());
         // Fill in the first ? with the shipper's name
         statement.setString(2, s.getPhone());
         // Fill in the second ? with the shipper's phone number

         statement.executeUpdate();
         // Runs the SQL INSERT command

         ResultSet keys = statement.getGeneratedKeys();
         // Get the automatically generated ShipperID

         if (keys.next()){
             return keys.getInt(1);
             // Return the new ID (first column)
         }
     }
     return -1;
     // If something goes wrong or no key is returned

    }

    public List<Shipper> getAllShippers() throws SQLException {
        // This method returns a list of all shippers in the database.

        List<Shipper> list = new ArrayList<>();
        // Create a list to store shipper objects

        String sql = "SELECT ShipperID, CompanyName, Phone FROM shippers";
        // SQL query to get all shippers

        try (Connection conn = ds.getConnection();
             // Open connection
             PreparedStatement stmt = conn.prepareStatement(sql);
             // Prepare the SELECT statement
             ResultSet rs = stmt.executeQuery()) {
            // Execute the query and store the results

            while (rs.next()) {
                // Loop through each row in the result set

                list.add(new Shipper(
                        rs.getInt("ShipperID"),
                        // Get the ShipperID from this row
                        rs.getString("CompanyName"),
                        // Get the name from this row
                        rs.getString("Phone")
                        // Get the phone number from this row
                ));
            }
        }
        return list;
        // Return the list of all shippers
    }

    public void updatePhone(int id, String phone) throws SQLException {
        // This method updates the phone number for a specific shipper.

        String sql = "UPDATE shippers SET Phone = ? WHERE ShipperID = ?";
        // SQL update statement

        try (Connection conn = ds.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, phone);
            // Replace first ? with the new phone number

            stmt.setInt(2, id);
            // Replace second ? with the shipper's ID

            stmt.executeUpdate();
            // Run the UPDATE command
        }
    }

    public void deleteShipper(int id) throws SQLException {
        // This method deletes a shipper by ID.

        String sql = "DELETE FROM shippers WHERE ShipperID = ?";
        // SQL delete command

        try (Connection conn = ds.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            // Fill in the ? with the ID of the shipper we want to delete

            stmt.executeUpdate();
            // Run the DELETE command
        }


    }
    }
