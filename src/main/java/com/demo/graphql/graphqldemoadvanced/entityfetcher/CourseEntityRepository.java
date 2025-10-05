package com.demo.graphql.graphqldemoadvanced.entityfetcher;

import com.demo.graphql.graphqldemoadvanced.entitymodel.CourseEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CourseEntityRepository {
    Logger logger = LoggerFactory.getLogger(CourseEntityRepository.class);
    private static List<CourseEntity> courses = new ArrayList<>();

    static {
        courses.add(new CourseEntity("C1", "BCA", 500000));
        courses.add(new CourseEntity("C2", "BTech", 800000));
        courses.add(new CourseEntity("C3", "MBA", 1000000));
    }

    public List<CourseEntity> getAllCourses() {
        return courses;
    }

    public CourseEntity getCourseById(String courseId) {
        logger.info("Fetching COURSE : "+courseId);
        return courses.stream()
                .filter(course -> course.getCourseId().equals(courseId))
                .findFirst()
                .orElse(null);
    }

    public List<CourseEntity> getCoursesByIds(List<String> courseIds) {
        logger.info("Fetching COURSES : "+courseIds.toString());
        return courses.stream()
                .filter(course -> courseIds.contains(course.getCourseId()))
                .toList();
    }

}
