package com.demo.graphql.graphqldemoadvanced.dataloaders;

import com.demo.graphql.graphqldemoadvanced.codegen.types.Subject;
import com.demo.graphql.graphqldemoadvanced.entityfetcher.SubjectEntityRepository;
import com.demo.graphql.graphqldemoadvanced.entitymodel.SubjectEntity;
import com.demo.graphql.graphqldemoadvanced.entitymodel.entitymapper.SubjectMapper;
import com.netflix.graphql.dgs.DgsDataLoader;
import org.dataloader.BatchLoader;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;

@DgsDataLoader(name = "subjectDataLoader", caching = true)
public class SubjectDataLoader implements BatchLoader<List<String>, List<Subject>> {

    @Autowired
    SubjectEntityRepository subjectEntityRepository;

    @Autowired
    SubjectMapper subjectMapper;

    @Override
    public CompletionStage<List<List<Subject>>> load(List<List<String>> subjectIdLists) {
        return CompletableFuture.supplyAsync(() -> {
            List<List<SubjectEntity>> batchedSubjectEntities = subjectEntityRepository.getSubjectsByBatchedIds(subjectIdLists);
            List<List<Subject>> result = new ArrayList<>();
            for (List<SubjectEntity> subjectEntities : batchedSubjectEntities) {
                List<Subject> subjects = subjectMapper.map(subjectEntities);
                result.add(subjects);
            }
            return result;
        });
    }
}
