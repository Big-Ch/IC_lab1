package org.lab.json;

import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.codehaus.jackson.annotate.JsonIgnoreProperties;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class AddressJson {
    private long id;

    @Size(max = 180, message = "Street length must not exceed 180 characters")
    private String street;
}

