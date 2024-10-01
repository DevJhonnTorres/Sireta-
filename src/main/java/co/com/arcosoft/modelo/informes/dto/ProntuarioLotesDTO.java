package co.com.arcosoft.modelo.informes.dto;

import java.math.BigDecimal;
import java.math.BigInteger;

public class ProntuarioLotesDTO {
	private String codZona;
	private String nomFinca;
	private String codBloque;
	private String loteA;
	private String fechaUltCorte;
	private BigInteger nCortes;
	private BigDecimal area;
	private BigDecimal tchEstimado;
	private BigDecimal edadUltCorte;
	private String edadHoy;
	private BigDecimal distSiembra;
	private String fechaEstCorte;
	private String nomTenencia;
	private String zonaAgroeC;
	private BigDecimal tchmUltCorte;
	private String variedad;
	private BigDecimal rendimiento;
	private BigDecimal tchUltCorte;
	private String fechaSiembra;
	private String nomLote;
	private BigDecimal numPlantasActuales;
	private String codProveedor;
	private String nomProveedor;
	private String codFinca;
	private BigInteger nivel4ClientesMqId;
	private BigInteger nivel2ClientesMqId;
	private BigDecimal ton_estimadas;
	private BigDecimal anio_cosecha ;
	private BigDecimal mes_cosecha;
	private String mes_corto_cosecha; 
	private BigDecimal semana_cosecha; 
	private String  nom_ocupacion ; 
	private String  nom_organizacion ; 
	private String  nom_tip_cultivo ; 
	private String  cod_cent_costo ; 
	private String  nom_cent_costo ; 
	private BigDecimal  numLineasSembradas ; 
	private BigDecimal  numDensidadActual ; 
	
	private String  info_adicional2; 
	private String  info_adicional; 
	private String  semillero; 
	private String  es_vivero;
	private String  estado_lote ; 
	
	private BigDecimal nCortes2 ;
	private Double edadHoy2 ;
	private Double tchmEstimado;
	private BigDecimal tonEstimado;
	
	
	public BigDecimal getnCortes2() {
		return nCortes2;
	}

	public Double getEdadHoy2() {
		return edadHoy2;
	}

	public Double getTchmEstimado() {
		return tchmEstimado;
	}

	public BigDecimal getTonEstimado() {
		return tonEstimado;
	}

	public void setnCortes2(BigDecimal nCortes2) {
		this.nCortes2 = nCortes2;
	}

	public void setEdadHoy2(Double edadHoy2) {
		this.edadHoy2 = edadHoy2;
	}

	public void setTchmEstimado(Double tchmEstimado) {
		this.tchmEstimado = tchmEstimado;
	}

	public void setTonEstimado(BigDecimal tonEstimado) {
		this.tonEstimado = tonEstimado;
	}

	public String getNom_ocupacion() {
		return nom_ocupacion;
	}

	public String getNom_organizacion() {
		return nom_organizacion;
	}

	public String getNom_tip_cultivo() {
		return nom_tip_cultivo;
	}

	public String getCod_cent_costo() {
		return cod_cent_costo;
	}

	public String getNom_cent_costo() {
		return nom_cent_costo;
	}

	public BigDecimal getNumLineasSembradas() {
		return numLineasSembradas;
	}

	public BigDecimal getNumDensidadActual() {
		return numDensidadActual;
	}

	public String getInfo_adicional2() {
		return info_adicional2;
	}

	public String getInfo_adicional() {
		return info_adicional;
	}

	public String getSemillero() {
		return semillero;
	}

	public String getEs_vivero() {
		return es_vivero;
	}

	public String getEstado_lote() {
		return estado_lote;
	}

	public void setNom_ocupacion(String nom_ocupacion) {
		this.nom_ocupacion = nom_ocupacion;
	}

	public void setNom_organizacion(String nom_organizacion) {
		this.nom_organizacion = nom_organizacion;
	}

	public void setNom_tip_cultivo(String nom_tip_cultivo) {
		this.nom_tip_cultivo = nom_tip_cultivo;
	}

	public void setCod_cent_costo(String cod_cent_costo) {
		this.cod_cent_costo = cod_cent_costo;
	}

	public void setNom_cent_costo(String nom_cent_costo) {
		this.nom_cent_costo = nom_cent_costo;
	}

	public void setNumLineasSembradas(BigDecimal numLineasSembradas) {
		this.numLineasSembradas = numLineasSembradas;
	}

	public void setNumDensidadActual(BigDecimal numDensidadActual) {
		this.numDensidadActual = numDensidadActual;
	}

	public void setInfo_adicional2(String info_adicional2) {
		this.info_adicional2 = info_adicional2;
	}

	public void setInfo_adicional(String info_adicional) {
		this.info_adicional = info_adicional;
	}

	public void setSemillero(String semillero) {
		this.semillero = semillero;
	}

	public void setEs_vivero(String es_vivero) {
		this.es_vivero = es_vivero;
	}

	public void setEstado_lote(String estado_lote) {
		this.estado_lote = estado_lote;
	}

	public BigDecimal getTon_estimadas() {
		return ton_estimadas;
	}

	public void setTon_estimadas(BigDecimal ton_estimadas) {
		this.ton_estimadas = ton_estimadas;
	}

	public BigDecimal getAnio_cosecha() {
		return anio_cosecha;
	}

	public void setAnio_cosecha(BigDecimal anio_cosecha) {
		this.anio_cosecha = anio_cosecha;
	}

