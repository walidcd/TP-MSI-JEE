package fr.imt.TP.MSI.mapper;

import fr.imt.TP.MSI.Entities.Student;
import fr.imt.TP.MSI.dto.StudentDto;

public final class StudentMapper {
    private StudentMapper() {}


    public static StudentDto toDto(Student s) {
        if (s == null) return null;
        return StudentDto.builder()
                .email(s.getEmail())
                .firstname(s.getFirstname())
                .lastname(s.getLastname())
                .studentNumber(s.getStudentNumber())
                .specialityName(s.getSpeciality() != null ? s.getSpeciality().getName() : null)
                .lastLoginTimestamp(s.getLastLoginTimestamp())
                .build();
    }
}
