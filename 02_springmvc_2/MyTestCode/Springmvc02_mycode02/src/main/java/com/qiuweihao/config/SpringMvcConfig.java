package com.qiuweihao.config;


import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

@Component
@ComponentScan("com.qiuweihao.controller")
@EnableWebMvc
public class SpringMvcConfig {
}
