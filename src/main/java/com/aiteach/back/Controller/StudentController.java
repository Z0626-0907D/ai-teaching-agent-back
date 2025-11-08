package com.aiteach.back.Controller;

import com.aiteach.back.Constant.ReportConstant;
import com.aiteach.back.Entity.Dto.*;
import com.aiteach.back.Entity.People;
import com.aiteach.back.Entity.Result;
import com.aiteach.back.Entity.Vo.*;
import com.aiteach.back.Service.ManagerService;
import com.aiteach.back.Service.PythonClient;
import com.aiteach.back.Service.StudentService;
import com.aiteach.back.Service.TeacherService;
import com.aiteach.back.Utils.CurrentHolder;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Tag(name = "学生端相关接口")
@RestController
@RequestMapping
public class StudentController {
    @Autowired
    private StudentService studentService;

    @Autowired
    private TeacherService teacherService;

    @Autowired
    private ManagerService managerService;

    @Autowired
    private PythonClient pythonClient;

    public String flag = "";
    public Integer flagId = -1;

    @Operation(summary = "AI助手解答学生的问题")
    @PostMapping("/study/chat")
    public Result studyChat(@RequestBody OnlineStudyRequest request) throws IOException {
        String teachContent = "";
        if (request.getTitle().isEmpty()) {
            teachContent = "";
        } else if (!flag.equals(request.getTitle()) || !flagId.equals(request.getTeacherId())) {
            teachContent = teacherService.queryContentByTitle(request.getTitle(), request.getTeacherId());
        }
        flag = request.getTitle();
        flagId = request.getTeacherId();
        OnlineStudyResponse response = pythonClient.studyChat(request.getMessage(), CurrentHolder.getCurrentPhone(), teachContent);
        managerService.addRecord(ReportConstant.AI_ASSISTANT, LocalDateTime.now());
        return Result.success(response);
    }

    @Operation(summary = "删除AI助手的记忆")
    @PostMapping("/study/chat/delete")
    public Result deleteChat() throws IOException {
        pythonClient.deleteChat(CurrentHolder.getCurrentPhone());
        return Result.success();
    }

    @Operation(summary = "查询学生的课程列表")
    @GetMapping("/query_course")
    public Result queryCourse(QueryCourseRequest request) {
        Integer id = request.getId();
        QueryCourseResponse response = studentService.queryCourse(id);
        return Result.success(response);
    }

    @Operation(summary = "查询教师的教学内容列表")
    @GetMapping("/tid/teachcontent/list")
    public Result queryTeachContentList(TidTeachContentRequest request) throws IOException {
        flag = "";
        flagId = -1;
        pythonClient.deleteChat(CurrentHolder.getCurrentPhone());
        List<String> response = teacherService.queryTeachContentList(request.getTeacherId());
        return Result.success(response);
    }

    @Operation(summary = "查询学生本课程的考试列表")
    @GetMapping("/partial/exam")
    public Result queryPartialExam(TidTeachContentRequest request) {
        List<CreateQaResponse> partialExamList = teacherService.queryPartialExamList(request);
        return Result.success(partialExamList);
    }

    @Operation(summary = "自动化检测学生提交的答案")
    @PostMapping("/autocheck/one")
    public Result autoCheckOne(@RequestBody AutoCheckOneRequest request) throws IOException {
        List<CreateQaResponse> oneList = teacherService.getOne(request.getId());
        CreateQaResponse one = oneList.get(0);
        Integer teachcontentId = teacherService.getTeachcontentIdById(request.getId());
        String teachContent = teacherService.queryContentById(teachcontentId);
        AutoCheckOneResponse response = pythonClient.autoCheckOne(one, request.getAnswer(), teachContent);
        studentService.saveCheckOne(response.getScore_result(), response.getSummary(), request.getId(), request.getStudentId(), request.getAnswer());
        teacherService.updateExamStudent(request.getId(), request.getStudentId());
        managerService.addRecord(ReportConstant.COURSE_ASSESSMENT, LocalDateTime.now());
        return Result.success("试卷成功提交~");
    }

    @Operation(summary = "学生查询考试作答情况")
    @PostMapping("/query_outline/one")
    public Result getCheckOne(@RequestBody QueryOutlineOneRequest request) {
        AutoCheckOneResponse response = studentService.getCheckOne(request);
        return Result.success(response);
    }

    @Operation(summary = "生成学生练习题")
    @PostMapping("/practice/create")
    public Result createPractice(@RequestBody CreatePracticeRequest request) throws IOException{
        List<String> history = studentService.getPracticeConclusion(request.getStudentId(), request.getTeacherId());
        String subject = teacherService.getSubject(request.getTeacherId());
        CreatePracticeResponse response = pythonClient.createPractice(history, request.getRequirements(), subject);
        managerService.addRecord(ReportConstant.SELF_PRACTICE, LocalDateTime.now());
        return Result.success(response);
    }

    @Operation(summary = "批改学生练习题")
    @PostMapping("/practice/correct")
    public Result correctPratice(@RequestBody CorrectPracticeRequest request) throws IOException {
        CorrectPracticeResponse response = pythonClient.correctPractice(request.getExam_text(), request.getAnswer());
        studentService.saveConclusion(response.getSummary(), request.getStudentId(), request.getTeacherId());
        return Result.success(response);
    }

}
