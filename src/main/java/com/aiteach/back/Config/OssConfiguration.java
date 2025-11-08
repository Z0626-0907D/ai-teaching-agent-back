package com.aiteach.back.Config;

import com.aiteach.back.Properties.AliyunOssProperties;
import com.aiteach.back.Utils.AliyunOssUtil;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OssConfiguration {
    @Bean
    @ConditionalOnMissingBean
    public AliyunOssUtil aliyunOssUtils(AliyunOssProperties aliyunOssProperties) {
        return new AliyunOssUtil(
                aliyunOssProperties.getEndpoint(),
                aliyunOssProperties.getBucketName(),
                aliyunOssProperties.getRegion()
        );
    }
}
