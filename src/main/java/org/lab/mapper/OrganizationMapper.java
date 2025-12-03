package org.lab.mapper;

import org.lab.json.OrganizationJson;
import org.lab.model.Organization;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(
        componentModel = MappingConstants.ComponentModel.CDI,
        uses = {CoordinatesMapper.class, AddressMapper.class}
)
public interface OrganizationMapper {
    OrganizationJson toOrganizationJson(Organization organization);
    
    @Mapping(target = "creationDate", ignore = true)
    Organization toOrganization(OrganizationJson organizationJson);
    
    List<OrganizationJson> toOrganizationJsonList(List<Organization> organizationList);
}

