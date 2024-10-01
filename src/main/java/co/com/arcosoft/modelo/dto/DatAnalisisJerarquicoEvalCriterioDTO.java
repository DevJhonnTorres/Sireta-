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
public class DatAnalisisJerarquicoEvalCriterioDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(DatAnalisisJerarquicoEvalCriterioDTO.class);
    private Long compania;
    private Long datAnalisisJerarquicoEvalCriterioId;
    private String estado;
    private Date fechaCreacion;
    private Date fechaModificacion;
    private Double matrizNormalizada1;
    private Double matrizNormalizada10;
    private Double matrizNormalizada11;
    private Double matrizNormalizada12;
    private Double matrizNormalizada13;
    private Double matrizNormalizada14;
    private Double matrizNormalizada15;
    private Double matrizNormalizada16;
    private Double matrizNormalizada17;
    private Double matrizNormalizada18;
    private Double matrizNormalizada19;
    private Double matrizNormalizada2;
    private Double matrizNormalizada20;
    private Double matrizNormalizada3;
    private Double matrizNormalizada4;
    private Double matrizNormalizada5;
    private Double matrizNormalizada6;
    private Double matrizNormalizada7;
    private Double matrizNormalizada8;
    private Double matrizNormalizada9;
    private Double relacionConsistencia;
    private Long secuencia;
    private String tipoValor;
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
    private Double variable3;
    private Double variable4;
    private Double variable5;
    private Double variable6;
    private Double variable7;
    private Double variable8;
    private Double variable9;
    private Double vectorPromedio;
    private Long criterioSeleccionId_CriterioSeleccion;
    private Long proyectoId_Proyecto;
    private Long subCriterioSeleccionId_SubCriterioSeleccion;

    public Long getCompania() {
        return compania;
    }

    public void setCompania(Long compania) {
        this.compania = compania;
    }

    public Long getDatAnalisisJerarquicoEvalCriterioId() {
        return datAnalisisJerarquicoEvalCriterioId;
    }

    public void setDatAnalisisJerarquicoEvalCriterioId(
        Long datAnalisisJerarquicoEvalCriterioId) {
        this.datAnalisisJerarquicoEvalCriterioId = datAnalisisJerarquicoEvalCriterioId;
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

    public Double getMatrizNormalizada1() {
        return matrizNormalizada1;
    }

    public void setMatrizNormalizada1(Double matrizNormalizada1) {
        this.matrizNormalizada1 = matrizNormalizada1;
    }

    public Double getMatrizNormalizada10() {
        return matrizNormalizada10;
    }

    public void setMatrizNormalizada10(Double matrizNormalizada10) {
        this.matrizNormalizada10 = matrizNormalizada10;
    }

    public Double getMatrizNormalizada11() {
        return matrizNormalizada11;
    }

    public void setMatrizNormalizada11(Double matrizNormalizada11) {
        this.matrizNormalizada11 = matrizNormalizada11;
    }

    public Double getMatrizNormalizada12() {
        return matrizNormalizada12;
    }

    public void setMatrizNormalizada12(Double matrizNormalizada12) {
        this.matrizNormalizada12 = matrizNormalizada12;
    }

    public Double getMatrizNormalizada13() {
        return matrizNormalizada13;
    }

    public void setMatrizNormalizada13(Double matrizNormalizada13) {
        this.matrizNormalizada13 = matrizNormalizada13;
    }

    public Double getMatrizNormalizada14() {
        return matrizNormalizada14;
    }

    public void setMatrizNormalizada14(Double matrizNormalizada14) {
        this.matrizNormalizada14 = matrizNormalizada14;
    }

    public Double getMatrizNormalizada15() {
        return matrizNormalizada15;
    }

    public void setMatrizNormalizada15(Double matrizNormalizada15) {
        this.matrizNormalizada15 = matrizNormalizada15;
    }

    public Double getMatrizNormalizada16() {
        return matrizNormalizada16;
    }

    public void setMatrizNormalizada16(Double matrizNormalizada16) {
        this.matrizNormalizada16 = matrizNormalizada16;
    }

    public Double getMatrizNormalizada17() {
        return matrizNormalizada17;
    }

    public void setMatrizNormalizada17(Double matrizNormalizada17) {
        this.matrizNormalizada17 = matrizNormalizada17;
    }

    public Double getMatrizNormalizada18() {
        return matrizNormalizada18;
    }

    public void setMatrizNormalizada18(Double matrizNormalizada18) {
        this.matrizNormalizada18 = matrizNormalizada18;
    }

    public Double getMatrizNormalizada19() {
        return matrizNormalizada19;
    }

    public void setMatrizNormalizada19(Double matrizNormalizada19) {
        this.matrizNormalizada19 = matrizNormalizada19;
    }

    public Double getMatrizNormalizada2() {
        return matrizNormalizada2;
    }

    public void setMatrizNormalizada2(Double matrizNormalizada2) {
        this.matrizNormalizada2 = matrizNormalizada2;
    }

    public Double getMatrizNormalizada20() {
        return matrizNormalizada20;
    }

    public void setMatrizNormalizada20(Double matrizNormalizada20) {
        this.matrizNormalizada20 = matrizNormalizada20;
    }

    public Double getMatrizNormalizada3() {
        return matrizNormalizada3;
    }

    public void setMatrizNormalizada3(Double matrizNormalizada3) {
        this.matrizNormalizada3 = matrizNormalizada3;
    }

    public Double getMatrizNormalizada4() {
        return matrizNormalizada4;
    }

    public void setMatrizNormalizada4(Double matrizNormalizada4) {
        this.matrizNormalizada4 = matrizNormalizada4;
    }

    public Double getMatrizNormalizada5() {
        return matrizNormalizada5;
    }

    public void setMatrizNormalizada5(Double matrizNormalizada5) {
        this.matrizNormalizada5 = matrizNormalizada5;
    }

    public Double getMatrizNormalizada6() {
        return matrizNormalizada6;
    }

    public void setMatrizNormalizada6(Double matrizNormalizada6) {
        this.matrizNormalizada6 = matrizNormalizada6;
    }

    public Double getMatrizNormalizada7() {
        return matrizNormalizada7;
    }

    public void setMatrizNormalizada7(Double matrizNormalizada7) {
        this.matrizNormalizada7 = matrizNormalizada7;
    }

    public Double getMatrizNormalizada8() {
        return matrizNormalizada8;
    }

    public void setMatrizNormalizada8(Double matrizNormalizada8) {
        this.matrizNormalizada8 = matrizNormalizada8;
    }

    public Double getMatrizNormalizada9() {
        return matrizNormalizada9;
    }

    public void setMatrizNormalizada9(Double matrizNormalizada9) {
        this.matrizNormalizada9 = matrizNormalizada9;
    }

    public Double getRelacionConsistencia() {
        return relacionConsistencia;
    }

    public void setRelacionConsistencia(Double relacionConsistencia) {
        this.relacionConsistencia = relacionConsistencia;
    }

    public Long getSecuencia() {
        return secuencia;
    }

    public void setSecuencia(Long secuencia) {
        this.secuencia = secuencia;
    }

    public String getTipoValor() {
        return tipoValor;
    }

    public void setTipoValor(String tipoValor) {
        this.tipoValor = tipoValor;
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

    public Double getVariable3() {
        return variable3;
    }

    public void setVariable3(Double variable3) {
        this.variable3 = variable3;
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

    public Double getVectorPromedio() {
        return vectorPromedio;
    }

    public void setVectorPromedio(Double vectorPromedio) {
        this.vectorPromedio = vectorPromedio;
    }

    public Long getCriterioSeleccionId_CriterioSeleccion() {
        return criterioSeleccionId_CriterioSeleccion;
    }

    public void setCriterioSeleccionId_CriterioSeleccion(
        Long criterioSeleccionId_CriterioSeleccion) {
        this.criterioSeleccionId_CriterioSeleccion = criterioSeleccionId_CriterioSeleccion;
    }

    public Long getProyectoId_Proyecto() {
        return proyectoId_Proyecto;
    }

    public void setProyectoId_Proyecto(Long proyectoId_Proyecto) {
        this.proyectoId_Proyecto = proyectoId_Proyecto;
    }

    public Long getSubCriterioSeleccionId_SubCriterioSeleccion() {
        return subCriterioSeleccionId_SubCriterioSeleccion;
    }

    public void setSubCriterioSeleccionId_SubCriterioSeleccion(
        Long subCriterioSeleccionId_SubCriterioSeleccion) {
        this.subCriterioSeleccionId_SubCriterioSeleccion = subCriterioSeleccionId_SubCriterioSeleccion;
    }
}
