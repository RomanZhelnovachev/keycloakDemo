
package com.example.keycloakdemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class DemoController {

    @GetMapping("/admin")
    public String adminEndpoint() {
        System.out.println("Вызван эндпоинт админа");
        return "Привет от админа";
    }

    @GetMapping("/moder")
    public String moderEndpoint() {
        System.out.println("Вызван эндпоинт модератора");
        return "Привет от модератора";
    }

    @GetMapping("/user")
    public String userEndpoint() {
        System.out.println("Вызван эндпоинт пользователя");
        return "Привет от пользователя";
    }
}
