package com.school.student.dto;

import lombok.Getter;

@Getter
public class SearchStudentResponse {

    private final Long studentId;
    private final String studentName;
    private final String schoolClassName;

    public SearchStudentResponse(Long studentId, String studentName, String schoolClassName) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.schoolClassName = schoolClassName;
    }
}
