package com.clay.ai.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;

import java.util.function.Function;

@Configuration
public class CalculatorFunction {

    public record AddOpeartion(int a, int b) {

    }

    public record MulOpeartion(int a, int b) {

    }

    @Bean
    @Description("加法运算符")
    public Function<AddOpeartion, Integer> addOpeartion() {
        return opeartion -> {
            System.out.println("Call addOpeartion()");
            return opeartion.a + opeartion.b;
        };
    }

    @Bean
    @Description("乘法运算符")
    public Function<MulOpeartion, Integer> mulOpeartion() {
        return opeartion -> {
            System.out.println("Call mulOpeartion()");
            return opeartion.a * opeartion.b;
        };
    }

}