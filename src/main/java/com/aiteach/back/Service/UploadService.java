package com.aiteach.back.Service;

import com.aiteach.back.Entity.Material;

import java.util.List;

public interface UploadService {
    void saveFileInformation(Material material);

    List<Material> queryFileInformationOne(Integer teacherId);

    List<Material> queryFileInformationAll();

    void deleteFileInformation(Integer id);

    void deleteFileInformationBatch(List<Integer> ids);
}
