package co.com.arcosoft.modelo.informes.dto;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

public class ListaAbonosDTO {

	private BigInteger abonoId;
	private BigInteger datCompraMadera;
	private Date fechaAbono;
	private String formaPago;
	private BigDecimal saldo;
	private BigDecimal valorAbono;
	private BigInteger compania;
	private String usuario;
	private String fechaCreacion;
	private String fechaModificacion;

	public BigInteger getAbonoId() {
		return abonoId;
	}

	public void setAbonoId(BigInteger abonoId) {
		this.abonoId = abonoId;
	}

	public BigInteger getDatCompraMadera() {
		return datCompraMadera;
	}

	public void setDatCompraMadera(BigInteger datCompraMadera) {
		this.datCompraMadera = datCompraMadera;
	}

	public Date getFechaAbono() {
		return fechaAbono;
	}

	public void setFechaAbono(Date fechaAbono) {
		this.fechaAbono = fechaAbono;
	}

	public String getFormaPago() {
		return formaPago;
	}

	public void setFormaPago(String formaPago) {
		this.formaPago = formaPago;
	}

	public BigDecimal getSaldo() {
		return saldo;
	}

	public void setSaldo(BigDecimal saldo) {
		this.saldo = saldo;
	}

	public BigDecimal getValorAbono() {
		return valorAbono;
	}

	public void setValorAbono(BigDecimal valorAbono) {
		this.valorAbono = valorAbono;
	}

	public BigInteger getCompania() {
		return compania;
	}

	public void setCompania(BigInteger compania) {
		this.compania = compania;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(String fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public String getFechaModificacion() {
		return fechaModificacion;
	}

	public void setFechaModificacion(String fechaModificacion) {
		this.fechaModificacion = fechaModificacion;
	}

}
