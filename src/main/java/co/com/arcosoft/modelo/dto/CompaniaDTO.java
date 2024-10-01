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
public class CompaniaDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(CompaniaDTO.class);
    private Long ciudadId;
    private String codigo;
    private Long companiaId;
    private String direccion;
    private String email;
    private String estado;
    private String estadoKml;
    private Date fechaCreacion;
    private Date fechaModificacion;
    private Date horarioInicioAtencion;
    private String infoAdicional;
    private String infoAdicional2;
    private Double latitud;
    private Double longitud;
    private String nombre;
    private String pbx;
    private Double precision1;
    private String rut;
    private String telefono;
    private Long umEstandarArea;
    private Long umEstandarPlanta;
    private Long umEstandarUnidad;
    private String urlKml;

    public Long getCiudadId() {
        return ciudadId;
    }

    public void setCiudadId(Long ciudadId) {
        this.ciudadId = ciudadId;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Long getCompaniaId() {
        return companiaId;
    }

    public void setCompaniaId(Long companiaId) {
        this.companiaId = companiaId;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getEstadoKml() {
        return estadoKml;
    }

    public void setEstadoKml(String estadoKml) {
        this.estadoKml = estadoKml;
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

    public Date getHorarioInicioAtencion() {
        return horarioInicioAtencion;
    }

    public void setHorarioInicioAtencion(Date horarioInicioAtencion) {
        this.horarioInicioAtencion = horarioInicioAtencion;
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

    public Double getLatitud() {
        return latitud;
    }

    public void setLatitud(Double latitud) {
        this.latitud = latitud;
    }

    public Double getLongitud() {
        return longitud;
    }

    public void setLongitud(Double longitud) {
        this.longitud = longitud;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPbx() {
        return pbx;
    }

    public void setPbx(String pbx) {
        this.pbx = pbx;
    }

    public Double getPrecision1() {
        return precision1;
    }

    public void setPrecision1(Double precision1) {
        this.precision1 = precision1;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public Long getUmEstandarArea() {
        return umEstandarArea;
    }

    public void setUmEstandarArea(Long umEstandarArea) {
        this.umEstandarArea = umEstandarArea;
    }

    public Long getUmEstandarPlanta() {
        return umEstandarPlanta;
    }

    public void setUmEstandarPlanta(Long umEstandarPlanta) {
        this.umEstandarPlanta = umEstandarPlanta;
    }

    public Long getUmEstandarUnidad() {
        return umEstandarUnidad;
    }

    public void setUmEstandarUnidad(Long umEstandarUnidad) {
        this.umEstandarUnidad = umEstandarUnidad;
    }

    public String getUrlKml() {
        return urlKml;
    }

    public void setUrlKml(String urlKml) {
        this.urlKml = urlKml;
    }
}
