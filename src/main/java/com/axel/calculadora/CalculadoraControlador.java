package com.axel.calculadora;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CalculadoraControlador {

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/elegir")
    public String elegirOperacion(@RequestParam("operacion") String operacion, Model model){

        model.addAttribute("operacion", operacion);
        String simbolo;
            if (operacion.equals("suma")) {
                simbolo = "+";
            } else {
                simbolo = "-";
            }
        model.addAttribute("sim", simbolo);
        return "index";
    }

    @PostMapping("/operacion")
    public String calcular(@RequestParam("num1") double a,
        @RequestParam("num2") double b, @RequestParam("operacion") String operacion, Model model){

            Calculadora o = new Calculadora();
            double resultado = 0;
            String simbolo = "";

            if (operacion.equals("suma")) {
                resultado = o.suma(a, b);
                simbolo = "+";
            }

            else if (operacion.equals("resta")) {
                resultado = o.resta(a, b);
                simbolo = "-";
            }

            model.addAttribute("res", resultado);
            model.addAttribute("sim", simbolo);
            model.addAttribute("operacion", operacion);
            model.addAttribute("n1", a);
            model.addAttribute("n2", b);
            
            String mensaje = "Tu " + operacion + " es igual a: ";
            model.addAttribute("msj", mensaje);

        return "index";    
        }

}
