package com.sheemab.QuoraReactiveApp.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@JsonInclude(JsonInclude.Include.NON_NULL) // 👈 hide null fields automatically
public class PageResponse <T>{
    private List<T> data;
    private PaginationMeta pagination;

    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    @Data
    public static class PaginationMeta {
        private int currentPage;
        private int pageSize;
        private long totalItems;
        private int totalPages;
        private String nextPage;
        private String previousPage;

        // for cursor pagination
        private String nextCursor;

    }
}
