package com.sena.tienda.repository;

import com.sena.tienda.model.Bicicleta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

/**
 * REPOSITORIO: BicicletaRepository
 * PK de Bicicleta es Long (id_bicicleta)
 */
@Repository
public interface BicicletaRepository extends JpaRepository<Bicicleta, Long> {

    // Busca por el campo "codigo" de la entidad Bicicleta
    Optional<Bicicleta> findByCodigo(String codigo);

    boolean existsByCodigo(String codigo);
}