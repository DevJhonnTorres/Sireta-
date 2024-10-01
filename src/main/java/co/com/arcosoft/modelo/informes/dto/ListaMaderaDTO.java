package co.com.arcosoft.modelo.informes.dto;

import java.math.BigDecimal;
import java.math.BigInteger;

public class ListaMaderaDTO {

	private BigInteger maderaId;
	private String codMadera;
	private String nomMadera;
	private String referencia;
	private String posicion;
	private String tipoMadera;
	private String codUdadMed;
	private String codAlmacen;
	private String nomAlmacen;
	private BigDecimal saldoMinimo;
	private BigDecimal saldoMaximo;
	private String proveedor;

	public BigInteger getMaderaId() {
		return maderaId;
	}

	public void setMaderaId(BigInteger maderaId) {
		this.maderaId = maderaId;
	}

	public String getCodMadera() {
		return codMadera;
	}

	public void setCodMadera(String codMadera) {
		this.codMadera = codMadera;
	}

	public String getNomMadera() {
		return nomMadera;
	}

	public void setNomMadera(String nomMadera) {
		this.nomMadera = nomMadera;
	}

	public String getReferencia() {
		return referencia;
	}

	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}

	public String getPosicion() {
		return posicion;
	}

	public void setPosicion(String posicion) {
		this.posicion = posicion;
	}

	public String getTipoMadera() {
		return tipoMadera;
	}

	public void setTipoMadera(String tipoMadera) {
		this.tipoMadera = tipoMadera;
	}

	public String getCodUdadMed() {
		return codUdadMed;
	}

	public void setCodUdadMed(String codUdadMed) {
		this.codUdadMed = codUdadMed;
	}

	public String getCodAlmacen() {
		return codAlmacen;
	}

	public void setCodAlmacen(String codAlmacen) {
		this.codAlmacen = codAlmacen;
	}

	public String getNomAlmacen() {
		return nomAlmacen;
	}

	public void setNomAlmacen(String nomAlmacen) {
		this.nomAlmacen = nomAlmacen;
	}

	public BigDecimal getSaldoMinimo() {
		return saldoMinimo;
	}

	public void setSaldoMinimo(BigDecimal saldoMinimo) {
		this.saldoMinimo = saldoMinimo;
	}

	public BigDecimal getSaldoMaximo() {
		return saldoMaximo;
	}

	public void setSaldoMaximo(BigDecimal saldoMaximo) {
		this.saldoMaximo = saldoMaximo;
	}

	public String getProveedor() {
		return proveedor;
	}

	public void setProveedor(String proveedor) {
		this.proveedor = proveedor;
	}
}