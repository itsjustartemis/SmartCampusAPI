package com.smartcampus.smartcampusapi;

import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

public class RoomNotEmptyException extends WebApplicationException {

    public RoomNotEmptyException(String message) {
        super(Response.status(Response.Status.CONFLICT)
                .type(MediaType.APPLICATION_JSON)
                .entity(new ApiError("Room not empty", message))
                .build());
    }
}