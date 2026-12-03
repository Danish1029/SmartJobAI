package com.smartjobai.models;

public record JobSearchCriteria(
        String keyword,
        String location
) {

    public JobSearchCriteria {

        if (keyword == null || keyword.isBlank()) {
            throw new IllegalArgumentException(
                    "Job search keyword cannot be empty."
            );
        }

        keyword = keyword.trim();

        if (location != null) {
            location = location.trim();
        }
    }
}