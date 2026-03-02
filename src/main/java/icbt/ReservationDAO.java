/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package icbt;

import java.sql.*;
import java.util.*;

public class ReservationDAO {

    public boolean addReservation(Reservation reservation) {

        String sql = "INSERT INTO reservation (guest_name, address, contact_number, room_type, check_in, check_out) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, reservation.guest_name);
            ps.setString(2, reservation.address);
            ps.setString(3, reservation.contact_number);
            ps.setString(4, reservation.room_type);
            ps.setDate(5, reservation.check_in);
            ps.setDate(6, reservation.check_out);

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public Reservation getReservation(int id) {

        String sql = "SELECT * FROM reservation WHERE reservation_id = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Reservation r = new Reservation();

                r.reservation_id = rs.getInt("reservation_id");
                r.guest_name = rs.getString("guest_name");
                r.address = rs.getString("address");
                r.contact_number = rs.getString("contact_number");
                r.room_type = rs.getString("room_type");
                r.check_in = rs.getDate("check_in");
                r.check_out = rs.getDate("check_out");

                return r;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
    
    
  public int calculateDays(java.sql.Date checkIn, java.sql.Date checkOut) {

    long diff = checkOut.getTime() - checkIn.getTime();

    return (int) (diff / (1000 * 60 * 60 * 24));
}
}
