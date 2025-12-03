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
@Table(name = "address")
public class Address implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Size(max = 180)
    @Column(length = 180)
    private String street; // Длина строки не должна быть больше 180, Поле может быть null

    public Address() {}

    public Address(String street) {
        this.street = street;
    }
}

