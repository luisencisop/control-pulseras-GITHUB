package com.controlpulseras;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstablecimientoRepository extends JpaRepository<Establecimiento, Integer> {

    List<Establecimiento> findAllByOrderByNombreAsc();

    Optional<Establecimiento> findByNombreIgnoreCase(String nombre);
}
