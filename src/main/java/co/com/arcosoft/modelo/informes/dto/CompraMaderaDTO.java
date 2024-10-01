package co.com.arcosoft.modelo.informes.dto;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

public class CompraMaderaDTO {

	private BigInteger datCompraMaderaId;
	private Date fechaRegistro;
	private BigInteger consecutivo;
	private String numFactura;
	private String codProveedor;
	private String nomProveedor;
	private BigDecimal valorFactura;
	private BigDecimal valorIva;
	private BigDecimal valorDescuento;
	private String detalleNota;
	private String tipoMoneda;
	private BigDecimal tazaConversion;
	private String estado;
	private String usuario;
	private String transFactura;
	private String transNguia;
	private BigDecimal transValorFlete;
	private String placa;
	private String vehiculo;
	private String nomConductor;
	private String cedulaConductor;
	private String salvoconducto;
	private String cubicado;
	private String procedencia;
	private BigDecimal anticipo;

	private BigDecimal valorAbonado;
	private BigDecimal valorTotalAbonado;
	
	private String colorPago;
	
	private	BigInteger	precio_prom_madera_id	;
	private	BigInteger	madera_id	;
	private	BigInteger	almacen_id	;
	private	BigInteger	dat_compra_madera_id	;
	private	BigInteger	unidad_medida	;
	private	BigInteger	consecutivo_detalle;
	private	BigDecimal	cantidad_compra	;
	private	BigDecimal	costo_total	;
	private	BigDecimal	grosor_espesor	;
	private	BigDecimal	pulgadas	;
	private	BigInteger	concepto_kardex_id	;
	private	String	tipo_movimiento	;
	private	String	transportadora_factura	;
	private	String	transportadora_nguia	;
	private	BigDecimal	transportadora_valor_flete	;
	private	BigDecimal	porc_iva	;
	private	BigDecimal	valor_iva	;
	private	BigDecimal	valor_unitario	;
	private	String	info_adicional	;
	private	String	info_adicional2	;
	private	Date	fecha_inicial	;
	private	String	forma_presentacion	;
	private	BigDecimal	volumen	;
	private	BigDecimal	diametro_menos_troza	;
	private	BigDecimal	largo_troza	;
	private	BigDecimal	ancho	;
	private	BigDecimal	grueso	;
	private	BigDecimal	largo	;
	private	String	cod_madera	;
	private	String	nom_madera	;
	private	String	cod_almacen	;
	private	String	nom_almacen	;
	private	String	cod_concepto_kardex	;
	private	String	nom_concepto_kardex	;
	private	String	cod_udad_med	;

	private BigDecimal valorRetefuente; 
	private String concepto;
	private BigDecimal subTotalFactura;
	private BigDecimal anio;
	private BigDecimal mes;
	private String mesCorto;
	private String anioMes;
	private String destinoProduccion;
	
	private BigDecimal pulgadasProveedor;
	
	
	
	

	public BigDecimal getPulgadasProveedor() {
		return pulgadasProveedor;
	}

	public void setPulgadasProveedor(BigDecimal pulgadasProveedor) {
		this.pulgadasProveedor = pulgadasProveedor;
	}

	public String getDestinoProduccion() {
		return destinoProduccion;
	}

