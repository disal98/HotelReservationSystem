/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/WebServices/GenericResource.java to edit this template
 */
package icbt;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("login")
public class LoginResource {

    private LoginService loginService = new LoginService();

    // TEST URL
    @jakarta.ws.rs.GET
    @Path("test")
    @Produces(MediaType.TEXT_PLAIN)
    public String test() {
        return "Login service is running";
    }

    // JSON LOGIN
   @POST
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public Response login(LoginRequest req) {

    boolean valid = loginService.authenticate(
        req.getUsername(),
        req.getPassword()
    );

    if (valid) {
        // return JSON string
        return Response.ok(
            "{\"status\":true,\"message\":\"Login Successful\"}",
            MediaType.APPLICATION_JSON
        ).build();
    } else {
        return Response.status(Response.Status.UNAUTHORIZED)
            .entity("{\"status\":false,\"message\":\"Invalid Credentials\"}")
            .type(MediaType.APPLICATION_JSON)
            .build();
    }
}
}