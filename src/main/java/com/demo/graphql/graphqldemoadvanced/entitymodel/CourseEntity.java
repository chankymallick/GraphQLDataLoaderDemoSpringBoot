package com.demo.graphql.graphqldemoadvanced.entitymodel;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseEntity {
    private String courseId;
    private String courseName;
    private int fees;

}
