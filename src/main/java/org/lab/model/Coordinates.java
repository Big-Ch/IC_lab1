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
@Table(name = "coordinates")
public class Coordinates implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotNull
    @Column(nullable = false)
    private Float x; // Поле не может быть null

    @Column(nullable = false)
    private int y;

    public Coordinates() {}

    public Coordinates(Float x, int y) {
        this.x = x;
        this.y = y;
    }
}

