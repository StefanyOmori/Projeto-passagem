package br.fiap.stefany558792.controller;

import br.fiap.stefany558792.service.PassagemService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PassagemController {
    private PassagemService service;

    public PassagemController(PassagemService service) {
        this.service = service;
    }

    @PostMapping("/calcular")
    public String calcular(@RequestParam String passageiro, @RequestParam String regiao, @RequestParam String tipo, @RequestParam String seguro, Model model){
        String erro = "";
        double resultado = 0;
        try {
            resultado = service.calcular(regiao,tipo,seguro);
        }catch (Exception e){
            erro = e.getMessage();
        }
        double resultadoSeguro = 0;
        try {
            resultadoSeguro = service.calcularSeguro(resultado,seguro);
        }catch (Exception e){
            erro = e.getMessage();
        }
        double resultadoTotal = 0;
        try {
            resultadoTotal = service.calcularTotal(resultadoSeguro,resultado,seguro);
        }catch (Exception e){
            erro = e.getMessage();
        }
        model.addAttribute("passageiro", passageiro);
        model.addAttribute("regiao", regiao);
        model.addAttribute("tipo", tipo);
        model.addAttribute("seguro", seguro);
        model.addAttribute("erro", erro);
        model.addAttribute("resultado", resultado);
        model.addAttribute("resultadoSeguro", resultadoSeguro);
        model.addAttribute("resultadoTotal", resultadoTotal);
        return "index";
    }
}
