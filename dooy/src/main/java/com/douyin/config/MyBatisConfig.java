package com.douyin.config;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@MapperScan("com.douyin.mapper")
public class MyBatisConfig {
}