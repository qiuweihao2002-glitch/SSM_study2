package com.itheima.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

//声明当前类为Spring配置类
@Configuration
//设置bean扫描路径，多个路径书写为字符串数组格式
//你也可以这样写：@ConmonentScan("com.itheima")这样就是只扫描com.itheima包下的所有bean
@ComponentScan({"com.itheima.service","com.itheima.dao"})
public class SpringConfig {
}
