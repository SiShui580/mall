package com.macro.mall.useroperation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;

/**
 * 智能用户运营与数据洞察模块启动类
 * Created by macro on 2024/5/20.
 */
@SpringBootApplication
@EnableDiscoveryClient
@ComponentScan(basePackages = "com.macro.mall")
public class MallUserOperationApplication {
    public static void main(String[] args) {
        SpringApplication.run(MallUserOperationApplication.class, args);
    }
}