	public void setDestinoProduccion(String destinoProduccion) {
		this.destinoProduccion = destinoProduccion;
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

	public String getMesCorto() {
		return mesCorto;
	}

	public String getAnioMes() {
		return anioMes;
	}

	
	public void setMes(BigDecimal mes) {
		this.mes = mes;
	}

	public void setMesCorto(String mesCorto) {
		this.mesCorto = mesCorto;
	}

	public void setAnioMes(String anioMes) {
		this.anioMes = anioMes;
	}

	public BigDecimal getSubTotalFactura() {
		return subTotalFactura;
	}

	public void setSubTotalFactura(BigDecimal subTotalFactura) {
		this.subTotalFactura = subTotalFactura;
	}

	public String getConcepto() {
		return concepto;
	}

	public void setConcepto(String concepto) {
		this.concepto = concepto;
	}

	public BigDecimal getValorRetefuente() {
		return valorRetefuente;
	}

	public void setValorRetefuente(BigDecimal valorRetefuente) {
		this.valorRetefuente = valorRetefuente;
	}

	public BigInteger getPrecio_prom_madera_id() {
		return precio_prom_madera_id;
	}

	public void setPrecio_prom_madera_id(BigInteger precio_prom_madera_id) {
		this.precio_prom_madera_id = precio_prom_madera_id;
	}

	public BigInteger getMadera_id() {
		return madera_id;
	}

	public void setMadera_id(BigInteger madera_id) {
		this.madera_id = madera_id;
	}

	public BigInteger getAlmacen_id() {
		return almacen_id;
	}

	public void setAlmacen_id(BigInteger almacen_id) {
		this.almacen_id = almacen_id;
	}

	public BigInteger getDat_compra_madera_id() {
		return dat_compra_madera_id;
	}

	public void setDat_compra_madera_id(BigInteger dat_compra_madera_id) {
		this.dat_compra_madera_id = dat_compra_madera_id;
	}

	public BigInteger getUnidad_medida() {
		return unidad_medida;
	}

	public void setUnidad_medida(BigInteger unidad_medida) {
		this.unidad_medida = unidad_medida;
	}

	public BigInteger getConsecutivo_detalle() {
		return consecutivo_detalle;
	}

	public void setConsecutivo_detalle(BigInteger consecutivo_detalle) {
		this.consecutivo_detalle = consecutivo_detalle;
	}

	public BigDecimal getCantidad_compra() {
		return cantidad_compra;
	}

	public void setCantidad_compra(BigDecimal cantidad_compra) {
		this.cantidad_compra = cantidad_compra;
	}

	public BigDecimal getCosto_total() {
		return costo_total;
	}

	public void setCosto_total(BigDecimal costo_total) {
		this.costo_total = costo_total;
	}

	public BigDecimal getGrosor_espesor() {
		return grosor_espesor;
	}

	public void setGrosor_espesor(BigDecimal grosor_espesor) {
		this.grosor_espesor = grosor_espesor;
	}

	public BigDecimal getPulgadas() {
		return pulgadas;
	}

	public void setPulgadas(BigDecimal pulgadas) {
		this.pulgadas = pulgadas;
	}

	public BigInteger getConcepto_kardex_id() {
		return concepto_kardex_id;
	}

	public void setConcepto_kardex_id(BigInteger concepto_kardex_id) {
		this.concepto_kardex_id = concepto_kardex_id;
	}

	public String getTipo_movimiento() {
		return tipo_movimiento;
	}

	public void setTipo_movimiento(String tipo_movimiento) {
		this.tipo_movimiento = tipo_movimiento;
	}

	public String getTransportadora_factura() {
		return transportadora_factura;
	}

	public void setTransportadora_factura(String transportadora_factura) {
		this.transportadora_factura = transportadora_factura;
	}

	public String getTransportadora_nguia() {
		return transportadora_nguia;
	}

	public void setTransportadora_nguia(String transportadora_nguia) {
		this.transportadora_nguia = transportadora_nguia;
	}

	public BigDecimal getTransportadora_valor_flete() {
		return transportadora_valor_flete;
	}

	public void setTransportadora_valor_flete(BigDecimal transportadora_valor_flete) {
		this.transportadora_valor_flete = transportadora_valor_flete;
	}

	public BigDecimal getPorc_iva() {
		return porc_iva;
	}

	public void setPorc_iva(BigDecimal porc_iva) {
		this.porc_iva = porc_iva;
	}

	public BigDecimal getValor_iva() {
		return valor_iva;
	}

	public void setValor_iva(BigDecimal valor_iva) {
		this.valor_iva = valor_iva;
	}

	public BigDecimal getValor_unitario() {
		return valor_unitario;
	}

	public void setValor_unitario(BigDecimal valor_unitario) {
		this.valor_unitario = valor_unitario;
	}

	public String getInfo_adicional() {
		return info_adicional;
	}

	public void setInfo_adicional(String info_adicional) {
		this.info_adicional = info_adicional;
	}

	public String getInfo_adicional2() {
		return info_adicional2;
	}

	public void setInfo_adicional2(String info_adicional2) {
		this.info_adicional2 = info_adicional2;
	}

	public Date getFecha_inicial() {
		return fecha_inicial;
	}

	public void setFecha_inicial(Date fecha_inicial) {
		this.fecha_inicial = fecha_inicial;
	}

	public String getForma_presentacion() {
		return forma_presentacion;
	}

	public void setForma_presentacion(String forma_presentacion) {
		this.forma_presentacion = forma_presentacion;
	}

	public BigDecimal getVolumen() {
		return volumen;
	}

	public void setVolumen(BigDecimal volumen) {
		this.volumen = volumen;
	}

	public BigDecimal getDiametro_menos_troza() {
		return diametro_menos_troza;
	}

	public void setDiametro_menos_troza(BigDecimal diametro_menos_troza) {
		this.diametro_menos_troza = diametro_menos_troza;
	}

	public BigDecimal getLargo_troza() {
		return largo_troza;
	}

	public void setLargo_troza(BigDecimal largo_troza) {
		this.largo_troza = largo_troza;
	}

	public BigDecimal getAncho() {
		return ancho;
	}

	public void setAncho(BigDecimal ancho) {
		this.ancho = ancho;
	}

	public BigDecimal getGrueso() {
		return grueso;
	}

	public void setGrueso(BigDecimal grueso) {
		this.grueso = grueso;
	}

	public BigDecimal getLargo() {
		return largo;
	}

	public void setLargo(BigDecimal largo) {
		this.largo = largo;
	}

	public String getCod_madera() {
		return cod_madera;
	}

	public void setCod_madera(String cod_madera) {
		this.cod_madera = cod_madera;
	}

	public String getNom_madera() {
		return nom_madera;
	}

	public void setNom_madera(String nom_madera) {
		this.nom_madera = nom_madera;
	}

	public String getCod_almacen() {
		return cod_almacen;
	}

	public void setCod_almacen(String cod_almacen) {
		this.cod_almacen = cod_almacen;
	}

	public String getNom_almacen() {
		return nom_almacen;
	}

	public void setNom_almacen(String nom_almacen) {
		this.nom_almacen = nom_almacen;
	}

	public String getCod_concepto_kardex() {
		return cod_concepto_kardex;
	}

	public void setCod_concepto_kardex(String cod_concepto_kardex) {
		this.cod_concepto_kardex = cod_concepto_kardex;
	}

	public String getNom_concepto_kardex() {
		return nom_concepto_kardex;
	}

	public void setNom_concepto_kardex(String nom_concepto_kardex) {
		this.nom_concepto_kardex = nom_concepto_kardex;
	}

	public String getCod_udad_med() {
		return cod_udad_med;
	}

	public void setCod_udad_med(String cod_udad_med) {
		this.cod_udad_med = cod_udad_med;
	}

	public BigInteger getDatCompraMaderaId() {
		return datCompraMaderaId;
	}

	public void setDatCompraMaderaId(BigInteger datCompraMaderaId) {
		this.datCompraMaderaId = datCompraMaderaId;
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

	public String getNumFactura() {
		return numFactura;
	}

	public void setNumFactura(String numFactura) {
		this.numFactura = numFactura;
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

	public BigDecimal getValorFactura() {
		return valorFactura;
	}

	public void setValorFactura(BigDecimal valorFactura) {
		this.valorFactura = valorFactura;
	}

	public BigDecimal getValorIva() {
		return valorIva;
	}

	public void setValorIva(BigDecimal valorIva) {
		this.valorIva = valorIva;
	}

	public BigDecimal getValorDescuento() {
		return valorDescuento;
	}

	public void setValorDescuento(BigDecimal valorDescuento) {
		this.valorDescuento = valorDescuento;
	}

	public String getDetalleNota() {
		return detalleNota;
	}

	public void setDetalleNota(String detalleNota) {
		this.detalleNota = detalleNota;
	}

	public String getTipoMoneda() {
		return tipoMoneda;
	}

	public void setTipoMoneda(String tipoMoneda) {
		this.tipoMoneda = tipoMoneda;
	}

	public BigDecimal getTazaConversion() {
		return tazaConversion;
	}

	public void setTazaConversion(BigDecimal tazaConversion) {
		this.tazaConversion = tazaConversion;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getTransFactura() {
		return transFactura;
	}

	public void setTransFactura(String transFactura) {
		this.transFactura = transFactura;
	}

	public String getTransNguia() {
		return transNguia;
	}

	public void setTransNguia(String transNguia) {
		this.transNguia = transNguia;
	}

	public BigDecimal getTransValorFlete() {
		return transValorFlete;
	}

	public void setTransValorFlete(BigDecimal transValorFlete) {
		this.transValorFlete = transValorFlete;
	}

	public String getPlaca() {
		return placa;
	}

	public void setPlaca(String placa) {
		this.placa = placa;
	}

	public String getVehiculo() {
		return vehiculo;
	}

	public void setVehiculo(String vehiculo) {
		this.vehiculo = vehiculo;
	}

	public String getNomConductor() {
		return nomConductor;
	}

	public void setNomConductor(String nomConductor) {
		this.nomConductor = nomConductor;
	}

	public String getCedulaConductor() {
		return cedulaConductor;
	}

	public void setCedulaConductor(String cedulaConductor) {
		this.cedulaConductor = cedulaConductor;
	}

	public String getSalvoconducto() {
		return salvoconducto;
	}

	public void setSalvoconducto(String salvoconducto) {
		this.salvoconducto = salvoconducto;
	}

	public String getCubicado() {
		return cubicado;
	}

	public void setCubicado(String cubicado) {
		this.cubicado = cubicado;
	}

	public String getProcedencia() {
		return procedencia;
	}

	public void setProcedencia(String procedencia) {
		this.procedencia = procedencia;
	}

	public BigDecimal getAnticipo() {
		return anticipo;
	}

	public void setAnticipo(BigDecimal anticipo) {
		this.anticipo = anticipo;
	}

	public BigDecimal getValorAbonado() {
		return valorAbonado;
	}

	public void setValorAbonado(BigDecimal valorAbonado) {
		this.valorAbonado = valorAbonado;
	}

	public BigDecimal getValorTotalAbonado() {
		return valorTotalAbonado;
	}

	public void setValorTotalAbonado(BigDecimal valorTotalAbonado) {
		this.valorTotalAbonado = valorTotalAbonado;
	}

	public String getColorPago() {
		return colorPago;
	}

	public void setColorPago(String colorPago) {
		this.colorPago = colorPago;
	}
}
