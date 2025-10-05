package com.demo.graphql.graphqldemoadvanced.entitymodel.entitymapper;

import com.demo.graphql.graphqldemoadvanced.codegen.types.Student;
import com.demo.graphql.graphqldemoadvanced.entitymodel.StudentEntity;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class StudentMapper {

    public Student map(StudentEntity entity) {
        Student student = new Student();
        student.setStudentId(entity.getStudentId());
        student.setName(entity.getName());
        return student;
    }

    public List<Student> map(List<StudentEntity> entities) {
        return entities.stream().map(this::map).collect(Collectors.toList());
    }
}
