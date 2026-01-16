package com.itheima.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.PropertySource;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@ComponentScan({"com.itheima.service"})
@PropertySource("classpath:jdbc.properties")
@Import({JdbcConfig.class,MyBatisConfig.class})
@EnableTransactionManagement
public class SpringConfig {
}

/*
A. @ComponentScan("com.itheima.service")

✅ 你说得对：它让 service 包里的 @Service/@Component 这些类被扫到，注册进 Root 容器。

更常见的写法还会把 dao/mapper 也包含进去（比如 com.itheima.dao），或者由 MyBatis 的配置去扫 mapper。

B. @Import({JdbcConfig.class,MyBatisConfig.class})

        你的理解“点名让这两个类归自己管”方向是对的，但更精确一句：


@Import 是把这些配置类 加入当前容器的配置集合。
这些配置类里 @Bean 方法创建出来的对象（Bean），就属于当前这个容器（这里是 Root 容器）。

所以：

JdbcConfig 里如果定义了 DataSource、TransactionManager

MyBatisConfig 里如果定义了 SqlSessionFactory、Mapper 扫描等
它们最终都归 Root 容器 管。


 */
