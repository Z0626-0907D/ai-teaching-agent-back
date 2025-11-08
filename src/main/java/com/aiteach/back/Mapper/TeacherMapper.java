package com.aiteach.back.Mapper;

import com.aiteach.back.Entity.*;
import com.aiteach.back.Entity.Vo.CreateQaResponse;
import com.aiteach.back.Entity.Vo.Problem;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface TeacherMapper {
    void saveTeachingDesign(TeachContent teachingDesign);

    void saveKbname(KbName kbName);

    List<KbName> queryKbname(Integer id);

    void deleteKbname(Integer id);

    String queryContentById(Integer id);

    List<TeachContent> queryTeachingDesignList(Integer id);

    void deleteTeachingDesign(Integer id);

    TeachContent queryTeachingDesign(String title, Integer teacherId);

    void saveExamSolution(Solution solution);

    void saveExamQuestion(List<Question> questions);

    List<String> queryTeachContentList(Integer id);

    List<CreateQaResponse> queryAssignmentList(Integer id);

    Integer getExamStatus(Integer id);

    void postExam(Integer id);

    List<CreateQaResponse> queryPartialExamList(Integer id);

    String queryContentByTitle(String title, Integer teacherId);

    List<Problem> getQuestionsOne(Integer id);

    Integer getTeachcontentIdById(Integer id);

    void saveCheckAll(Condense condense);

    void updateExamStatus(Integer id);

    String getSubject(Integer teacherId);

    List<People> queryStudent(Integer id);

    Integer countStudent(Integer teacherId);

    String getCheckAll(Integer solutionId);

    Integer countSubmit(Integer solutionId);

    Integer countScorePartial(Integer solutionId);

    void updateCloseStatus(Integer id);

    Integer countScoreAll(Integer solutionId);

    Integer countPass(Double averageScore, Integer solutionId);

    List<Integer> countScoreAllList(Integer solutionId, Integer total);

    List<String> countScoreOneList(Integer solutionId);

    String getExamStudent(Integer id);

    void updateExamStudent(Integer id, String examStudent);

    List<CreateQaResponse> getList(Integer id);
}
