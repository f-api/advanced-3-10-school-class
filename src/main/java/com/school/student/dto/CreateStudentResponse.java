package com.school.student.dto;

import lombok.Getter;

@Getter
public class CreateStudentResponse {

    private final Long id;
    private final String name;

    public CreateStudentResponse(Long id, String name) {
        this.id = id;
        this.name = name;
    }
}
