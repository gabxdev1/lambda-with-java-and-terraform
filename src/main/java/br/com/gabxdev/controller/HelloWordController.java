package br.com.gabxdev.controller;

import org.springframework.stereotype.Controller;

@Controller
public class HelloWordController {
    public String index() {
        return "Hello World!";
    }
}
