package org.lab.mapper;

import org.lab.json.CoordinatesJson;
import org.lab.model.Coordinates;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.CDI)
public interface CoordinatesMapper {
    CoordinatesJson toCoordinatesJson(Coordinates coordinates);
    Coordinates toCoordinates(CoordinatesJson coordinatesJson);
    List<CoordinatesJson> toCoordinatesJsonList(List<Coordinates> coordinatesList);
}
