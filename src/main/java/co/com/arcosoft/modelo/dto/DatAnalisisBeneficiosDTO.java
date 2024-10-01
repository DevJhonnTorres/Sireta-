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
public class DatAnalisisBeneficiosDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(DatAnalisisBeneficiosDTO.class);
    private Long compania;
    private Long datAnalisisBeneficiosId;
    private String estado;
    private Date fechaCreacion;
    private Date fechaModificacion;
    private Double totalBeneficios;
    private Long usuarioDigitacion;
    private Double variable1;
    private Double variable10;
    private Double variable11;
    private Double variable12;
    private Double variable13;
    private Double variable14;
    private Double variable15;
    private Double variable16;
    private Double variable17;
    private Double variable18;
    private Double variable19;
    private Double variable2;
    private Double variable20;
    private Double variable21;
    private Double variable22;
    private Double variable23;
    private Double variable24;
    private Double variable25;
    private Double variable26;
    private Double variable27;
    private Double variable28;
    private Double variable29;
    private Double variable3;
    private Double variable30;
    private Double variable4;
    private Double variable5;
    private Double variable6;
    private Double variable7;
    private Double variable8;
    private Double variable9;
    private Long alternativaStaId_AlternativaSta;
    private Long listaBeneficiosId_ListaBeneficios;
    private Long proyectoId_Proyecto;

    public Long getCompania() {
        return compania;
    }

    public void setCompania(Long compania) {
        this.compania = compania;
    }

    public Long getDatAnalisisBeneficiosId() {
        return datAnalisisBeneficiosId;
    }

    public void setDatAnalisisBeneficiosId(Long datAnalisisBeneficiosId) {
        this.datAnalisisBeneficiosId = datAnalisisBeneficiosId;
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

    public Double getTotalBeneficios() {
        return totalBeneficios;
    }

    public void setTotalBeneficios(Double totalBeneficios) {
        this.totalBeneficios = totalBeneficios;
    }

    public Long getUsuarioDigitacion() {
        return usuarioDigitacion;
    }

    public void setUsuarioDigitacion(Long usuarioDigitacion) {
        this.usuarioDigitacion = usuarioDigitacion;
    }

    public Double getVariable1() {
        return variable1;
    }

    public void setVariable1(Double variable1) {
        this.variable1 = variable1;
    }

    public Double getVariable10() {
        return variable10;
    }

    public void setVariable10(Double variable10) {
        this.variable10 = variable10;
    }

    public Double getVariable11() {
        return variable11;
    }

    public void setVariable11(Double variable11) {
        this.variable11 = variable11;
    }

    public Double getVariable12() {
        return variable12;
    }

    public void setVariable12(Double variable12) {
        this.variable12 = variable12;
    }

    public Double getVariable13() {
        return variable13;
    }

    public void setVariable13(Double variable13) {
        this.variable13 = variable13;
    }

    public Double getVariable14() {
        return variable14;
    }

    public void setVariable14(Double variable14) {
        this.variable14 = variable14;
    }

    public Double getVariable15() {
        return variable15;
    }

    public void setVariable15(Double variable15) {
        this.variable15 = variable15;
    }

    public Double getVariable16() {
        return variable16;
    }

    public void setVariable16(Double variable16) {
        this.variable16 = variable16;
    }

    public Double getVariable17() {
        return variable17;
    }

    public void setVariable17(Double variable17) {
        this.variable17 = variable17;
    }

    public Double getVariable18() {
        return variable18;
    }

    public void setVariable18(Double variable18) {
        this.variable18 = variable18;
    }

    public Double getVariable19() {
        return variable19;
    }

    public void setVariable19(Double variable19) {
        this.variable19 = variable19;
    }

    public Double getVariable2() {
        return variable2;
    }

    public void setVariable2(Double variable2) {
        this.variable2 = variable2;
    }

    public Double getVariable20() {
        return variable20;
    }

    public void setVariable20(Double variable20) {
        this.variable20 = variable20;
    }

    public Double getVariable21() {
        return variable21;
    }

    public void setVariable21(Double variable21) {
        this.variable21 = variable21;
    }

    public Double getVariable22() {
        return variable22;
    }

    public void setVariable22(Double variable22) {
        this.variable22 = variable22;
    }

    public Double getVariable23() {
        return variable23;
    }

    public void setVariable23(Double variable23) {
        this.variable23 = variable23;
    }

    public Double getVariable24() {
        return variable24;
    }

    public void setVariable24(Double variable24) {
        this.variable24 = variable24;
    }

    public Double getVariable25() {
        return variable25;
    }

    public void setVariable25(Double variable25) {
        this.variable25 = variable25;
    }

    public Double getVariable26() {
        return variable26;
    }

    public void setVariable26(Double variable26) {
        this.variable26 = variable26;
    }

    public Double getVariable27() {
        return variable27;
    }

    public void setVariable27(Double variable27) {
        this.variable27 = variable27;
    }

    public Double getVariable28() {
        return variable28;
    }

    public void setVariable28(Double variable28) {
        this.variable28 = variable28;
    }

    public Double getVariable29() {
        return variable29;
    }

    public void setVariable29(Double variable29) {
        this.variable29 = variable29;
    }

    public Double getVariable3() {
        return variable3;
    }

    public void setVariable3(Double variable3) {
        this.variable3 = variable3;
    }

    public Double getVariable30() {
        return variable30;
    }

    public void setVariable30(Double variable30) {
        this.variable30 = variable30;
    }

    public Double getVariable4() {
        return variable4;
    }

    public void setVariable4(Double variable4) {
        this.variable4 = variable4;
    }

    public Double getVariable5() {
        return variable5;
    }

    public void setVariable5(Double variable5) {
        this.variable5 = variable5;
    }

    public Double getVariable6() {
        return variable6;
    }

    public void setVariable6(Double variable6) {
        this.variable6 = variable6;
    }

    public Double getVariable7() {
        return variable7;
    }

    public void setVariable7(Double variable7) {
        this.variable7 = variable7;
    }

    public Double getVariable8() {
        return variable8;
    }

    public void setVariable8(Double variable8) {
        this.variable8 = variable8;
    }

    public Double getVariable9() {
        return variable9;
    }

    public void setVariable9(Double variable9) {
        this.variable9 = variable9;
    }

    public Long getAlternativaStaId_AlternativaSta() {
        return alternativaStaId_AlternativaSta;
    }

    public void setAlternativaStaId_AlternativaSta(
        Long alternativaStaId_AlternativaSta) {
        this.alternativaStaId_AlternativaSta = alternativaStaId_AlternativaSta;
    }

    public Long getListaBeneficiosId_ListaBeneficios() {
        return listaBeneficiosId_ListaBeneficios;
    }

    public void setListaBeneficiosId_ListaBeneficios(
        Long listaBeneficiosId_ListaBeneficios) {
        this.listaBeneficiosId_ListaBeneficios = listaBeneficiosId_ListaBeneficios;
    }

    public Long getProyectoId_Proyecto() {
        return proyectoId_Proyecto;
    }

    public void setProyectoId_Proyecto(Long proyectoId_Proyecto) {
        this.proyectoId_Proyecto = proyectoId_Proyecto;
    }
}
