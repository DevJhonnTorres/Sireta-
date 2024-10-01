package co.com.arcosoft.modelo.dto;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.Serializable;

import java.sql.*;

import java.util.Date;


/**
*
* @author Zathura Code Generator http://code.google.com/p/zathura
* www.zathuracode.org
*
*/
public class SubCriterioSeleccionDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(SubCriterioSeleccionDTO.class);
    private String campoAfectado;
    private String color;
    private Long compania;
    private String estado;
    private Date fechaCreacion;
    private Date fechaModificacion;
    private String infoAdicional;
    private String infoAdicional2;
    private Double largoMadAprov;
    private String nombre;
    private String observacion;
    private Double peso;
    private Long secuencia;
    private Long subCriterioSeleccionId;
    private Double unidadReal;
    private Long usuarioCreacion;
    private Long usuarioModificacion;
    private Double valor;
    private Long criterioSeleccionId_CriterioSeleccion;

    public String getCampoAfectado() {
        return campoAfectado;
    }

    public void setCampoAfectado(String campoAfectado) {
        this.campoAfectado = campoAfectado;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Long getCompania() {
        return compania;
    }

    public void setCompania(Long compania) {
        this.compania = compania;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public Date getFechaModificacion() {
        return fechaModificacion;
    }

    public void setFechaModificacion(Date fechaModificacion) {
        this.fechaModificacion = fechaModificacion;
    }

    public String getInfoAdicional() {
        return infoAdicional;
    }

    public void setInfoAdicional(String infoAdicional) {
        this.infoAdicional = infoAdicional;
    }

    public String getInfoAdicional2() {
        return infoAdicional2;
    }

    public void setInfoAdicional2(String infoAdicional2) {
        this.infoAdicional2 = infoAdicional2;
    }

    public Double getLargoMadAprov() {
        return largoMadAprov;
    }

    public void setLargoMadAprov(Double largoMadAprov) {
        this.largoMadAprov = largoMadAprov;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

    public Long getSecuencia() {
        return secuencia;
    }

    public void setSecuencia(Long secuencia) {
        this.secuencia = secuencia;
    }

    public Long getSubCriterioSeleccionId() {
        return subCriterioSeleccionId;
    }

    public void setSubCriterioSeleccionId(Long subCriterioSeleccionId) {
        this.subCriterioSeleccionId = subCriterioSeleccionId;
    }

    public Double getUnidadReal() {
        return unidadReal;
    }

    public void setUnidadReal(Double unidadReal) {
        this.unidadReal = unidadReal;
    }

    public Long getUsuarioCreacion() {
        return usuarioCreacion;
    }

    public void setUsuarioCreacion(Long usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }

    public Long getUsuarioModificacion() {
        return usuarioModificacion;
    }

    public void setUsuarioModificacion(Long usuarioModificacion) {
        this.usuarioModificacion = usuarioModificacion;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public Long getCriterioSeleccionId_CriterioSeleccion() {
        return criterioSeleccionId_CriterioSeleccion;
    }

    public void setCriterioSeleccionId_CriterioSeleccion(
        Long criterioSeleccionId_CriterioSeleccion) {
        this.criterioSeleccionId_CriterioSeleccion = criterioSeleccionId_CriterioSeleccion;
    }
}
