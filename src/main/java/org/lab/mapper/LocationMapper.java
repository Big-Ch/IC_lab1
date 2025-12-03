package org.lab.mapper;

import org.lab.json.LocationJson;
import org.lab.model.Location;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.CDI)
public interface LocationMapper {
    LocationJson toLocationJson(Location location);
    Location toLocation(LocationJson locationJson);
    List<LocationJson> toLocationJsonList(List<Location> locationList);
}
