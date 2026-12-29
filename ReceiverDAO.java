package dao;

import model.Receiver;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReceiverDAO {

    public void addReceiver(Receiver receiver) {

        String sql =
                "INSERT INTO receivers " +
                "(name, age, gender, blood_group, phone_number, location) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, receiver.getName());
            ps.setInt(2, receiver.getAge());
            ps.setString(3, receiver.getGender());
            ps.setString(4, receiver.getBloodGroup());
            ps.setString(5, receiver.getPhoneNumber());
            ps.setString(6, receiver.getLocation());

            ps.executeUpdate();

            System.out.println("Receiver added successfully");

            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public List<Receiver> getAllReceivers() {

        List<Receiver> receivers =
                new ArrayList<>();

        String sql = "SELECT * FROM receivers";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Receiver receiver = new Receiver();

                receiver.setReceiverId(
                        rs.getInt("receiver_id")
                );

                receiver.setName(
                        rs.getString("name")
                );

                receiver.setAge(
                        rs.getInt("age")
                );

                receiver.setGender(
                        rs.getString("gender")
                );

                receiver.setBloodGroup(
                        rs.getString("blood_group")
                );

                receiver.setPhoneNumber(
                        rs.getString("phone_number")
                );

                receiver.setLocation(
                        rs.getString("location")
                );

                receivers.add(receiver);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return receivers;
    }


    public Receiver getReceiverById(int receiverId) {

        String sql =
                "SELECT * FROM receivers WHERE receiver_id=?";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, receiverId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Receiver receiver =
                        new Receiver();

                receiver.setReceiverId(
                        rs.getInt("receiver_id")
                );

                receiver.setName(
                        rs.getString("name")
                );

                receiver.setAge(
                        rs.getInt("age")
                );

                receiver.setGender(
                        rs.getString("gender")
                );

                receiver.setBloodGroup(
                        rs.getString("blood_group")
                );

                receiver.setPhoneNumber(
                        rs.getString("phone_number")
                );

                receiver.setLocation(
                        rs.getString("location")
                );

                return receiver;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}