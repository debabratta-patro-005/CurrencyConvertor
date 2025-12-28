package com.currencyconvertor.currencyconvertor.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Controller
public class CurrencyController {

    private static final String API_URL =
            "https://api.frankfurter.app/latest?from=%s&to=%s";

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/convert")
    public String convert(
            @RequestParam String from,
            @RequestParam String to,
            @RequestParam double amount,
            Model model) {

        RestTemplate restTemplate = new RestTemplate();
        String url = String.format(API_URL, from, to);

        Map response = restTemplate.getForObject(url, Map.class);
        Map<String, Double> rates = (Map<String, Double>) response.get("rates");

        double rate = rates.get(to);
        double result = amount * rate;

        model.addAttribute("from", from);
        model.addAttribute("to", to);
        model.addAttribute("amount", amount);
        model.addAttribute("result", result);

        return "index";
    }
}

