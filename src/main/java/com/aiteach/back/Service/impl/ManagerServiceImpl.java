package com.aiteach.back.Service.impl;

import com.aiteach.back.Constant.ReportConstant;
import com.aiteach.back.Entity.Opinion;
import com.aiteach.back.Entity.People;
import com.aiteach.back.Entity.Vo.UseReportVO;
import com.aiteach.back.Mapper.ManagerMapper;
import com.aiteach.back.Service.ManagerService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class ManagerServiceImpl implements ManagerService {
    @Autowired
    private ManagerMapper managerMapper;

    @Override
    public List<People> queryPeopleAll(Integer identity) {
        return managerMapper.queryPeopleAll(identity);
    }

    @Override
    public void deletePeople(String phone) {
        managerMapper.deletePeople(phone);
    }

    @Override
    public void addPeople(People people) {
//        people.setCreateTime(LocalDateTime.now());
//        people.setUpdateTime(LocalDateTime.now());
        people.setUsername(people.getName());
        managerMapper.addPeople(people);
    }

    @Override
    public People queryPeopleOne(Integer id) {
        return managerMapper.queryPeopleOne(id);
    }

    @Override
    public void updatePeople(People people) {
//        people.setUpdateTime(LocalDateTime.now());
        people.setUsername(people.getName());
        managerMapper.updatePeople(people);
    }

    @Override
    public UseReportVO reportTeacherUse(LocalDate begin, LocalDate end) {
        long useTotal = 0L;
        long teachTotalCount = 0L;
        long solutionTotalCount = 0L;
        long condenseTotalCount = 0L;
        long materialTotalCount = 0L;
        LocalDateTime beginTime;
        LocalDateTime endTime;
        if (begin == null && end == null) {
            beginTime = null;
            endTime = null;
        } else {
            beginTime = LocalDateTime.of(begin, LocalTime.MIN);
            endTime = LocalDateTime.of(end, LocalTime.MAX);
        }
        Long teachContentCount = managerMapper.countRecord(ReportConstant.TEACHING_PLAN_GENERATION, beginTime, endTime);
        Long solutionCount = managerMapper.countRecord(ReportConstant.ASSESSMENT_GENERATION, beginTime, endTime);
        Long condenseCount = managerMapper.countRecord(ReportConstant.LEARNING_ANALYSIS, beginTime, endTime);
        Long materialCount = managerMapper.countRecord(ReportConstant.MATERIAL_MANAGEMENT, beginTime, endTime);
        teachContentCount = teachContentCount == null ? 0L : teachContentCount;
        solutionCount = solutionCount == null ? 0L : solutionCount;
        condenseCount = condenseCount == null ? 0L : condenseCount;
        materialCount = materialCount == null ? 0L : materialCount;
        useTotal += teachContentCount + solutionCount + condenseCount + materialCount;
        teachTotalCount += teachContentCount;
        solutionTotalCount += solutionCount;
        condenseTotalCount += condenseCount;
        materialTotalCount += materialCount;
        List<Double> useList = new ArrayList<>();
        if (useTotal != 0L) {
            BigDecimal total = new BigDecimal(useTotal);
            BigDecimal teachRatio = new BigDecimal(teachTotalCount).divide(total, 2, RoundingMode.HALF_UP);
            BigDecimal solutionRatio = new BigDecimal(solutionTotalCount).divide(total, 2, RoundingMode.HALF_UP);
            BigDecimal condenseRatio = new BigDecimal(condenseTotalCount).divide(total, 2, RoundingMode.HALF_UP);
            BigDecimal materialRatio = new BigDecimal(materialTotalCount).divide(total, 2, RoundingMode.HALF_UP);

            // 计算总和
            BigDecimal sum = teachRatio.add(solutionRatio).add(condenseRatio).add(materialRatio);

            // 如果总和不等于1，调整最大的那个值
            if (sum.compareTo(BigDecimal.ONE) != 0) {
                BigDecimal diff = BigDecimal.ONE.subtract(sum);

                // 找到最大的值并进行调整
                if (teachRatio.compareTo(solutionRatio) >= 0 && teachRatio.compareTo(condenseRatio) >= 0 && teachRatio.compareTo(materialRatio) >= 0) {
                    teachRatio = teachRatio.add(diff);
                } else if (solutionRatio.compareTo(condenseRatio) >= 0 && solutionRatio.compareTo(materialRatio) >= 0) {
                    solutionRatio = solutionRatio.add(diff);
                } else if (condenseRatio.compareTo(materialRatio) >= 0) {
                    condenseRatio = condenseRatio.add(diff);
                } else {
                    materialRatio = materialRatio.add(diff);
                }
            }

            useList.add(teachRatio.doubleValue());
            useList.add(solutionRatio.doubleValue());
            useList.add(condenseRatio.doubleValue());
            useList.add(materialRatio.doubleValue());
        } else {
            useList.add(0.0);
            useList.add(0.0);
            useList.add(0.0);
            useList.add(0.0);
        }
        return new UseReportVO(useTotal, StringUtils.join(useList, ","));
    }

    @Override
    public UseReportVO reportStudentUse(LocalDate begin, LocalDate end) {
        long useTotal = 0L;
        long aiAssistantTotalCount = 0L;
        long conclusionTotalCount = 0L;
        long evaluationTotalCount = 0L;
        long materialTotalCount = 0L;
        LocalDateTime beginTime;
        LocalDateTime endTime;
        if (begin == null && end == null) {
            beginTime = null;
            endTime = null;
        } else {
            beginTime = LocalDateTime.of(begin, LocalTime.MIN);
            endTime = LocalDateTime.of(end, LocalTime.MAX);
        }
        Long aiAssistantCount = managerMapper.countRecord(ReportConstant.AI_ASSISTANT, beginTime, endTime);
        Long conclusionCount = managerMapper.countRecord(ReportConstant.SELF_PRACTICE, beginTime, endTime);
        Long evaluationCount = managerMapper.countRecord(ReportConstant.COURSE_ASSESSMENT, beginTime, endTime);
        Long materialCount = managerMapper.countRecord(ReportConstant.ONLINE_LEARNING, beginTime, endTime);
        aiAssistantCount = aiAssistantCount == null ? 0L : aiAssistantCount;
        conclusionCount = conclusionCount == null ? 0L : conclusionCount;
        evaluationCount = evaluationCount == null ? 0L : evaluationCount;
        materialCount = materialCount == null ? 0L : materialCount;
        useTotal += aiAssistantCount + conclusionCount + evaluationCount + materialCount;
        aiAssistantTotalCount += aiAssistantCount;
        conclusionTotalCount += conclusionCount;
        evaluationTotalCount += evaluationCount;
        materialTotalCount += materialCount;
        List<Double> useList = new ArrayList<>();
        if (useTotal != 0L) {
            BigDecimal total = new BigDecimal(useTotal);
            BigDecimal teachRatio = new BigDecimal(aiAssistantTotalCount).divide(total, 2, RoundingMode.HALF_UP);
            BigDecimal solutionRatio = new BigDecimal(conclusionTotalCount).divide(total, 2, RoundingMode.HALF_UP);
            BigDecimal condenseRatio = new BigDecimal(evaluationTotalCount).divide(total, 2, RoundingMode.HALF_UP);
            BigDecimal materialRatio = new BigDecimal(materialTotalCount).divide(total, 2, RoundingMode.HALF_UP);
            // 计算总和
            BigDecimal sum = teachRatio.add(solutionRatio).add(condenseRatio).add(materialRatio);

            // 如果总和不等于1，调整最大的那个值
            if (sum.compareTo(BigDecimal.ONE) != 0) {
                BigDecimal diff = BigDecimal.ONE.subtract(sum);

                // 找到最大的值并进行调整
                if (teachRatio.compareTo(solutionRatio) >= 0 && teachRatio.compareTo(condenseRatio) >= 0 && teachRatio.compareTo(materialRatio) >= 0) {
                    teachRatio = teachRatio.add(diff);
                } else if (solutionRatio.compareTo(condenseRatio) >= 0 && solutionRatio.compareTo(materialRatio) >= 0) {
                    solutionRatio = solutionRatio.add(diff);
                } else if (condenseRatio.compareTo(materialRatio) >= 0) {
                    condenseRatio = condenseRatio.add(diff);
                } else {
                    materialRatio = materialRatio.add(diff);
                }
            }

            useList.add(teachRatio.doubleValue());
            useList.add(solutionRatio.doubleValue());
            useList.add(condenseRatio.doubleValue());
            useList.add(materialRatio.doubleValue());
        } else {
            useList.add(0.0);
            useList.add(0.0);
            useList.add(0.0);
            useList.add(0.0);
        }
        return new UseReportVO(useTotal, StringUtils.join(useList, ","));
    }

    @Override
    public void addRecord(String type, LocalDateTime createTime) {
        managerMapper.addRecord(type, createTime);
    }

    @Override
    public void addOpinion(Opinion opinion) {
        opinion.setStatus(1);
        Integer identity = managerMapper.getIdentityByUserId(opinion.getUserId());
        opinion.setIdentity(identity);
        opinion.setCreateTime(LocalDateTime.now());
        managerMapper.addOpinion(opinion);
    }

    @Override
    public List<Opinion> reportTeacherOpinion(LocalDate begin, LocalDate end) {
        LocalDateTime beginTime;
        LocalDateTime endTime;
        if (begin == null && end == null) {
            beginTime = null;
            endTime = null;
        } else {
            beginTime = LocalDateTime.of(begin, LocalTime.MIN);
            endTime = LocalDateTime.of(end, LocalTime.MAX);
        }
        return managerMapper.getOpinionList(2, beginTime, endTime);
    }

    @Override
    public List<Opinion> reportStudentOpinion(LocalDate begin, LocalDate end) {
        LocalDateTime beginTime;
        LocalDateTime endTime;
        if (begin == null && end == null) {
            beginTime = null;
            endTime = null;
        } else {
            beginTime = LocalDateTime.of(begin, LocalTime.MIN);
            endTime = LocalDateTime.of(end, LocalTime.MAX);
        }
        return managerMapper.getOpinionList(1, beginTime, endTime);
    }

    @Override
    public void updateOpinionStatus(Integer id) {
        Integer status = managerMapper.getOpinionStatus(id);
        if (status == 1) {
            managerMapper.updateOpinionStatus(id, 2);
        } else {
            throw new RuntimeException("该意见状态已设置为已处理~");
        }
    }

}