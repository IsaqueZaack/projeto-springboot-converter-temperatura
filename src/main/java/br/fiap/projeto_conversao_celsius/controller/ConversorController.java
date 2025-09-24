package br.fiap.projeto_conversao_celsius.controller;

import br.fiap.projeto_conversao_celsius.controller.service.ConversorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ConversorController {

    private final ConversorService service;

    public ConversorController(ConversorService service) {
        this.service = service;
    }

    @PostMapping("/converterCelsius")
    public String converterCelsius(@RequestParam double celsius, Model model) {
        double fahrenheit = service.celsiusFahrenheit(celsius);
        model.addAttribute("fahrenheit", fahrenheit);
        model.addAttribute("celsius", celsius);
        return "index";
    }
}
