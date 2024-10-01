package co.com.arcosoft.modelo.informes.dto;

import java.math.BigDecimal;
import java.math.BigInteger;

public class TipoSubCuartonDTO {

	private BigInteger tipoCuartonId;
	private String codigo;
	private String nombre;
	private BigInteger compania;
	private String estado;
	private BigInteger subTipoCuartonId;
	private String codSubTipoCuarton;
	private String nomSubTipoCuarton;
	private BigDecimal valor;
	private BigDecimal largoMadAprov;
	private BigDecimal unidadReal;
	private String campoAfectado;

	public BigInteger getTipoCuartonId() {
		return tipoCuartonId;
	}

	public void setTipoCuartonId(BigInteger tipoCuartonId) {
		this.tipoCuartonId = tipoCuartonId;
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

	public BigInteger getSubTipoCuartonId() {
		return subTipoCuartonId;
	}

	public void setSubTipoCuartonId(BigInteger subTipoCuartonId) {
		this.subTipoCuartonId = subTipoCuartonId;
	}

	public String getCodSubTipoCuarton() {
		return codSubTipoCuarton;
	}

	public void setCodSubTipoCuarton(String codSubTipoCuarton) {
		this.codSubTipoCuarton = codSubTipoCuarton;
	}

	public String getNomSubTipoCuarton() {
		return nomSubTipoCuarton;
	}

	public void setNomSubTipoCuarton(String nomSubTipoCuarton) {
		this.nomSubTipoCuarton = nomSubTipoCuarton;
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
