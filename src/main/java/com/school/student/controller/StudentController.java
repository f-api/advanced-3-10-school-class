package com.school.student.controller;

import com.school.student.dto.CreateStudentRequest;
import com.school.student.dto.CreateStudentResponse;
import com.school.student.dto.SearchStudentResponse;
import com.school.student.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping("/students")
    public ResponseEntity<CreateStudentResponse> create(
            @RequestBody CreateStudentRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.save(request));
    }

    @GetMapping("/students")
    public ResponseEntity<List<SearchStudentResponse>> searchStudent(
            @RequestParam String schoolClassName
    ) {
        return ResponseEntity.status(HttpStatus.OK).body(studentService.search(schoolClassName));
    }
}
