package com.demo.graphql.graphqldemoadvanced.datafetcher;


import com.demo.graphql.graphqldemoadvanced.codegen.types.Course;
import com.demo.graphql.graphqldemoadvanced.codegen.types.Student;
import com.demo.graphql.graphqldemoadvanced.codegen.types.Subject;
import com.demo.graphql.graphqldemoadvanced.entityfetcher.CourseEntityRepository;
import com.demo.graphql.graphqldemoadvanced.entityfetcher.StudentEntityRepository;
import com.demo.graphql.graphqldemoadvanced.entityfetcher.SubjectEntityRepository;
import com.demo.graphql.graphqldemoadvanced.entitymodel.CourseEntity;
import com.demo.graphql.graphqldemoadvanced.entitymodel.StudentEntity;
import com.demo.graphql.graphqldemoadvanced.entitymodel.SubjectEntity;
import com.demo.graphql.graphqldemoadvanced.entitymodel.entitymapper.CourseMapper;
import com.demo.graphql.graphqldemoadvanced.entitymodel.entitymapper.StudentMapper;
import com.demo.graphql.graphqldemoadvanced.entitymodel.entitymapper.SubjectMapper;
import com.netflix.graphql.dgs.DgsComponent;
import com.netflix.graphql.dgs.DgsData;
import com.netflix.graphql.dgs.DgsQuery;
import graphql.schema.DataFetchingEnvironment;
import lombok.Data;
import org.dataloader.DataLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.util.concurrent.CompletableFuture;


@DgsComponent
public class DataFetcher {

    @Autowired
    StudentEntityRepository studentRepository;
    @Autowired
    SubjectEntityRepository subjectEntityRepository;
    @Autowired
    StudentMapper studentMapper;
    @Autowired
    SubjectMapper subjectMapper;
    Logger logger = LoggerFactory.getLogger(DataFetcher.class);
    @Autowired
    private CourseMapper courseMapper;
    @Autowired
    private CourseEntityRepository courseEntityRepository;


    @DgsQuery
    public List<Student> students() {
        List<StudentEntity> studentEntities = studentRepository.getAllStudents();
        return studentMapper.map(studentEntities);
    }

    // @DgsData(parentType = "Student", field = "subjects")
    // public List<Subject> subjects(DataFetchingEnvironment dfe) {
    //     Student student = dfe.getSource();
    //     logger.info("Fetching SUBJECTS : "+student.toString());
    //     List<String> subjectIds = studentRepository.getSubjectListByStudentId(student.getStudentId());
    //     List<SubjectEntity> subjectEntity = subjectEntityRepository.getSubjectsByIds(subjectIds);
    //     return subjectMapper.map(subjectEntity);
    // }

    @DgsData(parentType = "Student", field = "subjects")
    public CompletableFuture<List<Subject>> subjects(DataFetchingEnvironment dfe) {
        DataLoader<List<String>, List<Subject>> dataLoader = dfe.getDataLoader("subjectDataLoader");
        Student student = dfe.getSource();
        List<String> subjectIds = studentRepository.getSubjectListByStudentId(student.getStudentId());
        return dataLoader.load(subjectIds);
    }

//    @DgsData(parentType = "Student", field = "course")
//    public Course course(DataFetchingEnvironment dfe) {
//        Student student = dfe.getSource();
//        String courseId = studentRepository.getCourseIdbyStudentId(student.getStudentId());
//        CourseEntity courseEntity = courseEntityRepository.getCourseById(courseId);
//        return courseMapper.map(courseEntity);
//    }

    @DgsData(parentType = "Student", field = "course")
    public CompletableFuture<Course> course(DataFetchingEnvironment dfe) {
        DataLoader<String , Course> dataLoader = dfe.getDataLoader("courseDataLoader");
        Student student =dfe.getSource();
        String courseId = studentRepository.getCourseIdbyStudentId(student.getStudentId());
        return dataLoader.load(courseId);
    }
}
