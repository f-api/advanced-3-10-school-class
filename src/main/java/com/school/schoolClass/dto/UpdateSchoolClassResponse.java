package com.school.schoolClass.dto;

import lombok.Getter;

@Getter
public class UpdateSchoolClassResponse {

    private final Long id;
    private final String name;

    public UpdateSchoolClassResponse(Long id, String name) {
        this.id = id;
        this.name = name;
    }
}
