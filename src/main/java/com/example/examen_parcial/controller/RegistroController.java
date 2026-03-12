package com.example.examen_parcial.controller;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.examen_parcial.dto.RegistroRequest;
import com.example.examen_parcial.service.RegistroService;
import com.example.examen_parcial.service.RecaptchaService;

@Controller
public class RegistroController {

    private final RegistroService registroService;
    private final RecaptchaService recaptchaService;

    @Value("${recaptcha.site-key}")
    private String siteKey;

    public RegistroController(RegistroService registroService,
                            RecaptchaService recaptchaService) {
        this.registroService = registroService;
        this.recaptchaService = recaptchaService;
    }

    @GetMapping("/registro")
    public String mostrarFormulario(Model model){

        model.addAttribute("registroRequest", new RegistroRequest());

        // enviar clave del captcha al html
        model.addAttribute("siteKey", siteKey);

        return "registro";
    }

    @PostMapping("/registro")
    public String registrar(@Valid @ModelAttribute RegistroRequest request,
                            @RequestParam("g-recaptcha-response") String captchaResponse,
                            Model model){

        // validar captcha
        if(!recaptchaService.validarCaptcha(captchaResponse)){
            model.addAttribute("errorCaptcha","Debe verificar el captcha");
            model.addAttribute("siteKey", siteKey);
            return "registro";
        }

        String resultado = registroService.registrarTrabajador(request);

        model.addAttribute("mensaje", resultado);
        model.addAttribute("siteKey", siteKey);

        return "registro";
    }

}