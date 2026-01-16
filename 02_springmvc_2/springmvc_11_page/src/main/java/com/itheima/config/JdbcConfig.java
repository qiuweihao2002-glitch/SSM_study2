package com.itheima.config;

import com.alibaba.druid.pool.DruidDataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;

public class JdbcConfig {
    @Value("${jdbc.driver}")
    private String driver;
    @Value("${jdbc.url}")
    private String url;
    @Value("${jdbc.username}")
    private String username;
    @Value("${jdbc.password}")
    private String password;

    @Bean
    public DataSource dataSource(){
        DruidDataSource dataSource = new DruidDataSource();
        dataSource.setDriverClassName(driver);
        dataSource.setUrl(url);
        dataSource.setUsername(username);
        dataSource.setPassword(password);
        return dataSource;
    }

    @Bean
    public PlatformTransactionManager transactionManager(DataSource dataSource){
        DataSourceTransactionManager ds = new DataSourceTransactionManager();
        ds.setDataSource(dataSource);
        return ds;
    }
}



//@Configuration和@Bean是一起的，这样这个jdbc类的方法的对象会被容器管理，
// 但是我这里只想让Spring容器管理它，所以我不写@Configuration而是在Spring类中添加@Import，点名引用他，
// 这样才不会被SpringMvc容器@ComponentScan({"com.itheima.controller","com.itheima.config"})扫描时管理到它。
//@ComponentScan会把@Component/@Controller/@Service/@Repository/@Configuration 等类的对象都管理起来
//@ComponentScan 会把被扫描到的组件类注册为 Bean（并创建它们），并且如果扫描到的是 @Configuration 配置类，还会进一步解析它里面的 @Bean 方法来注册更多 Bean。
//@Import 是把其他配置类导入到当前容器中，这样当前容器就会管理导入的配置类中的 Bean。(这样SpringMvc容器@ComponentScan({"com.itheima.controller","com.itheima.config"})就扫描不到它了，
// 但Spring容器扫描到了)