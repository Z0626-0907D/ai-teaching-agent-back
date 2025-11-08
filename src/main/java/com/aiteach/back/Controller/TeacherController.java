package com.aiteach.back.Controller;

import com.aiteach.back.Constant.ReportConstant;
import com.aiteach.back.Entity.*;
import com.aiteach.back.Entity.Dto.*;
import com.aiteach.back.Entity.Vo.*;
import com.aiteach.back.Service.ManagerService;
import com.aiteach.back.Service.PythonClient;
import com.aiteach.back.Service.StudentService;
import com.aiteach.back.Service.TeacherService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Tag(name = "教师端相关接口")
@RestController
@RequestMapping
public class TeacherController {
    @Autowired
    private PythonClient pythonClient;
    @Autowired
    private TeacherService teacherService;
    @Autowired
    private StudentService studentService;
    @Autowired
    private ManagerService managerService;

    @Operation(summary = "创建知识库")
    @PostMapping(path = "/create_kb", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)// 指定请求内容类型为 multipart/form-data，用于接收文件上传等表单数据
    public Result createKb(@RequestPart("teacher_id") String teacherId, @RequestPart("db_name") String dbName, @RequestPart("files") MultipartFile file) {
        try {
            // 直接调用 Python 客户端，传递 dbName 和 file
            pythonClient.sendFileToPython(dbName, file);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
        Integer teacherId1 = Integer.parseInt(teacherId);
        teacherService.saveKbname(dbName, teacherId1);
        return Result.success();
    }
    @Operation(summary = "生成教学内容")
    @PostMapping(path = "/teaching-design/submit", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Result submitTeachingDesign(@RequestPart("db_names") String dbNamesStr, @RequestPart("course_outline") MultipartFile courseOutline) {
        try {
            List<String> dbNames = Arrays.asList(dbNamesStr.split(","));

            // 直接调用 Python 客户端，传递 dbName 和 file
            TeachingDesignSubmitResponse response = pythonClient.sendNamesAndFileToPython(dbNames, courseOutline);
            return Result.success(response);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
    @Operation(summary = "保存教学内容")
    @PostMapping("/teaching-design/save")
    public Result saveTeachingDesign(@RequestBody TeachContent teachingDesign) {
        teacherService.saveTeachingDesign(teachingDesign);
        managerService.addRecord(ReportConstant.TEACHING_PLAN_GENERATION, LocalDateTime.now());
        return Result.success();
    }
    @Operation(summary = "查询教学内容列表")
    @GetMapping("/teaching-design/list")
    public Result queryTeachingDesignList(TidTeachContentRequest request) {
        List<TeachContent> teachingDesignList = teacherService.queryTeachingDesignList(request.getTeacherId());
        return Result.success(teachingDesignList);
    }
    @Operation(summary = "根据ID删除教学内容")
    @DeleteMapping("/teaching-design/{id}")
    public Result deleteTeachingDesign(@PathVariable Integer id) {
        teacherService.deleteTeachingDesign(id);
        return Result.success();
    }
    @Operation(summary = "查询知识库列表")
    @GetMapping("/query_kb")
    public Result<KbNameResponse> queryKbname(TidQueryKbRequest request) {
        KbNameResponse kbNameResponse = teacherService.queryKbname(request.getId());
        return Result.success(kbNameResponse);
    }
    @Operation(summary = "根据ID删除知识库")
    @DeleteMapping("/delete_kb/{id}")
    public Result deleteKbname(@PathVariable Integer id) {
        teacherService.deleteKbname(id);
        return Result.success();
    }
    @Operation(summary = "创建考核")
    @PostMapping("/assignment/create")
    public Result createQa(@RequestBody CreateQaRequest request) {
        String courseContent = teacherService.queryContentById(request.getTeachcontentId());
        try {
            // 发送内容到 Python
            CreateQaResponse response = pythonClient.sendContentToPython(courseContent, request.getRequirements());
            teacherService.saveExam(response.getAnswer(), request.getQuestionTitle(), response.getQuestions(), request.getTeacherId(), request.getTeachcontentId());
            return Result.success(response);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        } finally {
            managerService.addRecord(ReportConstant.ASSESSMENT_GENERATION, LocalDateTime.now());
        }
    }

    @Operation(summary = "查询考核列表")
    @GetMapping("/assignment/list")
    public Result queryAssignmentList(TidTeachContentRequest request) {
        List<CreateQaResponse> AssignmentList = teacherService.queryAssignmentList(request.getTeacherId());
        return Result.success(AssignmentList);
    }

    @Operation(summary = "发布考核")
    @GetMapping("/post/exam")
    public Result postExam(TidTeachContentRequest request) {
        teacherService.postExam(request.getTeacherId());
        return Result.success();
    }

    @Operation(summary = "学情分析")
    @GetMapping("/autocheck/all")
    public Result autoCheckAll(AutoCheckAllRequest request) throws IOException {
        List<Problem> questions = teacherService.getQuestionsOne(request.getId());
        List<AutoCheckOneResponse> response = studentService.getCheckOneList(request.getId());
        AutoCheckAllResponse allResponse = pythonClient.autoCheckAll(questions, response.toString());
        teacherService.saveCheckAll(allResponse.getOverall_analysis(), request.getId());
        teacherService.updateCloseStatus(request.getId());
        managerService.addRecord(ReportConstant.LEARNING_ANALYSIS, LocalDateTime.now());
        return Result.success();
    }

    @Operation(summary = "查看学情分析")
    @PostMapping("/learn/analysis")
    public Result learningAnalysis(@RequestBody LearnAnalysisRequest request) {
        LearnAnalysisResponse response = teacherService.learnAnalysis(request);
        return Result.success(response);
    }

    @Operation(summary = "查询学生列表")
    @GetMapping("/query_student")
    public Result queryStudent(QueryStudentRequest request) {
        List<People> students = teacherService.queryStudent(request.getId());
        return Result.success(students);
    }

}
