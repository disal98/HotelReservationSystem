/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package LoginServiceTest;

import icbt.Reservation;
import icbt.ReservationService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.sql.Date;

/**
 *
 * @author disal
 */
public class ReservationServiceTest {

    ReservationService service = new ReservationService();

    @Test
    public void testValidReservation() {

        Reservation r = new Reservation();
        r.guest_name = "Test User";
        r.address = "Colombo";
        r.contact_number = "0771234567";
        r.room_type = "Deluxe";
        r.check_in = Date.valueOf("2026-03-01");
        r.check_out = Date.valueOf("2026-03-05");

        boolean result = service.createReservation(r);

        assertTrue(result);
    }

    @Test
    public void testEmptyGuestName() {

        Reservation r = new Reservation();
        r.guest_name = "";
        r.address = "Colombo";
        r.contact_number = "0771234567";
        r.room_type = "Deluxe";
        r.check_in = Date.valueOf("2026-03-01");
        r.check_out = Date.valueOf("2026-03-05");

        boolean result = service.createReservation(r);

        assertFalse(result);
    }

    @Test
    public void testInvalidDateRange() {

        Reservation r = new Reservation();
        r.guest_name = "Test User";
        r.address = "Colombo";
        r.contact_number = "0771234567";
        r.room_type = "Deluxe";
        r.check_in = Date.valueOf("2026-03-05");
        r.check_out = Date.valueOf("2026-03-01");

        boolean result = service.createReservation(r);

        assertFalse(result);
    }

    @Test
    public void testFindNonExistingReservation() {

        Reservation r = service.findReservation(99999);

        assertNull(r);
    }
}