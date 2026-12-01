package com.azercc.spendu;

import org.springframework.boot.SpringApplication;

public class TestSpenduApplication {

    public static void main(String[] args) {
        SpringApplication.from(SpenduApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
