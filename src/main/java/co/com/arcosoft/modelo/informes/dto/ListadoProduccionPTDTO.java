package co.com.arcosoft.modelo.informes.dto;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

public class ListadoProduccionPTDTO {

	private BigInteger idRegistro;
	private BigInteger documento;
	private String estado;
	private Date fechaRegistro;
	private String solicitante;
	private String proveedor;
	private String estadoOrden;
	private String estadoOrdenLargo;

	private String estadoBoton;
	private String estadoBotonOrden;

	private String codProducto;
	private String nomProducto;
	private String nomUdadMed;
	private BigDecimal valorUnitario;
	private BigDecimal valorIva;
	private BigDecimal costoTotal;
	private String usuarioDigitacion;
	private String usuarioAutorizacion;
	private String usuarioCierre;
	private String usuarioAnulacion;
	private Date fechaCierre;
	private Date fechaAprobacion;
	private BigDecimal cantidadSolicitada;
	private String detalle;
	private String maquinaAsociada;
	private String prioridad;
	private String claseSolicitud;
	private String tipoPedido;
	private BigDecimal saldoActual;
	private BigDecimal stockMinimo;

	private BigDecimal cantidadSolicitadaMec;

	private String cliente;

	private BigInteger proveedor_id;
	private BigInteger cliente_id;
	private BigInteger ciudad_id;
	private BigInteger tienda_id;
	private BigInteger tipo_venta_id;
	private BigInteger solicitante_id;
	private BigInteger empresa_transporte_id;
	private Date fecha_est_entrega;
	private BigDecimal num_dias_entrega;
	private Date fecha_ped;
	private BigInteger producto_id;
	private BigInteger varied_id;
	private BigInteger empaque_id;
	private BigDecimal cantidad_cajas;
	private BigDecimal cantidad_branches;
	private BigInteger unidadMedidaId;
	private BigDecimal peso;
	
	private String nombreTipoVenta;
	private String tipoTransporte;
	
	private String tipoFruta;
	private String variedad;
	
	private String ciudad;
	private String descripcionProduccion;
	private BigInteger idDetalle;
	
	private String codCliente;
	private String nomEmpaque;
	private String nomEmbalaje;
	private String dimension;
	private BigDecimal cantidad_cajas2;
	 
	private String dirCliente;
	private String documentoResponsable;
	private String mesDiaDespacho;
	
	
	private BigInteger idGeneralOpedido ;
	private BigInteger idDetalleOpedido;
	private BigInteger documentoPedido;
	private String	descripcionPedido;
	private BigDecimal cantidadKilos;
	private BigDecimal cantidadTotalPedido;
	private String documentoCliente;
	
	
	public String getDocumentoCliente() {
		return documentoCliente;
	}



	public void setDocumentoCliente(String documentoCliente) {
		this.documentoCliente = documentoCliente;
	}



	public BigDecimal getCantidadTotalPedido() {
		return cantidadTotalPedido;
	}



	public void setCantidadTotalPedido(BigDecimal cantidadTotalPedido) {
		this.cantidadTotalPedido = cantidadTotalPedido;
	}



	public BigDecimal getCantidadKilos() {
		return cantidadKilos;
	}



	public void setCantidadKilos(BigDecimal cantidadKilos) {
		this.cantidadKilos = cantidadKilos;
	}



	public BigInteger getIdGeneralOpedido() {
		return idGeneralOpedido;
	}



	public BigInteger getIdDetalleOpedido() {
		return idDetalleOpedido;
	}



	public BigInteger getDocumentoPedido() {
		return documentoPedido;
	}



	public String getDescripcionPedido() {
		return descripcionPedido;
	}



	public void setIdGeneralOpedido(BigInteger idGeneralOpedido) {
		this.idGeneralOpedido = idGeneralOpedido;
	}



	public void setIdDetalleOpedido(BigInteger idDetalleOpedido) {
		this.idDetalleOpedido = idDetalleOpedido;
	}



