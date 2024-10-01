package co.com.arcosoft.modelo.informes.dto;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

public class AnalisisProcesoIndustrialDTO {

	private BigInteger dat_ana_lab_id;
	private BigInteger consecutivo;
	private String cod_analisis;
	private String nom_grupo_analisis;
	private String cod_variable;
	private String nom_variable;
	private BigInteger orden_digitacion;
	private String tipo_variable;
	private Date fecha_analisis;
	private String horas;
	private BigDecimal valor_variable;
	private String zona;
	private String cod_finca;
	private String finca;
	private String bloque;
	private String lote;
	private BigDecimal anio;
	private BigDecimal mes;
	private String anio_mes;
	private BigDecimal nro_ticket;
	private String tipoValor;
	private String tipoAcumulado;

	private String fechaModificacion;
	private String fechaCreacion;
	private String usuarioDigitacion;
	private String claseDeAnalisis;
	private BigDecimal semana;
	private String mesTexto;
	private BigDecimal dia;

	private String metodo;
	private String sistemaRiego;
	private String supervisor;
	private String responsable;
	private String equipoTrabajo;
	private String operarioLabor;
	private String estadoPlanilla;
	private String usuarioImportacion;
	private String disableBtoDescarga;
	private String foto;
	private String tipoFruta;
	private String numeroLote;
	private String almacen;
	private String empaque;
	private String fechaRecepcion;
	private String descripcionOProduccion;
	private String fechaProceso;
	private String infoAdicional;
	private String infoAdicional2;
	private BigDecimal numFrutoMuestra;
	private BigDecimal pesoNetoMuestra;
	private BigDecimal valor_variable2;
	private String clasificacion;
	private String nom_variable_porcentaje_frutos;
	private BigDecimal porcentaje_calidad_frutos;
	private String nom_variable_porcentaje_gramos;
	private BigDecimal porcentaje_calidad_gramos;
	private BigDecimal toleranciaPorcMinima;
	private BigDecimal toleranciaPorcMaxima;
	private BigDecimal toleranciaPorcMedia;
	private String colorMuestreo;
	
	private String blancoBiologico;
	private BigDecimal presenciaBlancoBiologico;
	private String cliente;
	
	private String accionCorrectiva;
	private BigDecimal valor_variable1a;
	private BigDecimal valor_variable2a;
	private BigDecimal valor_variable3;
	private BigDecimal valor_variable4;
	private BigDecimal valor_variable5;
	private BigDecimal valor_variable6;
	private BigDecimal valor_variable7;
	private BigDecimal valor_variable8;
	private BigDecimal valor_variable9;
	private BigDecimal valor_variable10;
	
	private String turno;
	private BigDecimal totalPlagas;
	private String obsCalidad;
	
	
	
	
	
	
	
	public String getObsCalidad() {
		return obsCalidad;
	}

	public void setObsCalidad(String obsCalidad) {
		this.obsCalidad = obsCalidad;
	}

	public String getInfoAdicional2() {
		return infoAdicional2;
	}

	public void setInfoAdicional2(String infoAdicional2) {
		this.infoAdicional2 = infoAdicional2;
	}

	public BigDecimal getTotalPlagas() {
		return totalPlagas;
	}

	public void setTotalPlagas(BigDecimal totalPlagas) {
		this.totalPlagas = totalPlagas;
	}

	public String getTurno() {
		return turno;
	}

	public void setTurno(String turno) {
		this.turno = turno;
	}

	public BigDecimal getValor_variable1a() {
		return valor_variable1a;
	}

	public void setValor_variable1a(BigDecimal valor_variable1a) {
		this.valor_variable1a = valor_variable1a;
	}

	public BigDecimal getValor_variable2a() {
		return valor_variable2a;
	}

	public BigDecimal getValor_variable3() {
		return valor_variable3;
	}

	public BigDecimal getValor_variable4() {
		return valor_variable4;
	}

