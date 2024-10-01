package co.com.arcosoft.modelo.informes.dto;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

public class ListadoPedidosPTDTO {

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
	private String codCliente;
	private String nomEmpaque;
	private String nomEmbalaje;
	private String dimension;
	private BigDecimal cantidad_cajas2;
	 
	 
	private String dirCliente;
	private String documentoResponsable;
	private String mesDiaDespacho;
	
	private String rutaIngresoProduccion;
	
	private String colorProduccion;
	
	private BigDecimal cantidadKilos;
	private String mesAnioEntregaPedido;
	private String semanaAnioEntregaPedido;
	private BigDecimal anioEntregaPedido;
	private BigDecimal mesEntregaPedido;
	private BigDecimal semanaEntregaPedido;
	private BigDecimal diasRestantesEntregaPedido;
	private String tipoMoneda;
	private String nomTipoProducto;
	private String nomTipoMadera ;
	
	private BigDecimal unidadesRemision;
	private BigDecimal pulgadasRemision;
	private Date fechaRemision;

	private BigDecimal avanceProduccion;
	
	private String documentoCliente;
	
	
	
	
	public String getDocumentoCliente() {
		return documentoCliente;
	}

	public void setDocumentoCliente(String documentoCliente) {
		this.documentoCliente = documentoCliente;
	}

	public BigDecimal getAvanceProduccion() {
		return avanceProduccion;
	}

	public void setAvanceProduccion(BigDecimal avanceProduccion) {
		this.avanceProduccion = avanceProduccion;
	}

	public BigDecimal getUnidadesRemision() {
		return unidadesRemision;
	}

	public BigDecimal getPulgadasRemision() {
		return pulgadasRemision;
	}

	public Date getFechaRemision() {
		return fechaRemision;
	}

	public void setUnidadesRemision(BigDecimal unidadesRemision) {
		this.unidadesRemision = unidadesRemision;
	}

	public void setPulgadasRemision(BigDecimal pulgadasRemision) {
		this.pulgadasRemision = pulgadasRemision;
	}

	public void setFechaRemision(Date fechaRemision) {
		this.fechaRemision = fechaRemision;
	}

	public String getTipoMoneda() {
		return tipoMoneda;
	}

	public String getNomTipoProducto() {
		return nomTipoProducto;
	}

	public String getNomTipoMadera() {
		return nomTipoMadera;
	}

	public void setTipoMoneda(String tipoMoneda) {
		this.tipoMoneda = tipoMoneda;
	}

	public void setNomTipoProducto(String nomTipoProducto) {
		this.nomTipoProducto = nomTipoProducto;
	}

	public void setNomTipoMadera(String nomTipoMadera) {
		this.nomTipoMadera = nomTipoMadera;
	}

	public BigDecimal getCantidadKilos() {
		return cantidadKilos;
	}

	public String getMesAnioEntregaPedido() {
		return mesAnioEntregaPedido;
	}

	public String getSemanaAnioEntregaPedido() {
		return semanaAnioEntregaPedido;
	}

	public BigDecimal getAnioEntregaPedido() {
		return anioEntregaPedido;
	}

	public BigDecimal getMesEntregaPedido() {
		return mesEntregaPedido;
	}

	public BigDecimal getSemanaEntregaPedido() {
		return semanaEntregaPedido;
	}

	public BigDecimal getDiasRestantesEntregaPedido() {
		return diasRestantesEntregaPedido;
	}

	public void setCantidadKilos(BigDecimal cantidadKilos) {
		this.cantidadKilos = cantidadKilos;
	}

	public void setMesAnioEntregaPedido(String mesAnioEntregaPedido) {
		this.mesAnioEntregaPedido = mesAnioEntregaPedido;
	}

	public void setSemanaAnioEntregaPedido(String semanaAnioEntregaPedido) {
		this.semanaAnioEntregaPedido = semanaAnioEntregaPedido;
	}

	public void setAnioEntregaPedido(BigDecimal anioEntregaPedido) {
		this.anioEntregaPedido = anioEntregaPedido;
	}

	public void setMesEntregaPedido(BigDecimal mesEntregaPedido) {
		this.mesEntregaPedido = mesEntregaPedido;
	}

	public void setSemanaEntregaPedido(BigDecimal semanaEntregaPedido) {
		this.semanaEntregaPedido = semanaEntregaPedido;
	}

	public void setDiasRestantesEntregaPedido(BigDecimal diasRestantesEntregaPedido) {
		this.diasRestantesEntregaPedido = diasRestantesEntregaPedido;
	}

	public String getColorProduccion() {
		return colorProduccion;
	}

	public void setColorProduccion(String colorProduccion) {
		this.colorProduccion = colorProduccion;
	}

	public String getRutaIngresoProduccion() {
		return rutaIngresoProduccion;
	}

	public void setRutaIngresoProduccion(String rutaIngresoProduccion) {
		this.rutaIngresoProduccion = rutaIngresoProduccion;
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

	public String getNombreTipoVenta() {
		return nombreTipoVenta;
	}

	public void setNombreTipoVenta(String nombreTipoVenta) {
		this.nombreTipoVenta = nombreTipoVenta;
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

	 
	public void setTipoTransporte(String tipoTransporte) {
		this.tipoTransporte = tipoTransporte;
	}

	public void setTipoFruta(String tipoFruta) {
		this.tipoFruta = tipoFruta;
	}

	public void setVariedad(String variedad) {
		this.variedad = variedad;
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