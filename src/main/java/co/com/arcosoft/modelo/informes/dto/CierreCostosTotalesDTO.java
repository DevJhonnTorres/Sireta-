package co.com.arcosoft.modelo.informes.dto;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

public class CierreCostosTotalesDTO {

	private BigInteger idRegistro;
	private BigInteger idFinca;
	private BigInteger idLote;
	private String codFinca;
	private String codLote;
	private String codLabor;
	private Date fechaLabor;
	private String idInsumo;
	private Double cantidad;
	private Double costoTotal;
	private String codUdadMed;
	private String tipoCosto;
	private String detalle;
	private BigInteger cortes;
	private String nomFinca;
	private String nomLote;
	private String nomLabor;
	private String codGrupoLabor;
	private String nomGrupoLabor;
	private String nomVariedad;
	private String nomCorte;
	private Double areaNeta;
	private String nomProducto;
	private Double anio;
	private Double mes;
	private String mesCorto;
	private Double cantidadHa;
	private Date fechaSiembra;
	private Date fechaUltimoCorte;
	private Double costoIndirecto;
	private Double costoDirecto;
	private String tipoCostoProduccion;
	private String observacion;
	private BigInteger datTransProdNivel4;
	private String estadoLote;

	private String avanceCultivo;
	private BigDecimal costoHa;
	private BigDecimal costoHaFinca;
	private BigDecimal areaFinca;

	
	
	
	public BigDecimal getCostoHaFinca() {
		return costoHaFinca;
	}

	public void setCostoHaFinca(BigDecimal costoHaFinca) {
		this.costoHaFinca = costoHaFinca;
	}

	public BigDecimal getAreaFinca() {
		return areaFinca;
	}

	public void setAreaFinca(BigDecimal areaFinca) {
		this.areaFinca = areaFinca;
	}

	public String getAvanceCultivo() {
		return avanceCultivo;
	}

	public void setAvanceCultivo(String avanceCultivo) {
		this.avanceCultivo = avanceCultivo;
	}

	public BigDecimal getCostoHa() {
		return costoHa;
	}

	public void setCostoHa(BigDecimal costoHa) {
		this.costoHa = costoHa;
	}

	public BigInteger getIdRegistro() {
		return idRegistro;
	}

	public void setIdRegistro(BigInteger idRegistro) {
		this.idRegistro = idRegistro;
	}

	public BigInteger getIdFinca() {
		return idFinca;
	}

	public void setIdFinca(BigInteger idFinca) {
		this.idFinca = idFinca;
	}

	public BigInteger getIdLote() {
		return idLote;
	}

	public void setIdLote(BigInteger idLote) {
		this.idLote = idLote;
	}

	public String getCodFinca() {
		return codFinca;
	}

	public void setCodFinca(String codFinca) {
		this.codFinca = codFinca;
	}

	public String getCodLote() {
		return codLote;
	}

	public void setCodLote(String codLote) {
		this.codLote = codLote;
	}

	public String getCodLabor() {
		return codLabor;
	}

	public void setCodLabor(String codLabor) {
		this.codLabor = codLabor;
	}

	public Date getFechaLabor() {
		return fechaLabor;
	}

	public void setFechaLabor(Date fechaLabor) {
		this.fechaLabor = fechaLabor;
	}

	public String getIdInsumo() {
		return idInsumo;
	}

	public void setIdInsumo(String idInsumo) {
		this.idInsumo = idInsumo;
	}

	public Double getCantidad() {
		return cantidad;
	}

	public void setCantidad(Double cantidad) {
		this.cantidad = cantidad;
	}

	public Double getCostoTotal() {
		return costoTotal;
	}

	public void setCostoTotal(Double costoTotal) {
		this.costoTotal = costoTotal;
	}

	public String getCodUdadMed() {
		return codUdadMed;
	}

	public void setCodUdadMed(String codUdadMed) {
		this.codUdadMed = codUdadMed;
	}

	public String getTipoCosto() {
		return tipoCosto;
	}

