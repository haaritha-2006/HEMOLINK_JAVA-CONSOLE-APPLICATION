package dao;

import model.Donor;
import util.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DonorDAO {

    // ADD DONOR
    public void addDonor(Donor donor) {

        String sql = "INSERT INTO donors " +
                "(name, age, gender, blood_group, phone_number, " +
                "location, availability, last_donation_date) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, donor.getName());
            ps.setInt(2, donor.getAge());
            ps.setString(3, donor.getGender());
            ps.setString(4, donor.getBloodGroup());
            ps.setString(5, donor.getPhoneNumber());
            ps.setString(6, donor.getLocation());
            ps.setBoolean(7, donor.isAvailability());
            ps.setObject(8, donor.getLastDonationDate());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Donor added successfully");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println("Error while adding donor");
            e.printStackTrace();
        }
    }


    // GET ALL DONORS
    public List<Donor> getAllDonors() {

        List<Donor> donors = new ArrayList<>();

        String sql = "SELECT * FROM donors";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Donor donor = new Donor();

                donor.setDonorId(rs.getInt("donor_id"));
                donor.setName(rs.getString("name"));
                donor.setAge(rs.getInt("age"));
                donor.setGender(rs.getString("gender"));
                donor.setBloodGroup(rs.getString("blood_group"));
                donor.setPhoneNumber(rs.getString("phone_number"));
                donor.setLocation(rs.getString("location"));
                donor.setAvailability(rs.getBoolean("availability"));

                LocalDate lastDonationDate =
                        rs.getObject(
                                "last_donation_date",
                                LocalDate.class
                        );

                donor.setLastDonationDate(lastDonationDate);

                donors.add(donor);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println("Error while getting donors");
            e.printStackTrace();
        }

        return donors;
    }


    // GET DONOR BY ID
    public Donor getDonorById(int donorId) {

        String sql =
                "SELECT * FROM donors WHERE donor_id = ?";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, donorId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Donor donor = new Donor();

                donor.setDonorId(rs.getInt("donor_id"));
                donor.setName(rs.getString("name"));
                donor.setAge(rs.getInt("age"));
                donor.setGender(rs.getString("gender"));
                donor.setBloodGroup(rs.getString("blood_group"));
                donor.setPhoneNumber(rs.getString("phone_number"));
                donor.setLocation(rs.getString("location"));
                donor.setAvailability(
                        rs.getBoolean("availability")
                );

                donor.setLastDonationDate(
                        rs.getObject(
                                "last_donation_date",
                                LocalDate.class
                        )
                );

                return donor;
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }


    // UPDATE DONOR
    public void updateDonor(Donor donor) {

        String sql =
                "UPDATE donors SET " +
                "name=?, age=?, gender=?, blood_group=?, " +
                "phone_number=?, location=?, availability=?, " +
                "last_donation_date=? " +
                "WHERE donor_id=?";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, donor.getName());
            ps.setInt(2, donor.getAge());
            ps.setString(3, donor.getGender());
            ps.setString(4, donor.getBloodGroup());
            ps.setString(5, donor.getPhoneNumber());
            ps.setString(6, donor.getLocation());
            ps.setBoolean(7, donor.isAvailability());
            ps.setObject(8, donor.getLastDonationDate());

            ps.setInt(9, donor.getDonorId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Donor updated successfully");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    // DELETE DONOR
    public void deleteDonor(int donorId) {

        String sql =
                "DELETE FROM donors WHERE donor_id=?";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, donorId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Donor deleted successfully");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}