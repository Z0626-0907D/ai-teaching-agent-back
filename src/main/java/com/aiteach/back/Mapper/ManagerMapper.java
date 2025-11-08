package com.aiteach.back.Mapper;

import com.aiteach.back.Annotation.AutoFill;
import com.aiteach.back.Entity.Opinion;
import com.aiteach.back.Entity.People;
import com.aiteach.back.Enumeration.OperationType;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface ManagerMapper {
    void deletePeople(String phone);

    List<People> queryPeopleAll(Integer identity);

    @AutoFill(OperationType.INSERT)
    void addPeople(People people);

    People queryPeopleOne(Integer id);

    @AutoFill(OperationType.UPDATE)
    void updatePeople(People people);

    void addRecord(String type, LocalDateTime createTime);

    Long countRecord(String type, LocalDateTime beginTime, LocalDateTime endTime);

    void addOpinion(Opinion opinion);

    Integer getIdentityByUserId(Integer userId);

    void deleteOpinion(Integer status);

    List<Opinion> getOpinionList(Integer identity, LocalDateTime beginTime, LocalDateTime endTime);

    void updateOpinionStatus(Integer id, Integer status);

    Integer getOpinionStatus(Integer id);
}
