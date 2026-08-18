package com.bridgelabz.empcore.controller;

import com.bridgelabz.empcore.dto.GreetingResponseDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/greetings")
public class GreetingController {

    @GetMapping("/{name}")
    public ResponseEntity<GreetingResponseDTO> greet(
            @PathVariable String name) {

        GreetingResponseDTO response =
                new GreetingResponseDTO(
                        "Hello, " + name + "!"
                );

        return ResponseEntity.ok(response);
    }
}