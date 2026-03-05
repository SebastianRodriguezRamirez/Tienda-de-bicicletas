package com.sena.tienda.repository;

import com.sena.tienda.model.Inventario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

/**
 * REPOSITORIO: InventarioRepository
 * PK es Long (id_inventario)
 */
@Repository
public interface InventarioRepository extends JpaRepository<Inventario, Long> {

    // Busca el inventario por el id_bicicleta de la entidad anidada
    Optional<Inventario> findByBicicletaIdBicicleta(Long idBicicleta);
}