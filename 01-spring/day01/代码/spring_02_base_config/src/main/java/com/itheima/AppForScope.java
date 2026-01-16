package com.itheima;

import com.itheima.dao.BookDao;
import com.itheima.service.BookService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AppForScope {
    public static void main(String[] args) {

        ApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml");

        BookDao bookDao1 = (BookDao) ctx.getBean("bookDao");
        BookDao bookDao2 = (BookDao) ctx.getBean("bookDao");
        System.out.println(bookDao1);
        System.out.println(bookDao2);
        // 验证bean的作用域(scope)
        // 如果输出的两个对象地址相同，说明是单例(singleton)作用域
        // 如果输出的两个对象地址不同，说明是原型(prototype)作用域
        System.out.println("bookDao1 == bookDao2: " + (bookDao1 == bookDao2));

    }
}
