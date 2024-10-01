package co.com.arcosoft.modelo.informes.dto;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

public class ListadoGuiaDespachoMercanciaPTDTO {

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
	private String ciudad;
	private String descripcionPedido;
	private BigInteger idDetalle;
	
	
	private BigInteger ordenPedidoDetId;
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
	private String empresTransporte;
	private String tipoTransporte;
	private String numeroGuia;
	private String terminalTransporte;
	private Date fechaSalida;
	private BigDecimal numeroDespacho;
	private Date fechaLlegada;
	private String observacion;
	private String tienda;
	
	
	
	
	
	public String getTienda() {
		return tienda;
	}

	public void setTienda(String tienda) {
		this.tienda = tienda;
	}

	public String getEmpresTransporte() {
		return empresTransporte;
	}

	public void setEmpresTransporte(String empresTransporte) {
		this.empresTransporte = empresTransporte;
	}

	public BigInteger getOrdenPedidoDetId() {
		return ordenPedidoDetId;
	}

	public void setOrdenPedidoDetId(BigInteger ordenPedidoDetId) {
		this.ordenPedidoDetId = ordenPedidoDetId;
	}

	public String getTipoTransporte() {
		return tipoTransporte;
	}

	public String getNumeroGuia() {
		return numeroGuia;
	}

	public String getTerminalTransporte() {
		return terminalTransporte;
	}

	public Date getFechaSalida() {
		return fechaSalida;
	}

	public BigDecimal getNumeroDespacho() {
		return numeroDespacho;
	}

	public Date getFechaLlegada() {
		return fechaLlegada;
	}

	public String getObservacion() {
		return observacion;
	}

	public void setTipoTransporte(String tipoTransporte) {
		this.tipoTransporte = tipoTransporte;
	}

	public void setNumeroGuia(String numeroGuia) {
		this.numeroGuia = numeroGuia;
	}

	public void setTerminalTransporte(String terminalTransporte) {
		this.terminalTransporte = terminalTransporte;
	}

	public void setFechaSalida(Date fechaSalida) {
		this.fechaSalida = fechaSalida;
	}

	public void setNumeroDespacho(BigDecimal numeroDespacho) {
		this.numeroDespacho = numeroDespacho;
	}

	public void setFechaLlegada(Date fechaLlegada) {
		this.fechaLlegada = fechaLlegada;
	}

	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}

	public BigDecimal getPeso() {
		return peso;
	}

	public void setPeso(BigDecimal peso) {
		this.peso = peso;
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

	public String getDescripcionPedido() {
		return descripcionPedido;
	}

	public BigInteger getIdDetalle() {
		return idDetalle;
	}

	public void setDescripcionPedido(String descripcionPedido) {
		this.descripcionPedido = descripcionPedido;
	}

	public void setIdDetalle(BigInteger idDetalle) {
		this.idDetalle = idDetalle;
	}

	public String getCiudad() {
		return ciudad;
	}

	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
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