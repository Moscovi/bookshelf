package com.moscovi.bookshelf;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello, Java!";
    }

    @GetMapping("/hello")
    public String sayGoodbye() {
        return "See ya!";
    }
}