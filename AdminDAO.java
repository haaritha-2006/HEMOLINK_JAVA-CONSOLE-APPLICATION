package dao;

// Import Admin model because we will create/return an Admin object
import model.Admin;

// Import DBConnection because we need to connect Java with MySQL
import util.DBConnection;

// JDBC classes
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


/*
 DAO = Data Access Object.

 This class communicates with the admins table.

 Java
   ↓
 AdminDAO
   ↓
 admins table
*/

public class AdminDAO {


    /*
     LOGIN METHOD

     This method receives:

     username entered in console
     password entered in console

     Then checks:

     Does this username + password exist
     in the admins table?

     If YES → return Admin object

     If NO → return null
    */

    public Admin login(String username, String password) {


        /*
         SQL LOGIN QUERY

         This query checks the admins table.

         ? → username entered by user
         ? → password entered by user

         If both match a row → login successful.
        */

        String sql =
                "SELECT * FROM admins " +
                "WHERE username = ? AND password = ?";


        try {

            /*
             STEP 1

             Get database connection.

             DBConnection already contains:

             URL
             username
             password

             So we simply call:
            */

            Connection con = DBConnection.getConnection();


            /*
             STEP 2

             Send SQL query to MySQL.

             PreparedStatement allows us
             to put values into the ? placeholders.
            */

            PreparedStatement ps =
                    con.prepareStatement(sql);


            /*
             STEP 3

             Put console username into first ?

             SQL:

             WHERE username = ?

                              ↑
                            admin
            */

            ps.setString(1, username);


            /*
             STEP 4

             Put console password into second ?

             SQL:

             AND password = ?

                            ↑
                         admin123
            */

            ps.setString(2, password);


            /*
             STEP 5

             Execute SELECT query.

             Because SELECT returns data,
             we store the result in ResultSet.
            */

            ResultSet rs = ps.executeQuery();


            /*
             STEP 6

             rs.next() checks:

             Is there at least one matching row?

             TRUE
             ↓
             username + password matched

             FALSE
             ↓
             No matching admin
            */

            if (rs.next()) {


                /*
                 STEP 7

                 Login successful.

                 Create an Admin object
                 to store the data returned
                 from the database.
                */

                Admin admin = new Admin();


                /*
                 STEP 8

                 Read admin_id from ResultSet
                 and store it in the Admin object.

                 Database → Java object
                */

                admin.setAdminId(
                        rs.getInt("admin_id")
                );


                // Get username from database
                admin.setUsername(
                        rs.getString("username")
                );


                // Get password from database
                admin.setPassword(
                        rs.getString("password")
                );


                /*
                 STEP 9

                 Return the Admin object.

                 This goes back to:

                 Main
                   ↓
                 AdminService
                   ↓
                 AdminDAO
                   ↓
                 Admin object returned
                */

                return admin;
            }


            /*
             If rs.next() is FALSE,
             there is no matching row.

             So we don't return Admin here.

             Execution goes to:

             return null;
            */

            rs.close();
            ps.close();
            con.close();


        } catch (SQLException e) {

            // If any database error happens
            System.out.println(
                    "Error while logging in"
            );

            e.printStackTrace();
        }


        /*
         No matching username/password.

         null means:

         "No Admin object was found."
        */

        return null;
    }
}