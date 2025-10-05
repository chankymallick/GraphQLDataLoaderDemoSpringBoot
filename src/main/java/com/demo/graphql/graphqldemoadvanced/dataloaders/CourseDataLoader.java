package com.demo.graphql.graphqldemoadvanced.dataloaders;

import com.demo.graphql.graphqldemoadvanced.codegen.types.Course;
import com.demo.graphql.graphqldemoadvanced.entityfetcher.CourseEntityRepository;
import com.demo.graphql.graphqldemoadvanced.entitymodel.entitymapper.CourseMapper;
import com.netflix.graphql.dgs.DgsDataLoader;
import org.dataloader.BatchLoader;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;

@DgsDataLoader(name = "courseDataLoader")
public class CourseDataLoader implements BatchLoader<String, Course> {

    @Autowired
    CourseEntityRepository courseEntityRepository;

    @Autowired
    CourseMapper courseMapper;

    @Override
    public CompletionStage<List<Course>> load(List<String> list) {
        return CompletableFuture.supplyAsync(() -> {
            return courseMapper.map(courseEntityRepository.getCoursesByIds(list));
        });
    }
}