	public void setDocumentoPedido(BigInteger documentoPedido) {
		this.documentoPedido = documentoPedido;
	}



	public void setDescripcionPedido(String descripcionPedido) {
		this.descripcionPedido = descripcionPedido;
	}



	public String getDirCliente() {
		return dirCliente;
	}



	public String getDocumentoResponsable() {
		return documentoResponsable;
	}



	public String getMesDiaDespacho() {
		return mesDiaDespacho;
	}



	public void setDirCliente(String dirCliente) {
		this.dirCliente = dirCliente;
	}



	public void setDocumentoResponsable(String documentoResponsable) {
		this.documentoResponsable = documentoResponsable;
	}



	public void setMesDiaDespacho(String mesDiaDespacho) {
		this.mesDiaDespacho = mesDiaDespacho;
	}



	public String getCodCliente() {
		return codCliente;
	}



	public String getNomEmpaque() {
		return nomEmpaque;
	}



	public String getNomEmbalaje() {
		return nomEmbalaje;
	}



	public String getDimension() {
		return dimension;
	}



	public BigDecimal getCantidad_cajas2() {
		return cantidad_cajas2;
	}



	public void setCodCliente(String codCliente) {
		this.codCliente = codCliente;
	}



	public void setNomEmpaque(String nomEmpaque) {
		this.nomEmpaque = nomEmpaque;
	}



	public void setNomEmbalaje(String nomEmbalaje) {
		this.nomEmbalaje = nomEmbalaje;
	}



	public void setDimension(String dimension) {
		this.dimension = dimension;
	}



	public void setCantidad_cajas2(BigDecimal cantidad_cajas2) {
		this.cantidad_cajas2 = cantidad_cajas2;
	}



	public String getDescripcionProduccion() {
		return descripcionProduccion;
	}



	public void setDescripcionProduccion(String descripcionProduccion) {
		this.descripcionProduccion = descripcionProduccion;
	}



	public String getCiudad() {
		return ciudad;
	}

 

