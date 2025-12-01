package org.example.greeterservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

@RestController
@RequestMapping("/api/greet")
public class GreetController {
    private final WebClient timeServiceWebClient;

    public GreetController(WebClient timeServiceWebClient) {
        this.timeServiceWebClient = timeServiceWebClient;
    }

    @GetMapping
    public String greet(@RequestParam String name) {
        String time = timeServiceWebClient
                .get()
                .retrieve()
                .bodyToMono(String.class)
                .block(); // keep it simple & blocking
       
        String result = name + " " + time;
        System.out.println(result); // "console output"
        return result;
    }
}