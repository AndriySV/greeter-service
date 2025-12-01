package org.example.greeterservice;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api/greet")
public class GreetController {

    private final RestTemplate restTemplate;
    private final String timeServiceUrl;

    public GreetController(RestTemplate restTemplate,
                           @Value("${time.service.url}") String timeServiceUrl) {
        this.restTemplate = restTemplate;
        this.timeServiceUrl = timeServiceUrl;
    }

    @GetMapping
    public String greet(@RequestParam String name) {
        String time = restTemplate.getForObject(timeServiceUrl, String.class);
        String result = name + " " + time;
        System.out.println(result); // "console output"
        return result;
    }
}