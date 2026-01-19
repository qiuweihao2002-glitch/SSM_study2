package com.qiuweihao.controller;


import com.qiuweihao.domain.Book;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/books")
public class BookController {
    @PostMapping
    public String save(@RequestBody Book book){
        System.out.println("save..."+book);
        return "{'module':'book save'}";
    }


    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id){
        System.out.println("delete..."+id);
        return "{'module':'book delete'}";
    }


    @PutMapping
    public String update(@RequestBody Book book){
        System.out.println("update..."+book);
        return "{'module':'book update'}";
    }


    @GetMapping("/{id}")
    public String getById(@PathVariable Integer id){
        System.out.println("getById..."+id);
        return "{'module':'book select byId'}";
    }

    @GetMapping
    public String getAll(){
        System.out.println("book getAll...");
        return "{'module':'book getAll'}";
    }


}
