package org.example.bai5ss8.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String redirectToCreateForm() {
        return "redirect:/tours/create";
    }
}
