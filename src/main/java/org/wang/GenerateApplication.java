package org.wang;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan(value = "org.wang.dao")
public class GenerateApplication {
    public static void main(String[] args) {
        SpringApplication.run(GenerateApplication.class,args);
    }
}