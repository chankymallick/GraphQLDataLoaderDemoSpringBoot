package com.demo.graphql.graphqldemoadvanced.entityfetcher;

import com.demo.graphql.graphqldemoadvanced.entitymodel.StudentEntity;
import com.demo.graphql.graphqldemoadvanced.entitymodel.SubjectEntity;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class StudentEntityRepository {

    private static List<StudentEntity> students = new ArrayList<>();
    static {
        students.add(new StudentEntity("S1", "John Doe", List.of("SUB1", "SUB2"),"C1"));
        students.add(new StudentEntity("S2", "Jane Smith", List.of("SUB2", "SUB3"),"C2"));
        students.add(new StudentEntity("S3", "Alice Johnson", List.of("SUB1", "SUB3"),"C3"));
    }
    public List<StudentEntity> getAllStudents() {
        return students;
    }

    public List<String> getSubjectListByStudentId(String studentId) {
       return students.stream().filter(s -> s.getStudentId().equals(studentId)).findFirst().orElse(null).getSubjectIds();
    }

    public String getCourseIdbyStudentId(String studentId) {
        return students.stream().filter(s -> s.getStudentId().equals(studentId)).findFirst().get().getCourseId();
    }


}
