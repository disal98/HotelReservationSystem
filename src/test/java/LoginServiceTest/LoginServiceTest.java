/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package LoginServiceTest;

import icbt.LoginService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LoginServiceTest {

    LoginService loginService = new LoginService();

    @Test
    public void testValidLogin() {
        boolean result = loginService.authenticate("admin", "admin123");
        assertTrue(result);
    }

    @Test
    public void testInvalidPassword() {
        boolean result = loginService.authenticate("admin", "wrong123");
        assertFalse(result);
    }

    @Test
    public void testEmptyUsername() {
        boolean result = loginService.authenticate("", "admin123");
        assertFalse(result);
    }

    @Test
    public void testEmptyPassword() {
        boolean result = loginService.authenticate("admin", "");
        assertFalse(result);
    }
}