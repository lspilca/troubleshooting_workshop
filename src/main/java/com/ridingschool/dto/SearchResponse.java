package com.ridingschool.dto;

import java.util.List;

public record SearchResponse(
        String query,
        int resultCount,
        List<SearchResultItem> results,
        long tookMillis,
        String note
) {
}
