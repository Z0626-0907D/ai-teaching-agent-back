package com.aiteach.back.Mapper;

import com.aiteach.back.Entity.Material;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UploadMapper {
    void saveFileInformation(Material material);

    List<Material> queryFileInformation(Integer teacherId);

    void deleteFileInformation(Integer id);

    void deleteFileInformationBatch(List<Integer> ids);
}
