package com.eamon.backend;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
//@MapperScan("com.eamon.backend.mapper")
public class FullstackTestApplication {

    public static void main(String[] args) {
        SpringApplication.run(FullstackTestApplication.class, args);
    }

}
