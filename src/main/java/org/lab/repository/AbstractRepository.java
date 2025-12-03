package org.lab.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.extern.jbosslog.JBossLog;

import java.util.List;

@JBossLog
public abstract class AbstractRepository<T> {
    @PersistenceContext
    protected EntityManager entityManager;
    private final Class<T> entityType;

    protected AbstractRepository(Class<T> entityType) {
        this.entityType = entityType;
    }

    public T findById(long id) {
        return entityManager.find(entityType, id);
    }

    public T save(T entity) {
        try {
            return entityManager.merge(entity);
        } catch (Exception e) {
            log.error("Error saving object " + entity, e);
            throw e;
        }
    }

    public void delete(T entity) {
        try {
            // Ensure entity is managed before removal
            T managedEntity = entityManager.contains(entity) ? entity : entityManager.merge(entity);
            entityManager.remove(managedEntity);
        } catch (Exception e) {
            log.error("Error removing object " + entity, e);
            throw e;
        }
    }

    public void delete(long id) {
        try {
            T entity = entityManager.find(entityType, id);
            if (entity != null) {
                entityManager.remove(entity);
            } else {
                log.warn("Entity with id " + id + " not found for deletion");
            }
        } catch (Exception e) {
            log.error("Error removing object by id " + id, e);
            throw e;
        }
    }

    public List<T> findAll() {
        return entityManager.createQuery("SELECT e FROM " + entityType.getSimpleName() + " e", entityType).getResultList();
    }
}
