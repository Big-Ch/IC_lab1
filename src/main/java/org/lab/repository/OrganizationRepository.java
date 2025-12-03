package org.lab.repository;

import jakarta.ejb.Stateless;
import jakarta.persistence.TypedQuery;
import lombok.extern.jbosslog.JBossLog;
import org.lab.json.PaginatedResponse;
import org.lab.model.Address;
import org.lab.model.Coordinates;
import org.lab.model.Organization;
import org.lab.model.enums.OrganizationType;
import org.lab.util.Filter;

import java.util.List;

@Stateless
@JBossLog
public class OrganizationRepository extends AbstractRepository<Organization> {
    
    public OrganizationRepository() {
        super(Organization.class);
    }
    
    public void deleteWithRelated(long id) {
        Organization organization = entityManager.find(Organization.class, id);
        if (organization != null) {
            // Получаем ID связанных объектов
            Long coordinatesId = organization.getCoordinates() != null ? organization.getCoordinates().getId() : null;
            Long officialAddressId = organization.getOfficialAddress() != null ? organization.getOfficialAddress().getId() : null;
            Long postalAddressId = organization.getPostalAddress() != null ? organization.getPostalAddress().getId() : null;
            
            log.info("Deleting organization with id: " + id + ", coordinates: " + coordinatesId + ", official address: " + officialAddressId + ", postal address: " + postalAddressId);
            
            // UPDATE - убираем FK связи через native query
            entityManager.createNativeQuery("UPDATE organization SET coordinates_id = NULL, official_address_id = NULL, postal_address_id = NULL WHERE id = ?")
                    .setParameter(1, id)
                    .executeUpdate();
            
            // DELETE - удаляем организацию
            int deletedOrg = entityManager.createNativeQuery("DELETE FROM organization WHERE id = ?")
                    .setParameter(1, id)
                    .executeUpdate();
            log.info("Deleted organization: " + deletedOrg + " row(s)");
            
            // DELETE - удаляем координаты
            if (coordinatesId != null) {
                int deletedCoord = entityManager.createNativeQuery("DELETE FROM coordinates WHERE id = ?")
                        .setParameter(1, coordinatesId)
                        .executeUpdate();
                log.info("Deleted coordinates: " + deletedCoord + " row(s)");
            }
            
            // DELETE - удаляем official address
            if (officialAddressId != null) {
                int deletedAddr = entityManager.createNativeQuery("DELETE FROM address WHERE id = ?")
                        .setParameter(1, officialAddressId)
                        .executeUpdate();
                log.info("Deleted official address: " + deletedAddr + " row(s)");
            }
            
            // DELETE - удаляем postal address (если отличается от official)
            if (postalAddressId != null && !postalAddressId.equals(officialAddressId)) {
                int deletedAddr = entityManager.createNativeQuery("DELETE FROM address WHERE id = ?")
                        .setParameter(1, postalAddressId)
                        .executeUpdate();
                log.info("Deleted postal address: " + deletedAddr + " row(s)");
            }
            
            log.info("Successfully deleted organization " + id + " with all related objects");
        } else {
            log.warn("Organization with id " + id + " not found");
        }
    }

    public PaginatedResponse<Organization> findAll(Filter filter) {
        if (filter == null) {
            filter = new Filter();
        }

        String baseQuery = "SELECT e FROM Organization e";
        String filterClause = buildFilterClause(filter);
        String sortingClause = filter.getSortingRequest();

        String dataQueryStr = baseQuery + filterClause + sortingClause;

        TypedQuery<Long> countQuery = entityManager.createQuery(
                "SELECT COUNT(e) FROM Organization e" + filterClause, Long.class);
        setFilterParameters(countQuery, filter);
        long totalItems = countQuery.getSingleResult();

        TypedQuery<Organization> dataQuery = entityManager.createQuery(dataQueryStr, Organization.class);
        setFilterParameters(dataQuery, filter);
        dataQuery.setFirstResult(filter.getOffset());
        dataQuery.setMaxResults(filter.getPageSize());

        List<Organization> organizations = dataQuery.getResultList();

        return new PaginatedResponse<>(
                organizations,
                filter.getPageNumber(),
                filter.getPageSize(),
                totalItems
        );
    }

