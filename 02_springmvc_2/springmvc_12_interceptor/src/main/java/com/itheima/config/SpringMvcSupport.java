package com.itheima.config;

import com.itheima.controller.interceptor.ProjectInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurationSupport;

@Configuration
public class SpringMvcSupport extends WebMvcConfigurationSupport {
    @Autowired
    private ProjectInterceptor projectInterceptor;

    @Override
    protected void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/pages/**").addResourceLocations("/pages/");
    }

    /*
    前面你创建的ProjectInterceptor这一步只是把拦截器对象交给 Spring 容器管理，它还不知道你想让它拦哪些请求。
    要让拦截器真正参与请求链路，必须在 MVC 配置里做注册：并且告诉拦截器具体拦截哪些请求
     */
    @Override
    protected void addInterceptors(InterceptorRegistry registry) {
        //配置拦截器
        registry.addInterceptor(projectInterceptor).addPathPatterns("/books","/books/*");
        registry.addInterceptor(projectInterceptor2).addPathPatterns("/books","/books/*");
    }
}




/*
1) getServletMappings() { return new String[]{"/"}; }

✅ 你的理解基本对：

这会把 DispatcherServlet 映射到 /。

在 Servlet 规范里，/ 这种 mapping 通常意味着：除了更具体的 servlet 映射以外，所有请求都会进 DispatcherServlet。

所以你可以把它理解成：大多数请求都会先到 DispatcherServlet，再由它决定接下来走 Controller/静态资源/异常处理等。






2) addResourceHandlers("/pages/**" -> "/pages/") 是“放行前端请求”吗？

⚠️ 更准确的说法是：

它告诉 Spring MVC：当请求路径匹配 /pages/** 时，用静态资源处理器去资源目录 /pages/ 找文件并返回，而不是去找 Controller 方法。

所以流程是：

请求 /pages/index.html 仍然会进 DispatcherServlet（因为你映射了 /）

但 DispatcherServlet 里会先做 handler 映射：
HandlerMapping 会匹配到一个“静态资源 handler”（不是你的 Controller）

然后由 Spring 的资源处理组件把文件读出来写回 response

所以这不是“放行/跳过 DispatcherServlet”，而是“在 DispatcherServlet 内部把它判定为静态资源并正确处理”。

如果你不配这个（尤其在你继承了 WebMvcConfigurationSupport 的情况下），就可能出现：
/pages/** 找不到对应 Controller → 404。




3) addInterceptor(projectInterceptor).addPathPatterns("/books","/books/*")

✅ 是的：它表示只对匹配这些路径的请求把你的 ProjectInterceptor 加进执行链。

请求 /books → 会执行 preHandle -> Controller -> postHandle -> afterCompletion

请求 /books/1（一层）→ 同上

请求 /books/1/author（两层）→ 不会被 "/books/*" 匹配到（因为 * 只匹配一段）

如果你想拦截所有 books 下的层级，常用是：

.addPathPatterns("/books/**")
 */