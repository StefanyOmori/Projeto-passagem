package br.fiap.stefany558792.service;

import org.springframework.stereotype.Service;

@Service
public class PassagemService {
    public double calcular(String regiao, String tipo, String seguro){
        double passagem = 0;
        switch (regiao){
            case "norte":{
                if (tipo=="ida"){
                    passagem = 900;
                }else{
                    passagem = 1600;
                }
                return passagem;
            }
            case "nordeste":{
                if (tipo=="ida"){
                    passagem = 750;
                }else{
                    passagem = 1200;
                }
                return passagem;
            } 
            case "centro-oeste":{
                if (tipo=="ida"){
                    passagem = 650;
                }else{
                    passagem = 1000;
                }
                return passagem;
            }
            case "sul":{
                if (tipo=="ida"){
                    passagem = 550;
                }else{
                    passagem = 930;
                }
                return passagem;
            }
        }

        double resultado = passagem;

        return resultado;
    }

    public double calcularSeguro(double resultado, String seguro){
        double resultadoSeguro = 0;
        switch (seguro){
            case "sim" -> resultadoSeguro = 0.15*resultado;
            case "nao" -> resultadoSeguro = 0;
        }
        return resultadoSeguro;
    }

    public double calcularTotal(double resultadoSeguro, double resultado, String seguro){
        double resultadoTotal = 0;

        switch (seguro){
            case "sim" -> resultadoTotal = resultadoSeguro+resultado;
            case "nao" -> resultadoTotal = resultado;
        }
        return resultadoTotal;
    }
    
    
}
