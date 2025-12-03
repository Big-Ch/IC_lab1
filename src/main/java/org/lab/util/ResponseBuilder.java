package org.lab.util;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

public class ResponseBuilder {
    public static Response serverError(String text) {
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity(text)
                .type(MediaType.TEXT_PLAIN)
                .build();
    }

    public static Response unauthorized(String text) {
        return Response.status(Response.Status.UNAUTHORIZED)
                .entity(text)
                .type(MediaType.TEXT_PLAIN)
                .build();
    }

    public static Response forbidden(String text) {
        return Response.status(Response.Status.FORBIDDEN)
                .entity(text)
                .type(MediaType.TEXT_PLAIN)
                .build();
    }

    public static Response ok(String text) {
        return Response.ok()
                .entity(text)
                .type(MediaType.TEXT_PLAIN)
                .build();
    }
}
