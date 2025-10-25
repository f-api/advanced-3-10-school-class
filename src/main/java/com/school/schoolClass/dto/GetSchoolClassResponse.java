package com.school.schoolClass.dto;

import lombok.Getter;

@Getter
public class GetSchoolClassResponse {

    private final Long id;
    private final String name;

    public GetSchoolClassResponse(Long id, String name) {
        this.id = id;
        this.name = name;
    }
}
