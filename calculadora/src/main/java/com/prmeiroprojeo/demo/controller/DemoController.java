package com.prmeiroprojeo.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    @GetMapping("/")
    public String home() {
        return "Calculadora REST API - Use os endpoints disponíveis";
    }

    @GetMapping("/subtracao")
    public double subtracao(@RequestParam double num1, @RequestParam double num2) {
        return num1 - num2;
    }

    @GetMapping("/multiplicacao")
    public double multiplicacao(@RequestParam double num1, @RequestParam double num2) {
        return num1 * num2;
    }

    @GetMapping("/divisao")
    public String divisao(@RequestParam double num1, @RequestParam double num2) {
        if (num2 == 0) {
            return "Erro: Divisão por zero não é permitida";
        }
        return String.valueOf(num1 / num2);
    }

    @GetMapping("/raiz-quadrada")
    public double raizQuadrada(@RequestParam double num) {
        return Math.sqrt(num);
    }

    @GetMapping("/raiz-cubica")
    public double raizCubica(@RequestParam double num) {
        return Math.cbrt(num);
    }

    @GetMapping("/potencia")
    public double potencia(@RequestParam double base, @RequestParam double expoente) {
        return Math.pow(base, expoente);
    }

    @GetMapping("/decimal-para-binario")
    public String decimalParaBinario(@RequestParam int num) {
        return Integer.toBinaryString(num);
    }

    @GetMapping("/potencia-de-10")
    public double potenciaDe10(@RequestParam double expoente) {
        return Math.pow(10, expoente);
    }

    @GetMapping("/fatorial")
    public String fatorial(@RequestParam int num) {
        if (num < 0) {
            return "Erro: Fatorial de número negativo não é definido";
        }
        return String.valueOf(calcularFatorial(num));
    }

    @GetMapping("/pi")
    public double pi() {
        return Math.PI;
    }

    private long calcularFatorial(int n) {
        if (n == 0) return 1;
        long resultado = 1;
        for (int i = 1; i <= n; i++) {
            resultado *= i;
        }
        return resultado;
    }
}
