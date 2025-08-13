package org.example.controller;

import org.example.model.Hello;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalTime;

@org.springframework.stereotype.Controller
public class Controller {

    @GetMapping("/hello")
    public String sayHello(@RequestParam(value = "name", required = false, defaultValue = "World") String name, Model model) {

        Hello greeting = new Hello();
        greeting.setMessage("Hello, " + name + "!");
        greeting.setTime(LocalTime.now());

        model.addAttribute("hello", greeting);
        return "home";
    }
}