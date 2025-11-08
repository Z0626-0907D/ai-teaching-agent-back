package com.aiteach.back.Mapper;

import com.aiteach.back.Entity.Dto.QueryOutlineOneRequest;
import com.aiteach.back.Entity.Evaluation;
import com.aiteach.back.Entity.Overview;
import com.aiteach.back.Entity.People;
import com.aiteach.back.Entity.Vo.AutoCheckOneResponse;
import com.aiteach.back.Entity.Vo.Course;
import com.aiteach.back.Entity.Vo.QueryCourseResponse;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface StudentMapper {
    List<Course> queryCourse(Integer id);

    void saveCheckOneOverview(Overview overview);

    void saveCheckOneEvaluation(List<Evaluation> evaluations);

    List<AutoCheckOneResponse> getCheckOneList(Integer id);

    AutoCheckOneResponse getCheckOne(QueryOutlineOneRequest request);

    List<String> getPracticeConclusion(Integer studentId, Integer teacherId);

    void saveConclusion(String summary, Integer studentId, Integer teacherId, LocalDateTime createTime);
}
