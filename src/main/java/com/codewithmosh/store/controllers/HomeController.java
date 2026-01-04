package com.codewithmosh.store.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller // a beam managed by Spring IoC container
public class HomeController {
    @RequestMapping("/") // maps HTTP requests to handler methods for the root of the application
    public String index(Model model) {
        model.addAttribute(  "name",  "Mosh");
        return "index";
    }

}