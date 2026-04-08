package com.minku.spring_boot_app1;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController()
public class HelloController {
    @RequestMapping("/hello")
    public String greet(){
        return "Hello";
    }
}
