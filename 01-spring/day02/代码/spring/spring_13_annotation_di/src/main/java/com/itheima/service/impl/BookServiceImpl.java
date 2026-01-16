package com.itheima.service.impl;

import com.itheima.dao.BookDao;
import com.itheima.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class BookServiceImpl implements BookService {
    //@Autowired：注入引用类型，自动装配模式，默认按类型装配，这就会导致当一个接口类有多个实现类的时候，就会不知道注入哪个类
    @Autowired
    //@Qualifier：自动装配bean时按bean名称装配（必须搭配@Autowired一起使用）
    @Qualifier("bookDao")//当你有的bookDao有多个实现类时，使用@Qualifier指定装配的bean名称
    private BookDao bookDao;

    public void save() {
        System.out.println("book service save ...");
        bookDao.save();
    }
}
