/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package icbt;

public class LoginService {

    private UserDAO userDAO = new UserDAO();

    public boolean authenticate(String username, String password) {
        // business rules can go here later
        return userDAO.validateUser(username, password);
    }
}
