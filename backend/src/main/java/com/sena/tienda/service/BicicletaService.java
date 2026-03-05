package com.sena.tienda.service;

import com.sena.tienda.model.Bicicleta;
import com.sena.tienda.model.Inventario;
import com.sena.tienda.repository.BicicletaRepository;
import com.sena.tienda.repository.InventarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

/**
 * SERVICIO: BicicletaService
 */
@Service
public class BicicletaService {

    @Autowired
    private BicicletaRepository bicicletaRepository;

    @Autowired
    private InventarioRepository inventarioRepository;

    /**
     * Registra una bicicleta y crea su registro de Inventario.
     */
    @Transactional
    public Bicicleta registrarBicicleta(Bicicleta bicicleta, int cantidadInicial) {

        if (bicicletaRepository.existsByCodigo(bicicleta.getCodigo())) {
            throw new RuntimeException(
                    "ERROR: Ya existe una bicicleta con el código '" + bicicleta.getCodigo() + "'.");
        }

        Bicicleta guardada = bicicletaRepository.save(bicicleta);

        // Crear automáticamente el Inventario con stock inicial
        Inventario inventario = new Inventario(guardada, cantidadInicial);
        inventarioRepository.save(inventario);

        System.out.println("✅ Bicicleta registrada: " + guardada.getCodigo()
                + " | Stock inicial: " + cantidadInicial);

        return guardada;
    }

    public List<Bicicleta> listarBicicletas() {
        return bicicletaRepository.findAll();
    }

    public Optional<Bicicleta> buscarPorCodigo(String codigo) {
        return bicicletaRepository.findByCodigo(codigo);
    }

    public int consultarStock(String codigoBicicleta) {
        Bicicleta b = bicicletaRepository.findByCodigo(codigoBicicleta)
                .orElseThrow(() -> new RuntimeException("Bicicleta '" + codigoBicicleta + "' no encontrada."));

        return inventarioRepository
                .findByBicicletaIdBicicleta(b.getIdBicicleta())
                .map(Inventario::getCantidadDisponible)
                .orElse(0);
    }
}