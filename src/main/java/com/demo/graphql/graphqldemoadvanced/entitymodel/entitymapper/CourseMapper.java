package com.demo.graphql.graphqldemoadvanced.entitymodel.entitymapper;

import com.demo.graphql.graphqldemoadvanced.codegen.types.Course;
import com.demo.graphql.graphqldemoadvanced.entitymodel.CourseEntity;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class CourseMapper {

    public Course map(CourseEntity entity) {
        Course course = new Course();
        course.setCourseId(entity.getCourseId());
        course.setCourseName(entity.getCourseName());
        course.setFees(entity.getFees());
        return course;
    }

    public List<Course> map(List<CourseEntity> entities) {
        return entities.stream().map(this::map).collect(Collectors.toList());
    }
}
