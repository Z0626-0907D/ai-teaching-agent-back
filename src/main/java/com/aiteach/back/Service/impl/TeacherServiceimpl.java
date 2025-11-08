package com.aiteach.back.Service.impl;

import com.aiteach.back.Entity.*;
import com.aiteach.back.Entity.Dto.LearnAnalysisRequest;
import com.aiteach.back.Entity.Dto.TidTeachContentRequest;
import com.aiteach.back.Entity.Vo.CreateQaResponse;
import com.aiteach.back.Entity.Vo.KbNameResponse;
import com.aiteach.back.Entity.Vo.LearnAnalysisResponse;
import com.aiteach.back.Entity.Vo.Problem;
import com.aiteach.back.Mapper.TeacherMapper;
import com.aiteach.back.Service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class TeacherServiceimpl implements TeacherService {
    @Autowired
    private TeacherMapper teacherMapper;

    @Override
    public void saveTeachingDesign(TeachContent teachingDesign) {
        TeachContent td = teacherMapper.queryTeachingDesign(teachingDesign.getTitle(), teachingDesign.getTeacherId());
        if (td != null) {
            throw new RuntimeException("该设计标题已存在！");
        }
        teachingDesign.setCreateTime(LocalDateTime.now());
        teacherMapper.saveTeachingDesign(teachingDesign);
    }

    @Override
    public String queryContentById(Integer id) {
        return teacherMapper.queryContentById(id);
    }

    @Override
    public void saveKbname(String dbName, Integer teacherId) {
        KbName kbName = new KbName(null, dbName, LocalDateTime.now(), teacherId);
        teacherMapper.saveKbname(kbName);
    }

    @Override
    public KbNameResponse queryKbname(Integer id) {
        List<KbName> kbNames = teacherMapper.queryKbname(id);
        return new KbNameResponse(kbNames);
    }

    @Override
    public void deleteKbname(Integer id) {
        teacherMapper.deleteKbname(id);
    }

    @Override
    public List<TeachContent> queryTeachingDesignList(Integer id) {
        return teacherMapper.queryTeachingDesignList(id);
    }

    @Override
    public void deleteTeachingDesign(Integer id) {
        teacherMapper.deleteTeachingDesign(id);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void saveExam(String answer, String questionTitle, List<Problem> questions, Integer teacherId, Integer teachcontentId) {
        LocalDateTime now = LocalDateTime.now();
        Solution solution = new Solution(null, answer, questionTitle, now, teacherId, 0, teachcontentId, 0);
        teacherMapper.saveExamSolution(solution);
        List<Question> questionList = new ArrayList<>();
        questions.forEach(question -> {
            Question q = new Question(null, question.getContent(), question.getType(), solution.getId(), now, question.getMax_score());
            questionList.add(q);
        });
        teacherMapper.saveExamQuestion(questionList);
    }

    @Override
    public List<String> queryTeachContentList(Integer id) {
        return teacherMapper.queryTeachContentList(id);
    }

    @Override
    public List<CreateQaResponse> queryAssignmentList(Integer id) {
        return teacherMapper.queryAssignmentList(id);
    }

    @Override
    public void postExam(Integer id) {
        Integer status = teacherMapper.getExamStatus(id);
        if (status == 1) {
            throw new RuntimeException("该考试已发布！");
        }
        teacherMapper.postExam(id);
    }

    @Override
    public List<CreateQaResponse> queryPartialExamList(TidTeachContentRequest request) {
        List<CreateQaResponse> partialExamList = teacherMapper.queryPartialExamList(request.getTeacherId());
        partialExamList.forEach(partialExam -> {
            String str = partialExam.getExamStudent();
            if (str == null || str.isEmpty()) {
                partialExam.setExamStatus(0);
                return;
            }
            String content = str.substring(1, str.length() - 1);
            String[] parts = content.split(",");
            List<Integer> students = new ArrayList<>();
            for (String part : parts) {
                students.add(Integer.parseInt(part.trim()));
            }
            if (students.contains(request.getStudentId())) {
                partialExam.setExamStatus(1);
            } else {
                partialExam.setExamStatus(0);
            }
        });
        return partialExamList;
    }

    @Override
    public String queryContentByTitle(String title, Integer teacherId) {
        return teacherMapper.queryContentByTitle(title, teacherId);
    }

    @Override
    public List<Problem> getQuestionsOne(Integer id) {
        return teacherMapper.getQuestionsOne(id);
    }

    @Override
    public Integer getTeachcontentIdById(Integer id) {
        return teacherMapper.getTeachcontentIdById(id);
    }

    @Override
    public void saveCheckAll(String overallAnalysis, Integer id) {
        LocalDateTime now = LocalDateTime.now();
        Condense condense = new Condense(null, overallAnalysis, id, now);
        teacherMapper.saveCheckAll(condense);
    }

    @Override
    public void updateExamStatus(Integer id) {
        teacherMapper.updateExamStatus(id);
    }

    @Override
    public String getSubject(Integer teacherId) {
        return teacherMapper.getSubject(teacherId);
    }

    @Override
    public List<People> queryStudent(Integer id) {
        return teacherMapper.queryStudent(id);
    }

    @Override
    public LearnAnalysisResponse learnAnalysis(LearnAnalysisRequest request) {
        Integer total = teacherMapper.countStudent(request.getTeacherId());
        if (total == null) {
            total = 0;
        }
        String summary = teacherMapper.getCheckAll(request.getSolutionId());
        Integer submit = teacherMapper.countSubmit(request.getSolutionId());
        if (submit == null) {
            submit = 0;
        }
        Integer unsubmit = total - submit;
        Integer score_partial = teacherMapper.countScorePartial(request.getSolutionId());
        if (score_partial == null) {
            score_partial = 0;
        }

        // 修复：添加对total为0的检查，避免除零异常
        BigDecimal avg;
        if (total == 0) {
            avg = BigDecimal.ZERO;
        } else {
            avg = new BigDecimal(score_partial)
                    .divide(new BigDecimal(total), 2, RoundingMode.HALF_UP);
        }
        Double average_score = avg.doubleValue();

        Integer pass = teacherMapper.countPass(average_score, request.getSolutionId());
        if (pass == null) {
            pass = 0;
        }
        Integer unpass = total - pass;
        List<String> score_one_list = teacherMapper.countScoreOneList(request.getSolutionId());
        List<Integer> result_all = teacherMapper.countScoreAllList(request.getSolutionId(), total);
        List<Double> accuracy = new ArrayList<>();

        if (!score_one_list.isEmpty() && !result_all.isEmpty()) {
            // 修复：计算所有记录中的最大字段数，而不是仅依赖第一条记录
            int maxLength = 0;
            for (String str : score_one_list) {
                String[] parts = str.split(",");
                maxLength = Math.max(maxLength, parts.length);
            }

            // 初始化结果列表，长度为最大字段数
            List<Integer> result_one = new ArrayList<>(Collections.nCopies(maxLength, 0));

            // 累加每道题的得分
            for (String str : score_one_list) {
                String[] parts = str.split(",");
                for (int i = 0; i < parts.length; i++) {
                    try {
                        int value = Integer.parseInt(parts[i].trim());
                        result_one.set(i, result_one.get(i) + value);
                    } catch (NumberFormatException e) {
                        // 忽略无效数据
                    }
                }
            }

            // 计算准确率
            for (int i = 0; i < Math.min(result_one.size(), result_all.size()); i++) {
                Integer a = result_one.get(i);
                Integer b = result_all.get(i);
                if (b == null || b == 0) {
                    accuracy.add(0.0); // 避免除零异常
                } else {
                    BigDecimal divisionResult = new BigDecimal(a)
                            .divide(new BigDecimal(b), 2, RoundingMode.HALF_UP);
                    Double accuracyValue = divisionResult.doubleValue();
                    accuracy.add(accuracyValue);
                }
            }

            // 如果result_all更长，为剩余题目添加0准确率
            for (int i = result_one.size(); i < result_all.size(); i++) {
                accuracy.add(0.0);
            }
        } else {
            // 如果没有数据，初始化为0
            int size = result_all != null ? result_all.size() : 0;
            for (int i = 0; i < size; i++) {
                accuracy.add(0.0);
            }
        }

        return new LearnAnalysisResponse(accuracy, average_score, summary, unpass, unsubmit, total);
    }


    @Override
    public void updateCloseStatus(Integer id) {
        teacherMapper.updateCloseStatus(id);
    }

    @Override
    public void updateExamStudent(Integer id, Integer studentId) {
        String examStudent = teacherMapper.getExamStudent(id);
        List<Integer> students = new ArrayList<>();
        if (examStudent == null || examStudent.isEmpty()) {
            students.add(studentId);
        } else {
            String content = examStudent.substring(1, examStudent.length() - 1);
            String[] parts = content.split(",");

            for (String part : parts) {
                students.add(Integer.parseInt(part.trim()));
            }
            students.add(studentId);
        }
        teacherMapper.updateExamStudent(id, students.toString());
    }

    @Override
    public List<CreateQaResponse> getOne(Integer id) {
        return teacherMapper.getList(id);
    }
}
