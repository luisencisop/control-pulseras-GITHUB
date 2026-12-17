package com.controlpulseras;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "movimientos")
public class Movimiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate fecha;

    // En la base de datos (CK_movimientos_tipo): 'RECEPCION' o 'ENTREGA'
    @Column(name = "tipo", nullable = false, length = 10)
    private String tipo;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "establecimiento_id")
    private Establecimiento establecimiento;

    @Column(nullable = false)
    private int invitados;

    @Column(nullable = false)
    private int staff;

    @Column(length = 255)
    private String observacion;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @Column(name = "responsable_nombre")
    private String responsableNombre;

    public Movimiento() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public Establecimiento getEstablecimiento() { return establecimiento; }
    public void setEstablecimiento(Establecimiento establecimiento) { this.establecimiento = establecimiento; }
    public int getInvitados() { return invitados; }
    public void setInvitados(int invitados) { this.invitados = invitados; }
    public int getStaff() { return staff; }
    public void setStaff(int staff) { this.staff = staff; }
    public String getObservacion() { return observacion; }
    public void setObservacion(String observacion) { this.observacion = observacion; }
    public Usuario getUsuario() {
    return usuario;
}

    public void setUsuario(Usuario usuario) {
    this.usuario = usuario;
}

    public String getResponsableNombre() {
    return responsableNombre;
}

    public void setResponsableNombre(String responsableNombre) {
    this.responsableNombre = responsableNombre;
}
}