package com.school.schoolClass.dto;

import lombok.Getter;

@Getter
public class CreateSchoolClassResponse {

    private final Long id;
    private final String name;

    public CreateSchoolClassResponse(Long id, String name) {
        this.id = id;
        this.name = name;
    }
}
