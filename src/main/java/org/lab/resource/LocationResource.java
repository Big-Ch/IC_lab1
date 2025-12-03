package org.lab.resource;

import jakarta.ejb.EJB;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.lab.json.LocationJson;
import org.lab.mapper.LocationMapper;
import org.lab.model.Location;
import org.lab.repository.LocationRepository;
import org.lab.util.ResponseBuilder;

import java.util.List;

@Path("/locations")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class LocationResource {
    @EJB
    private LocationRepository locationRepository;
    @Inject
    private LocationMapper locationMapper;

    @GET
    @Path("/{id}")
    public Response getLocation(@PathParam("id") final long id) {
        Location location = locationRepository.findById(id);
        if (location == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(locationMapper.toLocationJson(location)).build();
    }

    @GET
    public Response getAll() {
        List<Location> res = locationRepository.findAll();
        List<LocationJson> response = locationMapper.toLocationJsonList(res);
        return Response.ok(response).build();
    }

    @POST
    public Response newLocation(@NotNull @Valid LocationJson locationJson) {
        Location location = locationMapper.toLocation(locationJson);
        Location savedLocation = locationRepository.save(location);

        return Response.ok(locationMapper.toLocationJson(savedLocation)).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteLocation(@PathParam("id") final long id) {
        Location location = locationRepository.findById(id);
        if (location == null) {
            return ResponseBuilder.serverError("Location with id " + id + " is not found");
        }

        locationRepository.delete(id);
        return Response.ok().build();
    }

    @PATCH
    public Response updateLocation(@NotNull @Valid LocationJson locationJson) {
        Location location = locationRepository.findById(locationJson.getId());
        if (location == null) {
            return ResponseBuilder.serverError("Location with id " + locationJson.getId() + " is not found");
        }

        location.setX(locationJson.getX());
        location.setY(locationJson.getY());
        location.setName(locationJson.getName());
        locationRepository.save(location);

        return Response.ok(locationMapper.toLocationJson(location)).build();
    }
}
