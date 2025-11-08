package com.aiteach.back.Task;

import com.aiteach.back.Mapper.ManagerMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class OpinionTask {
    @Autowired
    private ManagerMapper managerMapper;

    /**
     * 定时清理意见
     */
    @Scheduled(cron = "0 0 0 * * ?")
    public void deleteOpinion() {
        managerMapper.deleteOpinion(2);
    }
}
