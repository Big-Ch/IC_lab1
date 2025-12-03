package org.lab.resource;

import jakarta.ejb.EJB;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.lab.json.CoordinatesJson;
import org.lab.mapper.CoordinatesMapper;
import org.lab.model.Coordinates;
import org.lab.repository.CoordinatesRepository;
import org.lab.util.ResponseBuilder;

import java.util.List;

@Path("/coordinates")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class CoordinatesResource {
    @EJB
    private CoordinatesRepository coordinatesRepository;
    @Inject
    private CoordinatesMapper coordinatesMapper;

    @GET
    @Path("/{id}")
    public Response getCoordinates(@PathParam("id") final long id) {
        Coordinates coordinates = coordinatesRepository.findById(id);
        if (coordinates == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(coordinatesMapper.toCoordinatesJson(coordinates)).build();
    }

    @GET
    public Response getAll() {
        List<Coordinates> res = coordinatesRepository.findAll();
        List<CoordinatesJson> response = coordinatesMapper.toCoordinatesJsonList(res);
        return Response.ok(response).build();
    }

    @POST
    public Response newCoordinates(@NotNull @Valid CoordinatesJson coordinatesJson) {
        Coordinates coordinates = coordinatesMapper.toCoordinates(coordinatesJson);
        Coordinates savedCoordinates = coordinatesRepository.save(coordinates);

        return Response.ok(coordinatesMapper.toCoordinatesJson(savedCoordinates)).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteCoordinates(@PathParam("id") final long id) {
        Coordinates coordinates = coordinatesRepository.findById(id);
        if (coordinates == null) {
            return ResponseBuilder.serverError("Coordinates with id " + id + " is not found");
        }

        coordinatesRepository.delete(id);
        return Response.ok().build();
    }

    @PATCH
    public Response updateCoordinates(@NotNull @Valid CoordinatesJson coordinatesJson) {
        Coordinates coordinates = coordinatesRepository.findById(coordinatesJson.getId());
        if (coordinates == null) {
            return ResponseBuilder.serverError("Coordinates with id " + coordinatesJson.getId() + " is not found");
        }

        coordinates.setX(coordinatesJson.getX());
        coordinates.setY(coordinatesJson.getY());
        coordinatesRepository.save(coordinates);

        return Response.ok(coordinatesMapper.toCoordinatesJson(coordinates)).build();
    }
}
