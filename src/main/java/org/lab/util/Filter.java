package org.lab.util;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Filter {
    private String sortingField = "id";
    private SortingOrder sortingOrder = SortingOrder.ASC;

    private String filterField = null;
    private FilterOperation filterOperation = FilterOperation.EQUALS;
    private String filterValue = null;

    private int pageSize = 10;
    private int pageNumber = 1;

    public Filter() {}

    public Filter(int pageNumber, int pageSize) {
        this.pageNumber = pageNumber;
        this.pageSize = pageSize;
    }

    public String getSortingRequest() {
        if (sortingField == null || sortingField.trim().isEmpty()) {
            return " ORDER BY e.id ASC";
        }

        String field = sortingField.replace("'", "").replace("\"", "").trim();
        String order = sortingOrder == SortingOrder.ASC ? "ASC" : "DESC";

        return " ORDER BY e." + field + " " + order;
    }

    public int getOffset() {
        return (pageNumber - 1) * pageSize;
    }
}
