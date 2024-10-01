package co.com.arcosoft.modelo.informes.dto;

import java.math.BigDecimal;
import java.math.BigInteger;

/**
 * @author Arcosoft1
 *
 */
public class ConsultaComprobantePagoDTO {
	
	private BigDecimal anio;
	private BigDecimal mes;
	private String codEquipo;
	private String nomEquipo;
	private	String	cod_operario;
	private	String	nom_operario;
	private	String	cod_concepto_nomina;
	private	String	nom_concepto_nomina;

	private String estadoTrue;
	private BigInteger equipoId;
	private  BigDecimal devengo;
  
    private String periodoLiquidacion;
    private  String  nom_profesion;
    private BigDecimal descuentos;
    private String tipoMovimiento;
    
    
    
    
    
	public BigDecimal getDescuentos() {
		return descuentos;
	}
	public void setDescuentos(BigDecimal descuentos) {
		this.descuentos = descuentos;
	}
	public String getTipoMovimiento() {
		return tipoMovimiento;
	}
	public void setTipoMovimiento(String tipoMovimiento) {
		this.tipoMovimiento = tipoMovimiento;
	}
	public BigDecimal getAnio() {
		return anio;
	}
	public void setAnio(BigDecimal anio) {
		this.anio = anio;
	}
	public BigDecimal getMes() {
		return mes;
	}
	public void setMes(BigDecimal mes) {
		this.mes = mes;
	}
	public String getCodEquipo() {
		return codEquipo;
	}
	public void setCodEquipo(String codEquipo) {
		this.codEquipo = codEquipo;
	}
	public String getNomEquipo() {
		return nomEquipo;
	}
	public void setNomEquipo(String nomEquipo) {
		this.nomEquipo = nomEquipo;
	}
	public String getCod_operario() {
		return cod_operario;
	}
	public void setCod_operario(String cod_operario) {
		this.cod_operario = cod_operario;
	}
	public String getNom_operario() {
		return nom_operario;
	}
	public void setNom_operario(String nom_operario) {
		this.nom_operario = nom_operario;
	}
	public String getCod_concepto_nomina() {
		return cod_concepto_nomina;
	}
	public void setCod_concepto_nomina(String cod_concepto_nomina) {
		this.cod_concepto_nomina = cod_concepto_nomina;
	}
	public String getNom_concepto_nomina() {
		return nom_concepto_nomina;
	}
	public void setNom_concepto_nomina(String nom_concepto_nomina) {
		this.nom_concepto_nomina = nom_concepto_nomina;
	}

	public String getEstadoTrue() {
		return estadoTrue;
	}
	public void setEstadoTrue(String estadoTrue) {
		this.estadoTrue = estadoTrue;
	}
	public BigInteger getEquipoId() {
		return equipoId;
	}
	public void setEquipoId(BigInteger equipoId) {
		this.equipoId = equipoId;
	}
	public BigDecimal getDevengo() {
		return devengo;
	}
	public void setDevengo(BigDecimal devengo) {
		this.devengo = devengo;
	}
	
	public String getPeriodoLiquidacion() {
		return periodoLiquidacion;
	}
	public void setPeriodoLiquidacion(String periodoLiquidacion) {
		this.periodoLiquidacion = periodoLiquidacion;
	}
	public String getNom_profesion() {
		return nom_profesion;
	}
	public void setNom_profesion(String nom_profesion) {
		this.nom_profesion = nom_profesion;
	}
    
    
    

}
