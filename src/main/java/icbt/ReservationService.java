/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package icbt;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ReservationService {

    private ReservationDAO dao = new ReservationDAO();

    public boolean createReservation(Reservation reservation) {

        // Validate guest name
        if (reservation.guest_name == null || reservation.guest_name.trim().isEmpty()) {
            return false;
        }

        // Validate address
        if (reservation.address == null || reservation.address.trim().isEmpty()) {
            return false;
        }

        // Validate contact
        if (reservation.contact_number == null || reservation.contact_number.trim().isEmpty()) {
            return false;
        }

        // Validate room type
        if (reservation.room_type == null || reservation.room_type.trim().isEmpty()) {
            return false;
        }

        // Validate dates
        if (reservation.check_in == null || reservation.check_out == null) {
            return false;
        }

        // Check-out must be AFTER check-in
        if (!reservation.check_out.after(reservation.check_in)) {
            return false;
        }

        return dao.addReservation(reservation);
    }

    public Reservation findReservation(int id) {
        return dao.getReservation(id);
    }
    
    
    public Reservation findLatestReservation() {

    String sql = "SELECT * FROM reservation ORDER BY reservation_id DESC LIMIT 1";

    try (Connection con = DBUtil.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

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
}