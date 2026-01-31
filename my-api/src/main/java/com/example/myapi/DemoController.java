package com.example.myapi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController // Mówi Springowi, że ta klasa obsługuje endpointy HTTP
public class DemoController {

    // Endpoint 1: Prosty tekst
    @GetMapping("/hello")
    public String sayHello() {
        return "Cześć! To jest mój pierwszy endpoint.";
    }

    // Endpoint 2: Zwracanie danych w formacie JSON z parametrem
    @GetMapping("/status")
    public Map<String, String> getStatus(@RequestParam(defaultValue = "Działa") String info) {
        Map<String, String> response = new HashMap<>();
        response.put("app_name", "Moja Aplikacja");
        response.put("status", info);
        response.put("version", "1.0");
        return response;
    }

    // Endpoint 3: Obsługa metody POST dla /status
    @PostMapping("/status")
    public Map<String, String> updateStatus(@RequestBody Map<String, String> body) {
        Map<String, String> response = new HashMap<>(body);
        response.put("message", "Dane odebrane pomyślnie metodą POST");
        return response;
    }
}