package com.qiuweihao.config;

import org.springframework.web.filter.CharacterEncodingFilter;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

import javax.servlet.Filter;

/*Web 容器启动入口：该类继承了 AbstractAnnotationConfigDispatcherServletInitializer
容器自动发现：Servlet 3.0+ 规范中，Web 容器会自动查找实现了 ServletContainerInitializer 接口的类
Spring 实现：AbstractAnnotationConfigDispatcherServletInitializer 是 Spring 提供的标准初始化器
启动流程
容器启动触发：当 Web 应用部署到 Tomcat 等容器时，容器会自动加载符合规范的初始化器
配置类注册：通过 getServletConfigClasses() 方法返回的 SpringMvcConfig.class 被注册到 DispatcherServlet 中
过滤器注册：getServletFilters() 方法返回的过滤器数组会被自动注册到应用中
关键机制
无需组件扫描：该类是通过 Servlet 容器的 SPI（Service Provider Interface）机制被发现，而不是通过 Spring 的组件扫描
继承关系作用：AbstractAnnotationConfigDispatcherServletInitializer 已经实现了必要的接口，使该类能够被容器识别
自动配置：Spring Framework 内部通过 SpringServletContainerInitializer 来驱动此类的执行

*/

public class ServletContainerInitConfig extends AbstractAnnotationConfigDispatcherServletInitializer {
    @Override
    protected Class<?>[] getRootConfigClasses() {
        return new Class[0];
    }



    @Override
    protected Class<?>[] getServletConfigClasses() {
        return new Class[]{SpringMvcConfig.class};
    }

    @Override
    protected String[] getServletMappings() {
        return new String[]{"/"};
    }
    @Override
    protected Filter[] getServletFilters() {
        CharacterEncodingFilter filter = new CharacterEncodingFilter();
        filter.setEncoding("UTF-8");
        return new Filter[]{filter};
    }
}
