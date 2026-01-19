package com.qiuweihao.config;

import com.qiuweihao.controller.Interceptor.ProjectInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurationSupport;


@Configuration
public class SpringMvcSupport extends WebMvcConfigurationSupport {

    @Autowired
    private ProjectInterceptor projectInterceptor;

    /**
     * 添加拦截器
      * 这段代码是 Spring MVC 拦截器配置 的标准语法，具体说明如下：
     *       addInterceptors() 方法重写自 WebMvcConfigurationSupport 基类
     *      registry.addInterceptor() - 注册拦截器实例
     *      .addPathPatterns() - 配置拦截路径模式
     * @param registry
     */
    @Override
    protected void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(projectInterceptor).addPathPatterns("/books","/books/*");
    }

    /**
     *
     * 这段代码是 Spring MVC 静态资源处理配置 的标准语法，具体说明如下：
     * addResourceHandlers() 方法重写自 WebMvcConfigurationSupport 基类
     * registry.addResourceHandler() - 配置资源访问路径映射:："/pages/**" - 匹配所有以 /pages/ 开头的请求
     * .addResourceLocations() - 指定实际资源存储位置:"/pages/" - 指向项目中的 pages 目录
     * @param registry
     */
    @Override
    protected void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/pages/**").addResourceLocations("/pages/");
    }
}
