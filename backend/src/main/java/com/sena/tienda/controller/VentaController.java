package com.sena.tienda.controller;

import com.sena.tienda.model.Venta;
import com.sena.tienda.service.VentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

/**
 * CONTROLADOR REST: VentaController
 * BASE URL: http://localhost:8080/api/ventas
 */
@RestController
@RequestMapping("/api/ventas")
@CrossOrigin(origins = "http://localhost:4200")
public class VentaController {

    @Autowired
    private VentaService ventaService;

    /** GET /api/ventas — Lista todas las ventas */
    @GetMapping
    public ResponseEntity<List<Venta>> listar() {
        return ResponseEntity.ok(ventaService.listarTodasLasVentas());
    }

    /**
     * POST /api/ventas — Registra una venta
     *
     * Body JSON:
     * {
     *   "clienteId": 1,
     *   "codigoBicicleta": "BIC-001",
     *   "cantidad": 2
     * }
     */
    @PostMapping
    public ResponseEntity<?> registrar(@RequestBody Map<String, Object> body) {
        try {
            Long clienteId       = Long.valueOf(body.get("clienteId").toString());
            String codigoBici    = (String) body.get("codigoBicicleta");
            int cantidad         = Integer.parseInt(body.get("cantidad").toString());

            Venta venta = ventaService.registrarVenta(clienteId, codigoBici, cantidad);
            return ResponseEntity.status(HttpStatus.CREATED).body(venta);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    /** GET /api/ventas/cliente/{clienteId} — Ventas de un cliente */
    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<Venta>> ventasPorCliente(@PathVariable Long clienteId) {
        return ResponseEntity.ok(ventaService.buscarVentasPorCliente(clienteId));
    }
}