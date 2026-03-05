package com.sena.tienda.controller;

import com.sena.tienda.model.Bicicleta;
import com.sena.tienda.service.BicicletaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

/**
 * CONTROLADOR REST: BicicletaController
 * BASE URL: http://localhost:8080/api/bicicletas
 */
@RestController
@RequestMapping("/api/bicicletas")
@CrossOrigin(origins = "http://localhost:4200")
public class BicicletaController {

    @Autowired
    private BicicletaService bicicletaService;

    /** GET /api/bicicletas — Lista todas */
    @GetMapping
    public ResponseEntity<List<Bicicleta>> listar() {
        return ResponseEntity.ok(bicicletaService.listarBicicletas());
    }

    /** GET /api/bicicletas/{codigo} — Busca por código */
    @GetMapping("/{codigo}")
    public ResponseEntity<?> buscarPorCodigo(@PathVariable String codigo) {
        Optional<Bicicleta> opt = bicicletaService.buscarPorCodigo(codigo);
        if (!opt.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Bicicleta '" + codigo + "' no encontrada.");
        }
        return ResponseEntity.ok(opt.get());
    }

    /**
     * POST /api/bicicletas?stock=N — Registra nueva bicicleta
     *
     * Body JSON:
     * {
     *   "codigo": "BIC-001",
     *   "marca": "Trek",
     *   "modelo": "Marlin 5",
     *   "tipo": "MTB",
     *   "precio": 1500000
     * }
     */
    @PostMapping
    public ResponseEntity<?> registrar(
            @RequestBody Bicicleta bicicleta,
            @RequestParam(defaultValue = "0") int stock) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(bicicletaService.registrarBicicleta(bicicleta, stock));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    /** GET /api/bicicletas/{codigo}/stock — Consulta stock */
    @GetMapping("/{codigo}/stock")
    public ResponseEntity<?> stock(@PathVariable String codigo) {
        try {
            int s = bicicletaService.consultarStock(codigo);
            return ResponseEntity.ok("{\"codigo\":\"" + codigo + "\",\"stock\":" + s + "}");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}