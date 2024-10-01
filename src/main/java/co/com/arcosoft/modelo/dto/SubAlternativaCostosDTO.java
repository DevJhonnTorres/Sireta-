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
public class SubAlternativaCostosDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(SubAlternativaCostosDTO.class);
    private Date fechaCreacion;
    private Date fechaModificacion;
    private Long subAlternativaCostosId;
    private Long usuarioCreacion;
    private Long usuarioModificacion;
    private Double valorTotalCostos;
    private Long listaCostosId_ListaCostos;
    private Long subAlternativaStaId_SubAlternativaSta;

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

    public Long getSubAlternativaCostosId() {
        return subAlternativaCostosId;
    }

    public void setSubAlternativaCostosId(Long subAlternativaCostosId) {
        this.subAlternativaCostosId = subAlternativaCostosId;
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

    public Double getValorTotalCostos() {
        return valorTotalCostos;
    }

    public void setValorTotalCostos(Double valorTotalCostos) {
        this.valorTotalCostos = valorTotalCostos;
    }

    public Long getListaCostosId_ListaCostos() {
        return listaCostosId_ListaCostos;
    }

    public void setListaCostosId_ListaCostos(Long listaCostosId_ListaCostos) {
        this.listaCostosId_ListaCostos = listaCostosId_ListaCostos;
    }

    public Long getSubAlternativaStaId_SubAlternativaSta() {
        return subAlternativaStaId_SubAlternativaSta;
    }

    public void setSubAlternativaStaId_SubAlternativaSta(
        Long subAlternativaStaId_SubAlternativaSta) {
        this.subAlternativaStaId_SubAlternativaSta = subAlternativaStaId_SubAlternativaSta;
    }
}
