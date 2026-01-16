package com.itheima.dao.impl;

import com.itheima.dao.BookDao;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

@Repository("bookDao")  //等价于在xml中配置<bean id="bookDao" class="com.xxx.BookDaoImpl"/>
public class BookDaoImpl implements BookDao {
    //@Value：注入简单类型（无需提供set方法）
    //@Value("hhhh")
    @Value("${name}")  //从配置文件中读取内容注入
    private String name;

    public void save() {
        System.out.println("book dao save ..." + name);
    }
}
