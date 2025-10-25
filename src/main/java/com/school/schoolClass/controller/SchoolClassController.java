package com.school.schoolClass.controller;

import com.school.schoolClass.dto.*;
import com.school.schoolClass.service.SchoolClassService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class SchoolClassController {

    private final SchoolClassService schoolClassService;

    @PostMapping("/school-classes")
    public ResponseEntity<CreateSchoolClassResponse> create(
            @RequestBody CreateSchoolClassRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(schoolClassService.save(request));
    }

    @GetMapping("/school-classes/{schoolClassId}")
    public ResponseEntity<GetSchoolClassResponse> getOne(
            @PathVariable Long schoolClassId
    ) {
        return ResponseEntity.status(HttpStatus.OK).body(schoolClassService.findOne(schoolClassId));
    }

    @PutMapping("/school-classes/{schoolClassId}")
    public ResponseEntity<UpdateSchoolClassResponse> getOne(
            @PathVariable Long schoolClassId,
            @RequestBody UpdateSchoolClassRequest request
    ) {
        return ResponseEntity.status(HttpStatus.OK).body(schoolClassService.update(schoolClassId, request));
    }

    @DeleteMapping("/school-classes/{schoolClassId}")
    public ResponseEntity<Void> delete(
            @PathVariable Long schoolClassId
    ) {
        schoolClassService.delete(schoolClassId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
