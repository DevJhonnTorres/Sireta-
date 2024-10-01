package co.com.arcosoft.modelo.dto;

import java.io.Serializable;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
 

/**
 *
 * @author Zathura Code Generator http://code.google.com/p/zathura
 *         www.zathuracode.org
 *
 */
public class DatAnaLaboratorioDTO implements Serializable {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LoggerFactory.getLogger(DatAnaLaboratorioDTO.class);
	private Long compania;
	private Long consecutivo;
	private Long datAnaLabId;
	private String estado;
	private Date fechaAnalisis;
	private Date fechaCreacion;
	private Date fechaModificacion;
	private String infoAdicional;
	private String infoAdicional2;
	private String mobileId;
	private String observacion;
	private String observacionAnularReg;
	private Long usuarioDigitacion;
	private Long anaLabId_AnaLaboratorio;
	private String nombreAnalisis;
	private String estadoTrue;
	 
	private Long nroTicket;
	private String nomNivel4;
	private String nomNivel2;

	private Long nivel1Id;
	private Long nivel3Id;

	private String horaDigitacion;

	private Long clienteId;
	private String nomCliente;
	private Long equipo;
	private String codEquipo;
	private String origenDatos;

	private Long sistemaRiegoId;
	private String metodo;
	private String nomSistemaRiego;
 
	private Long responsable;
	private Long trabajador;

	private Long equipoTrabajoId;
	private Long operarioLabor;
	private String foto;
	private String tipoFruta;

	private String numeroLote;
	private Long almacenId;
	private Long empaqueId;
	private Date fechaRecepcion;

	private Double variable1;
	private Double variable2;
	private Double variable3;
	private Double variable4;
	private Double variable5;

	private Long analisisReferenciaId;
	private Long datOrdenProduccionPtDetId;
	private Date fechaProceso;
	private String colorMuestreo;
	private String accionCorrectiva;

	private Long turnoCampoId;

	public String getAccionCorrectiva() {
		return accionCorrectiva;
	}

	public void setAccionCorrectiva(String accionCorrectiva) {
		this.accionCorrectiva = accionCorrectiva;
	}

	public Long getTurnoCampoId() {
		return turnoCampoId;
	}

	public void setTurnoCampoId(Long turnoCampoId) {
		this.turnoCampoId = turnoCampoId;
	}

	public String getColorMuestreo() {
		return colorMuestreo;
	}

	public void setColorMuestreo(String colorMuestreo) {
		this.colorMuestreo = colorMuestreo;
	}

	public Date getFechaProceso() {
		return fechaProceso;
	}

	public void setFechaProceso(Date fechaProceso) {
		this.fechaProceso = fechaProceso;
	}

	public Long getDatOrdenProduccionPtDetId() {
		return datOrdenProduccionPtDetId;
	}

	public void setDatOrdenProduccionPtDetId(Long datOrdenProduccionPtDetId) {
		this.datOrdenProduccionPtDetId = datOrdenProduccionPtDetId;
	}

	public Long getAnalisisReferenciaId() {
		return analisisReferenciaId;
	}

	public void setAnalisisReferenciaId(Long analisisReferenciaId) {
		this.analisisReferenciaId = analisisReferenciaId;
	}

	public Double getVariable1() {
		return variable1;
	}

	public Double getVariable2() {
		return variable2;
	}

	public Double getVariable3() {
		return variable3;
	}

	public Double getVariable4() {
		return variable4;
	}

	public Double getVariable5() {
		return variable5;
	}

	public void setVariable1(Double variable1) {
		this.variable1 = variable1;
	}

	public void setVariable2(Double variable2) {
		this.variable2 = variable2;
	}

	public void setVariable3(Double variable3) {
		this.variable3 = variable3;
	}

	public void setVariable4(Double variable4) {
		this.variable4 = variable4;
	}

	public void setVariable5(Double variable5) {
		this.variable5 = variable5;
	}

