package com.eamon.backend.gen;

import com.baomidou.mybatisplus.generator.FastAutoGenerator;

import java.nio.file.Paths;

public class CodeGen {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/test?useSSL=false&serverTimezone=UTC&characterEncoding=utf8";
        String username = "root";
        String password = "123456";
        FastAutoGenerator.create(url, username, password)
                .globalConfig(builder -> builder
                        .author("eamon")
                        .outputDir(Paths.get(System.getProperty("user.dir")) + "/src/main/java")
                        .commentDate("2026-03-31")
                )
                .packageConfig(builder -> builder
                        .parent("com.eamon.backend")
                        .controller("controller")
                        .entity("entity")
                        .mapper("mapper")
                        .service("service")
                        .serviceImpl("service.impl")
                        .xml("mapper.xml")
                )
                .strategyConfig(builder -> builder
                        .entityBuilder()
                        .enableLombok()
                )
                .execute();
    }
}
