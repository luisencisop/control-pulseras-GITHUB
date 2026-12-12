package com.controlpulseras;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovimientoRepository extends JpaRepository<Movimiento, Long> {

    // Del más reciente al más antiguo (orden en que se registraron)
    List<Movimiento> findAllByOrderByIdDesc();
}
