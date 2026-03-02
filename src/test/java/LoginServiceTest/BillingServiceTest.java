/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package LoginServiceTest;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import icbt.Billing;
import icbt.BillingService;
import icbt.Reservation;
import icbt.ReservationService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.sql.Date;

public class BillingServiceTest {

    BillingService billingService = new BillingService();
    ReservationService reservationService = new ReservationService();

    // ✅ First create a reservation to use for billing
    private int createTestReservation() {

        Reservation r = new Reservation();
        r.guest_name = "Billing Test User";
        r.address = "Kandy";
        r.contact_number = "0711111111";
        r.room_type = "Standard";
        r.check_in = Date.valueOf("2026-03-01");
        r.check_out = Date.valueOf("2026-03-04");

        reservationService.createReservation(r);

        // assuming latest inserted ID is returned like this
        Reservation saved = reservationService.findLatestReservation();
        return saved.reservation_id;
    }

    // ✅ Test Create Bill
    @Test
    public void testCreateBillValid() {

        int reservationId = createTestReservation();

        boolean result = billingService.createBill(reservationId, 5000, 1000);

        assertTrue(result);
    }

    // ❌ Invalid Reservation ID
    @Test
    public void testCreateBillInvalidReservation() {

        boolean result = billingService.createBill(99999, 5000, 1000);

        assertFalse(result);
    }

    // ✅ Test Get All Bills
    @Test
    public void testGetAllBills() {

        assertNotNull(billingService.getAllBills());
    }

    // ❌ Test Get Non Existing Bill
    @Test
    public void testGetNonExistingBill() {

        Billing b = billingService.getBill(99999);

        assertNull(b);
    }

    // ✅ Test Update Bill
    @Test
    public void testUpdateBill() {

        int reservationId = createTestReservation();
        billingService.createBill(reservationId, 4000, 500);

        Billing created = billingService.getBill(reservationId);

        boolean updated = billingService.updateBill(
                created.bill_id,
                6000,
                1000
        );

        assertTrue(updated);
    }

    // ❌ Update Non Existing
    @Test
    public void testUpdateNonExistingBill() {

        boolean result = billingService.updateBill(99999, 5000, 1000);

        assertFalse(result);
    }

    // ✅ Delete Bill
    @Test
    public void testDeleteBill() {

        int reservationId = createTestReservation();
        billingService.createBill(reservationId, 3000, 500);

        Billing created = billingService.getBill(reservationId);

        boolean deleted = billingService.deleteBill(created.bill_id);

        assertTrue(deleted);
    }

    // ❌ Delete Non Existing
    @Test
    public void testDeleteNonExistingBill() {

        boolean deleted = billingService.deleteBill(99999);

        assertFalse(deleted);
    }
}