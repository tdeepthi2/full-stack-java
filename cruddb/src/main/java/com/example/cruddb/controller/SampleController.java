package com.example.cruddb.controller;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SampleController {
    @GetMapping("/hello")
    public String hello() {
        return "Hey all..,how are you!";
    }

    @GetMapping("/auth/clg")
    public String mcet(){
        return "MCET";
    }

    @GetMapping("/schl")
    public String schl(){
        return "SCHOOL";
    }

    @GetMapping("/it/dev")
    public String it(){
        return "IT DEPARTMENT";
    }

    @GetMapping("/csrf")
    public CsrfToken csrf(CsrfToken token){
        return token;
    }

}