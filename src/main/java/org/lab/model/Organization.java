package org.lab.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.lab.model.enums.OrganizationType;

import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@ToString
@Table(name = "organization")
public class Organization implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id; // Значение поля должно быть больше 0, Значение этого поля должно быть уникальным, Значение этого поля должно генерироваться автоматически

    @NotBlank
    @Column(nullable = false)
    private String name; // Поле не может быть null, Строка не может быть пустой

    @NotNull
    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH})
    @JoinColumn(name = "coordinates_id", nullable = false)
    private Coordinates coordinates; // Поле не может быть null

    @Column(nullable = false, updatable = false)
    private LocalDate creationDate; // Поле не может быть null, Значение этого поля должно генерироваться автоматически

    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH})
    @JoinColumn(name = "official_address_id")
    private Address officialAddress; // Поле может быть null

    @Positive
    @Column(nullable = false)
    private long annualTurnover; // Значение поля должно быть больше 0

    @NotNull
    @Positive
    @Column(nullable = false)
    private Integer employeesCount; // Поле не может быть null, Значение поля должно быть больше 0

    @NotNull
    @Positive
    @Column(nullable = false)
    private Double rating; // Поле не может быть null, Значение поля должно быть больше 0

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrganizationType type; // Поле не может быть null

    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH})
    @JoinColumn(name = "postal_address_id")
    private Address postalAddress; // Поле может быть null

    @PrePersist
    protected void onCreate() {
        creationDate = LocalDate.now();
    }

    public Organization() {}
}

