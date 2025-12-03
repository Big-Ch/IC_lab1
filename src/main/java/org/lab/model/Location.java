package org.lab.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;

@Entity
@Getter
@Setter
@ToString
@Table(name = "location")
public class Location implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotNull
    @Column(nullable = false)
    private Double x; // Поле не может быть null

    @Column(nullable = false)
    private long y;

    @Size(max = 300)
    @Column(length = 300)
    private String name; // Длина строки не должна быть больше 300, Поле может быть null

    public Location() {}

    public Location(Double x, long y, String name) {
        this.x = x;
        this.y = y;
        this.name = name;
    }
}
