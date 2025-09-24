package br.fiap.projeto_conversao_celsius.controller.service;

import org.springframework.stereotype.Service;

@Service
public class ConversorService {
    public double celsiusFahrenheit(double celsius) {
        return celsius * 9/5 + 32;
    }
}