	public BigDecimal getMes_cosecha() {
		return mes_cosecha;
	}

	public void setMes_cosecha(BigDecimal mes_cosecha) {
		this.mes_cosecha = mes_cosecha;
	}

	public String getMes_corto_cosecha() {
		return mes_corto_cosecha;
	}

	public void setMes_corto_cosecha(String mes_corto_cosecha) {
		this.mes_corto_cosecha = mes_corto_cosecha;
	}

	public BigDecimal getSemana_cosecha() {
		return semana_cosecha;
	}

	public void setSemana_cosecha(BigDecimal semana_cosecha) {
		this.semana_cosecha = semana_cosecha;
	}

	public BigInteger getNivel2ClientesMqId() {
		return nivel2ClientesMqId;
	}

	public void setNivel2ClientesMqId(BigInteger nivel2ClientesMqId) {
		this.nivel2ClientesMqId = nivel2ClientesMqId;
	}

	public BigInteger getNivel4ClientesMqId() {
		return nivel4ClientesMqId;
	}

	public void setNivel4ClientesMqId(BigInteger nivel4ClientesMqId) {
		this.nivel4ClientesMqId = nivel4ClientesMqId;
	}

	public String getCodFinca() {
		return codFinca;
	}

	public void setCodFinca(String codFinca) {
		this.codFinca = codFinca;
	}

	public String getCodProveedor() {
		return codProveedor;
	}

	public void setCodProveedor(String codProveedor) {
		this.codProveedor = codProveedor;
	}

	public String getNomProveedor() {
		return nomProveedor;
	}

	public void setNomProveedor(String nomProveedor) {
		this.nomProveedor = nomProveedor;
	}

	public BigDecimal getNumPlantasActuales() {
		return numPlantasActuales;
	}

	public void setNumPlantasActuales(BigDecimal numPlantasActuales) {
		this.numPlantasActuales = numPlantasActuales;
	}

	public String getNomLote() {
		return nomLote;
	}

	public void setNomLote(String nomLote) {
		this.nomLote = nomLote;
	}

	public String getFechaSiembra() {
		return fechaSiembra;
	}

	public void setFechaSiembra(String fechaSiembra) {
		this.fechaSiembra = fechaSiembra;
	}

	public BigDecimal getTchUltCorte() {
		return tchUltCorte;
	}

	public void setTchUltCorte(BigDecimal tchUltCorte) {
		this.tchUltCorte = tchUltCorte;
	}

	public BigDecimal getRendimiento() {
		return rendimiento;
	}

	public void setRendimiento(BigDecimal rendimiento) {
		this.rendimiento = rendimiento;
	}

	public BigDecimal getTchmUltCorte() {
		return tchmUltCorte;
	}

	public void setTchmUltCorte(BigDecimal tchmUltCorte) {
		this.tchmUltCorte = tchmUltCorte;
	}

	public String getVariedad() {
		return variedad;
	}

	public void setVariedad(String variedad) {
		this.variedad = variedad;
	}

	public String getCodZona() {
		return codZona;
	}

	public void setCodZona(String codZona) {
		this.codZona = codZona;
	}

	public String getNomFinca() {
		return nomFinca;
	}

	public void setNomFinca(String nomFinca) {
		this.nomFinca = nomFinca;
	}

	public String getCodBloque() {
		return codBloque;
	}

	public void setCodBloque(String codBloque) {
		this.codBloque = codBloque;
	}

	public String getFechaUltCorte() {
		return fechaUltCorte;
	}

	public void setFechaUltCorte(String fechaUltCorte) {
		this.fechaUltCorte = fechaUltCorte;
	}

	public BigInteger getnCortes() {
		return nCortes;
	}

	public void setnCortes(BigInteger nCortes) {
		this.nCortes = nCortes;
	}

	public BigDecimal getTchEstimado() {
		return tchEstimado;
	}

	public void setTchEstimado(BigDecimal tchEstimado) {
		this.tchEstimado = tchEstimado;
	}

	public BigDecimal getEdadUltCorte() {
		return edadUltCorte;
	}

	public void setEdadUltCorte(BigDecimal edadUltCorte) {
		this.edadUltCorte = edadUltCorte;
	}

	public String getEdadHoy() {
		return edadHoy;
	}

	public void setEdadHoy(String edadHoy) {
		this.edadHoy = edadHoy;
	}

	public BigDecimal getDistSiembra() {
		return distSiembra;
	}

	public void setDistSiembra(BigDecimal distSiembra) {
		this.distSiembra = distSiembra;
	}

	public String getFechaEstCorte() {
		return fechaEstCorte;
	}

	public void setFechaEstCorte(String fechaEstCorte) {
		this.fechaEstCorte = fechaEstCorte;
	}

	public String getNomTenencia() {
		return nomTenencia;
	}

	public void setNomTenencia(String nomTenencia) {
		this.nomTenencia = nomTenencia;
	}

	public String getZonaAgroeC() {
		return zonaAgroeC;
	}

	public void setZonaAgroeC(String zonaAgroeC) {
		this.zonaAgroeC = zonaAgroeC;
	}

	public String getLoteA() {
		return loteA;
	}

	public void setLoteA(String loteA) {
		this.loteA = loteA;
	}

	public BigDecimal getArea() {
		return area;
	}

	public void setArea(BigDecimal area) {
		this.area = area;
	}

	@Override
	public String toString() {
		return "ProntuarioLotes [area=" + area + ", loteA=" + loteA + "]";
	}

}
