package com.axon;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Map;

@SpringBootApplication
@Controller
public class MainApplication {
    @GetMapping("/")
    public String index(Map<String, Object> model) {
        model.put("message", "Spring Boot Axon Framework get start");
        return "index";
    }

    @GetMapping("/hello")
    public String hello(Map<String, Object> model, String input) {
        try {
            if (input == null) {
                input = "N/A";
            }
            model.put("message", input);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return "index";
    }

    public static void main(String[] args) {
        SpringApplication.run(MainApplication.class, args);
    }
}
