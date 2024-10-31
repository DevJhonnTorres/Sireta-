package co.com.arcosoft.modelo.dto;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.Serializable;

import java.sql.*;

import java.util.Date;


/**
*
* @author Zathura Code Generator http://code.google.com/p/zathura
* www.zathuracode.org
*
*/
public class RecursosTtaguaDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(RecursosTtaguaDTO.class);
    private String tipoTecnologia;
    private String clasificacion;
    private String codigo;
    private Long compania;
    private String descFormula;
    private String descUnidadMedida;
    private String estado;
    private Date fechaCreacion;
    private Date fechaModificacion;
    private String infoAdicional;
    private String infoAdicional2;
    private String nombre;
    private Long recursosTtaguaId;
    private Long usuarioDigitacion;
    private Double valorUnitario;
    private Double valorUniSediPrima;
    private Double valorUniLagunaAlta;
    private Double valorUniTanqueSeptico;
    private Double valorUniUasb;
    private Double valorUniSediSecundario;
    private Double valorUniLodosActivados;
    private Double valorUniBiodigestor;
    private Double valorUniColectores;
    private Double valorUniFpercolador;
    private Double valorUniFiltroAnaerobio;
    private Double valorUniHumedal;
    private Double valorUniLagunaFacultativaBafles;

    public String getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(String clasificacion) {
        this.clasificacion = clasificacion;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Long getCompania() {
        return compania;
    }

    public void setCompania(Long compania) {
        this.compania = compania;
    }

    public String getDescFormula() {
        return descFormula;
    }

    public void setDescFormula(String descFormula) {
        this.descFormula = descFormula;
    }

    public String getDescUnidadMedida() {
        return descUnidadMedida;
    }

    public void setDescUnidadMedida(String descUnidadMedida) {
        this.descUnidadMedida = descUnidadMedida;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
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

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Long getRecursosTtaguaId() {
        return recursosTtaguaId;
    }

    public void setRecursosTtaguaId(Long recursosTtaguaId) {
        this.recursosTtaguaId = recursosTtaguaId;
    }

    public Long getUsuarioDigitacion() {
        return usuarioDigitacion;
    }

    public void setUsuarioDigitacion(Long usuarioDigitacion) {
        this.usuarioDigitacion = usuarioDigitacion;
    }

    public Double getValorUnitario() {
        return valorUnitario;
    }

    public void setValorUnitario(Double valorUnitario) {
        this.valorUnitario = valorUnitario;
    }

	public String getTipoTecnologia() {
		return tipoTecnologia;
	}

	public void setTipoTecnologia(String tipoTecnologia) {
		this.tipoTecnologia = tipoTecnologia;
	}

    public Double getValorUniSediPrima() {
        return valorUniSediPrima;
    }

    public void setValorUniSediPrima(Double valorUniSediPrima) {
        this.valorUniSediPrima = valorUniSediPrima;
    }

    public Double getValorUniLagunaAlta() {
        return valorUniLagunaAlta;
    }

    public void setValorUniLagunaAlta(Double valorUniLagunaAlta) {
        this.valorUniLagunaAlta = valorUniLagunaAlta;
    }

    public Double getValorUniTanqueSeptico() {
        return valorUniTanqueSeptico;
    }

    public void setValorUniTanqueSeptico(Double valorUniTanqueSeptico) {
        this.valorUniTanqueSeptico = valorUniTanqueSeptico;
    }

    public Double getValorUniUasb() {
        return valorUniUasb;
    }

    public void setValorUniUasb(Double valorUniUasb) {
        this.valorUniUasb = valorUniUasb;
    }

    public Double getValorUniSediSecundario() {
        return valorUniSediSecundario;
    }

    public void setValorUniSediSecundario(Double valorUniSediSecundario) {
        this.valorUniSediSecundario = valorUniSediSecundario;
    }

    public Double getValorUniLodosActivados() {
        return valorUniLodosActivados;
    }

    public void setValorUniLodosActivados(Double valorUniLodosActivados) {
        this.valorUniLodosActivados = valorUniLodosActivados;
    }

    public Double getValorUniBiodigestor() {
        return valorUniBiodigestor;
    }

    public void setValorUniBiodigestor(Double valorUniBiodigestor) {
        this.valorUniBiodigestor = valorUniBiodigestor;
    }

    public Double getValorUniColectores() {
        return valorUniColectores;
    }

    public void setValorUniColectores(Double valorUniColectores) {
        this.valorUniColectores = valorUniColectores;
    }

    public Double getValorUniFpercolador() {
        return valorUniFpercolador;
    }

    public void setValorUniFpercolador(Double valorUniFpercolador) {
        this.valorUniFpercolador = valorUniFpercolador;
    }

    public Double getValorUniFiltroAnaerobio() {
        return valorUniFiltroAnaerobio;
    }

    public void setValorUniFiltroAnaerobio(Double valorUniFiltroAnaerobio) {
        this.valorUniFiltroAnaerobio = valorUniFiltroAnaerobio;
    }

    public Double getValorUniHumedal() {
        return valorUniHumedal;
    }

    public void setValorUniHumedal(Double valorUniHumedal) {
        this.valorUniHumedal = valorUniHumedal;
    }

    public Double getValorUniLagunaFacultativaBafles() {
        return valorUniLagunaFacultativaBafles;
    }

    public void setValorUniLagunaFacultativaBafles(Double valorUniLagunaFacultativaBafles) {
        this.valorUniLagunaFacultativaBafles = valorUniLagunaFacultativaBafles;
    }
}
