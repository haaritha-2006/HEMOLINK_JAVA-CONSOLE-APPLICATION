package dao;

import model.BloodRequest;
import util.DBConnection;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BloodRequestDAO {

    // ADD BLOOD REQUEST
    public void addBloodRequest(BloodRequest request) {

        String sql =
                "INSERT INTO blood_requests " +
                "(receiver_id, blood_group, units_required, " +
                "location, urgency, status) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, request.getReceiverId());
            ps.setString(2, request.getBloodGroup());
            ps.setInt(3, request.getUnitsRequired());
            ps.setString(4, request.getLocation());
            ps.setString(5, request.getUrgency());
            ps.setString(6, request.getStatus());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Blood request created successfully");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println("Error while creating blood request");
            e.printStackTrace();
        }
    }


    // GET ALL BLOOD REQUESTS
    public List<BloodRequest> getAllRequests() {

        List<BloodRequest> requests =
                new ArrayList<>();

        String sql = "SELECT * FROM blood_requests";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                BloodRequest request =
                        new BloodRequest();

                request.setRequestId(
                        rs.getInt("request_id")
                );

                request.setReceiverId(
                        rs.getInt("receiver_id")
                );

                request.setBloodGroup(
                        rs.getString("blood_group")
                );

                request.setUnitsRequired(
                        rs.getInt("units_required")
                );

                request.setLocation(
                        rs.getString("location")
                );

                request.setUrgency(
                        rs.getString("urgency")
                );

                request.setStatus(
                        rs.getString("status")
                );

                request.setRequestDateTime(
                        rs.getObject(
                                "request_date_time",
                                LocalDateTime.class
                        )
                );

                requests.add(request);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println("Error while getting requests");
            e.printStackTrace();
        }

        return requests;
    }


    // GET BLOOD REQUEST BY ID
    public BloodRequest getRequestById(int requestId) {

        String sql =
                "SELECT * FROM blood_requests " +
                "WHERE request_id = ?";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, requestId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                BloodRequest request =
                        new BloodRequest();

                request.setRequestId(
                        rs.getInt("request_id")
                );

                request.setReceiverId(
                        rs.getInt("receiver_id")
                );

                request.setBloodGroup(
                        rs.getString("blood_group")
                );

                request.setUnitsRequired(
                        rs.getInt("units_required")
                );

                request.setLocation(
                        rs.getString("location")
                );

                request.setUrgency(
                        rs.getString("urgency")
                );

                request.setStatus(
                        rs.getString("status")
                );

                request.setRequestDateTime(
                        rs.getObject(
                                "request_date_time",
                                LocalDateTime.class
                        )
                );

                return request;
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println("Error while finding request");
            e.printStackTrace();
        }

        return null;
    }


    // UPDATE REQUEST STATUS
    public void updateRequestStatus(
            int requestId,
            String status) {

        String sql =
                "UPDATE blood_requests " +
                "SET status = ? " +
                "WHERE request_id = ?";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, status);
            ps.setInt(2, requestId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println(
                        "Request status updated successfully"
                );
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println(
                    "Error while updating request status"
            );

            e.printStackTrace();
        }
    }
}