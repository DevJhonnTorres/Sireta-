package co.com.arcosoft.modelo.informes.dto;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

public class CotizacionesMaderaDTO {

	public BigInteger datCotizacionMaderaId;
	public BigInteger persEmprId;
	public String fechaCreacion;
	public String fechaModificacion;
	public Date fechaRegistro;
	public BigInteger consecutivo;
	public String solicitante;
	public BigInteger productoId;
	public BigInteger udadMedId;
	public BigDecimal totalPulgadas;
	public BigDecimal porcCobertura;
	public BigDecimal valorCobertura;
	public BigDecimal pulgSinCobertura;
	public BigDecimal precPulgMadera;
	public BigDecimal formaPago;
	public BigInteger tipoProductoId;
	public BigDecimal subTotalCostoFact;
	public BigDecimal costManoObra;
	public BigDecimal costVentaManObra;
	public BigDecimal costCif;
	public BigDecimal porcCostFinanciero;
	public BigDecimal costFinanciero;
	public BigDecimal totalCostVentMoCifFinan;
	public BigDecimal totalCostAdmonFinan;
	public BigDecimal totalCostGastos;
	public BigDecimal normaNif;
	public BigDecimal porcUtilidadAntImp;
	public BigDecimal utilidadAntImp;
	public BigDecimal porcImpRenta;
	public BigDecimal provImpRenta;
	public BigDecimal utilidadNeta;
	public BigDecimal precioVentAntFelte;
	public BigDecimal valTransporte;
	public BigDecimal valComisiones;
	public BigDecimal valMateriales;
	public BigDecimal precioVenta;
	public BigInteger compania;
	public BigInteger usuarioDigitacion;
	public BigInteger usuarioModificacion;
	public String estado;
	public String observacionAnular;
	public String codCliente;
	public String nomCliente;
	public String nomProdTerminado;
	public String codProdTerminado;
	public String codUmProdTerminado;
	public String nomUmProdTerminado;
	public String usuCreacionCotizacion;
	public String usuModificacionCotizacion;

	public BigInteger getDatCotizacionMaderaId() {
		return datCotizacionMaderaId;
	}

	public void setDatCotizacionMaderaId(BigInteger datCotizacionMaderaId) {
		this.datCotizacionMaderaId = datCotizacionMaderaId;
	}

	public BigInteger getPersEmprId() {
		return persEmprId;
	}

