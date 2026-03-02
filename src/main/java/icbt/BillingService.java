/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package icbt;

import java.util.List;

public class BillingService {

    private BillingDAO dao = new BillingDAO();
    private ReservationDAO reservationDAO = new ReservationDAO();

    public boolean createBill(int reservationId, double roomPrice, double additional) {

        Reservation r = reservationDAO.getReservation(reservationId);

        if (r == null)
            return false;

        int days = reservationDAO.calculateDays(r.check_in, r.check_out);

        double total = (days * roomPrice) + additional;

        Billing bill = new Billing();
        bill.reservation_id = reservationId;
        bill.number_of_days = days;
        bill.room_price_per_day = roomPrice;
        bill.additional_expenses = additional;
        bill.total_amount = total;

        return dao.addBill(bill);
    }

    public Billing getBill(int reservationId) {
        return dao.getBillByReservation(reservationId);
    }

    public boolean deleteBill(int billId) {
        return dao.deleteBill(billId);
    }
    
    public List<Billing> getAllBills() {
    return dao.getAllBills();
}

    public boolean updateBill(int billId, double roomPrice, double additional) {
    return dao.updateBill(billId, roomPrice, additional);
}
}
