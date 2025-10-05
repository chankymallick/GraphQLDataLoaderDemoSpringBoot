package com.demo.graphql.graphqldemoadvanced.entityfetcher;

import com.demo.graphql.graphqldemoadvanced.entitymodel.SubjectEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class SubjectEntityRepository {
    Logger logger = LoggerFactory.getLogger(SubjectEntityRepository.class);
    static List<SubjectEntity> subjects = new ArrayList<>();

    static {
        subjects.add(new SubjectEntity("SUB1", "Mathematics"));
        subjects.add(new SubjectEntity("SUB2", "Science"));
        subjects.add(new SubjectEntity("SUB3", "History"));
        subjects.add(new SubjectEntity("SUB4", "Geography"));
        subjects.add(new SubjectEntity("SUB5", "English"));
    }

    public List<SubjectEntity> getSubjectsByIds(List<String> subjectIds) {
        logger.info("Fetching Subject List : "+subjectIds.toString());
        return subjects.stream()
                .filter(s -> subjectIds.contains(s.getSubjectId()))
                .collect(Collectors.toList());
    }

    public List<List<SubjectEntity>> getSubjectsByBatchedIds(List<List<String>> subjectIdLists) {
        Map<String, SubjectEntity> entityMap = getSubjectsByIds(
            subjectIdLists.stream()
                .flatMap(List::stream)
                .distinct()
                .collect(Collectors.toList())
        ).stream().collect(Collectors.toMap(SubjectEntity::getSubjectId, entity -> entity));

        return subjectIdLists.stream()
            .map(ids -> ids.stream()
                .map(entityMap::get)
                .filter(entity -> entity != null)
                .collect(Collectors.toList()))
            .collect(Collectors.toList());
    }
}
