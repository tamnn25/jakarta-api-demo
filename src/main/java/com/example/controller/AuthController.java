package com.example.controller;

import com.example.dto.UserDTO;
import com.example.service.UserService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AuthController {

    private final UserService service = new UserService();

    @POST
    @Path("/register")
    public Response register(UserDTO user) {
        if (user.getName() == null || user.getEmail() == null || user.getPassword() == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\":\"Name, Email and Password are required\"}")
                    .build();
        }
        UserDTO newUser = service.register(user);
        return Response.status(Response.Status.CREATED).entity(newUser).build();
    }

    @POST
    @Path("/login")
    public Response login(UserDTO user) {
        if (user.getEmail() == null || user.getPassword() == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\":\"Email and Password are required\"}")
                    .build();
        }
        UserDTO logged = service.login(user.getEmail(), user.getPassword());
        if (logged == null) {
            return Response.status(Response.Status.UNAUTHORIZED)
                    .entity("{\"error\":\"Invalid credentials\"}")
                    .build();
        }
        return Response.ok(logged).build(); // later can return JWT token
    }
}
