package org.example;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String hello() {
        return "Hello World! Deployed using Jenkins." +
                "this is a done at 24 dec 2026 , 11:06 pm";
    }
}