	public String getNumeroLote() {
		return numeroLote;
	}

	public Long getAlmacenId() {
		return almacenId;
	}

	public Long getEmpaqueId() {
		return empaqueId;
	}

	public Date getFechaRecepcion() {
		return fechaRecepcion;
	}

	public void setNumeroLote(String numeroLote) {
		this.numeroLote = numeroLote;
	}

	public void setAlmacenId(Long almacenId) {
		this.almacenId = almacenId;
	}

	public void setEmpaqueId(Long empaqueId) {
		this.empaqueId = empaqueId;
	}

	public void setFechaRecepcion(Date fechaRecepcion) {
		this.fechaRecepcion = fechaRecepcion;
	}

	public String getTipoFruta() {
		return tipoFruta;
	}

	public void setTipoFruta(String tipoFruta) {
		this.tipoFruta = tipoFruta;
	}

	public String getFoto() {
		return foto;
	}

	public void setFoto(String foto) {
		this.foto = foto;
	}

	public Long getEquipoTrabajoId() {
		return equipoTrabajoId;
	}

	public void setEquipoTrabajoId(Long equipoTrabajoId) {
		this.equipoTrabajoId = equipoTrabajoId;
	}

	public Long getOperarioLabor() {
		return operarioLabor;
	}

	public void setOperarioLabor(Long operarioLabor) {
		this.operarioLabor = operarioLabor;
	}

	public Long getResponsable() {
		return responsable;
	}

	public Long getTrabajador() {
		return trabajador;
	}

	public void setResponsable(Long responsable) {
		this.responsable = responsable;
	}

	public void setTrabajador(Long trabajador) {
		this.trabajador = trabajador;
	}
 

	public String getNomSistemaRiego() {
		return nomSistemaRiego;
	}

	public void setNomSistemaRiego(String nomSistemaRiego) {
		this.nomSistemaRiego = nomSistemaRiego;
	}

	public Long getSistemaRiegoId() {
		return sistemaRiegoId;
	}

	public String getMetodo() {
		return metodo;
	}

	public void setSistemaRiegoId(Long sistemaRiegoId) {
		this.sistemaRiegoId = sistemaRiegoId;
	}

	public void setMetodo(String metodo) {
		this.metodo = metodo;
	}

	public String getOrigenDatos() {
		return origenDatos;
	}

	public void setOrigenDatos(String origenDatos) {
		this.origenDatos = origenDatos;
	}

	public Long getEquipo() {
		return equipo;
	}

	public void setEquipo(Long equipo) {
		this.equipo = equipo;
	}

	public String getCodEquipo() {
		return codEquipo;
	}

	public void setCodEquipo(String codEquipo) {
		this.codEquipo = codEquipo;
	}

	public Long getClienteId() {
		return clienteId;
	}

	public void setClienteId(Long clienteId) {
		this.clienteId = clienteId;
	}

	public String getNomCliente() {
		return nomCliente;
	}

	public void setNomCliente(String nomCliente) {
		this.nomCliente = nomCliente;
	}

	/**
	 * @return the horaDigitacion
	 */
	public String getHoraDigitacion() {
		return horaDigitacion;
	}

	/**
	 * @param horaDigitacion the horaDigitacion to set
	 */
	public void setHoraDigitacion(String horaDigitacion) {
		this.horaDigitacion = horaDigitacion;
	}

	/**
	 * @return the nivel1Id
	 */
	public Long getNivel1Id() {
		return nivel1Id;
	}

	/**
	 * @param nivel1Id the nivel1Id to set
	 */
	public void setNivel1Id(Long nivel1Id) {
		this.nivel1Id = nivel1Id;
	}

	/**
	 * @return the nivel3Id
	 */
	public Long getNivel3Id() {
		return nivel3Id;
	}

	/**
	 * @param nivel3Id the nivel3Id to set
	 */
	public void setNivel3Id(Long nivel3Id) {
		this.nivel3Id = nivel3Id;
	}

