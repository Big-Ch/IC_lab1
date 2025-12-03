package org.lab.resource;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.lab.json.AddressJson;
import org.lab.json.OrganizationJson;
import org.lab.mapper.OrganizationMapper;
import org.lab.model.*;
import org.lab.model.enums.OrganizationType;
import org.lab.repository.*;
import org.lab.util.ResponseBuilder;

import java.util.List;

@Stateless
@Path("/organizations/operations")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class OrganizationOperationsResource {
    @EJB
    private OrganizationRepository organizationRepository;
    @EJB
    private AddressRepository addressRepository;
    @Inject
    private OrganizationMapper organizationMapper;

    /**
     * Удалить один (любой) объект, значение поля type которого эквивалентно заданному
     */
    @DELETE
    @Path("/delete-by-type/{type}")
    public Response deleteByType(@PathParam("type") final String type) {
        try {
            OrganizationType orgType = OrganizationType.valueOf(type.toUpperCase());
            Organization organizationToDelete = organizationRepository.findFirstByTypeAny(orgType);

            if (organizationToDelete == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("{\"message\": \"No organizations found with type: " + type + "\"}")
                        .build();
            }

            organizationRepository.deleteWithRelated(organizationToDelete.getId());
            return Response.ok()
                    .entity("{\"message\": \"Organization with ID " + organizationToDelete.getId() + " and type " + type + " deleted successfully\"}")
                    .build();

        } catch (IllegalArgumentException e) {
            return ResponseBuilder.serverError("Invalid organization type: " + type);
        }
    }

    /**
     * Рассчитать сумму значений поля rating для всех объектов
     */
    @GET
    @Path("/sum-ratings")
    public Response sumRatings() {
        try {
            Double sum = organizationRepository.sumAllRatings();
            return Response.ok()
                    .entity("{\"sumRatings\": " + sum + "}")
                    .build();
        } catch (Exception e) {
            return ResponseBuilder.serverError("Error calculating sum of ratings: " + e.getMessage());
        }
    }

    /**
     * Вернуть массив объектов, значение поля name которых начинается с заданной подстроки
     */
    @GET
    @Path("/name-starts-with/{prefix}")
    public Response getByNameStartsWith(@PathParam("prefix") final String prefix) {
        try {
            List<Organization> organizations = organizationRepository.findByNameStartingWith(prefix);
            List<OrganizationJson> organizationJsons = organizationMapper.toOrganizationJsonList(organizations);
            return Response.ok(organizationJsons).build();
        } catch (Exception e) {
            return ResponseBuilder.serverError("Error searching organizations by name prefix: " + e.getMessage());
        }
    }

    /**
     * Найти среднее количество сотрудников для 10 крупнейших организаций по годовому обороту
     */
    @GET
    @Path("/average-employees-top10")
    public Response averageEmployeesTop10() {
        try {
            Double average = organizationRepository.averageEmployeesOfTop10ByTurnover();
            return Response.ok()
                    .entity("{\"averageEmployees\": " + average + "}")
                    .build();
        } catch (Exception e) {
            return ResponseBuilder.serverError("Error calculating average employees: " + e.getMessage());
        }
    }

    /**
     * Сменить адрес двух крупнейших организаций. Адрес должен выбрать пользователь.
     */
    @PATCH
    @Path("/change-address-top2")
    public Response changeAddressTop2(@NotNull AddressJson newAddressJson) {
        try {
            // Создаем или находим адрес
            Address newAddress;
            if (newAddressJson.getId() > 0) {
                newAddress = addressRepository.findById(newAddressJson.getId());
                if (newAddress == null) {
                    return ResponseBuilder.serverError("Address not found");
                }
            } else {
                newAddress = new Address(newAddressJson.getStreet());
                newAddress = addressRepository.save(newAddress);
            }

            // Получаем две крупнейшие организации
            List<Organization> top2Organizations = organizationRepository.findTop2ByAnnualTurnover();
            
            if (top2Organizations.isEmpty()) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("No organizations found")
                        .build();
            }

            // Обновляем адреса
            for (Organization org : top2Organizations) {
                org.setOfficialAddress(newAddress);
                organizationRepository.save(org);
            }

            List<OrganizationJson> updatedOrgs = organizationMapper.toOrganizationJsonList(top2Organizations);
            return Response.ok(updatedOrgs).build();

        } catch (Exception e) {
            return ResponseBuilder.serverError("Error changing address for top 2 organizations: " + e.getMessage());
        }
    }
}

