package co.com.arcosoft.modelo.informes.dto;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

public class InventarioMesMaderaDTO {

	private	String	origen_datos	;
	private	BigDecimal	unidad	;
	private	BigDecimal	pulgadas	;
	private	BigDecimal	vl_unit	;
	private	BigDecimal	costo_total	;
	private	BigDecimal	mes	;
	private	String	mes_corto	;
	private	BigDecimal	anio	;
	private	String	anio_mes	;
	private	BigInteger	compania_id	;
	private	String	nom_compania	;
	private	Date	fecha_registro	;
	private	String	tipo_registro	;
	private	BigDecimal	pulgadas_unidad	;
	private	BigDecimal	horas_laboradas	;
	private	BigDecimal	tiempo_unidad	;
	private	BigDecimal	num_aserrio	;
	private	String	nom_concepto_kardex	;
	private	String	concepto	;
	private	String	nom_tipo_producto	;
	private	String	cliente_proveedor	;
	private	String	num_factura	;
	private	String	placa	;
	private	String	vehiculo	;
	private	String	nombre_conductor	;
	private	String	cedula_conductor	;
	private	String	salvoconducto	;
	private	String	cubicado	;
	private	String	procedencia	;
	private	String	forma_presentacion	;
	private	String	cod_madera	;
	private	String	nom_madera	;
	private String dia;
	private String semana;
	private BigInteger consecutivo;
	
	
	private BigInteger precioProdId;
	private String estadoDespacho;
	
