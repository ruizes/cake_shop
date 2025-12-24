package com.jesse.onecake;

import com.lxm.idgenerator.EnableIdGenerator;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.mybatis.spring.annotation.MapperScan;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

@SpringBootApplication
@EnableIdGenerator
@EnableSwagger2
@MapperScan("com.jesse.onecake.mapper")
public class OnecakeApplication{

    public static void main(String[] args) {

        SpringApplication.run(OnecakeApplication.class, args);

    }

}