	public BigDecimal getValor_variable5() {
		return valor_variable5;
	}

	public BigDecimal getValor_variable6() {
		return valor_variable6;
	}

	public BigDecimal getValor_variable7() {
		return valor_variable7;
	}

	public BigDecimal getValor_variable8() {
		return valor_variable8;
	}

	public BigDecimal getValor_variable9() {
		return valor_variable9;
	}

	public BigDecimal getValor_variable10() {
		return valor_variable10;
	}

	public void setValor_variable2a(BigDecimal valor_variable2a) {
		this.valor_variable2a = valor_variable2a;
	}

	public void setValor_variable3(BigDecimal valor_variable3) {
		this.valor_variable3 = valor_variable3;
	}

	public void setValor_variable4(BigDecimal valor_variable4) {
		this.valor_variable4 = valor_variable4;
	}

	public void setValor_variable5(BigDecimal valor_variable5) {
		this.valor_variable5 = valor_variable5;
	}

	public void setValor_variable6(BigDecimal valor_variable6) {
		this.valor_variable6 = valor_variable6;
	}

	public void setValor_variable7(BigDecimal valor_variable7) {
		this.valor_variable7 = valor_variable7;
	}

	public void setValor_variable8(BigDecimal valor_variable8) {
		this.valor_variable8 = valor_variable8;
	}

	public void setValor_variable9(BigDecimal valor_variable9) {
		this.valor_variable9 = valor_variable9;
	}

	public void setValor_variable10(BigDecimal valor_variable10) {
		this.valor_variable10 = valor_variable10;
	}

	public String getAccionCorrectiva() {
		return accionCorrectiva;
	}

	public void setAccionCorrectiva(String accionCorrectiva) {
		this.accionCorrectiva = accionCorrectiva;
	}

	public String getCliente() {
		return cliente;
	}

	public void setCliente(String cliente) {
		this.cliente = cliente;
	}

	public String getBlancoBiologico() {
		return blancoBiologico;
	}

	public BigDecimal getPresenciaBlancoBiologico() {
		return presenciaBlancoBiologico;
	}

	public void setBlancoBiologico(String blancoBiologico) {
		this.blancoBiologico = blancoBiologico;
	}

	public void setPresenciaBlancoBiologico(BigDecimal presenciaBlancoBiologico) {
		this.presenciaBlancoBiologico = presenciaBlancoBiologico;
	}

	public String getColorMuestreo() {
		return colorMuestreo;
	}

	public void setColorMuestreo(String colorMuestreo) {
		this.colorMuestreo = colorMuestreo;
	}

	public BigDecimal getNumFrutoMuestra() {
		return numFrutoMuestra;
	}

	public BigDecimal getPesoNetoMuestra() {
		return pesoNetoMuestra;
	}

	public BigDecimal getValor_variable2() {
		return valor_variable2;
	}

	public String getClasificacion() {
		return clasificacion;
	}

	public String getNom_variable_porcentaje_frutos() {
		return nom_variable_porcentaje_frutos;
	}

	public BigDecimal getPorcentaje_calidad_frutos() {
		return porcentaje_calidad_frutos;
	}

	public String getNom_variable_porcentaje_gramos() {
		return nom_variable_porcentaje_gramos;
	}

	public BigDecimal getPorcentaje_calidad_gramos() {
		return porcentaje_calidad_gramos;
	}

	public BigDecimal getToleranciaPorcMinima() {
		return toleranciaPorcMinima;
	}

	public BigDecimal getToleranciaPorcMaxima() {
		return toleranciaPorcMaxima;
	}

	public BigDecimal getToleranciaPorcMedia() {
		return toleranciaPorcMedia;
	}

	public void setNumFrutoMuestra(BigDecimal numFrutoMuestra) {
		this.numFrutoMuestra = numFrutoMuestra;
	}

	public void setPesoNetoMuestra(BigDecimal pesoNetoMuestra) {
		this.pesoNetoMuestra = pesoNetoMuestra;
	}

