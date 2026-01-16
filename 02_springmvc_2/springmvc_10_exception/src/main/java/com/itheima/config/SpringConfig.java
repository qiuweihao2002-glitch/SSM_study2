package com.itheima.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.PropertySource;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@ComponentScan({"com.itheima.service"})
@PropertySource("classpath:jdbc.properties")
@Import({JdbcConfig.class,MyBatisConfig.class})//
@EnableTransactionManagement
public class SpringConfig {
}


/*
@Import({JdbcConfig.class,MyBatisConfig.class})
@Import 是把这些配置类 加入当前容器的配置集合。
这些配置类里 @Bean 方法创建出来的对象（Bean），就属于当前这个容器（这里是 Root 容器）。
 */