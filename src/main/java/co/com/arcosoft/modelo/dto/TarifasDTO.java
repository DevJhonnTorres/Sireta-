package co.com.arcosoft.modelo.dto;

import co.com.arcosoft.modelo.AlternativaSta;

import java.io.Serializable;
import java.util.Date;

public class TarifasDTO implements Serializable {
    private Integer idTarifa;
    private String nombreRecurso;
    private String descripcion;
    private Date fechaIngreso;
    private String usuarioIngreso;
    private Double cantidad;
    private Double valorUnitario;
    private String tipoTecnologia;
    private AlternativaSta alternativaStaId;

    public TarifasDTO() {
    }

    public TarifasDTO(Integer idTarifa, String nombreRecurso, String descripcion, Date fechaIngreso, String usuarioIngreso, Double cantidad, Double valorUnitario, String tipoTecnologia, AlternativaSta proyectoId) {
        this.idTarifa = idTarifa;
        this.nombreRecurso = nombreRecurso;
        this.descripcion = descripcion;
        this.fechaIngreso = fechaIngreso;
        this.usuarioIngreso = usuarioIngreso;
        this.cantidad = cantidad;
        this.valorUnitario = valorUnitario;
        this.tipoTecnologia = tipoTecnologia;
        this.alternativaStaId = proyectoId;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getIdTarifa() {
        return idTarifa;
    }

    public void setIdTarifa(Integer idTarifa) {
        this.idTarifa = idTarifa;
    }

    public String getNombreRecurso() {
        return nombreRecurso;
    }

    public void setNombreRecurso(String nombreRecurso) {
        this.nombreRecurso = nombreRecurso;
    }

    public Date getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(Date fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public String getUsuarioIngreso() {
        return usuarioIngreso;
    }

    public void setUsuarioIngreso(String usuarioIngreso) {
        this.usuarioIngreso = usuarioIngreso;
    }

    public Double getCantidad() {
        return cantidad;
    }

    public void setCantidad(Double cantidad) {
        this.cantidad = cantidad;
    }

    public Double getValorUnitario() {
        return valorUnitario;
    }

    public void setValorUnitario(Double valorUnitario) {
        this.valorUnitario = valorUnitario;
    }

    public String getTipoTecnologia() {
        return tipoTecnologia;
    }

    public void setTipoTecnologia(String tipoTecnologia) {
        this.tipoTecnologia = tipoTecnologia;
    }

    public AlternativaSta getAlternativaStaId() {
        return alternativaStaId;
    }

    public void setAlternativaStaId(AlternativaSta proyectoId) {
        this.alternativaStaId = proyectoId;
    }


}
