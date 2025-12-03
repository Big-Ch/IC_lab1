package org.lab.json;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import org.codehaus.jackson.annotate.JsonIgnoreProperties;
import org.lab.model.enums.OrganizationType;

import java.time.LocalDate;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class OrganizationJson {
    private long id;

    @NotBlank(message = "Name cannot be blank")
    @NotNull(message = "Name cannot be null")
    private String name;

    @NotNull(message = "Coordinates cannot be null")
    private CoordinatesJson coordinates;

    private LocalDate creationDate;

    private AddressJson officialAddress;

    @NotNull(message = "Annual turnover cannot be null")
    @Positive(message = "Annual turnover must be positive")
    private long annualTurnover;

    @NotNull(message = "Employees count cannot be null")
    @Positive(message = "Employees count must be positive")
    private Integer employeesCount;

    @NotNull(message = "Rating cannot be null")
    @Positive(message = "Rating must be positive")
    private Double rating;

    @NotNull(message = "Organization type cannot be null")
    private OrganizationType type;

    private AddressJson postalAddress;
}

