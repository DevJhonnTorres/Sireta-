package co.com.arcosoft.modelo.informes.dto;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

public class GrosorCompraMaderaNormalDTO {

	private BigInteger tablaAnaliticaId;
	private BigInteger tablaAnaliticaDetalleId;
	
	private	BigDecimal	grosor	;
	private	BigDecimal	largo	;
	
	public BigInteger getTablaAnaliticaId() {
		return tablaAnaliticaId;
	}
	public BigInteger getTablaAnaliticaDetalleId() {
		return tablaAnaliticaDetalleId;
	}
	public BigDecimal getGrosor() {
		return grosor;
	}
	public BigDecimal getLargo() {
		return largo;
	}
	public void setTablaAnaliticaId(BigInteger tablaAnaliticaId) {
		this.tablaAnaliticaId = tablaAnaliticaId;
	}
	public void setTablaAnaliticaDetalleId(BigInteger tablaAnaliticaDetalleId) {
		this.tablaAnaliticaDetalleId = tablaAnaliticaDetalleId;
	}
	public void setGrosor(BigDecimal grosor) {
		this.grosor = grosor;
	}
	public void setLargo(BigDecimal largo) {
		this.largo = largo;
	}
	
	
	
}
