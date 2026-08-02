package com.estudiante.proyectoejemplo2.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "auditoria")
public class Auditoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_auditoria")
    private Integer idAuditoria;

    private String usuario;

    private String accion;

    @Column(name = "tabla_afectada")
    private String tablaAfectada;

    private String descripcion;

    private LocalDateTime fecha;

    public Auditoria() {}

    public Integer getIdAuditoria() {return idAuditoria;}
    public void setIdAuditoria(Integer idAuditoria) {this.idAuditoria = idAuditoria;}

    public String getUsuario() {return usuario;}
    public void setUsuario(String usuario) {this.usuario = usuario;}

   public String getAccion() {return accion;}
    public void setAccion(String accion) {this.accion = accion;}

    public String getTablaAfectada() {return tablaAfectada;}
    public void setTablaAfectada(String tablaAfectada) {this.tablaAfectada = tablaAfectada;}

    public String getDescripcion() {return descripcion;}
    public void setDescripcion(String descripcion) {this.descripcion = descripcion;}

    public LocalDateTime getFecha() {return fecha;}
    public void setFecha(LocalDateTime fecha) {this.fecha = fecha;}
}
