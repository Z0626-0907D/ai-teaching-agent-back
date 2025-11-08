package com.aiteach.back.Service;

import com.aiteach.back.Entity.Dto.QueryOutlineOneRequest;
import com.aiteach.back.Entity.People;
import com.aiteach.back.Entity.Vo.AutoCheckOneResponse;
import com.aiteach.back.Entity.Vo.ExerciseAnalysis;
import com.aiteach.back.Entity.Vo.QueryCourseResponse;

import java.util.List;

public interface StudentService {
    QueryCourseResponse queryCourse(Integer id);

    void saveCheckOne(List<ExerciseAnalysis> scoreResult, String summary, Integer id, Integer studentId, String answer);

    List<AutoCheckOneResponse> getCheckOneList(Integer id);

    AutoCheckOneResponse getCheckOne(QueryOutlineOneRequest request);

    List<String> getPracticeConclusion(Integer studentId, Integer teacherId);

    void saveConclusion(String summary, Integer studentId, Integer teacherId);
}
