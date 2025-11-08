package com.aiteach.back.Controller;

import com.aiteach.back.Entity.Dto.QueryPeopleRequest;
import com.aiteach.back.Entity.Opinion;
import com.aiteach.back.Entity.People;
import com.aiteach.back.Entity.Result;
import com.aiteach.back.Entity.Vo.UseReportVO;
import com.aiteach.back.Service.ManagerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Tag(name = "管理端相关接口")
@RestController
@RequestMapping
public class ManagerController {
    @Autowired
    private ManagerService managerService;
    @Operation(summary = "人员分页查询")
    @GetMapping("/query/people")
    public Result queryPeopleAll(QueryPeopleRequest request) {
        List<People> response = managerService.queryPeopleAll(null);
        return Result.success(response);
    }
    @Operation(summary = "查询所有教师")
    @GetMapping("/query/teacher")
    public Result queryTeacherAll() {
        List<People> teacherList = managerService.queryPeopleAll(2);
        return Result.success(teacherList);
    }
    @Operation(summary = "删除人员")
    @DeleteMapping("/delete/people/{phone}")
    public Result deletePeople(@PathVariable String phone) {
        managerService.deletePeople(phone);
        return Result.success();
    }
    @Operation(summary = "添加人员")
    @PostMapping("/add/people")
    public Result addPeople(@RequestBody People people) {
        managerService.addPeople(people);
        return Result.success();
    }
    @Operation(summary = "根据ID查询人员")
    @GetMapping("/query/people/{id}")
    public Result queryPeopleOne(@PathVariable Integer id) {
        return Result.success(managerService.queryPeopleOne(id));
    }
    @Operation(summary = "修改人员")
    @PutMapping("/update/people")
    public Result updatePeople(@RequestBody People people) {
        managerService.updatePeople(people);
        return Result.success();
    }
    @Operation(summary = "教师使用")
    @GetMapping("/report/teacher/use")
    public Result reportTeacherUse(
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end
    ) {
        UseReportVO useReportVO = managerService.reportTeacherUse(begin, end);
        return Result.success(useReportVO);
    }
    @Operation(summary = "学生使用")
    @GetMapping("/report/student/use")
    public Result reportStudentUse(
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end
    ) {
        UseReportVO useReportVO = managerService.reportStudentUse(begin, end);
        return Result.success(useReportVO);
    }
    @Operation(summary = "添加意见")
    @PostMapping("/add/opinion")
    public Result addOpinion(@RequestBody Opinion opinion) {
        managerService.addOpinion(opinion);
        return Result.success();
    }
    @Operation(summary = "修改意见状态")
    @PutMapping("/update/opinion")
    public Result updateOpinion(Integer id) {
        managerService.updateOpinionStatus(id);
        return Result.success();
    }
    @Operation(summary = "教师意见")
    @GetMapping("/report/teacher/opinion")
    public Result reportTeachingEfficiency(
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end
    ) {
        List<Opinion> opinionList = managerService.reportTeacherOpinion(begin, end);
        return Result.success(opinionList);
    }
    @Operation(summary = "学生意见")
    @GetMapping("/report/student/opinion")
    public Result reportStudyingEfficiency(
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end
    ) {
        List<Opinion> opinionList = managerService.reportStudentOpinion(begin, end);
        return Result.success(opinionList);
    }
}
