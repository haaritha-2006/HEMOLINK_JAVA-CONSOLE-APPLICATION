package dao;

import model.Donation;
import util.DBConnection;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class DonationDAO {

    // ADD DONATION
    public void addDonation(Donation donation) {

        String sql =
                "INSERT INTO donations " +
                "(donor_id, request_id, units_donated) " +
                "VALUES (?, ?, ?)";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, donation.getDonorId());
            ps.setInt(2, donation.getRequestId());
            ps.setInt(3, donation.getUnitsDonated());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println(
                        "Donation recorded successfully"
                );
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println(
                    "Error while recording donation"
            );
            e.printStackTrace();
        }
    }


    // GET ALL DONATIONS
    public List<Donation> getAllDonations() {

        List<Donation> donations =
                new ArrayList<>();

        String sql = "SELECT * FROM donations";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Donation donation =
                        new Donation();

                donation.setDonationId(
                        rs.getInt("donation_id")
                );

                donation.setDonorId(
                        rs.getInt("donor_id")
                );

                donation.setRequestId(
                        rs.getInt("request_id")
                );

                donation.setUnitsDonated(
                        rs.getInt("units_donated")
                );

                donation.setDonationDateTime(
                        rs.getObject(
                                "donation_date_time",
                                LocalDateTime.class
                        )
                );

                donations.add(donation);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println(
                    "Error while getting donations"
            );
            e.printStackTrace();
        }

        return donations;
    }


    // GET DONATIONS BY DONOR ID
    public List<Donation> getDonationsByDonorId(
            int donorId) {

        List<Donation> donations =
                new ArrayList<>();

        String sql =
                "SELECT * FROM donations " +
                "WHERE donor_id = ?";

        try {
            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, donorId);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                Donation donation =
                        new Donation();

                donation.setDonationId(
                        rs.getInt("donation_id")
                );

                donation.setDonorId(
                        rs.getInt("donor_id")
                );

                donation.setRequestId(
                        rs.getInt("request_id")
                );

                donation.setUnitsDonated(
                        rs.getInt("units_donated")
                );

                donation.setDonationDateTime(
                        rs.getObject(
                                "donation_date_time",
                                LocalDateTime.class
                        )
                );

                donations.add(donation);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println(
                    "Error while getting donor history"
            );
            e.printStackTrace();
        }

        return donations;
    }


    // GET DONATIONS BY REQUEST ID
    public List<Donation> getDonationsByRequestId(
            int requestId) {

        List<Donation> donations =
                new ArrayList<>();

        String sql =
                "SELECT * FROM donations " +
                "WHERE request_id = ?";

        try {
            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, requestId);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                Donation donation =
                        new Donation();

                donation.setDonationId(
                        rs.getInt("donation_id")
                );

                donation.setDonorId(
                        rs.getInt("donor_id")
                );

                donation.setRequestId(
                        rs.getInt("request_id")
                );

                donation.setUnitsDonated(
                        rs.getInt("units_donated")
                );

                donation.setDonationDateTime(
                        rs.getObject(
                                "donation_date_time",
                                LocalDateTime.class
                        )
                );

                donations.add(donation);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println(
                    "Error while getting request donation history"
            );
            e.printStackTrace();
        }

        return donations;
    }
}