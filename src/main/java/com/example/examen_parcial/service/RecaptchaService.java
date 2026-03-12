package com.example.examen_parcial.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class RecaptchaService {

    @Value("${recaptcha.secret-key}")
    private String secretKey;

    public boolean validarCaptcha(String captchaResponse){

        String url = "https://www.google.com/recaptcha/api/siteverify"
                + "?secret=" + secretKey
                + "&response=" + captchaResponse;

        RestTemplate restTemplate = new RestTemplate();

        String respuesta = restTemplate.getForObject(url, String.class);

        return respuesta.contains("\"success\": true");
    }
}