package org.lab.json;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.codehaus.jackson.annotate.JsonIgnoreProperties;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class LocationJson {
    private long id;

    @NotNull(message = "X coordinate cannot be null")
    private Double x;

    @NotNull(message = "Y coordinate cannot be null")
    private Long y;

    @Size(max = 300, message = "Name length must not exceed 300 characters")
    private String name;
}
