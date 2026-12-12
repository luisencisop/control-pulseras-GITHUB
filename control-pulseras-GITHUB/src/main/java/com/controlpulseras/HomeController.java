package com.controlpulseras;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/** Muestra templates/index.html en http://localhost:8080/ (necesita spring-boot-starter-thymeleaf). */
@Controller
public class HomeController {

    @GetMapping("/")
    public String index() {
        return "index";
    }
}
