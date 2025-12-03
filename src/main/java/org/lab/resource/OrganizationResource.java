package org.lab.resource;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.lab.json.OrganizationJson;
import org.lab.json.PaginatedResponse;
import org.lab.mapper.OrganizationMapper;
import org.lab.model.*;
import org.lab.model.enums.OrganizationType;
import org.lab.repository.*;
import org.lab.util.Filter;
import org.lab.util.FilterOperation;
import org.lab.util.ResponseBuilder;
import org.lab.util.SortingOrder;
import org.lab.websocket.OrganizationWebSocket;

import java.util.List;

@Stateless
@Path("/organizations")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class OrganizationResource {
    @EJB
    private OrganizationRepository organizationRepository;
    @EJB
    private CoordinatesRepository coordinatesRepository;
    @EJB
    private AddressRepository addressRepository;
    @Inject
    private OrganizationMapper organizationMapper;

    @GET
    @Path("/{id}")
    public Response getOrganization(@PathParam("id") final long id) {
        Organization organization = organizationRepository.findById(id);
        if (organization == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(organizationMapper.toOrganizationJson(organization)).build();
    }

    @GET
    public Response getAll(
            @QueryParam("page") @DefaultValue("1") int page,
            @QueryParam("size") @DefaultValue("10") int size,
            @QueryParam("sortBy") @DefaultValue("id") String sortBy,
            @QueryParam("sortOrder") @DefaultValue("ASC") String sortOrder,
            @QueryParam("filterField") String filterField,
            @QueryParam("filterOperation") String filterOperation,
            @QueryParam("filterValue") String filterValue)
    {
        Filter filter = new Filter();
        filter.setPageNumber(Math.max(1, page));
        filter.setPageSize(size);
        filter.setSortingField(sortBy);
        filter.setSortingOrder("ASC".equalsIgnoreCase(sortOrder) ? SortingOrder.ASC : SortingOrder.DESC);

        if (filterField != null && !filterField.trim().isEmpty() &&
                filterValue != null && !filterValue.trim().isEmpty()) {
            filter.setFilterField(filterField);
            filter.setFilterValue(filterValue);
            filter.setFilterOperation("CONTAINS".equalsIgnoreCase(filterOperation) ?
                    FilterOperation.CONTAINS : FilterOperation.EQUALS);
        }

        PaginatedResponse<Organization> organizations = organizationRepository.findAll(filter);

        return Response.ok(new PaginatedResponse<OrganizationJson>(
                organizationMapper.toOrganizationJsonList(organizations.getData()),
                organizations.getCurrentPage(),
                organizations.getPageSize(),
                organizations.getTotalItems(),
                organizations.getTotalPages()
        )).build();
    }

    @POST
    public Response newOrganization(@NotNull @Valid OrganizationJson organizationJson) {
        Organization organization = organizationMapper.toOrganization(organizationJson);

        // Handle coordinates
        Coordinates coordinates;
        if (organizationJson.getCoordinates().getId() > 0) {
            coordinates = coordinatesRepository.findById(organizationJson.getCoordinates().getId());
            if (coordinates == null) {
                return ResponseBuilder.serverError("Organization's coordinates not found");
            }
        } else {
            coordinates = new Coordinates(
                organizationJson.getCoordinates().getX(),
                organizationJson.getCoordinates().getY()
            );
            coordinates = coordinatesRepository.save(coordinates);
        }

        // Handle officialAddress
        Address officialAddress = null;
        if (organizationJson.getOfficialAddress() != null) {
            if (organizationJson.getOfficialAddress().getId() > 0) {
                officialAddress = addressRepository.findById(organizationJson.getOfficialAddress().getId());
            } else if (organizationJson.getOfficialAddress().getStreet() != null) {
                officialAddress = new Address(organizationJson.getOfficialAddress().getStreet());
                officialAddress = addressRepository.save(officialAddress);
            }
        }

        // Handle postalAddress
        Address postalAddress = null;
        if (organizationJson.getPostalAddress() != null) {
            if (organizationJson.getPostalAddress().getId() > 0) {
                postalAddress = addressRepository.findById(organizationJson.getPostalAddress().getId());
            } else if (organizationJson.getPostalAddress().getStreet() != null) {
                postalAddress = new Address(organizationJson.getPostalAddress().getStreet());
                postalAddress = addressRepository.save(postalAddress);
            }
        }

        organization.setCoordinates(coordinates);
        organization.setOfficialAddress(officialAddress);
        organization.setPostalAddress(postalAddress);
        
        Organization savedOrganization = organizationRepository.save(organization);

        // Broadcast WebSocket update
        OrganizationWebSocket.broadcastUpdate("create", savedOrganization.getId());

        return Response.ok(organizationMapper.toOrganizationJson(savedOrganization)).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteOrganization(@PathParam("id") final long id) {
        Organization organization = organizationRepository.findById(id);
        if (organization == null) {
            return ResponseBuilder.serverError("Organization with id " + id + " is not found");
        }

        organizationRepository.deleteWithRelated(id);
        
        // Broadcast WebSocket update
        OrganizationWebSocket.broadcastUpdate("delete", id);
        
        return Response.ok().build();
    }

    @PATCH
    public Response updateOrganization(@NotNull @Valid OrganizationJson organizationJson) {
        Organization organization = organizationRepository.findById(organizationJson.getId());
        if (organization == null) {
            return ResponseBuilder.serverError("Organization with id " + organizationJson.getId() + " is not found");
        }

        // Handle coordinates
        Coordinates coordinates;
        if (organizationJson.getCoordinates().getId() > 0) {
            coordinates = coordinatesRepository.findById(organizationJson.getCoordinates().getId());
            if (coordinates == null) {
                return ResponseBuilder.serverError("Organization's coordinates not found");
            }
        } else {
            coordinates = new Coordinates(
                organizationJson.getCoordinates().getX(),
                organizationJson.getCoordinates().getY()
            );
            coordinates = coordinatesRepository.save(coordinates);
        }

        // Handle officialAddress
        Address officialAddress = null;
        if (organizationJson.getOfficialAddress() != null) {
            if (organizationJson.getOfficialAddress().getId() > 0) {
                officialAddress = addressRepository.findById(organizationJson.getOfficialAddress().getId());
            } else if (organizationJson.getOfficialAddress().getStreet() != null) {
                officialAddress = new Address(organizationJson.getOfficialAddress().getStreet());
                officialAddress = addressRepository.save(officialAddress);
            }
        }

        // Handle postalAddress
        Address postalAddress = null;
        if (organizationJson.getPostalAddress() != null) {
            if (organizationJson.getPostalAddress().getId() > 0) {
                postalAddress = addressRepository.findById(organizationJson.getPostalAddress().getId());
            } else if (organizationJson.getPostalAddress().getStreet() != null) {
                postalAddress = new Address(organizationJson.getPostalAddress().getStreet());
                postalAddress = addressRepository.save(postalAddress);
            }
        }

        organization.setName(organizationJson.getName());
        organization.setCoordinates(coordinates);
        organization.setOfficialAddress(officialAddress);
        organization.setAnnualTurnover(organizationJson.getAnnualTurnover());
        organization.setEmployeesCount(organizationJson.getEmployeesCount());
        organization.setRating(organizationJson.getRating());
        organization.setType(organizationJson.getType());
        organization.setPostalAddress(postalAddress);

        organizationRepository.save(organization);

        // Broadcast WebSocket update
        OrganizationWebSocket.broadcastUpdate("update", organization.getId());

        return Response.ok(organizationMapper.toOrganizationJson(organization)).build();
    }

    @GET
    @Path("/types")
    public Response getOrganizationTypes() {
        List<OrganizationType> types = organizationRepository.findUniqueTypes();
        return Response.ok(types).build();
    }
}