	private String info_adicional2;
	private String nombre_tipo_madera; 	
	private BigDecimal unidades_flanches;
	private BigDecimal saldo_minimo;
	
	
	
	
	public BigDecimal getSaldo_minimo() {
		return saldo_minimo;
	}
	public void setSaldo_minimo(BigDecimal saldo_minimo) {
		this.saldo_minimo = saldo_minimo;
	}
	public String getInfo_adicional2() {
		return info_adicional2;
	}
	public String getNombre_tipo_madera() {
		return nombre_tipo_madera;
	}
	public BigDecimal getUnidades_flanches() {
		return unidades_flanches;
	}
	public void setInfo_adicional2(String info_adicional2) {
		this.info_adicional2 = info_adicional2;
	}
	public void setNombre_tipo_madera(String nombre_tipo_madera) {
		this.nombre_tipo_madera = nombre_tipo_madera;
	}
	public void setUnidades_flanches(BigDecimal unidades_flanches) {
		this.unidades_flanches = unidades_flanches;
	}
	public BigInteger getConsecutivo() {
		return consecutivo;
	}
	public void setConsecutivo(BigInteger consecutivo) {
		this.consecutivo = consecutivo;
	}
	 
	
	public BigInteger getPrecioProdId() {
		return precioProdId;
	}
	public String getEstadoDespacho() {
		return estadoDespacho;
	}
	public void setPrecioProdId(BigInteger precioProdId) {
		this.precioProdId = precioProdId;
	}
	public void setEstadoDespacho(String estadoDespacho) {
		this.estadoDespacho = estadoDespacho;
	}
	public String getDia() {
		return dia;
	}
	public String getSemana() {
		return semana;
	}
	public void setDia(String dia) {
		this.dia = dia;
	}
	public void setSemana(String semana) {
		this.semana = semana;
	}
	public Date getFecha_registro() {
		return fecha_registro;
	}
	public String getTipo_registro() {
		return tipo_registro;
	}
	public BigDecimal getPulgadas_unidad() {
		return pulgadas_unidad;
	}
	public BigDecimal getHoras_laboradas() {
		return horas_laboradas;
	}
	public BigDecimal getTiempo_unidad() {
		return tiempo_unidad;
	}
	public BigDecimal getNum_aserrio() {
		return num_aserrio;
	}
	public String getNom_concepto_kardex() {
		return nom_concepto_kardex;
	}
	public String getConcepto() {
		return concepto;
	}
	public String getNom_tipo_producto() {
		return nom_tipo_producto;
	}
	public String getCliente_proveedor() {
		return cliente_proveedor;
	}
	public String getNum_factura() {
		return num_factura;
	}
	public String getPlaca() {
		return placa;
	}
	public String getVehiculo() {
		return vehiculo;
	}
	public String getNombre_conductor() {
		return nombre_conductor;
	}
	public String getCedula_conductor() {
		return cedula_conductor;
	}
	public String getSalvoconducto() {
		return salvoconducto;
	}
	public String getCubicado() {
		return cubicado;
	}
	public String getProcedencia() {
		return procedencia;
	}
	public String getForma_presentacion() {
		return forma_presentacion;
	}
	public String getCod_madera() {
		return cod_madera;
	}
	public String getNom_madera() {
		return nom_madera;
	}
	public void setFecha_registro(Date fecha_registro) {
		this.fecha_registro = fecha_registro;
	}
	public void setTipo_registro(String tipo_registro) {
		this.tipo_registro = tipo_registro;
	}
	public void setPulgadas_unidad(BigDecimal pulgadas_unidad) {
		this.pulgadas_unidad = pulgadas_unidad;
	}
	public void setHoras_laboradas(BigDecimal horas_laboradas) {
		this.horas_laboradas = horas_laboradas;
	}
	public void setTiempo_unidad(BigDecimal tiempo_unidad) {
		this.tiempo_unidad = tiempo_unidad;
	}
	public void setNum_aserrio(BigDecimal num_aserrio) {
		this.num_aserrio = num_aserrio;
	}
	public void setNom_concepto_kardex(String nom_concepto_kardex) {
		this.nom_concepto_kardex = nom_concepto_kardex;
	}
	public void setConcepto(String concepto) {
		this.concepto = concepto;
	}
	public void setNom_tipo_producto(String nom_tipo_producto) {
		this.nom_tipo_producto = nom_tipo_producto;
	}
	public void setCliente_proveedor(String cliente_proveedor) {
		this.cliente_proveedor = cliente_proveedor;
	}
	public void setNum_factura(String num_factura) {
		this.num_factura = num_factura;
	}
	public void setPlaca(String placa) {
		this.placa = placa;
	}
	public void setVehiculo(String vehiculo) {
		this.vehiculo = vehiculo;
	}
	public void setNombre_conductor(String nombre_conductor) {
		this.nombre_conductor = nombre_conductor;
	}
	public void setCedula_conductor(String cedula_conductor) {
		this.cedula_conductor = cedula_conductor;
	}
	public void setSalvoconducto(String salvoconducto) {
		this.salvoconducto = salvoconducto;
	}
	public void setCubicado(String cubicado) {
		this.cubicado = cubicado;
	}
	public void setProcedencia(String procedencia) {
		this.procedencia = procedencia;
	}
	public void setForma_presentacion(String forma_presentacion) {
		this.forma_presentacion = forma_presentacion;
	}
	public void setCod_madera(String cod_madera) {
		this.cod_madera = cod_madera;
	}
	public void setNom_madera(String nom_madera) {
		this.nom_madera = nom_madera;
	}
	public String getOrigen_datos() {
		return origen_datos;
	}
	public void setOrigen_datos(String origen_datos) {
		this.origen_datos = origen_datos;
	}
	public BigDecimal getUnidad() {
		return unidad;
	}
	public void setUnidad(BigDecimal unidad) {
		this.unidad = unidad;
	}
	public BigDecimal getPulgadas() {
		return pulgadas;
	}
	public void setPulgadas(BigDecimal pulgadas) {
		this.pulgadas = pulgadas;
	}
	public BigDecimal getVl_unit() {
		return vl_unit;
	}
	public void setVl_unit(BigDecimal vl_unit) {
		this.vl_unit = vl_unit;
	}
	public BigDecimal getCosto_total() {
		return costo_total;
	}
	public void setCosto_total(BigDecimal costo_total) {
		this.costo_total = costo_total;
	}
	public BigDecimal getMes() {
		return mes;
	}
	public void setMes(BigDecimal mes) {
		this.mes = mes;
	}
	public String getMes_corto() {
		return mes_corto;
	}
	public void setMes_corto(String mes_corto) {
		this.mes_corto = mes_corto;
	}
	public BigDecimal getAnio() {
		return anio;
	}
	public void setAnio(BigDecimal anio) {
		this.anio = anio;
	}
	public String getAnio_mes() {
		return anio_mes;
	}
	public void setAnio_mes(String anio_mes) {
		this.anio_mes = anio_mes;
	}
	public BigInteger getCompania_id() {
		return compania_id;
	}
	public void setCompania_id(BigInteger compania_id) {
		this.compania_id = compania_id;
	}
	public String getNom_compania() {
		return nom_compania;
	}
	public void setNom_compania(String nom_compania) {
		this.nom_compania = nom_compania;
	}

	
	
		
}
