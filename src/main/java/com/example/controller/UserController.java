package com.example.controller;

import com.example.dto.UserDTO;
import com.example.service.UserService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UserController {

    private final UserService service = new UserService();

    @GET
    public List<UserDTO> getAllUsers() {
        return service.getAllUsers();
    }

    @GET
    @Path("/{id}")
    public Response getUserById(@PathParam("id") int id) {
        UserDTO user = service.getUserById(id);
        if (user == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\":\"User not found\"}")
                    .build();
        }
        return Response.ok(user).build();
    }

    @POST
    public Response createUser(UserDTO user) {
        UserDTO newUser = service.addUser(user);
        return Response.status(Response.Status.CREATED).entity(newUser).build();
    }
}
