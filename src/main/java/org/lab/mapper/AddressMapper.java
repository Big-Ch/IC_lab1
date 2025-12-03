package org.lab.mapper;

import org.lab.json.AddressJson;
import org.lab.model.Address;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.CDI)
public interface AddressMapper {
    AddressJson toAddressJson(Address address);
    Address toAddress(AddressJson addressJson);
    List<AddressJson> toAddressJsonList(List<Address> addressList);
}