	public void setPersEmprId(BigInteger persEmprId) {
		this.persEmprId = persEmprId;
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

	public Date getFechaRegistro() {
		return fechaRegistro;
	}

	public void setFechaRegistro(Date fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}

	public BigInteger getConsecutivo() {
		return consecutivo;
	}

	public void setConsecutivo(BigInteger consecutivo) {
		this.consecutivo = consecutivo;
	}

	public String getSolicitante() {
		return solicitante;
	}

	public void setSolicitante(String solicitante) {
		this.solicitante = solicitante;
	}

	public BigInteger getProductoId() {
		return productoId;
	}

	public void setProductoId(BigInteger productoId) {
		this.productoId = productoId;
	}

	public BigInteger getUdadMedId() {
		return udadMedId;
	}

	public void setUdadMedId(BigInteger udadMedId) {
		this.udadMedId = udadMedId;
	}

	public BigDecimal getTotalPulgadas() {
		return totalPulgadas;
	}

	public void setTotalPulgadas(BigDecimal totalPulgadas) {
		this.totalPulgadas = totalPulgadas;
	}

	public BigDecimal getPorcCobertura() {
		return porcCobertura;
	}

	public void setPorcCobertura(BigDecimal porcCobertura) {
		this.porcCobertura = porcCobertura;
	}

	public BigDecimal getValorCobertura() {
		return valorCobertura;
	}

	public void setValorCobertura(BigDecimal valorCobertura) {
		this.valorCobertura = valorCobertura;
	}

	public BigDecimal getPulgSinCobertura() {
		return pulgSinCobertura;
	}

	public void setPulgSinCobertura(BigDecimal pulgSinCobertura) {
		this.pulgSinCobertura = pulgSinCobertura;
	}

	public BigDecimal getPrecPulgMadera() {
		return precPulgMadera;
	}

	public void setPrecPulgMadera(BigDecimal precPulgMadera) {
		this.precPulgMadera = precPulgMadera;
	}

	public BigDecimal getFormaPago() {
		return formaPago;
	}

	public void setFormaPago(BigDecimal formaPago) {
		this.formaPago = formaPago;
	}

	public BigInteger getTipoProductoId() {
		return tipoProductoId;
	}

	public void setTipoProductoId(BigInteger tipoProductoId) {
		this.tipoProductoId = tipoProductoId;
	}

	public BigDecimal getSubTotalCostoFact() {
		return subTotalCostoFact;
	}

	public void setSubTotalCostoFact(BigDecimal subTotalCostoFact) {
		this.subTotalCostoFact = subTotalCostoFact;
	}

	public BigDecimal getCostManoObra() {
		return costManoObra;
	}

	public void setCostManoObra(BigDecimal costManoObra) {
		this.costManoObra = costManoObra;
	}

	public BigDecimal getCostVentaManObra() {
		return costVentaManObra;
	}

	public void setCostVentaManObra(BigDecimal costVentaManObra) {
		this.costVentaManObra = costVentaManObra;
	}

	public BigDecimal getCostCif() {
		return costCif;
	}

	public void setCostCif(BigDecimal costCif) {
		this.costCif = costCif;
	}

	public BigDecimal getPorcCostFinanciero() {
		return porcCostFinanciero;
	}

	public void setPorcCostFinanciero(BigDecimal porcCostFinanciero) {
		this.porcCostFinanciero = porcCostFinanciero;
	}

	public BigDecimal getCostFinanciero() {
		return costFinanciero;
	}

	public void setCostFinanciero(BigDecimal costFinanciero) {
		this.costFinanciero = costFinanciero;
	}

	public BigDecimal getTotalCostVentMoCifFinan() {
		return totalCostVentMoCifFinan;
	}

	public void setTotalCostVentMoCifFinan(BigDecimal totalCostVentMoCifFinan) {
		this.totalCostVentMoCifFinan = totalCostVentMoCifFinan;
	}

	public BigDecimal getTotalCostAdmonFinan() {
		return totalCostAdmonFinan;
	}

	public void setTotalCostAdmonFinan(BigDecimal totalCostAdmonFinan) {
		this.totalCostAdmonFinan = totalCostAdmonFinan;
	}

	public BigDecimal getTotalCostGastos() {
		return totalCostGastos;
	}

	public void setTotalCostGastos(BigDecimal totalCostGastos) {
		this.totalCostGastos = totalCostGastos;
	}

	public BigDecimal getNormaNif() {
		return normaNif;
	}

	public void setNormaNif(BigDecimal normaNif) {
		this.normaNif = normaNif;
	}

	public BigDecimal getPorcUtilidadAntImp() {
		return porcUtilidadAntImp;
	}

	public void setPorcUtilidadAntImp(BigDecimal porcUtilidadAntImp) {
		this.porcUtilidadAntImp = porcUtilidadAntImp;
	}

	public BigDecimal getUtilidadAntImp() {
		return utilidadAntImp;
	}

	public void setUtilidadAntImp(BigDecimal utilidadAntImp) {
		this.utilidadAntImp = utilidadAntImp;
	}

	public BigDecimal getPorcImpRenta() {
		return porcImpRenta;
	}

	public void setPorcImpRenta(BigDecimal porcImpRenta) {
		this.porcImpRenta = porcImpRenta;
	}

	public BigDecimal getProvImpRenta() {
		return provImpRenta;
	}

	public void setProvImpRenta(BigDecimal provImpRenta) {
		this.provImpRenta = provImpRenta;
	}

	public BigDecimal getUtilidadNeta() {
		return utilidadNeta;
	}

	public void setUtilidadNeta(BigDecimal utilidadNeta) {
		this.utilidadNeta = utilidadNeta;
	}

	public BigDecimal getPrecioVentAntFelte() {
		return precioVentAntFelte;
	}

	public void setPrecioVentAntFelte(BigDecimal precioVentAntFelte) {
		this.precioVentAntFelte = precioVentAntFelte;
	}

	public BigDecimal getValTransporte() {
		return valTransporte;
	}

	public void setValTransporte(BigDecimal valTransporte) {
		this.valTransporte = valTransporte;
	}

	public BigDecimal getValComisiones() {
		return valComisiones;
	}

	public void setValComisiones(BigDecimal valComisiones) {
		this.valComisiones = valComisiones;
	}

	public BigDecimal getValMateriales() {
		return valMateriales;
	}

	public void setValMateriales(BigDecimal valMateriales) {
		this.valMateriales = valMateriales;
	}

	public BigDecimal getPrecioVenta() {
		return precioVenta;
	}

	public void setPrecioVenta(BigDecimal precioVenta) {
		this.precioVenta = precioVenta;
	}

	public BigInteger getCompania() {
		return compania;
	}

	public void setCompania(BigInteger compania) {
		this.compania = compania;
	}

	public BigInteger getUsuarioDigitacion() {
		return usuarioDigitacion;
	}

	public void setUsuarioDigitacion(BigInteger usuarioDigitacion) {
		this.usuarioDigitacion = usuarioDigitacion;
	}

	public BigInteger getUsuarioModificacion() {
		return usuarioModificacion;
	}

	public void setUsuarioModificacion(BigInteger usuarioModificacion) {
		this.usuarioModificacion = usuarioModificacion;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getObservacionAnular() {
		return observacionAnular;
	}

	public void setObservacionAnular(String observacionAnular) {
		this.observacionAnular = observacionAnular;
	}

	public String getCodCliente() {
		return codCliente;
	}

	public void setCodCliente(String codCliente) {
		this.codCliente = codCliente;
	}

	public String getNomCliente() {
		return nomCliente;
	}

	public void setNomCliente(String nomCliente) {
		this.nomCliente = nomCliente;
	}

	public String getNomProdTerminado() {
		return nomProdTerminado;
	}

	public void setNomProdTerminado(String nomProdTerminado) {
		this.nomProdTerminado = nomProdTerminado;
	}

	public String getCodProdTerminado() {
		return codProdTerminado;
	}

	public void setCodProdTerminado(String codProdTerminado) {
		this.codProdTerminado = codProdTerminado;
	}

	public String getCodUmProdTerminado() {
		return codUmProdTerminado;
	}

	public void setCodUmProdTerminado(String codUmProdTerminado) {
		this.codUmProdTerminado = codUmProdTerminado;
	}

	public String getNomUmProdTerminado() {
		return nomUmProdTerminado;
	}

	public void setNomUmProdTerminado(String nomUmProdTerminado) {
		this.nomUmProdTerminado = nomUmProdTerminado;
	}

	public String getUsuCreacionCotizacion() {
		return usuCreacionCotizacion;
	}

	public void setUsuCreacionCotizacion(String usuCreacionCotizacion) {
		this.usuCreacionCotizacion = usuCreacionCotizacion;
	}

	public String getUsuModificacionCotizacion() {
		return usuModificacionCotizacion;
	}

	public void setUsuModificacionCotizacion(String usuModificacionCotizacion) {
		this.usuModificacionCotizacion = usuModificacionCotizacion;
	}
}