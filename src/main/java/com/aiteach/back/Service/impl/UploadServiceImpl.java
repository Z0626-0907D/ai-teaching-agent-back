package com.aiteach.back.Service.impl;

import com.aiteach.back.Entity.Material;
import com.aiteach.back.Mapper.UploadMapper;
import com.aiteach.back.Service.UploadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UploadServiceImpl implements UploadService {
    @Autowired
    private UploadMapper uploadMapper;
    @Override
    public void saveFileInformation(Material material) {
        uploadMapper.saveFileInformation(material);
    }

    @Override
    public List<Material> queryFileInformationOne(Integer teacherId) {
        return uploadMapper.queryFileInformation(teacherId);
    }

    @Override
    public List<Material> queryFileInformationAll() {
        return uploadMapper.queryFileInformation(null);
    }

    @Override
    public void deleteFileInformation(Integer id) {
        uploadMapper.deleteFileInformation(id);
    }

    @Override
    public void deleteFileInformationBatch(List<Integer> ids) {
        uploadMapper.deleteFileInformationBatch(ids);
    }
}
