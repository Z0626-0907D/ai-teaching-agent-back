package com.aiteach.back.Service;

import com.aiteach.back.Entity.Opinion;
import com.aiteach.back.Entity.People;
import com.aiteach.back.Entity.Vo.UseReportVO;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface ManagerService {
    void deletePeople(String phone);

    List<People> queryPeopleAll(Integer identity);

    void addPeople(People people);

    People queryPeopleOne(Integer id);

    void updatePeople(People people);

    UseReportVO reportTeacherUse(LocalDate begin, LocalDate end);

    UseReportVO reportStudentUse(LocalDate begin, LocalDate end);

    void addRecord(String type, LocalDateTime createTime);

    void addOpinion(Opinion opinion);

    List<Opinion> reportTeacherOpinion(LocalDate begin, LocalDate end);

    List<Opinion> reportStudentOpinion(LocalDate begin, LocalDate end);

    void updateOpinionStatus(Integer id);
}