	public void setValor_variable2(BigDecimal valor_variable2) {
		this.valor_variable2 = valor_variable2;
	}

	public void setClasificacion(String clasificacion) {
		this.clasificacion = clasificacion;
	}

	public void setNom_variable_porcentaje_frutos(String nom_variable_porcentaje_frutos) {
		this.nom_variable_porcentaje_frutos = nom_variable_porcentaje_frutos;
	}

	public void setPorcentaje_calidad_frutos(BigDecimal porcentaje_calidad_frutos) {
		this.porcentaje_calidad_frutos = porcentaje_calidad_frutos;
	}

	public void setNom_variable_porcentaje_gramos(String nom_variable_porcentaje_gramos) {
		this.nom_variable_porcentaje_gramos = nom_variable_porcentaje_gramos;
	}

	public void setPorcentaje_calidad_gramos(BigDecimal porcentaje_calidad_gramos) {
		this.porcentaje_calidad_gramos = porcentaje_calidad_gramos;
	}

	public void setToleranciaPorcMinima(BigDecimal toleranciaPorcMinima) {
		this.toleranciaPorcMinima = toleranciaPorcMinima;
	}

	public void setToleranciaPorcMaxima(BigDecimal toleranciaPorcMaxima) {
		this.toleranciaPorcMaxima = toleranciaPorcMaxima;
	}

	public void setToleranciaPorcMedia(BigDecimal toleranciaPorcMedia) {
		this.toleranciaPorcMedia = toleranciaPorcMedia;
	}

	public String getInfoAdicional() {
		return infoAdicional;
	}

	public void setInfoAdicional(String infoAdicional) {
		this.infoAdicional = infoAdicional;
	}

	public String getFechaProceso() {
		return fechaProceso;
	}

	public void setFechaProceso(String fechaProceso) {
		this.fechaProceso = fechaProceso;
	}

	public String getDescripcionOProduccion() {
		return descripcionOProduccion;
	}

	public void setDescripcionOProduccion(String descripcionOProduccion) {
		this.descripcionOProduccion = descripcionOProduccion;
	}

	public String getTipoFruta() {
		return tipoFruta;
	}

	public void setTipoFruta(String tipoFruta) {
		this.tipoFruta = tipoFruta;
	}

	public String getNumeroLote() {
		return numeroLote;
	}

	public String getAlmacen() {
		return almacen;
	}

	public String getEmpaque() {
		return empaque;
	}

	public String getFechaRecepcion() {
		return fechaRecepcion;
	}

	public void setNumeroLote(String numeroLote) {
		this.numeroLote = numeroLote;
	}

	public void setAlmacen(String almacen) {
		this.almacen = almacen;
	}

	public void setEmpaque(String empaque) {
		this.empaque = empaque;
	}

	public void setFechaRecepcion(String fechaRecepcion) {
		this.fechaRecepcion = fechaRecepcion;
	}

	public String getEquipoTrabajo() {
		return equipoTrabajo;
	}

	public String getOperarioLabor() {
		return operarioLabor;
	}

	public String getEstadoPlanilla() {
		return estadoPlanilla;
	}

	public String getUsuarioImportacion() {
		return usuarioImportacion;
	}

	public String getDisableBtoDescarga() {
		return disableBtoDescarga;
	}

	public String getFoto() {
		return foto;
	}

	public void setEquipoTrabajo(String equipoTrabajo) {
		this.equipoTrabajo = equipoTrabajo;
	}

	public void setOperarioLabor(String operarioLabor) {
		this.operarioLabor = operarioLabor;
	}

	public void setEstadoPlanilla(String estadoPlanilla) {
		this.estadoPlanilla = estadoPlanilla;
	}

	public void setUsuarioImportacion(String usuarioImportacion) {
		this.usuarioImportacion = usuarioImportacion;
	}

	public void setDisableBtoDescarga(String disableBtoDescarga) {
		this.disableBtoDescarga = disableBtoDescarga;
	}

