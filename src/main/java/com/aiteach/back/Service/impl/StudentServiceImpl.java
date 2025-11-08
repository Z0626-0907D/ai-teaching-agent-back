package com.aiteach.back.Service.impl;

import com.aiteach.back.Entity.Dto.QueryOutlineOneRequest;
import com.aiteach.back.Entity.Evaluation;
import com.aiteach.back.Entity.Overview;
import com.aiteach.back.Entity.People;
import com.aiteach.back.Entity.Vo.AutoCheckOneResponse;
import com.aiteach.back.Entity.Vo.Course;
import com.aiteach.back.Entity.Vo.ExerciseAnalysis;
import com.aiteach.back.Entity.Vo.QueryCourseResponse;
import com.aiteach.back.Mapper.StudentMapper;
import com.aiteach.back.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentMapper studentMapper;

    @Override
    public QueryCourseResponse queryCourse(Integer id) {
        List<Course> response = studentMapper.queryCourse(id);
        return new QueryCourseResponse(response);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void saveCheckOne(List<ExerciseAnalysis> scoreResult, String summary, Integer id, Integer studentId, String answer) {
        LocalDateTime now = LocalDateTime.now();
        Overview overview = new Overview(null, summary, id, studentId, now, answer);
        studentMapper.saveCheckOneOverview(overview);
        List<Evaluation> evaluations = new ArrayList<>();
        scoreResult.forEach(exerciseAnalysis -> {
            Evaluation evaluation = new Evaluation(null, exerciseAnalysis.getType(), exerciseAnalysis.getScore(), exerciseAnalysis.getResult(), exerciseAnalysis.getExplanation(), overview.getId(), now);
            evaluations.add(evaluation);
        });
        studentMapper.saveCheckOneEvaluation(evaluations);
    }

    @Override
    public List<AutoCheckOneResponse> getCheckOneList(Integer id) {
        return studentMapper.getCheckOneList(id);
    }

    @Override
    public AutoCheckOneResponse getCheckOne(QueryOutlineOneRequest request) {
        return studentMapper.getCheckOne(request);
    }

    @Override
    public List<String> getPracticeConclusion(Integer studentId, Integer teacherId) {
        return studentMapper.getPracticeConclusion(studentId, teacherId);
    }

    @Override
    public void saveConclusion(String summary, Integer studentId, Integer teacherId) {
        LocalDateTime now = LocalDateTime.now();
        studentMapper.saveConclusion(summary, studentId, teacherId, now);
    }

}
