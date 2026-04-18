package com.jesse.onecake;

import com.lxm.idgenerator.EnableIdGenerator;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableIdGenerator
public class OnecakeApplication{

    public static void main(String[] args) {

        SpringApplication.run(OnecakeApplication.class, args);

    }

}
