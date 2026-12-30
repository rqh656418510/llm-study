package com.clay.ai.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;

import java.util.function.Function;

@Configuration
public class CalculatorFunction {

    // 定义加法运算的参数类型，包含两个整数参数 a 和 b
    public record AddOpeartion(int a, int b) {

    }

    // 定义乘法运算的参数类型，包含两个整数参数 a 和 b
    public record MulOpeartion(int a, int b) {

    }

    // 将加法函数注册为 Spring Bean，供 Spring AI 识别和调用
    // @Description 注解用于描述函数的用途，帮助大模型理解函数功能
    @Bean
    @Description("加法运算符")
    public Function<AddOpeartion, Integer> addOpeartion() {
        // 接收大模型传递的函数参数，执行加法运算并返回结果
        return opeartion -> {
            System.out.println("Call addOpeartion()");
            return opeartion.a + opeartion.b;
        };
    }

    // 将乘法函数注册为 Spring Bean，供 Spring AI 识别和调用
    // @Description 注解用于描述函数的用途，帮助大模型理解函数功能
    @Bean
    @Description("乘法运算符")
    public Function<MulOpeartion, Integer> mulOpeartion() {
        // 接收大模型传递的函数参数，执行乘法运算并返回结果
        return opeartion -> {
            System.out.println("Call mulOpeartion()");
            return opeartion.a * opeartion.b;
        };
    }

}