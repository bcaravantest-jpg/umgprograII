package com.bc.umg.microservicio.controller;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/demo")
public class DemoController {

	@GetMapping
    public Map<String, String> getMensaje() {
        return Map.of("mensaje", "Se utilizó el método GET");
    }

    @PostMapping
    public Map<String, String> postMensaje() {
        return Map.of("mensaje", "Se utilizó el método POST");
    }

    @PutMapping
    public Map<String, String> putMensaje() {
        return Map.of("mensaje", "Se utilizó el método PUT");
    }

    @DeleteMapping
    public Map<String, String> deleteMensaje() {
        return Map.of("mensaje", "Se utilizó el método DELETE");
    }
}
