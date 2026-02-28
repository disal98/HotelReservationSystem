/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package icbt;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("reservation")
public class ReservationResource {

    private ReservationService service = new ReservationService();

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.TEXT_PLAIN)
    public Response addReservation(Reservation reservation) {

        boolean created = service.createReservation(reservation);

        if (created) {
            return Response.ok("Reservation Added Successfully").build();
        } else {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Failed to Add Reservation")
                    .build();
        }
    }

    @GET
    @Path("{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getReservation(@PathParam("id") int id) {

        Reservation r = service.findReservation(id);

        if (r != null) {
            return Response.ok(r).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Reservation Not Found")
                    .build();
        }
    }
}