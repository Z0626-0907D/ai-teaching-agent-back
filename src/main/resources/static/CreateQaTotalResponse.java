package com.aiteach.back.Entity;

import com.aiteach.back.Entity.Vo.CreateQaResponse;
import com.aiteach.back.Entity.Vo.Problem;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateQaTotalResponse {
    private String exam_text;
    public CreateQaResponse<Problem> getExamTextAsObject(ObjectMapper objectMapper) throws JsonProcessingException {
        return objectMapper.readValue(exam_text, new TypeReference<CreateQaResponse<Problem>>() {});
    }
}
