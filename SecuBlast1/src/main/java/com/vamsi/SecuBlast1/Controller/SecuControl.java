package com.vamsi.SecuBlast1.Controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SecuControl {

    @GetMapping("/user/home")
    public String userHome() {
        System.out.print("from user");
        return "Welcome, USER!";
    }

    @GetMapping("/admin/home")
    public String adminHome() {
        System.out.print("from user2");
        return "Welcome, ADMIN!";
    }

    @GetMapping("/common")
    public String common() {
        return "This is accessible to all authenticated users!";
    }

    @GetMapping("/public")
    public String free(){
        return  "im free bird";
    }
}