	public void setTipoCosto(String tipoCosto) {
		this.tipoCosto = tipoCosto;
	}

	public String getDetalle() {
		return detalle;
	}

	public void setDetalle(String detalle) {
		this.detalle = detalle;
	}

	public BigInteger getCortes() {
		return cortes;
	}

	public void setCortes(BigInteger cortes) {
		this.cortes = cortes;
	}

	public String getNomFinca() {
		return nomFinca;
	}

	public void setNomFinca(String nomFinca) {
		this.nomFinca = nomFinca;
	}

	public String getNomLote() {
		return nomLote;
	}

	public void setNomLote(String nomLote) {
		this.nomLote = nomLote;
	}

	public String getNomLabor() {
		return nomLabor;
	}

	public void setNomLabor(String nomLabor) {
		this.nomLabor = nomLabor;
	}

	public String getCodGrupoLabor() {
		return codGrupoLabor;
	}

	public void setCodGrupoLabor(String codGrupoLabor) {
		this.codGrupoLabor = codGrupoLabor;
	}

	public String getNomGrupoLabor() {
		return nomGrupoLabor;
	}

	public void setNomGrupoLabor(String nomGrupoLabor) {
		this.nomGrupoLabor = nomGrupoLabor;
	}

	public String getNomVariedad() {
		return nomVariedad;
	}

	public void setNomVariedad(String nomVariedad) {
		this.nomVariedad = nomVariedad;
	}

	public String getNomCorte() {
		return nomCorte;
	}

	public void setNomCorte(String nomCorte) {
		this.nomCorte = nomCorte;
	}

	public Double getAreaNeta() {
		return areaNeta;
	}

	public void setAreaNeta(Double areaNeta) {
		this.areaNeta = areaNeta;
	}

	public String getNomProducto() {
		return nomProducto;
	}

	public void setNomProducto(String nomProducto) {
		this.nomProducto = nomProducto;
	}

	public Double getAnio() {
		return anio;
	}

	public void setAnio(Double anio) {
		this.anio = anio;
	}

	public Double getMes() {
		return mes;
	}

	public void setMes(Double mes) {
		this.mes = mes;
	}

	public String getMesCorto() {
		return mesCorto;
	}

	public void setMesCorto(String mesCorto) {
		this.mesCorto = mesCorto;
	}

	public Double getCantidadHa() {
		return cantidadHa;
	}

	public void setCantidadHa(Double cantidadHa) {
		this.cantidadHa = cantidadHa;
	}

	public Date getFechaSiembra() {
		return fechaSiembra;
	}

	public void setFechaSiembra(Date fechaSiembra) {
		this.fechaSiembra = fechaSiembra;
	}

	public Date getFechaUltimoCorte() {
		return fechaUltimoCorte;
	}

	public void setFechaUltimoCorte(Date fechaUltimoCorte) {
		this.fechaUltimoCorte = fechaUltimoCorte;
	}

	public Double getCostoIndirecto() {
		return costoIndirecto;
	}

	public void setCostoIndirecto(Double costoIndirecto) {
		this.costoIndirecto = costoIndirecto;
	}

	public Double getCostoDirecto() {
		return costoDirecto;
	}

	public void setCostoDirecto(Double costoDirecto) {
		this.costoDirecto = costoDirecto;
	}

	public String getTipoCostoProduccion() {
		return tipoCostoProduccion;
	}

	public void setTipoCostoProduccion(String tipoCostoProduccion) {
		this.tipoCostoProduccion = tipoCostoProduccion;
	}

	public String getObservacion() {
		return observacion;
	}

	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}

	public BigInteger getDatTransProdNivel4() {
		return datTransProdNivel4;
	}

	public void setDatTransProdNivel4(BigInteger datTransProdNivel4) {
		this.datTransProdNivel4 = datTransProdNivel4;
	}

	public String getEstadoLote() {
		return estadoLote;
	}

	public void setEstadoLote(String estadoLote) {
		this.estadoLote = estadoLote;
	}
}
