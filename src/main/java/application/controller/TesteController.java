package application.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/teste")
public class TesteController {
    @GetMapping
    public String saudacao() {
        return "Olá Mundo!!!";
    }
}