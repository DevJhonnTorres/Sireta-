package co.com.arcosoft.modelo.informes.dto;

import java.math.BigDecimal;
import java.math.BigInteger;

public class TipoSubTablaDTO {

	private BigInteger tipoTablaId;
	private String codigo;
	private String nombre;
	private BigInteger compania;
	private String estado;
	private BigInteger subTipoTablaId;
	private String codSubTipoTabla;
	private String nomSubTipoTabla;
	private BigDecimal valor;
	private BigDecimal largoMadAprov;
	private BigDecimal unidadReal;
	private String campoAfectado;

	public BigInteger getTipoTablaId() {
		return tipoTablaId;
	}

	public void setTipoTablaId(BigInteger tipoTablaId) {
		this.tipoTablaId = tipoTablaId;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public BigInteger getCompania() {
		return compania;
	}

	public void setCompania(BigInteger compania) {
		this.compania = compania;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public BigInteger getSubTipoTablaId() {
		return subTipoTablaId;
	}

	public void setSubTipoTablaId(BigInteger subTipoTablaId) {
		this.subTipoTablaId = subTipoTablaId;
	}

	public String getCodSubTipoTabla() {
		return codSubTipoTabla;
	}

	public void setCodSubTipoTabla(String codSubTipoTabla) {
		this.codSubTipoTabla = codSubTipoTabla;
	}

	public String getNomSubTipoTabla() {
		return nomSubTipoTabla;
	}

	public void setNomSubTipoTabla(String nomSubTipoTabla) {
		this.nomSubTipoTabla = nomSubTipoTabla;
	}

	public BigDecimal getValor() {
		return valor;
	}

	public void setValor(BigDecimal valor) {
		this.valor = valor;
	}

	public BigDecimal getLargoMadAprov() {
		return largoMadAprov;
	}

	public void setLargoMadAprov(BigDecimal largoMadAprov) {
		this.largoMadAprov = largoMadAprov;
	}

	public BigDecimal getUnidadReal() {
		return unidadReal;
	}

	public void setUnidadReal(BigDecimal unidadReal) {
		this.unidadReal = unidadReal;
	}

	public String getCampoAfectado() {
		return campoAfectado;
	}

	public void setCampoAfectado(String campoAfectado) {
		this.campoAfectado = campoAfectado;
	}
}
