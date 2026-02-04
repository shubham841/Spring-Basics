package com.spring.springboot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Car {

    @Autowired         //field injection
    private Dog dog;  //dependency injection

    @GetMapping("/ok")
    public String ok(){
        return dog.fun();
    }
}
