package com.example.figuras.controller;

import com.example.figuras.model.Figura;
import com.example.figuras.service.FiguraFactory;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/figura")
public class FiguraController {

    /**
     * Endpoint para crear una figura dinámicamente.
     * Ejemplo: POST /figura/crear?nombre=Circulo
     */
    @PostMapping("/crear")
    public String crearFigura(@RequestParam String nombre, @RequestBody Map<String, Object> parametros) {
        try {
            Figura figura = FiguraFactory.crearFigura(nombre, parametros);
            return String.format(
                    "✅ Figura creada: %s%nÁrea: %.2f%nPerímetro: %.2f",
                    nombre,
                    figura.calcularArea(),
                    figura.calcularPerimetro()
            );
        } catch (Exception e) {
            return "❌ Error: " + e.getMessage();
        }
    }
}
