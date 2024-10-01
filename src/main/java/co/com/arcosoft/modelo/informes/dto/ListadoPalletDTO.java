package co.com.arcosoft.modelo.informes.dto;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

public class ListadoPalletDTO {

private	BigInteger dat_transaccion_pallet_id;
private	BigInteger numero_etiqueta;
private	String ica ;
private	String postcosecha;
private	String tipo_entrega ;
private	BigInteger companiaid ;
private	String  usuario ;
private	Date fecha_creacion;
private	String  estado ;
private String totalEtiquetas;
private String idFecha;

private String documentoPallet;

private BigInteger orden_pedido_pt_det_id;
private BigInteger orden_produccion_pt_det_id;
private BigInteger dat_trans_prod_id;
private BigInteger dat_guia_despacho_mercancia_id;

private String descripcionPedido;



public String getDescripcionPedido() {
	return descripcionPedido;
}
public void setDescripcionPedido(String descripcionPedido) {
	this.descripcionPedido = descripcionPedido;
}
public BigInteger getOrden_pedido_pt_det_id() {
	return orden_pedido_pt_det_id;
}
public BigInteger getOrden_produccion_pt_det_id() {
	return orden_produccion_pt_det_id;
}
public BigInteger getDat_trans_prod_id() {
	return dat_trans_prod_id;
}
public BigInteger getDat_guia_despacho_mercancia_id() {
	return dat_guia_despacho_mercancia_id;
}
public void setOrden_pedido_pt_det_id(BigInteger orden_pedido_pt_det_id) {
	this.orden_pedido_pt_det_id = orden_pedido_pt_det_id;
}
public void setOrden_produccion_pt_det_id(BigInteger orden_produccion_pt_det_id) {
	this.orden_produccion_pt_det_id = orden_produccion_pt_det_id;
}
public void setDat_trans_prod_id(BigInteger dat_trans_prod_id) {
	this.dat_trans_prod_id = dat_trans_prod_id;
}
public void setDat_guia_despacho_mercancia_id(BigInteger dat_guia_despacho_mercancia_id) {
	this.dat_guia_despacho_mercancia_id = dat_guia_despacho_mercancia_id;
}
public String getDocumentoPallet() {
	return documentoPallet;
}
public void setDocumentoPallet(String documentoPallet) {
	this.documentoPallet = documentoPallet;
}
public String getTotalEtiquetas() {
	return totalEtiquetas;
}
public String getIdFecha() {
	return idFecha;
}
public void setTotalEtiquetas(String totalEtiquetas) {
	this.totalEtiquetas = totalEtiquetas;
}
public void setIdFecha(String idFecha) {
	this.idFecha = idFecha;
}
public BigInteger getDat_transaccion_pallet_id() {
	return dat_transaccion_pallet_id;
}
public BigInteger getNumero_etiqueta() {
	return numero_etiqueta;
}
public String getIca() {
	return ica;
}
public String getPostcosecha() {
	return postcosecha;
}
public String getTipo_entrega() {
	return tipo_entrega;
}
public BigInteger getCompaniaid() {
	return companiaid;
}
public String getUsuario() {
	return usuario;
}
public Date getFecha_creacion() {
	return fecha_creacion;
}
public String getEstado() {
	return estado;
}
public void setDat_transaccion_pallet_id(BigInteger dat_transaccion_pallet_id) {
	this.dat_transaccion_pallet_id = dat_transaccion_pallet_id;
}
public void setNumero_etiqueta(BigInteger numero_etiqueta) {
	this.numero_etiqueta = numero_etiqueta;
}
public void setIca(String ica) {
	this.ica = ica;
}
public void setPostcosecha(String postcosecha) {
	this.postcosecha = postcosecha;
}
public void setTipo_entrega(String tipo_entrega) {
	this.tipo_entrega = tipo_entrega;
}
public void setCompaniaid(BigInteger companiaid) {
	this.companiaid = companiaid;
}
public void setUsuario(String usuario) {
	this.usuario = usuario;
}
public void setFecha_creacion(Date fecha_creacion) {
	this.fecha_creacion = fecha_creacion;
}
public void setEstado(String estado) {
	this.estado = estado;
}
	
	

	
}
