package com.university.backend.courseCecuriry;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test-security")
public class TestController {

    @GetMapping("/public/home")
    public String getPublic(){
        return "Welcome to the public home page! Anyone can see this.";
    }


    @GetMapping("/prive/home")
    public String getPrive(){
        return "Welcome to the secret dashboard! Only admins allowed.";
    }
}