    private String buildFilterClause(Filter filter) {
        if (filter.getFilterField() == null || filter.getFilterField().trim().isEmpty() ||
                filter.getFilterValue() == null) {
            return "";
        }

        String field = filter.getFilterField().replace("'", "").replace("\"", "").trim();
        String value = filter.getFilterValue().replace("'", "").replace("\"", "").trim();

        if ("null".equalsIgnoreCase(value)) {
            return " WHERE e." + field + " IS NULL";
        }

        if (isEnumField(field)) {
            return " WHERE e." + field + " = :" + field + "Value";
        }

        switch (filter.getFilterOperation()) {
            case CONTAINS:
                return " WHERE LOWER(e." + field + ") LIKE LOWER('%" + value + "%')";
            case EQUALS:
            default:
                return " WHERE e." + field + " = '" + value + "'";
        }
    }

    private void setFilterParameters(TypedQuery<?> query, Filter filter) {
        if (filter.getFilterField() == null || filter.getFilterValue() == null) {
            return;
        }

        String field = filter.getFilterField();
        String value = filter.getFilterValue();

        if (isEnumField(field)) {
            if ("type".equals(field)) {
                query.setParameter(field + "Value", OrganizationType.valueOf(value.toUpperCase()));
            }
        }
    }

    private boolean isEnumField(String field) {
        return "type".equals(field);
    }

    // Удалить один объект по type (для конкретного пользователя)
    public Organization findFirstByType(OrganizationType type, long userId) {
        TypedQuery<Organization> query = entityManager.createQuery(
                "SELECT o FROM Organization o WHERE o.type = :type AND o.owner.id = :userId ORDER BY o.id ASC", 
                Organization.class);
        query.setParameter("type", type);
        query.setParameter("userId", userId);
        query.setMaxResults(1);
        List<Organization> result = query.getResultList();
        return result.isEmpty() ? null : result.get(0);
    }

    // Удалить любой объект по type (без проверки владельца)
    public Organization findFirstByTypeAny(OrganizationType type) {
        TypedQuery<Organization> query = entityManager.createQuery(
                "SELECT o FROM Organization o WHERE o.type = :type ORDER BY o.id ASC", 
                Organization.class);
        query.setParameter("type", type);
        query.setMaxResults(1);
        List<Organization> result = query.getResultList();
        return result.isEmpty() ? null : result.get(0);
    }

    // Рассчитать сумму значений поля rating для всех объектов
    public Double sumAllRatings() {
        TypedQuery<Double> query = entityManager.createQuery(
                "SELECT SUM(o.rating) FROM Organization o", Double.class);
        Double result = query.getSingleResult();
        return result != null ? result : 0.0;
    }

    // Вернуть массив объектов, значение поля name которых начинается с заданной подстроки
    public List<Organization> findByNameStartingWith(String prefix) {
        TypedQuery<Organization> query = entityManager.createQuery(
                "SELECT o FROM Organization o WHERE LOWER(o.name) LIKE LOWER(:prefix)", Organization.class);
        query.setParameter("prefix", prefix + "%");
        return query.getResultList();
    }

    // Найти среднее количество сотрудников для 10 крупнейших организаций по годовому обороту
    public Double averageEmployeesOfTop10ByTurnover() {
        TypedQuery<Integer> query = entityManager.createQuery(
                "SELECT o.employeesCount FROM Organization o ORDER BY o.annualTurnover DESC", Integer.class);
        query.setMaxResults(10);
        List<Integer> top10Employees = query.getResultList();
        
        if (top10Employees.isEmpty()) {
            return 0.0;
        }
        
        return top10Employees.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);
    }

    // Получить две крупнейшие организации по годовому обороту
    public List<Organization> findTop2ByAnnualTurnover() {
        TypedQuery<Organization> query = entityManager.createQuery(
                "SELECT o FROM Organization o ORDER BY o.annualTurnover DESC", Organization.class);
        query.setMaxResults(2);
        return query.getResultList();
    }

    public List<OrganizationType> findUniqueTypes() {
        TypedQuery<OrganizationType> query = entityManager.createQuery(
                "SELECT DISTINCT o.type FROM Organization o WHERE o.type IS NOT NULL", OrganizationType.class);
        return query.getResultList();
    }
}

