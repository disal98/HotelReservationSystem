/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package icbt;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import java.util.List;

@Path("billing")
public class BillingResource {

    BillingService service = new BillingService();

    @POST
    @Produces(MediaType.TEXT_PLAIN)
    public Response createBill(
            @QueryParam("reservationId") int reservationId,
            @QueryParam("roomPrice") double roomPrice,
            @QueryParam("additional") double additional) {

        boolean created = service.createBill(reservationId, roomPrice, additional);

        if (created)
            return Response.ok("Bill Created Successfully").build();
        else
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Invalid Reservation ID")
                    .build();
    }

    @GET
    @Path("{reservationId}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getBill(@PathParam("reservationId") int reservationId) {

        Billing bill = service.getBill(reservationId);

        if (bill != null)
            return Response.ok(bill).build();
        else
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Bill Not Found")
                    .build();
    }

    @DELETE
    @Path("{billId}")
    @Produces(MediaType.TEXT_PLAIN)
    public Response deleteBill(@PathParam("billId") int billId) {

        boolean deleted = service.deleteBill(billId);

        if (deleted)
            return Response.ok("Bill Deleted").build();
        else
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Bill Not Found")
                    .build();
    }
    
    
    
@GET
@Path("all")
@Produces(MediaType.APPLICATION_JSON)
public Response getAllBills() {

    List<Billing> list = service.getAllBills();
    return Response.ok(list).build();
}




@PUT
@Path("{billId}")
@Produces(MediaType.TEXT_PLAIN)
public Response updateBill(
        @PathParam("billId") int billId,
        @QueryParam("roomPrice") double roomPrice,
        @QueryParam("additional") double additional) {

    boolean updated = service.updateBill(billId, roomPrice, additional);

    if (updated)
        return Response.ok("Bill Updated Successfully").build();
    else
        return Response.status(Response.Status.NOT_FOUND)
                .entity("Bill Not Found")
                .build();
}
}