	public BigInteger getIdDetalle() {
		return idDetalle;
	}

	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}

	 
	public void setIdDetalle(BigInteger idDetalle) {
		this.idDetalle = idDetalle;
	}

	public BigDecimal getPeso() {
		return peso;
	}

	public String getNombreTipoVenta() {
		return nombreTipoVenta;
	}

	public String getTipoTransporte() {
		return tipoTransporte;
	}

	public String getTipoFruta() {
		return tipoFruta;
	}

	public String getVariedad() {
		return variedad;
	}

	public void setPeso(BigDecimal peso) {
		this.peso = peso;
	}

	public void setNombreTipoVenta(String nombreTipoVenta) {
		this.nombreTipoVenta = nombreTipoVenta;
	}

	public void setTipoTransporte(String tipoTransporte) {
		this.tipoTransporte = tipoTransporte;
	}

	public void setTipoFruta(String tipoFruta) {
		this.tipoFruta = tipoFruta;
	}

	public void setVariedad(String variedad) {
		this.variedad = variedad;
	}

	public BigInteger getUnidadMedidaId() {
		return unidadMedidaId;
	}

	public void setUnidadMedidaId(BigInteger unidadMedidaId) {
		this.unidadMedidaId = unidadMedidaId;
	}

	public BigInteger getProveedor_id() {
		return proveedor_id;
	}

	public BigInteger getCliente_id() {
		return cliente_id;
	}

	public BigInteger getCiudad_id() {
		return ciudad_id;
	}

	public BigInteger getTienda_id() {
		return tienda_id;
	}

	public BigInteger getTipo_venta_id() {
		return tipo_venta_id;
	}

	public BigInteger getSolicitante_id() {
		return solicitante_id;
	}

	public BigInteger getEmpresa_transporte_id() {
		return empresa_transporte_id;
	}

	public Date getFecha_est_entrega() {
		return fecha_est_entrega;
	}

	public BigDecimal getNum_dias_entrega() {
		return num_dias_entrega;
	}

	public Date getFecha_ped() {
		return fecha_ped;
	}

	public BigInteger getProducto_id() {
		return producto_id;
	}

	public BigInteger getVaried_id() {
		return varied_id;
	}

	public BigInteger getEmpaque_id() {
		return empaque_id;
	}

	public BigDecimal getCantidad_cajas() {
		return cantidad_cajas;
	}

	public BigDecimal getCantidad_branches() {
		return cantidad_branches;
	}

	public void setProveedor_id(BigInteger proveedor_id) {
		this.proveedor_id = proveedor_id;
	}

	public void setCliente_id(BigInteger cliente_id) {
		this.cliente_id = cliente_id;
	}

	public void setCiudad_id(BigInteger ciudad_id) {
		this.ciudad_id = ciudad_id;
	}

	public void setTienda_id(BigInteger tienda_id) {
		this.tienda_id = tienda_id;
	}

	public void setTipo_venta_id(BigInteger tipo_venta_id) {
		this.tipo_venta_id = tipo_venta_id;
	}

	public void setSolicitante_id(BigInteger solicitante_id) {
		this.solicitante_id = solicitante_id;
	}

	public void setEmpresa_transporte_id(BigInteger empresa_transporte_id) {
		this.empresa_transporte_id = empresa_transporte_id;
	}

	public void setFecha_est_entrega(Date fecha_est_entrega) {
		this.fecha_est_entrega = fecha_est_entrega;
	}

	public void setNum_dias_entrega(BigDecimal num_dias_entrega) {
		this.num_dias_entrega = num_dias_entrega;
	}

	public void setFecha_ped(Date fecha_ped) {
		this.fecha_ped = fecha_ped;
	}

	public void setProducto_id(BigInteger producto_id) {
		this.producto_id = producto_id;
	}

	public void setVaried_id(BigInteger varied_id) {
		this.varied_id = varied_id;
	}

	public void setEmpaque_id(BigInteger empaque_id) {
		this.empaque_id = empaque_id;
	}

	public void setCantidad_cajas(BigDecimal cantidad_cajas) {
		this.cantidad_cajas = cantidad_cajas;
	}

	public void setCantidad_branches(BigDecimal cantidad_branches) {
		this.cantidad_branches = cantidad_branches;
	}

	public String getCliente() {
		return cliente;
	}

	public void setCliente(String cliente) {
		this.cliente = cliente;
	}

	public BigDecimal getCantidadSolicitadaMec() {
		return cantidadSolicitadaMec;
	}

	public void setCantidadSolicitadaMec(BigDecimal cantidadSolicitadaMec) {
		this.cantidadSolicitadaMec = cantidadSolicitadaMec;
	}

	public BigDecimal getStockMinimo() {
		return stockMinimo;
	}

	public void setStockMinimo(BigDecimal stockMinimo) {
		this.stockMinimo = stockMinimo;
	}

	public BigDecimal getSaldoActual() {
		return saldoActual;
	}

	public void setSaldoActual(BigDecimal saldoActual) {
		this.saldoActual = saldoActual;
	}

	public String getTipoPedido() {
		return tipoPedido;
	}

	public void setTipoPedido(String tipoPedido) {
		this.tipoPedido = tipoPedido;
	}

	public BigDecimal getCantidadSolicitada() {
		return cantidadSolicitada;
	}

	public void setCantidadSolicitada(BigDecimal cantidadSolicitada) {
		this.cantidadSolicitada = cantidadSolicitada;
	}

	public String getDetalle() {
		return detalle;
	}

	public void setDetalle(String detalle) {
		this.detalle = detalle;
	}

	public String getMaquinaAsociada() {
		return maquinaAsociada;
	}

	public void setMaquinaAsociada(String maquinaAsociada) {
		this.maquinaAsociada = maquinaAsociada;
	}

	public String getPrioridad() {
		return prioridad;
	}

	public void setPrioridad(String prioridad) {
		this.prioridad = prioridad;
	}

	public String getClaseSolicitud() {
		return claseSolicitud;
	}

	public void setClaseSolicitud(String claseSolicitud) {
		this.claseSolicitud = claseSolicitud;
	}

	public BigInteger getIdRegistro() {
		return idRegistro;
	}

	public void setIdRegistro(BigInteger idRegistro) {
		this.idRegistro = idRegistro;
	}

	public BigInteger getDocumento() {
		return documento;
	}

	public void setDocumento(BigInteger documento) {
		this.documento = documento;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public Date getFechaRegistro() {
		return fechaRegistro;
	}

	public void setFechaRegistro(Date fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}

	public String getSolicitante() {
		return solicitante;
	}

	public void setSolicitante(String solicitante) {
		this.solicitante = solicitante;
	}

	public String getProveedor() {
		return proveedor;
	}

	public void setProveedor(String proveedor) {
		this.proveedor = proveedor;
	}

	public String getEstadoBoton() {
		return estadoBoton;
	}

	public void setEstadoBoton(String estadoBoton) {
		this.estadoBoton = estadoBoton;
	}

	public String getEstadoOrden() {
		return estadoOrden;
	}

	public void setEstadoOrden(String estadoOrden) {
		this.estadoOrden = estadoOrden;
	}

	public String getEstadoBotonOrden() {
		return estadoBotonOrden;
	}

	public void setEstadoBotonOrden(String estadoBotonOrden) {
		this.estadoBotonOrden = estadoBotonOrden;
	}

	public String getEstadoOrdenLargo() {
		return estadoOrdenLargo;
	}

	public void setEstadoOrdenLargo(String estadoOrdenLargo) {
		this.estadoOrdenLargo = estadoOrdenLargo;
	}

	public String getCodProducto() {
		return codProducto;
	}

	public void setCodProducto(String codProducto) {
		this.codProducto = codProducto;
	}

	public String getNomProducto() {
		return nomProducto;
	}

	public void setNomProducto(String nomProducto) {
		this.nomProducto = nomProducto;
	}

	public String getNomUdadMed() {
		return nomUdadMed;
	}

	public void setNomUdadMed(String nomUdadMed) {
		this.nomUdadMed = nomUdadMed;
	}

	public BigDecimal getValorUnitario() {
		return valorUnitario;
	}

	public void setValorUnitario(BigDecimal valorUnitario) {
		this.valorUnitario = valorUnitario;
	}

	public BigDecimal getValorIva() {
		return valorIva;
	}

	public void setValorIva(BigDecimal valorIva) {
		this.valorIva = valorIva;
	}

	public BigDecimal getCostoTotal() {
		return costoTotal;
	}

	public void setCostoTotal(BigDecimal costoTotal) {
		this.costoTotal = costoTotal;
	}

	public String getUsuarioDigitacion() {
		return usuarioDigitacion;
	}

	public void setUsuarioDigitacion(String usuarioDigitacion) {
		this.usuarioDigitacion = usuarioDigitacion;
	}

	public String getUsuarioAutorizacion() {
		return usuarioAutorizacion;
	}

	public void setUsuarioAutorizacion(String usuarioAutorizacion) {
		this.usuarioAutorizacion = usuarioAutorizacion;
	}

	public String getUsuarioCierre() {
		return usuarioCierre;
	}

	public void setUsuarioCierre(String usuarioCierre) {
		this.usuarioCierre = usuarioCierre;
	}

	public String getUsuarioAnulacion() {
		return usuarioAnulacion;
	}

	public void setUsuarioAnulacion(String usuarioAnulacion) {
		this.usuarioAnulacion = usuarioAnulacion;
	}

	public Date getFechaCierre() {
		return fechaCierre;
	}

	public void setFechaCierre(Date fechaCierre) {
		this.fechaCierre = fechaCierre;
	}

	public Date getFechaAprobacion() {
		return fechaAprobacion;
	}

	public void setFechaAprobacion(Date fechaAprobacion) {
		this.fechaAprobacion = fechaAprobacion;
	}
}