	public void setFoto(String foto) {
		this.foto = foto;
	}

	public String getSupervisor() {
		return supervisor;
	}

	public String getResponsable() {
		return responsable;
	}

	public void setSupervisor(String supervisor) {
		this.supervisor = supervisor;
	}

	public void setResponsable(String responsable) {
		this.responsable = responsable;
	}

	public String getMetodo() {
		return metodo;
	}

	public String getSistemaRiego() {
		return sistemaRiego;
	}

	public void setMetodo(String metodo) {
		this.metodo = metodo;
	}

	public void setSistemaRiego(String sistemaRiego) {
		this.sistemaRiego = sistemaRiego;
	}

	public BigDecimal getDia() {
		return dia;
	}

	public void setDia(BigDecimal dia) {
		this.dia = dia;
	}

	public String getClaseDeAnalisis() {
		return claseDeAnalisis;
	}

	public BigDecimal getSemana() {
		return semana;
	}

	public String getMesTexto() {
		return mesTexto;
	}

	public void setClaseDeAnalisis(String claseDeAnalisis) {
		this.claseDeAnalisis = claseDeAnalisis;
	}

	public void setSemana(BigDecimal semana) {
		this.semana = semana;
	}

	public void setMesTexto(String mesTexto) {
		this.mesTexto = mesTexto;
	}

	public String getFechaModificacion() {
		return fechaModificacion;
	}

	public String getFechaCreacion() {
		return fechaCreacion;
	}

	public String getUsuarioDigitacion() {
		return usuarioDigitacion;
	}

	public void setFechaModificacion(String fechaModificacion) {
		this.fechaModificacion = fechaModificacion;
	}

