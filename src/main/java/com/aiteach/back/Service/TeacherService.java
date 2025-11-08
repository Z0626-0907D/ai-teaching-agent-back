package com.aiteach.back.Service;

import com.aiteach.back.Entity.Dto.LearnAnalysisRequest;
import com.aiteach.back.Entity.Dto.TidTeachContentRequest;
import com.aiteach.back.Entity.People;
import com.aiteach.back.Entity.Vo.CreateQaResponse;
import com.aiteach.back.Entity.Vo.KbNameResponse;
import com.aiteach.back.Entity.Vo.LearnAnalysisResponse;
import com.aiteach.back.Entity.Vo.Problem;
import com.aiteach.back.Entity.TeachContent;

import java.util.List;

public interface TeacherService {
    void saveTeachingDesign(TeachContent teachingDesign);

    String queryContentById(Integer id);

    void saveKbname(String dbName, Integer teacherId);

    KbNameResponse queryKbname(Integer id);

    void deleteKbname(Integer id);

    List<TeachContent> queryTeachingDesignList(Integer id);

    void deleteTeachingDesign(Integer id);

    void saveExam(String answer, String questionTitle, List<Problem> questions, Integer teacherId, Integer teachcontentId);

    List<String> queryTeachContentList(Integer id);

    List<CreateQaResponse> queryAssignmentList(Integer id);

    void postExam(Integer id);

    List<CreateQaResponse> queryPartialExamList(TidTeachContentRequest request);

    String queryContentByTitle(String title, Integer teacherId);

    List<Problem> getQuestionsOne(Integer id);

    Integer getTeachcontentIdById(Integer id);

    void saveCheckAll(String overallAnalysis, Integer id);

    void updateExamStatus(Integer id);

    String getSubject(Integer teacherId);

    List<People> queryStudent(Integer id);

    LearnAnalysisResponse learnAnalysis(LearnAnalysisRequest request);

    void updateCloseStatus(Integer id);

    void updateExamStudent(Integer id, Integer studentId);

    List<CreateQaResponse> getOne(Integer id);
}
