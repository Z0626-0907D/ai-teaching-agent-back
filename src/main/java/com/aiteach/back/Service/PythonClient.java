package com.aiteach.back.Service;

import com.aiteach.back.Entity.Dto.AutoCheckOneRequest;
import com.aiteach.back.Entity.Vo.*;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface PythonClient {

    void sendFileToPython(String dbName, MultipartFile file) throws IOException;

    TeachingDesignSubmitResponse sendNamesAndFileToPython(List<String> dbNames, MultipartFile courseOutline) throws IOException;

    CreateQaResponse sendContentToPython(String courseContent, String requirements) throws IOException;

    OnlineStudyResponse studyChat(String message, String currentPhone, String teachContent) throws IOException;

    void deleteChat(String currentPhone) throws IOException;

    AutoCheckOneResponse autoCheckOne(CreateQaResponse one, String answer, String course_content) throws IOException;

    AutoCheckAllResponse autoCheckAll(List<Problem> questions, String all_summary_scores) throws IOException;

    CreatePracticeResponse createPractice(List<String> history, String requirements, String subject) throws IOException;

    CorrectPracticeResponse correctPractice(List<Problem> examText, String answer) throws IOException;
}