	/**
	 * @return the nomNivel4
	 */
	public String getNomNivel4() {
		return nomNivel4;
	}

	/**
	 * @param nomNivel4 the nomNivel4 to set
	 */
	public void setNomNivel4(String nomNivel4) {
		this.nomNivel4 = nomNivel4;
	}

	/**
	 * @return the nomNivel2
	 */
	public String getNomNivel2() {
		return nomNivel2;
	}

	/**
	 * @param nomNivel2 the nomNivel2 to set
	 */
	public void setNomNivel2(String nomNivel2) {
		this.nomNivel2 = nomNivel2;
	}

	/**
	 * @return the nivel4Id
	 */
	 

	/**
	 * @return the nroTicket
	 */
	public Long getNroTicket() {
		return nroTicket;
	}

	/**
	 * @param nroTicket the nroTicket to set
	 */
	public void setNroTicket(Long nroTicket) {
		this.nroTicket = nroTicket;
	}

	/**
	 * @return the estadoTrue
	 */
	public String getEstadoTrue() {
		return estadoTrue;
	}

	/**
	 * @param estadoTrue the estadoTrue to set
	 */
	public void setEstadoTrue(String estadoTrue) {
		this.estadoTrue = estadoTrue;
	}

	/**
	 * @return the nombreAnalisis
	 */
	public String getNombreAnalisis() {
		return nombreAnalisis;
	}

	/**
	 * @param nombreAnalisis the nombreAnalisis to set
	 */
	public void setNombreAnalisis(String nombreAnalisis) {
		this.nombreAnalisis = nombreAnalisis;
	}

	public Long getCompania() {
		return compania;
	}

	public void setCompania(Long compania) {
		this.compania = compania;
	}

	public Long getConsecutivo() {
		return consecutivo;
	}

	public void setConsecutivo(Long consecutivo) {
		this.consecutivo = consecutivo;
	}

	public Long getDatAnaLabId() {
		return datAnaLabId;
	}

	public void setDatAnaLabId(Long datAnaLabId) {
		this.datAnaLabId = datAnaLabId;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public Date getFechaAnalisis() {
		return fechaAnalisis;
	}

	public void setFechaAnalisis(Date fechaAnalisis) {
		this.fechaAnalisis = fechaAnalisis;
	}

	public Date getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public Date getFechaModificacion() {
		return fechaModificacion;
	}

	public void setFechaModificacion(Date fechaModificacion) {
		this.fechaModificacion = fechaModificacion;
	}

	public String getInfoAdicional() {
		return infoAdicional;
	}

	public void setInfoAdicional(String infoAdicional) {
		this.infoAdicional = infoAdicional;
	}

	public String getInfoAdicional2() {
		return infoAdicional2;
	}

	public void setInfoAdicional2(String infoAdicional2) {
		this.infoAdicional2 = infoAdicional2;
	}

	public String getMobileId() {
		return mobileId;
	}

	public void setMobileId(String mobileId) {
		this.mobileId = mobileId;
	}

	public String getObservacion() {
		return observacion;
	}

	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}

	public String getObservacionAnularReg() {
		return observacionAnularReg;
	}

	public void setObservacionAnularReg(String observacionAnularReg) {
		this.observacionAnularReg = observacionAnularReg;
	}

	public Long getUsuarioDigitacion() {
		return usuarioDigitacion;
	}

	public void setUsuarioDigitacion(Long usuarioDigitacion) {
		this.usuarioDigitacion = usuarioDigitacion;
	}

	public Long getAnaLabId_AnaLaboratorio() {
		return anaLabId_AnaLaboratorio;
	}

	public void setAnaLabId_AnaLaboratorio(Long anaLabId_AnaLaboratorio) {
		this.anaLabId_AnaLaboratorio = anaLabId_AnaLaboratorio;
	}

}
