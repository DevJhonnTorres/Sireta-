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
public class SubAlternativaBeneficiosDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(SubAlternativaBeneficiosDTO.class);
    private Date fechaCreacion;
    private Date fechaModificacion;
    private Long subAlternativaBeneficiosId;
    private Long usuarioCreacion;
    private Long usuarioModificacion;
    private Double valorTotaBeneficios;
    private Long listaBeneficiosId_ListaBeneficios;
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

    public Long getSubAlternativaBeneficiosId() {
        return subAlternativaBeneficiosId;
    }

    public void setSubAlternativaBeneficiosId(Long subAlternativaBeneficiosId) {
        this.subAlternativaBeneficiosId = subAlternativaBeneficiosId;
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

    public Double getValorTotaBeneficios() {
        return valorTotaBeneficios;
    }

    public void setValorTotaBeneficios(Double valorTotaBeneficios) {
        this.valorTotaBeneficios = valorTotaBeneficios;
    }

    public Long getListaBeneficiosId_ListaBeneficios() {
        return listaBeneficiosId_ListaBeneficios;
    }

    public void setListaBeneficiosId_ListaBeneficios(
        Long listaBeneficiosId_ListaBeneficios) {
        this.listaBeneficiosId_ListaBeneficios = listaBeneficiosId_ListaBeneficios;
    }

    public Long getSubAlternativaStaId_SubAlternativaSta() {
        return subAlternativaStaId_SubAlternativaSta;
    }

    public void setSubAlternativaStaId_SubAlternativaSta(
        Long subAlternativaStaId_SubAlternativaSta) {
        this.subAlternativaStaId_SubAlternativaSta = subAlternativaStaId_SubAlternativaSta;
    }
}
