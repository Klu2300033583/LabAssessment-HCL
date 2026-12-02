
package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DatabaseConnection {

    public static void main(String[] args) {

        String host = "localhost";
        String port = "3306";

        String url = "jdbc:mysql://" + host + ":" + port + "/qadbt";

        String username = "root";
        String password = "root";

        try {

            // Step 1: Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Establish database connection
            Connection con = DriverManager.getConnection(
                    url, username, password);

            System.out.println("Database Connected Successfully!");

            // Step 3: Create statement
            Statement s = con.createStatement();

            // Step 4: Fetch details from database
            ResultSet rs = s.executeQuery(
                    "SELECT * FROM gitcredentials WHERE name='Venusri'");

            // Step 5: Display retrieved data
            while (rs.next()) {

                System.out.println("----------------------");

                System.out.println("ID: " + rs.getInt("id"));

                System.out.println("Name: " + rs.getString("name"));

                System.out.println("Username: " + rs.getString("username"));

                System.out.println("Password: " + rs.getString("password"));
            }

            // Step 6: Close resources
            rs.close();
            s.close();
            con.close();

            System.out.println("----------------------");
            System.out.println("Database Connection Closed!");

        } catch (Exception e) {

            System.out.println("Database Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
