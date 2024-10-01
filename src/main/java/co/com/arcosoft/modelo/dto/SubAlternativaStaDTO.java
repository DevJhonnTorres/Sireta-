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
public class SubAlternativaStaDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(SubAlternativaStaDTO.class);
    private Double anioBase;
    private Double anioProyeccion;
    private Double areaDeInfiltracion;
    private Double areaDeInfiltracionProy;
    private Double cargaDbo5;
    private Double cargaDbo5Proy;
    private Double cargaDqo;
    private Double cargaDqoProy;
    private Double cargaSst;
    private Double cargaSstProy;
    private Double caudalDeInfiltracion;
    private Double caudalDeInfiltracionProy;
    private Double caudalMaximo;
    private Double caudalMaximoProy;
    private Double caudalMedioDiario;
    private Double caudalMedioDiarioProy;
    private Double caudalNoResidencial;
    private Double caudalNoResidencialProy;
    private Double caudalonDeAguaResidencialDomestica;
    private Double caudalonDeAguaResidencialDomesticaProy;
    private String codigo;
    private Double coeficienteDeInfiltracion;
    private Double coeficienteDeInfiltracionProy;
    private Double coeficonDeRetorno;
    private Double coeficonDeRetornoProy;
    private Double costoInversionAlcantarillado;
    private Double costoInversionPtar;
    private Double costoOM;
    private Double costoOm;
    private Double dbo;
    private Double dboProy;
    private String descripcion;
    private Double dotacionNeta;
    private Double dotacionNetaProy;
    private Double dqo;
    private Double dqoProy;
    private String estado;
    private Double factorMayoracionDiario;
    private Double factorMayoracionDiarioProy;
    private Date fechaCreacion;
    private Date fechaModificacion;
    private String infoAdicional;
    private String infoAdicional2;
    private String nombre;
    private Double poblacionProy;
    private Double sst;
    private Double sstProy;
    private Long subAlternativaStaId;
    private String tipoTecnologia;
    private Double totalCostoInversion;
    private Long usuarioCreacion;
    private Long usuarioModificacion;
    private Long alternativaStaId_AlternativaSta;

    public Double getAnioBase() {
        return anioBase;
    }

    public void setAnioBase(Double anioBase) {
        this.anioBase = anioBase;
    }

    public Double getAnioProyeccion() {
        return anioProyeccion;
    }

    public void setAnioProyeccion(Double anioProyeccion) {
        this.anioProyeccion = anioProyeccion;
    }

    public Double getAreaDeInfiltracion() {
        return areaDeInfiltracion;
    }

    public void setAreaDeInfiltracion(Double areaDeInfiltracion) {
        this.areaDeInfiltracion = areaDeInfiltracion;
    }

    public Double getAreaDeInfiltracionProy() {
        return areaDeInfiltracionProy;
    }

    public void setAreaDeInfiltracionProy(Double areaDeInfiltracionProy) {
        this.areaDeInfiltracionProy = areaDeInfiltracionProy;
    }

    public Double getCargaDbo5() {
        return cargaDbo5;
    }

    public void setCargaDbo5(Double cargaDbo5) {
        this.cargaDbo5 = cargaDbo5;
    }

    public Double getCargaDbo5Proy() {
        return cargaDbo5Proy;
    }

    public void setCargaDbo5Proy(Double cargaDbo5Proy) {
        this.cargaDbo5Proy = cargaDbo5Proy;
    }

    public Double getCargaDqo() {
        return cargaDqo;
    }

    public void setCargaDqo(Double cargaDqo) {
        this.cargaDqo = cargaDqo;
    }

    public Double getCargaDqoProy() {
        return cargaDqoProy;
    }

    public void setCargaDqoProy(Double cargaDqoProy) {
        this.cargaDqoProy = cargaDqoProy;
    }

    public Double getCargaSst() {
        return cargaSst;
    }

    public void setCargaSst(Double cargaSst) {
        this.cargaSst = cargaSst;
    }

    public Double getCargaSstProy() {
        return cargaSstProy;
    }

    public void setCargaSstProy(Double cargaSstProy) {
        this.cargaSstProy = cargaSstProy;
    }

    public Double getCaudalDeInfiltracion() {
        return caudalDeInfiltracion;
    }

    public void setCaudalDeInfiltracion(Double caudalDeInfiltracion) {
        this.caudalDeInfiltracion = caudalDeInfiltracion;
    }

    public Double getCaudalDeInfiltracionProy() {
        return caudalDeInfiltracionProy;
    }

    public void setCaudalDeInfiltracionProy(Double caudalDeInfiltracionProy) {
        this.caudalDeInfiltracionProy = caudalDeInfiltracionProy;
    }

    public Double getCaudalMaximo() {
        return caudalMaximo;
    }

    public void setCaudalMaximo(Double caudalMaximo) {
        this.caudalMaximo = caudalMaximo;
    }

    public Double getCaudalMaximoProy() {
        return caudalMaximoProy;
    }

    public void setCaudalMaximoProy(Double caudalMaximoProy) {
        this.caudalMaximoProy = caudalMaximoProy;
    }

    public Double getCaudalMedioDiario() {
        return caudalMedioDiario;
    }

    public void setCaudalMedioDiario(Double caudalMedioDiario) {
        this.caudalMedioDiario = caudalMedioDiario;
    }

    public Double getCaudalMedioDiarioProy() {
        return caudalMedioDiarioProy;
    }

    public void setCaudalMedioDiarioProy(Double caudalMedioDiarioProy) {
        this.caudalMedioDiarioProy = caudalMedioDiarioProy;
    }

    public Double getCaudalNoResidencial() {
        return caudalNoResidencial;
    }

    public void setCaudalNoResidencial(Double caudalNoResidencial) {
        this.caudalNoResidencial = caudalNoResidencial;
    }

    public Double getCaudalNoResidencialProy() {
        return caudalNoResidencialProy;
    }

    public void setCaudalNoResidencialProy(Double caudalNoResidencialProy) {
        this.caudalNoResidencialProy = caudalNoResidencialProy;
    }

    public Double getCaudalonDeAguaResidencialDomestica() {
        return caudalonDeAguaResidencialDomestica;
    }

    public void setCaudalonDeAguaResidencialDomestica(
        Double caudalonDeAguaResidencialDomestica) {
        this.caudalonDeAguaResidencialDomestica = caudalonDeAguaResidencialDomestica;
    }

    public Double getCaudalonDeAguaResidencialDomesticaProy() {
        return caudalonDeAguaResidencialDomesticaProy;
    }

    public void setCaudalonDeAguaResidencialDomesticaProy(
        Double caudalonDeAguaResidencialDomesticaProy) {
        this.caudalonDeAguaResidencialDomesticaProy = caudalonDeAguaResidencialDomesticaProy;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Double getCoeficienteDeInfiltracion() {
        return coeficienteDeInfiltracion;
    }

    public void setCoeficienteDeInfiltracion(Double coeficienteDeInfiltracion) {
        this.coeficienteDeInfiltracion = coeficienteDeInfiltracion;
    }

    public Double getCoeficienteDeInfiltracionProy() {
        return coeficienteDeInfiltracionProy;
    }

    public void setCoeficienteDeInfiltracionProy(
        Double coeficienteDeInfiltracionProy) {
        this.coeficienteDeInfiltracionProy = coeficienteDeInfiltracionProy;
    }

    public Double getCoeficonDeRetorno() {
        return coeficonDeRetorno;
    }

    public void setCoeficonDeRetorno(Double coeficonDeRetorno) {
        this.coeficonDeRetorno = coeficonDeRetorno;
    }

    public Double getCoeficonDeRetornoProy() {
        return coeficonDeRetornoProy;
    }

    public void setCoeficonDeRetornoProy(Double coeficonDeRetornoProy) {
        this.coeficonDeRetornoProy = coeficonDeRetornoProy;
    }

    public Double getCostoInversionAlcantarillado() {
        return costoInversionAlcantarillado;
    }

    public void setCostoInversionAlcantarillado(
        Double costoInversionAlcantarillado) {
        this.costoInversionAlcantarillado = costoInversionAlcantarillado;
    }

    public Double getCostoInversionPtar() {
        return costoInversionPtar;
    }

    public void setCostoInversionPtar(Double costoInversionPtar) {
        this.costoInversionPtar = costoInversionPtar;
    }

    public Double getCostoOM() {
        return costoOM;
    }

    public void setCostoOM(Double costoOM) {
        this.costoOM = costoOM;
    }

    public Double getCostoOm() {
        return costoOm;
    }

    public void setCostoOm(Double costoOm) {
        this.costoOm = costoOm;
    }

    public Double getDbo() {
        return dbo;
    }

    public void setDbo(Double dbo) {
        this.dbo = dbo;
    }

    public Double getDboProy() {
        return dboProy;
    }

    public void setDboProy(Double dboProy) {
        this.dboProy = dboProy;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Double getDotacionNeta() {
        return dotacionNeta;
    }

    public void setDotacionNeta(Double dotacionNeta) {
        this.dotacionNeta = dotacionNeta;
    }

    public Double getDotacionNetaProy() {
        return dotacionNetaProy;
    }

    public void setDotacionNetaProy(Double dotacionNetaProy) {
        this.dotacionNetaProy = dotacionNetaProy;
    }

    public Double getDqo() {
        return dqo;
    }

    public void setDqo(Double dqo) {
        this.dqo = dqo;
    }

    public Double getDqoProy() {
        return dqoProy;
    }

    public void setDqoProy(Double dqoProy) {
        this.dqoProy = dqoProy;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Double getFactorMayoracionDiario() {
        return factorMayoracionDiario;
    }

    public void setFactorMayoracionDiario(Double factorMayoracionDiario) {
        this.factorMayoracionDiario = factorMayoracionDiario;
    }

    public Double getFactorMayoracionDiarioProy() {
        return factorMayoracionDiarioProy;
    }

    public void setFactorMayoracionDiarioProy(Double factorMayoracionDiarioProy) {
        this.factorMayoracionDiarioProy = factorMayoracionDiarioProy;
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

    public Double getPoblacionProy() {
        return poblacionProy;
    }

    public void setPoblacionProy(Double poblacionProy) {
        this.poblacionProy = poblacionProy;
    }

    public Double getSst() {
        return sst;
    }

    public void setSst(Double sst) {
        this.sst = sst;
    }

    public Double getSstProy() {
        return sstProy;
    }

    public void setSstProy(Double sstProy) {
        this.sstProy = sstProy;
    }

    public Long getSubAlternativaStaId() {
        return subAlternativaStaId;
    }

    public void setSubAlternativaStaId(Long subAlternativaStaId) {
        this.subAlternativaStaId = subAlternativaStaId;
    }

    public String getTipoTecnologia() {
        return tipoTecnologia;
    }

    public void setTipoTecnologia(String tipoTecnologia) {
        this.tipoTecnologia = tipoTecnologia;
    }

    public Double getTotalCostoInversion() {
        return totalCostoInversion;
    }

    public void setTotalCostoInversion(Double totalCostoInversion) {
        this.totalCostoInversion = totalCostoInversion;
    }

    public Long getUsuarioCreacion() {
        return usuarioCreacion;
    }

    public void setUsuarioCreacion(Long usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }

    public Long getUsuarioModificacion() {
        return usuarioModificacion;
    }

    public void setUsuarioModificacion(Long usuarioModificacion) {
        this.usuarioModificacion = usuarioModificacion;
    }

    public Long getAlternativaStaId_AlternativaSta() {
        return alternativaStaId_AlternativaSta;
    }

    public void setAlternativaStaId_AlternativaSta(
        Long alternativaStaId_AlternativaSta) {
        this.alternativaStaId_AlternativaSta = alternativaStaId_AlternativaSta;
    }
}
