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
public class AlternativaBeneficiosDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(AlternativaBeneficiosDTO.class);
    private Long alternativaBeneficiosId;
    private Date fechaCreacion;
    private Date fechaModificacion;
    private Double tasaProyeccionVpn;
    private Long usuarioCreacion;
    private Long usuarioModificacion;
    private Double valorAnio0;
    private Double valorAnio1;
    private Double valorAnio10;
    private Double valorAnio11;
    private Double valorAnio12;
    private Double valorAnio13;
    private Double valorAnio14;
    private Double valorAnio15;
    private Double valorAnio16;
    private Double valorAnio17;
    private Double valorAnio18;
    private Double valorAnio19;
    private Double valorAnio2;
    private Double valorAnio20;
    private Double valorAnio21;
    private Double valorAnio22;
    private Double valorAnio23;
    private Double valorAnio24;
    private Double valorAnio25;
    private Double valorAnio26;
    private Double valorAnio27;
    private Double valorAnio28;
    private Double valorAnio29;
    private Double valorAnio3;
    private Double valorAnio4;
    private Double valorAnio5;
    private Double valorAnio6;
    private Double valorAnio7;
    private Double valorAnio8;
    private Double valorAnio9;
    private Double valorTotalBeneficios;
    private Double valorVpn;
    private Long alternativaStaId_AlternativaSta;
    private Long listaBeneficiosId_ListaBeneficios;
    private String nombreBeneficio;
    
    
    public String getNombreBeneficio() {
		return nombreBeneficio;
	}

	public void setNombreBeneficio(String nombreBeneficio) {
		this.nombreBeneficio = nombreBeneficio;
	}

	public Long getAlternativaBeneficiosId() {
        return alternativaBeneficiosId;
    }

    public void setAlternativaBeneficiosId(Long alternativaBeneficiosId) {
        this.alternativaBeneficiosId = alternativaBeneficiosId;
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

    public Double getTasaProyeccionVpn() {
        return tasaProyeccionVpn;
    }

    public void setTasaProyeccionVpn(Double tasaProyeccionVpn) {
        this.tasaProyeccionVpn = tasaProyeccionVpn;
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

    public Double getValorAnio0() {
        return valorAnio0;
    }

    public void setValorAnio0(Double valorAnio0) {
        this.valorAnio0 = valorAnio0;
    }

    public Double getValorAnio1() {
        return valorAnio1;
    }

    public void setValorAnio1(Double valorAnio1) {
        this.valorAnio1 = valorAnio1;
    }

    public Double getValorAnio10() {
        return valorAnio10;
    }

    public void setValorAnio10(Double valorAnio10) {
        this.valorAnio10 = valorAnio10;
    }

    public Double getValorAnio11() {
        return valorAnio11;
    }

    public void setValorAnio11(Double valorAnio11) {
        this.valorAnio11 = valorAnio11;
    }

    public Double getValorAnio12() {
        return valorAnio12;
    }

    public void setValorAnio12(Double valorAnio12) {
        this.valorAnio12 = valorAnio12;
    }

    public Double getValorAnio13() {
        return valorAnio13;
    }

    public void setValorAnio13(Double valorAnio13) {
        this.valorAnio13 = valorAnio13;
    }

    public Double getValorAnio14() {
        return valorAnio14;
    }

    public void setValorAnio14(Double valorAnio14) {
        this.valorAnio14 = valorAnio14;
    }

    public Double getValorAnio15() {
        return valorAnio15;
    }

    public void setValorAnio15(Double valorAnio15) {
        this.valorAnio15 = valorAnio15;
    }

    public Double getValorAnio16() {
        return valorAnio16;
    }

    public void setValorAnio16(Double valorAnio16) {
        this.valorAnio16 = valorAnio16;
    }

    public Double getValorAnio17() {
        return valorAnio17;
    }

    public void setValorAnio17(Double valorAnio17) {
        this.valorAnio17 = valorAnio17;
    }

    public Double getValorAnio18() {
        return valorAnio18;
    }

    public void setValorAnio18(Double valorAnio18) {
        this.valorAnio18 = valorAnio18;
    }

    public Double getValorAnio19() {
        return valorAnio19;
    }

    public void setValorAnio19(Double valorAnio19) {
        this.valorAnio19 = valorAnio19;
    }

    public Double getValorAnio2() {
        return valorAnio2;
    }

    public void setValorAnio2(Double valorAnio2) {
        this.valorAnio2 = valorAnio2;
    }

    public Double getValorAnio20() {
        return valorAnio20;
    }

    public void setValorAnio20(Double valorAnio20) {
        this.valorAnio20 = valorAnio20;
    }

    public Double getValorAnio21() {
        return valorAnio21;
    }

    public void setValorAnio21(Double valorAnio21) {
        this.valorAnio21 = valorAnio21;
    }

    public Double getValorAnio22() {
        return valorAnio22;
    }

    public void setValorAnio22(Double valorAnio22) {
        this.valorAnio22 = valorAnio22;
    }

    public Double getValorAnio23() {
        return valorAnio23;
    }

    public void setValorAnio23(Double valorAnio23) {
        this.valorAnio23 = valorAnio23;
    }

    public Double getValorAnio24() {
        return valorAnio24;
    }

    public void setValorAnio24(Double valorAnio24) {
        this.valorAnio24 = valorAnio24;
    }

    public Double getValorAnio25() {
        return valorAnio25;
    }

    public void setValorAnio25(Double valorAnio25) {
        this.valorAnio25 = valorAnio25;
    }

    public Double getValorAnio26() {
        return valorAnio26;
    }

    public void setValorAnio26(Double valorAnio26) {
        this.valorAnio26 = valorAnio26;
    }

    public Double getValorAnio27() {
        return valorAnio27;
    }

    public void setValorAnio27(Double valorAnio27) {
        this.valorAnio27 = valorAnio27;
    }

    public Double getValorAnio28() {
        return valorAnio28;
    }

    public void setValorAnio28(Double valorAnio28) {
        this.valorAnio28 = valorAnio28;
    }

    public Double getValorAnio29() {
        return valorAnio29;
    }

    public void setValorAnio29(Double valorAnio29) {
        this.valorAnio29 = valorAnio29;
    }

    public Double getValorAnio3() {
        return valorAnio3;
    }

    public void setValorAnio3(Double valorAnio3) {
        this.valorAnio3 = valorAnio3;
    }

    public Double getValorAnio4() {
        return valorAnio4;
    }

    public void setValorAnio4(Double valorAnio4) {
        this.valorAnio4 = valorAnio4;
    }

    public Double getValorAnio5() {
        return valorAnio5;
    }

    public void setValorAnio5(Double valorAnio5) {
        this.valorAnio5 = valorAnio5;
    }

    public Double getValorAnio6() {
        return valorAnio6;
    }

    public void setValorAnio6(Double valorAnio6) {
        this.valorAnio6 = valorAnio6;
    }

    public Double getValorAnio7() {
        return valorAnio7;
    }

    public void setValorAnio7(Double valorAnio7) {
        this.valorAnio7 = valorAnio7;
    }

    public Double getValorAnio8() {
        return valorAnio8;
    }

    public void setValorAnio8(Double valorAnio8) {
        this.valorAnio8 = valorAnio8;
    }

    public Double getValorAnio9() {
        return valorAnio9;
    }

    public void setValorAnio9(Double valorAnio9) {
        this.valorAnio9 = valorAnio9;
    }

    public Double getValorTotalBeneficios() {
        return valorTotalBeneficios;
    }

    public void setValorTotalBeneficios(Double valorTotalBeneficios) {
        this.valorTotalBeneficios = valorTotalBeneficios;
    }

    public Double getValorVpn() {
        return valorVpn;
    }

    public void setValorVpn(Double valorVpn) {
        this.valorVpn = valorVpn;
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
}
