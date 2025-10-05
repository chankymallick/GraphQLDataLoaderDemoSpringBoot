package com.demo.graphql.graphqldemoadvanced.entitymodel.entitymapper;

import com.demo.graphql.graphqldemoadvanced.codegen.types.Subject;
import com.demo.graphql.graphqldemoadvanced.entitymodel.SubjectEntity;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class SubjectMapper {

    public Subject map(SubjectEntity entity) {
        Subject subject = new Subject();
        subject.setSubjectId(entity.getSubjectId());
        subject.setSubjectName(entity.getSubjectName());
        return subject;
    }

    public List<Subject> map(List<SubjectEntity> entities) {
        return entities.stream().map(this::map).collect(Collectors.toList());
    }
}
