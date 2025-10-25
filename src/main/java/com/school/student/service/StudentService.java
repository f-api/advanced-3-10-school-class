package com.school.student.service;

import com.school.schoolClass.entity.SchoolClass;
import com.school.schoolClass.repository.SchoolClassRepository;
import com.school.student.dto.CreateStudentRequest;
import com.school.student.dto.CreateStudentResponse;
import com.school.student.dto.SearchStudentResponse;
import com.school.student.entity.Student;
import com.school.student.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final SchoolClassRepository schoolClassRepository;

    @Transactional
    public CreateStudentResponse save(CreateStudentRequest request) {
        SchoolClass schoolClass = schoolClassRepository.findByName(request.getClassName()).orElseThrow(
                () -> new IllegalStateException("없는 학급입니다.")
        );
        Student student = new Student(request.getStudentName(), schoolClass);
        Student savedStudent = studentRepository.save(student);
        return new CreateStudentResponse(savedStudent.getId(), savedStudent.getName());
    }

    @Transactional
    public List<SearchStudentResponse> search(String schoolClassName) {
        List<Student> students = studentRepository.findBySchoolClass(schoolClassName);
        return students.stream()
                .map(student -> new SearchStudentResponse(
                        student.getId(),
                        student.getName(),
                        student.getSchoolClass().getName()
                )).toList();
    }
}
