/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package icbt;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BillingDAO {

    public boolean addBill(Billing bill) {

        String sql = "INSERT INTO billing (reservation_id, number_of_days, room_price_per_day, additional_expenses, total_amount) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, bill.reservation_id);
            ps.setInt(2, bill.number_of_days);
            ps.setDouble(3, bill.room_price_per_day);
            ps.setDouble(4, bill.additional_expenses);
            ps.setDouble(5, bill.total_amount);

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public Billing getBillByReservation(int reservationId) {

        String sql = "SELECT * FROM billing WHERE reservation_id = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, reservationId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Billing b = new Billing();
                b.bill_id = rs.getInt("bill_id");
                b.reservation_id = rs.getInt("reservation_id");
                b.number_of_days = rs.getInt("number_of_days");
                b.room_price_per_day = rs.getDouble("room_price_per_day");
                b.additional_expenses = rs.getDouble("additional_expenses");
                b.total_amount = rs.getDouble("total_amount");
                return b;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean deleteBill(int billId) {

    String sql = "DELETE FROM billing WHERE bill_id=?";

    try (Connection con = DBUtil.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, billId);

        int rowsAffected = ps.executeUpdate();

        return rowsAffected > 0;  // ✅ Only true if something deleted

    } catch (Exception e) {
        e.printStackTrace();
    }

    return false;
}
    
    
    
    
    
    
    public List<Billing> getAllBills() {

    List<Billing> list = new ArrayList<>();
    String sql = "SELECT * FROM billing";

    try (Connection con = DBUtil.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {

            Billing b = new Billing();
            b.bill_id = rs.getInt("bill_id");
            b.reservation_id = rs.getInt("reservation_id");
            b.number_of_days = rs.getInt("number_of_days");
            b.room_price_per_day = rs.getDouble("room_price_per_day");
            b.additional_expenses = rs.getDouble("additional_expenses");
            b.total_amount = rs.getDouble("total_amount");

            list.add(b);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}
    
    
    
    
    
    
    
    public boolean updateBill(int billId, double roomPrice, double additional) {

    String sql = "UPDATE billing SET room_price_per_day = ?, additional_expenses = ?, total_amount = ? WHERE bill_id = ?";

    try (Connection con = DBUtil.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        // First get existing bill
        Billing existing = getBillById(billId);
        if (existing == null) return false;

        double newTotal = (existing.number_of_days * roomPrice) + additional;

        ps.setDouble(1, roomPrice);
        ps.setDouble(2, additional);
        ps.setDouble(3, newTotal);
        ps.setInt(4, billId);

        ps.executeUpdate();
        return true;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}
    
    
    
    public Billing getBillById(int billId) {

    String sql = "SELECT * FROM billing WHERE bill_id = ?";

    try (Connection con = DBUtil.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, billId);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            Billing b = new Billing();
            b.bill_id = rs.getInt("bill_id");
            b.reservation_id = rs.getInt("reservation_id");
            b.number_of_days = rs.getInt("number_of_days");
            b.room_price_per_day = rs.getDouble("room_price_per_day");
            b.additional_expenses = rs.getDouble("additional_expenses");
            b.total_amount = rs.getDouble("total_amount");
            return b;
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return null;
}
}
