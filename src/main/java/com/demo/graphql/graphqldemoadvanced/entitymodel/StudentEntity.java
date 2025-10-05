package com.demo.graphql.graphqldemoadvanced.entitymodel;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentEntity {
    private String studentId;
    private String name;
    private List<String> subjectIds;
    private String courseId;
}
