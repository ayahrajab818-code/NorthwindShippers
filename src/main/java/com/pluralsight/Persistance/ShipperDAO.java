package com.pluralsight.Persistance;

import com.pluralsight.Model.Shipper;

import javax.sql.DataSource;
import java.sql.*;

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



}
