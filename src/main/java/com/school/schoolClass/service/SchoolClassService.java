package com.school.schoolClass.service;

import com.school.schoolClass.dto.*;
import com.school.schoolClass.entity.SchoolClass;
import com.school.schoolClass.repository.SchoolClassRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class SchoolClassService {

    private final SchoolClassRepository schoolClassRepository;

    @Transactional
    public CreateSchoolClassResponse save(CreateSchoolClassRequest request) {
        SchoolClass schoolClass = new SchoolClass(request.getName());
        SchoolClass savedSchoolClass = schoolClassRepository.save(schoolClass);
        return new CreateSchoolClassResponse(savedSchoolClass.getId(), savedSchoolClass.getName());
    }

    @Transactional(readOnly = true)
    public GetSchoolClassResponse findOne(Long schoolClassId) {
        SchoolClass schoolClass = schoolClassRepository.findById(schoolClassId).orElseThrow(
                () -> new IllegalStateException("없는 학급입니다.")
        );
        return new GetSchoolClassResponse(schoolClass.getId(), schoolClass.getName());
    }

    @Transactional
    public UpdateSchoolClassResponse update(Long schoolClassId, UpdateSchoolClassRequest request) {
        SchoolClass schoolClass = schoolClassRepository.findById(schoolClassId).orElseThrow(
                () -> new IllegalStateException("없는 학급입니다.")
        );
        schoolClass.updateName(request.getName());
        return new UpdateSchoolClassResponse(schoolClass.getId(), schoolClass.getName());
    }

    @Transactional
    public void delete(Long schoolClassId) {
        boolean existence = schoolClassRepository.existsById(schoolClassId);
        if (!existence) {
            throw new IllegalStateException("없는 학급입니다.");
        }
        schoolClassRepository.deleteById(schoolClassId);
    }
}
