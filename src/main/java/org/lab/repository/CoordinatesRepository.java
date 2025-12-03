package org.lab.repository;

import jakarta.ejb.Stateless;
import org.lab.model.Coordinates;

@Stateless
public class CoordinatesRepository extends AbstractRepository<Coordinates> {
    public CoordinatesRepository() {
        super(Coordinates.class);
    }
}
