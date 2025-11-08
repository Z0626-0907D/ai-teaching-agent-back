package com.aiteach.back.Controller;

import com.aiteach.back.Constant.ReportConstant;
import com.aiteach.back.Entity.Material;
import com.aiteach.back.Entity.Result;
import com.aiteach.back.Service.ManagerService;
import com.aiteach.back.Service.UploadService;
import com.aiteach.back.Utils.AliyunOssUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Tag(name = "文件相关接口")
@RestController
@RequestMapping("/upload")
public class UploadController {
    @Autowired
    private AliyunOssUtil aliyunOssUtil;
    @Autowired
    private UploadService uploadService;
    @Autowired
    private ManagerService managerService;
    @Operation(summary = "上传文件(教师端)")
    @PostMapping
    public Result upload(MultipartFile file, Integer teacher_id) throws Exception {
        String url = aliyunOssUtil.upload(file.getBytes(), file.getOriginalFilename());
        long size = file.getSize();
        uploadService.saveFileInformation(new Material(null, url, teacher_id, null, file.getOriginalFilename(), LocalDateTime.now(), formatFileSize(size)));
        managerService.addRecord(ReportConstant.MATERIAL_MANAGEMENT, LocalDateTime.now());
        return Result.success();
    }
    @Operation(summary = "查询一个教师的文件(教师端)")
    @GetMapping("/query/one/teacher")
    public Result queryOneTeacher(Integer teacher_id) {
        List<Material> materials = uploadService.queryFileInformationOne(teacher_id);
        return Result.success(materials);
    }
    @Operation(summary = "查询一个教师的文件(学生端)")
    @GetMapping("/query/one/student")
    public Result queryOneStudent(Integer teacher_id) {
        List<Material> materials = uploadService.queryFileInformationOne(teacher_id);
        managerService.addRecord(ReportConstant.ONLINE_LEARNING, LocalDateTime.now());
        return Result.success(materials);
    }
    @Operation(summary = "查询所有教师的文件")
    @GetMapping("/query/all")
    public Result queryAll() {
        List<Material> materials = uploadService.queryFileInformationAll();
        return Result.success(materials);
    }
    @Operation(summary = "删除单个文件")
    @GetMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        uploadService.deleteFileInformation(id);
        managerService.addRecord(ReportConstant.MATERIAL_MANAGEMENT, LocalDateTime.now());
        return Result.success();
    }
    @Operation(summary = "批量删除文件")
    @GetMapping("/delete")
    public Result delete(@RequestParam("ids") List<Integer> ids) {
        uploadService.deleteFileInformationBatch(ids);
        return Result.success();
    }
    public static String formatFileSize(long size) {
        double kiloByte = size / 1024.0;
        if (kiloByte < 1) {
            return size + "B";
        }

        double megaByte = kiloByte / 1024.0;
        if (megaByte < 1) {
            return String.format("%.2fKB", kiloByte);
        }

        double gigaByte = megaByte / 1024.0;
        if (gigaByte < 1) {
            return String.format("%.2fMB", megaByte);
        }

        double teraByte = gigaByte / 1024.0;
        if (teraByte < 1) {
            return String.format("%.2fGB", gigaByte);
        }

        return String.format("%.2fTB", teraByte);
    }

}
