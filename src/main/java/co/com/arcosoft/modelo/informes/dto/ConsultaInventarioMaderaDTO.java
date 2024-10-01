package co.com.arcosoft.modelo.informes.dto;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

public class ConsultaInventarioMaderaDTO {

	private	BigInteger	dat_inventario_madera_id	;
	private	BigInteger	consecutivo	;
	private	BigInteger	compania	;
	private	BigInteger	usuario_digitacion	;
	private	Date	fecha_creacion	;
	private	Date	fecha_modificion	;
	private	String	estado	;
	private	BigInteger	procesos_id	;
	private	Date	fecha_registro	;
	private	BigInteger	trab_id	;
	private	String	tipo_inventario	;
	private	String	login	;
	private	String	nom_proceso	;
	private	String	nom_operario	;
	private	BigInteger	dat_inventario_madera_det_id	;
	private	BigInteger	tipo_madera_id	;
	private	BigDecimal	grueso	;
	private	BigDecimal	ancho	;
	private	BigDecimal	largo	;
	private	BigDecimal	pulgadas	;
	private	BigDecimal	unidades	;
	private	String	nombre_tipo_madera	;
	private String mesCorto;
	private String anioMes;
	private BigDecimal anio;
	private BigDecimal mes;
	private BigDecimal nroPaquete;
	
	
	
	
	public BigDecimal getNroPaquete() {
		return nroPaquete;
	}
	public void setNroPaquete(BigDecimal nroPaquete) {
		this.nroPaquete = nroPaquete;
	}
	public String getAnioMes() {
		return anioMes;
	}
	public BigDecimal getAnio() {
		return anio;
	}
	public BigDecimal getMes() {
		return mes;
	}
	
	public String getMesCorto() {
		return mesCorto;
	}
	public void setMesCorto(String mesCorto) {
		this.mesCorto = mesCorto;
	}
	public void setAnioMes(String anioMes) {
		this.anioMes = anioMes;
	}
	public void setAnio(BigDecimal anio) {
		this.anio = anio;
	}
	public void setMes(BigDecimal mes) {
		this.mes = mes;
	}
	public BigInteger getDat_inventario_madera_id() {
		return dat_inventario_madera_id;
	}
	public void setDat_inventario_madera_id(BigInteger dat_inventario_madera_id) {
		this.dat_inventario_madera_id = dat_inventario_madera_id;
	}
	public BigInteger getConsecutivo() {
		return consecutivo;
	}
	public void setConsecutivo(BigInteger consecutivo) {
		this.consecutivo = consecutivo;
	}
	public BigInteger getCompania() {
		return compania;
	}
	public void setCompania(BigInteger compania) {
		this.compania = compania;
	}
	public BigInteger getUsuario_digitacion() {
		return usuario_digitacion;
	}
	public void setUsuario_digitacion(BigInteger usuario_digitacion) {
		this.usuario_digitacion = usuario_digitacion;
	}
	public Date getFecha_creacion() {
		return fecha_creacion;
	}
	public void setFecha_creacion(Date fecha_creacion) {
		this.fecha_creacion = fecha_creacion;
	}
	public Date getFecha_modificion() {
		return fecha_modificion;
	}
	public void setFecha_modificion(Date fecha_modificion) {
		this.fecha_modificion = fecha_modificion;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	public BigInteger getProcesos_id() {
		return procesos_id;
	}
	public void setProcesos_id(BigInteger procesos_id) {
		this.procesos_id = procesos_id;
	}
	public Date getFecha_registro() {
		return fecha_registro;
	}
	public void setFecha_registro(Date fecha_registro) {
		this.fecha_registro = fecha_registro;
	}
	public BigInteger getTrab_id() {
		return trab_id;
	}
	public void setTrab_id(BigInteger trab_id) {
		this.trab_id = trab_id;
	}
	public String getTipo_inventario() {
		return tipo_inventario;
	}
	public void setTipo_inventario(String tipo_inventario) {
		this.tipo_inventario = tipo_inventario;
	}
	public String getLogin() {
		return login;
	}
	public void setLogin(String login) {
		this.login = login;
	}
	public String getNom_proceso() {
		return nom_proceso;
	}
	public void setNom_proceso(String nom_proceso) {
		this.nom_proceso = nom_proceso;
	}
	public String getNom_operario() {
		return nom_operario;
	}
	public void setNom_operario(String nom_operario) {
		this.nom_operario = nom_operario;
	}
	public BigInteger getDat_inventario_madera_det_id() {
		return dat_inventario_madera_det_id;
	}
	public void setDat_inventario_madera_det_id(BigInteger dat_inventario_madera_det_id) {
		this.dat_inventario_madera_det_id = dat_inventario_madera_det_id;
	}
	public BigInteger getTipo_madera_id() {
		return tipo_madera_id;
	}
	public void setTipo_madera_id(BigInteger tipo_madera_id) {
		this.tipo_madera_id = tipo_madera_id;
	}
	public BigDecimal getGrueso() {
		return grueso;
	}
	public void setGrueso(BigDecimal grueso) {
		this.grueso = grueso;
	}
	public BigDecimal getAncho() {
		return ancho;
	}
	public void setAncho(BigDecimal ancho) {
		this.ancho = ancho;
	}
	public BigDecimal getLargo() {
		return largo;
	}
	public void setLargo(BigDecimal largo) {
		this.largo = largo;
	}
	public BigDecimal getPulgadas() {
		return pulgadas;
	}
	public void setPulgadas(BigDecimal pulgadas) {
		this.pulgadas = pulgadas;
	}
	public BigDecimal getUnidades() {
		return unidades;
	}
	public void setUnidades(BigDecimal unidades) {
		this.unidades = unidades;
	}
	public String getNombre_tipo_madera() {
		return nombre_tipo_madera;
	}
	public void setNombre_tipo_madera(String nombre_tipo_madera) {
		this.nombre_tipo_madera = nombre_tipo_madera;
	}

	
	
}
