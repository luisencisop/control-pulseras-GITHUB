package com.controlpulseras;

import java.util.List;

/**
 * Formatos JSON que usa la página (index.html). Los nombres de los campos
 * coinciden con los que lee el JavaScript, así que no los cambies.
 */
public final class Dto {

    private Dto() {
    }

    // ---- Respuesta ----
    public record Est(Integer id, String name, String category) {
    }

    // staff e invitados van en negativo para las entregas (así los lee la página)
    public record Mov(Long id, String date, String type, String establishment, String category,
                  int staff, int invitados, String observation, String responsibleName) {
}

    public record Estado(int staff, int invitados, List<Est> establishments, List<Mov> movements) {
    }

    // ---- Peticiones ----
    public record EstablecimientoReq(String name, String category) {
    }

    public record EntregaReq(String date, String establishment, Integer staff, Integer invitados, String observation) {
    }

    public record RecepcionReq(String date, Integer staff, Integer invitados, String observation) {
    }
}
