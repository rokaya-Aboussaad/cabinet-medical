package com.cabinet.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/** Page d'accueil avec le menu principal */
@Controller
public class HomeController {

    @GetMapping("/")
    public String accueil() {
        return "index";
    }
}