	public void setFechaCreacion(String fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public void setUsuarioDigitacion(String usuarioDigitacion) {
		this.usuarioDigitacion = usuarioDigitacion;
	}

	public String getTipoValor() {
		return tipoValor;
	}

	public void setTipoValor(String tipoValor) {
		this.tipoValor = tipoValor;
	}

	public String getTipoAcumulado() {
		return tipoAcumulado;
	}

	public void setTipoAcumulado(String tipoAcumulado) {
		this.tipoAcumulado = tipoAcumulado;
	}

	/**
	 * @return the dat_ana_lab_id
	 */
	public BigInteger getDat_ana_lab_id() {
		return dat_ana_lab_id;
	}

	/**
	 * @param dat_ana_lab_id the dat_ana_lab_id to set
	 */
	public void setDat_ana_lab_id(BigInteger dat_ana_lab_id) {
		this.dat_ana_lab_id = dat_ana_lab_id;
	}

	/**
	 * @return the consecutivo
	 */
	public BigInteger getConsecutivo() {
		return consecutivo;
	}

	/**
	 * @param consecutivo the consecutivo to set
	 */
	public void setConsecutivo(BigInteger consecutivo) {
		this.consecutivo = consecutivo;
	}

	/**
	 * @return the cod_analisis
	 */
	public String getCod_analisis() {
		return cod_analisis;
	}

	/**
	 * @param cod_analisis the cod_analisis to set
	 */
	public void setCod_analisis(String cod_analisis) {
		this.cod_analisis = cod_analisis;
	}

	/**
	 * @return the nom_grupo_analisis
	 */
	public String getNom_grupo_analisis() {
		return nom_grupo_analisis;
	}

	/**
	 * @param nom_grupo_analisis the nom_grupo_analisis to set
	 */
	public void setNom_grupo_analisis(String nom_grupo_analisis) {
		this.nom_grupo_analisis = nom_grupo_analisis;
	}

	/**
	 * @return the cod_variable
	 */
	public String getCod_variable() {
		return cod_variable;
	}

	/**
	 * @param cod_variable the cod_variable to set
	 */
	public void setCod_variable(String cod_variable) {
		this.cod_variable = cod_variable;
	}

	/**
	 * @return the nom_variable
	 */
	public String getNom_variable() {
		return nom_variable;
	}

	/**
	 * @param nom_variable the nom_variable to set
	 */
	public void setNom_variable(String nom_variable) {
		this.nom_variable = nom_variable;
	}

	/**
	 * @return the orden_digitacion
	 */
	public BigInteger getOrden_digitacion() {
		return orden_digitacion;
	}

	/**
	 * @param orden_digitacion the orden_digitacion to set
	 */
	public void setOrden_digitacion(BigInteger orden_digitacion) {
		this.orden_digitacion = orden_digitacion;
	}

	/**
	 * @return the tipo_variable
	 */
	public String getTipo_variable() {
		return tipo_variable;
	}

	/**
	 * @param tipo_variable the tipo_variable to set
	 */
	public void setTipo_variable(String tipo_variable) {
		this.tipo_variable = tipo_variable;
	}

	/**
	 * @return the fecha_analisis
	 */
	public Date getFecha_analisis() {
		return fecha_analisis;
	}

	/**
	 * @param fecha_analisis the fecha_analisis to set
	 */
	public void setFecha_analisis(Date fecha_analisis) {
		this.fecha_analisis = fecha_analisis;
	}

	/**
	 * @return the horas
	 */
	public String getHoras() {
		return horas;
	}

	/**
	 * @param horas the horas to set
	 */
	public void setHoras(String horas) {
		this.horas = horas;
	}

	/**
	 * @return the valor_variable
	 */
	public BigDecimal getValor_variable() {
		return valor_variable;
	}

	/**
	 * @param valor_variable the valor_variable to set
	 */
	public void setValor_variable(BigDecimal valor_variable) {
		this.valor_variable = valor_variable;
	}

	/**
	 * @return the zona
	 */
	public String getZona() {
		return zona;
	}

	/**
	 * @param zona the zona to set
	 */
	public void setZona(String zona) {
		this.zona = zona;
	}

	/**
	 * @return the cod_finca
	 */
	public String getCod_finca() {
		return cod_finca;
	}

	/**
	 * @param cod_finca the cod_finca to set
	 */
	public void setCod_finca(String cod_finca) {
		this.cod_finca = cod_finca;
	}

	/**
	 * @return the finca
	 */
	public String getFinca() {
		return finca;
	}

	/**
	 * @param finca the finca to set
	 */
	public void setFinca(String finca) {
		this.finca = finca;
	}

	/**
	 * @return the bloque
	 */
	public String getBloque() {
		return bloque;
	}

	/**
	 * @param bloque the bloque to set
	 */
	public void setBloque(String bloque) {
		this.bloque = bloque;
	}

	/**
	 * @return the lote
	 */
	public String getLote() {
		return lote;
	}

	/**
	 * @param lote the lote to set
	 */
	public void setLote(String lote) {
		this.lote = lote;
	}

	/**
	 * @return the anio
	 */
	public BigDecimal getAnio() {
		return anio;
	}

	/**
	 * @param anio the anio to set
	 */
	public void setAnio(BigDecimal anio) {
		this.anio = anio;
	}

	/**
	 * @return the mes
	 */
	public BigDecimal getMes() {
		return mes;
	}

	/**
	 * @param mes the mes to set
	 */
	public void setMes(BigDecimal mes) {
		this.mes = mes;
	}

	/**
	 * @return the anio_mes
	 */
	public String getAnio_mes() {
		return anio_mes;
	}

	/**
	 * @param anio_mes the anio_mes to set
	 */
	public void setAnio_mes(String anio_mes) {
		this.anio_mes = anio_mes;
	}

	/**
	 * @return the nro_ticket
	 */
	public BigDecimal getNro_ticket() {
		return nro_ticket;
	}

	/**
	 * @param nro_ticket the nro_ticket to set
	 */
	public void setNro_ticket(BigDecimal nro_ticket) {
		this.nro_ticket = nro_ticket;
	}

}
