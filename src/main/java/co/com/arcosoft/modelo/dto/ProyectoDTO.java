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
public class ProyectoDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(ProyectoDTO.class);
    private Double ccAporteComercial;
    private Double ccAporteIndustrial;
    private Double censoAdicionales;
    private Double ccAporteInstitucional;
    private Double ccAporteMaximoCxErrada;
    private Double ccAportePorInfiltracion;
    private Double ccAreaAlcantarilladoInfluenciaPorInfiltracion;
    private Double ccAreaComercial;
    private Double ccAreaIndustrial;
    private Double ccAreaInstitucional;
    private Double ccAreaServidaCxErrada;
    private Double ccCaudalAguaMedioDisenoLtdia;
    private Double ccCaudalAguaMedioDisenoM3dia;
    private String color;
    private Long anioFiscal;
    private String ccCaudalAguaNoDomesticadasAporteComercial;
    private String ccCaudalAguaNoDomesticadasAporteIndustrial;
    private String ccCaudalAguaNoDomesticadasAporteInstitucional;
    private String ccCaudalAguaNoDomesticadasCaudalInfiltracion;
    private String ccCaudalAguaNoDomesticadasConexionesErradas;
    private Double ccCaudalAguasResidualesDomesticasLts;
    private Double ccCaudalAguasResidualesDomesticasM3dia;
    private Double ccCaudalAguasResidualesGenOcuPermanentesLtdia;
    private Double ccCaudalAguasResidualesGenOcuPermanentesM3dia;
    private Double ccCaudalAguasResidualesGenOcuTemporalesLtdia;
    private Double ccCaudalAguasResidualesGenOcuTemporalesM3dia;
    private Double ccCaudalComercialLts;
    private Double ccCaudalComercialM3dia;
    private Double ccCaudalIndustrialLts;
    private Double ccCaudalIndustrialM3dia;
    private Double ccCaudalInfiltracionPorAreaAlcantarilladoLts;
    private Double ccCaudalInfiltracionPorAreaAlcantarilladoM3dia;
    private Double ccCaudalInfiltracionPorExtensionRedLts;
    private Double ccCaudalInfiltracionPorExtensionRedM3dia;
    private Double ccCaudalInstitucionalLts;
    private Double ccCaudalInstitucionalM3dia;
    private Double ccCaudalMedioIndustrialLts;
    private Double ccCaudalMedioIndustrialM3dia;
    private Double ccCaudalPorConexionErradaLts;
    private Double ccCaudalPorConexionErradaM3dia;
    private Double ccLongitudAlcantarillado;
    private String ccMetodoCalculoCaudalInfiltracion;
    private Double ccTasaInfiltracion;
    private String ccTieneRegistrosMedicionCaudalesOrigenIndustrial;
    private Long ciudadId;
    private Double cmdCaudalMaximoDiarioLts;
    private Double cmdCaudalMaximoDiarioM3dia;
    private Double cmdCaudalMaximoDiarioM3s;
    private Double cmdCaudalMedioDiarioLts;
    private Double cmdCaudalMedioDiarioM3dia;
    private Double cmdCaudalMedioDiarioM3s;
    private Double cmdCaudalMinimoDiarioLts;
    private Double cmdCaudalMinimoDiarioM3dia;
    private Double cmdCaudalMinimoDiarioM3s;
    private Double cmdCoeficienteHorarioMenorConsumo;
    private Double cmdCoeficienteMayoracionVrh;
    private String codigo;
    private Long compania;
    private Double deAnioCensoMasAntiguo;
    private Double deAnioCensoMasReciente;
    private Long deAnioProyecto;
    private Double deCaudalMaximoDiarioLts;
    private Double deCaudalMaximoDiarioM3d;
    private Double deCaudalMaximoDiarioM3s;
    private Double deCaudalMedioDiarioLts;
    private Double deCaudalMedioDiarioM3d;
    private Double deCaudalMedioDiarioM3s;
    private Double deCaudalMinimoDiarioLts;
    private Double deCaudalMinimoDiarioM3d;
    private Double deCaudalMinimoDiarioM3s;
    private Double deCoeficienteRetorno;
    private Double deContribuccionAguaResidualOcuPermanentes;
    private Double deContribuccionAguaResidualOcuTemporales;
    private Double deDotacionNetaAguaPotable;
    private Date deFechaProyecto;
    private Double deNumeroOcupantesPermanentes;
    private Double deNumeroOcupantesTemporales;
    private Double dePeriodoDisenoAnios;
    private Double dePoblacionCensoMasAntiguo;
    private Double dePoblacionCensoMasReciente;
    private Double deTemperaturaMediaLocalidad;
    private String deTieneDatosCaudalesDiseno;
    private String deTipoProyecto;
    private String descripcion;
    private String estado;
    private Date fechaCreacion;
    private Date fechaModificacion;
    private String infoAdicional;
    private String infoAdicional2;
    private String nombre;
    private Double poblacion;
    private Double ppAnioCensoAdicional1;
    private Double ppAnioCensoAdicional10;
    private Double ppAnioCensoAdicional2;
    private Double ppAnioCensoAdicional3;
    private Double ppAnioCensoAdicional4;
    private Double ppAnioCensoAdicional5;
    private Double ppAnioCensoAdicional6;
    private Double ppAnioCensoAdicional7;
    private Double ppAnioCensoAdicional8;
    private Double ppAnioCensoAdicional9;
    private Double ppPoblacionCensoAdicional1;
    private Double ppPoblacionCensoAdicional10;
    private Double ppPoblacionCensoAdicional2;
    private Double ppPoblacionCensoAdicional3;
    private Double ppPoblacionCensoAdicional4;
    private Double ppPoblacionCensoAdicional5;
    private Double ppPoblacionCensoAdicional6;
    private Double ppPoblacionCensoAdicional7;
    private Double ppPoblacionCensoAdicional8;
    private Double ppPoblacionCensoAdicional9;
    private Double ppPoblacionProyectadaFuturaMetodoAritmetico;
    private Double ppPoblacionProyectadaFuturaMetodoGeometrico;
    private Double ppPoblacionProyectadaFuturaMetodoLogaritmico;
    private Double ppPoblacionProyectadaFuturaPf;
    private String ppRegistrarCuartoCenso;
    private String ppRegistrarNovenoCenso;
    private String ppRegistrarOctavoCenso;
    private String ppRegistrarQuintoCenso;
    private String ppRegistrarSegundoCenso;
    private String ppRegistrarSeptimoCenso;
    private String ppRegistrarSextoCenso;
    private String ppRegistrarTdecimoCenso10;
    private String ppRegistrarTercerCenso;
    private Double ppTasaCrecimientoPoblacionalK;
    private Double ppTasaCrecimientoPoblacionalK1;
    private Double ppTasaCrecimientoPoblacionalK2;
    private Double ppTasaCrecimientoPoblacionalK3;
    private Double ppTasaCrecimientoPoblacionalR;
    private String ppTipoMetodoCalculoPoblacionFutura;
    private Long proyectoId;
    private Long usuarioCreacion;
    private Long usuarioModificacion;
    private String secuencia;

    public Double getCcAporteComercial() {
        return ccAporteComercial;
    }

    public void setCcAporteComercial(Double ccAporteComercial) {
        this.ccAporteComercial = ccAporteComercial;
    }

    public Double getCcAporteIndustrial() {
        return ccAporteIndustrial;
    }

    public void setCcAporteIndustrial(Double ccAporteIndustrial) {
        this.ccAporteIndustrial = ccAporteIndustrial;
    }

    public Double getCcAporteInstitucional() {
        return ccAporteInstitucional;
    }

    public void setCcAporteInstitucional(Double ccAporteInstitucional) {
        this.ccAporteInstitucional = ccAporteInstitucional;
    }

    public Double getCcAporteMaximoCxErrada() {
        return ccAporteMaximoCxErrada;
    }

    public void setCcAporteMaximoCxErrada(Double ccAporteMaximoCxErrada) {
        this.ccAporteMaximoCxErrada = ccAporteMaximoCxErrada;
    }

    public Double getCcAportePorInfiltracion() {
        return ccAportePorInfiltracion;
    }

    public void setCcAportePorInfiltracion(Double ccAportePorInfiltracion) {
        this.ccAportePorInfiltracion = ccAportePorInfiltracion;
    }

    public Double getCcAreaAlcantarilladoInfluenciaPorInfiltracion() {
        return ccAreaAlcantarilladoInfluenciaPorInfiltracion;
    }

    public void setCcAreaAlcantarilladoInfluenciaPorInfiltracion(
        Double ccAreaAlcantarilladoInfluenciaPorInfiltracion) {
        this.ccAreaAlcantarilladoInfluenciaPorInfiltracion = ccAreaAlcantarilladoInfluenciaPorInfiltracion;
    }

    public Double getCcAreaComercial() {
        return ccAreaComercial;
    }

    public void setCcAreaComercial(Double ccAreaComercial) {
        this.ccAreaComercial = ccAreaComercial;
    }

    public Double getCcAreaIndustrial() {
        return ccAreaIndustrial;
    }

    public void setCcAreaIndustrial(Double ccAreaIndustrial) {
        this.ccAreaIndustrial = ccAreaIndustrial;
    }

    public Double getCcAreaInstitucional() {
        return ccAreaInstitucional;
    }

    public void setCcAreaInstitucional(Double ccAreaInstitucional) {
        this.ccAreaInstitucional = ccAreaInstitucional;
    }

    public Double getCcAreaServidaCxErrada() {
        return ccAreaServidaCxErrada;
    }

    public void setCcAreaServidaCxErrada(Double ccAreaServidaCxErrada) {
        this.ccAreaServidaCxErrada = ccAreaServidaCxErrada;
    }

    public Double getCcCaudalAguaMedioDisenoLtdia() {
        return ccCaudalAguaMedioDisenoLtdia;
    }

    public void setCcCaudalAguaMedioDisenoLtdia(
        Double ccCaudalAguaMedioDisenoLtdia) {
        this.ccCaudalAguaMedioDisenoLtdia = ccCaudalAguaMedioDisenoLtdia;
    }

    public Double getCcCaudalAguaMedioDisenoM3dia() {
        return ccCaudalAguaMedioDisenoM3dia;
    }

    public void setCcCaudalAguaMedioDisenoM3dia(
        Double ccCaudalAguaMedioDisenoM3dia) {
        this.ccCaudalAguaMedioDisenoM3dia = ccCaudalAguaMedioDisenoM3dia;
    }

    public String getCcCaudalAguaNoDomesticadasAporteComercial() {
        return ccCaudalAguaNoDomesticadasAporteComercial;
    }

    public void setCcCaudalAguaNoDomesticadasAporteComercial(
        String ccCaudalAguaNoDomesticadasAporteComercial) {
        this.ccCaudalAguaNoDomesticadasAporteComercial = ccCaudalAguaNoDomesticadasAporteComercial;
    }

    public String getCcCaudalAguaNoDomesticadasAporteIndustrial() {
        return ccCaudalAguaNoDomesticadasAporteIndustrial;
    }

    public void setCcCaudalAguaNoDomesticadasAporteIndustrial(
        String ccCaudalAguaNoDomesticadasAporteIndustrial) {
        this.ccCaudalAguaNoDomesticadasAporteIndustrial = ccCaudalAguaNoDomesticadasAporteIndustrial;
    }

    public String getCcCaudalAguaNoDomesticadasAporteInstitucional() {
        return ccCaudalAguaNoDomesticadasAporteInstitucional;
    }

    public void setCcCaudalAguaNoDomesticadasAporteInstitucional(
        String ccCaudalAguaNoDomesticadasAporteInstitucional) {
        this.ccCaudalAguaNoDomesticadasAporteInstitucional = ccCaudalAguaNoDomesticadasAporteInstitucional;
    }

    public String getCcCaudalAguaNoDomesticadasCaudalInfiltracion() {
        return ccCaudalAguaNoDomesticadasCaudalInfiltracion;
    }

    public void setCcCaudalAguaNoDomesticadasCaudalInfiltracion(
        String ccCaudalAguaNoDomesticadasCaudalInfiltracion) {
        this.ccCaudalAguaNoDomesticadasCaudalInfiltracion = ccCaudalAguaNoDomesticadasCaudalInfiltracion;
    }

    public String getCcCaudalAguaNoDomesticadasConexionesErradas() {
        return ccCaudalAguaNoDomesticadasConexionesErradas;
    }

    public void setCcCaudalAguaNoDomesticadasConexionesErradas(
        String ccCaudalAguaNoDomesticadasConexionesErradas) {
        this.ccCaudalAguaNoDomesticadasConexionesErradas = ccCaudalAguaNoDomesticadasConexionesErradas;
    }

    public Double getCcCaudalAguasResidualesDomesticasLts() {
        return ccCaudalAguasResidualesDomesticasLts;
    }

    public void setCcCaudalAguasResidualesDomesticasLts(
        Double ccCaudalAguasResidualesDomesticasLts) {
        this.ccCaudalAguasResidualesDomesticasLts = ccCaudalAguasResidualesDomesticasLts;
    }

    public Double getCcCaudalAguasResidualesDomesticasM3dia() {
        return ccCaudalAguasResidualesDomesticasM3dia;
    }

    public void setCcCaudalAguasResidualesDomesticasM3dia(
        Double ccCaudalAguasResidualesDomesticasM3dia) {
        this.ccCaudalAguasResidualesDomesticasM3dia = ccCaudalAguasResidualesDomesticasM3dia;
    }

    public Double getCcCaudalAguasResidualesGenOcuPermanentesLtdia() {
        return ccCaudalAguasResidualesGenOcuPermanentesLtdia;
    }

    public void setCcCaudalAguasResidualesGenOcuPermanentesLtdia(
        Double ccCaudalAguasResidualesGenOcuPermanentesLtdia) {
        this.ccCaudalAguasResidualesGenOcuPermanentesLtdia = ccCaudalAguasResidualesGenOcuPermanentesLtdia;
    }

    public Double getCcCaudalAguasResidualesGenOcuPermanentesM3dia() {
        return ccCaudalAguasResidualesGenOcuPermanentesM3dia;
    }

    public void setCcCaudalAguasResidualesGenOcuPermanentesM3dia(
        Double ccCaudalAguasResidualesGenOcuPermanentesM3dia) {
        this.ccCaudalAguasResidualesGenOcuPermanentesM3dia = ccCaudalAguasResidualesGenOcuPermanentesM3dia;
    }

    public Double getCcCaudalAguasResidualesGenOcuTemporalesLtdia() {
        return ccCaudalAguasResidualesGenOcuTemporalesLtdia;
    }

    public void setCcCaudalAguasResidualesGenOcuTemporalesLtdia(
        Double ccCaudalAguasResidualesGenOcuTemporalesLtdia) {
        this.ccCaudalAguasResidualesGenOcuTemporalesLtdia = ccCaudalAguasResidualesGenOcuTemporalesLtdia;
    }

    public Double getCcCaudalAguasResidualesGenOcuTemporalesM3dia() {
        return ccCaudalAguasResidualesGenOcuTemporalesM3dia;
    }

    public void setCcCaudalAguasResidualesGenOcuTemporalesM3dia(
        Double ccCaudalAguasResidualesGenOcuTemporalesM3dia) {
        this.ccCaudalAguasResidualesGenOcuTemporalesM3dia = ccCaudalAguasResidualesGenOcuTemporalesM3dia;
    }

    public Double getCcCaudalComercialLts() {
        return ccCaudalComercialLts;
    }

    public void setCcCaudalComercialLts(Double ccCaudalComercialLts) {
        this.ccCaudalComercialLts = ccCaudalComercialLts;
    }

    public Double getCcCaudalComercialM3dia() {
        return ccCaudalComercialM3dia;
    }

    public void setCcCaudalComercialM3dia(Double ccCaudalComercialM3dia) {
        this.ccCaudalComercialM3dia = ccCaudalComercialM3dia;
    }

    public Double getCcCaudalIndustrialLts() {
        return ccCaudalIndustrialLts;
    }

    public void setCcCaudalIndustrialLts(Double ccCaudalIndustrialLts) {
        this.ccCaudalIndustrialLts = ccCaudalIndustrialLts;
    }

    public Double getCcCaudalIndustrialM3dia() {
        return ccCaudalIndustrialM3dia;
    }

    public void setCcCaudalIndustrialM3dia(Double ccCaudalIndustrialM3dia) {
        this.ccCaudalIndustrialM3dia = ccCaudalIndustrialM3dia;
    }

    public Double getCcCaudalInfiltracionPorAreaAlcantarilladoLts() {
        return ccCaudalInfiltracionPorAreaAlcantarilladoLts;
    }

    public void setCcCaudalInfiltracionPorAreaAlcantarilladoLts(
        Double ccCaudalInfiltracionPorAreaAlcantarilladoLts) {
        this.ccCaudalInfiltracionPorAreaAlcantarilladoLts = ccCaudalInfiltracionPorAreaAlcantarilladoLts;
    }

    public Double getCcCaudalInfiltracionPorAreaAlcantarilladoM3dia() {
        return ccCaudalInfiltracionPorAreaAlcantarilladoM3dia;
    }

    public void setCcCaudalInfiltracionPorAreaAlcantarilladoM3dia(
        Double ccCaudalInfiltracionPorAreaAlcantarilladoM3dia) {
        this.ccCaudalInfiltracionPorAreaAlcantarilladoM3dia = ccCaudalInfiltracionPorAreaAlcantarilladoM3dia;
    }

    public Double getCcCaudalInfiltracionPorExtensionRedLts() {
        return ccCaudalInfiltracionPorExtensionRedLts;
    }

    public void setCcCaudalInfiltracionPorExtensionRedLts(
        Double ccCaudalInfiltracionPorExtensionRedLts) {
        this.ccCaudalInfiltracionPorExtensionRedLts = ccCaudalInfiltracionPorExtensionRedLts;
    }

    public Double getCcCaudalInfiltracionPorExtensionRedM3dia() {
        return ccCaudalInfiltracionPorExtensionRedM3dia;
    }

    public void setCcCaudalInfiltracionPorExtensionRedM3dia(
        Double ccCaudalInfiltracionPorExtensionRedM3dia) {
        this.ccCaudalInfiltracionPorExtensionRedM3dia = ccCaudalInfiltracionPorExtensionRedM3dia;
    }

    public Double getCcCaudalInstitucionalLts() {
        return ccCaudalInstitucionalLts;
    }

    public void setCcCaudalInstitucionalLts(Double ccCaudalInstitucionalLts) {
        this.ccCaudalInstitucionalLts = ccCaudalInstitucionalLts;
    }

    public Double getCcCaudalInstitucionalM3dia() {
        return ccCaudalInstitucionalM3dia;
    }

    public void setCcCaudalInstitucionalM3dia(Double ccCaudalInstitucionalM3dia) {
        this.ccCaudalInstitucionalM3dia = ccCaudalInstitucionalM3dia;
    }

    public Double getCcCaudalMedioIndustrialLts() {
        return ccCaudalMedioIndustrialLts;
    }

    public void setCcCaudalMedioIndustrialLts(Double ccCaudalMedioIndustrialLts) {
        this.ccCaudalMedioIndustrialLts = ccCaudalMedioIndustrialLts;
    }

    public Double getCcCaudalMedioIndustrialM3dia() {
        return ccCaudalMedioIndustrialM3dia;
    }

    public void setCcCaudalMedioIndustrialM3dia(
        Double ccCaudalMedioIndustrialM3dia) {
        this.ccCaudalMedioIndustrialM3dia = ccCaudalMedioIndustrialM3dia;
    }

    public Double getCcCaudalPorConexionErradaLts() {
        return ccCaudalPorConexionErradaLts;
    }

    public void setCcCaudalPorConexionErradaLts(
        Double ccCaudalPorConexionErradaLts) {
        this.ccCaudalPorConexionErradaLts = ccCaudalPorConexionErradaLts;
    }

    public Double getCcCaudalPorConexionErradaM3dia() {
        return ccCaudalPorConexionErradaM3dia;
    }

    public void setCcCaudalPorConexionErradaM3dia(
        Double ccCaudalPorConexionErradaM3dia) {
        this.ccCaudalPorConexionErradaM3dia = ccCaudalPorConexionErradaM3dia;
    }

    public Double getCcLongitudAlcantarillado() {
        return ccLongitudAlcantarillado;
    }

    public void setCcLongitudAlcantarillado(Double ccLongitudAlcantarillado) {
        this.ccLongitudAlcantarillado = ccLongitudAlcantarillado;
    }

    public String getCcMetodoCalculoCaudalInfiltracion() {
        return ccMetodoCalculoCaudalInfiltracion;
    }

    public void setCcMetodoCalculoCaudalInfiltracion(
        String ccMetodoCalculoCaudalInfiltracion) {
        this.ccMetodoCalculoCaudalInfiltracion = ccMetodoCalculoCaudalInfiltracion;
    }

    public Double getCcTasaInfiltracion() {
        return ccTasaInfiltracion;
    }

    public void setCcTasaInfiltracion(Double ccTasaInfiltracion) {
        this.ccTasaInfiltracion = ccTasaInfiltracion;
    }

    public String getCcTieneRegistrosMedicionCaudalesOrigenIndustrial() {
        return ccTieneRegistrosMedicionCaudalesOrigenIndustrial;
    }

    public void setCcTieneRegistrosMedicionCaudalesOrigenIndustrial(
        String ccTieneRegistrosMedicionCaudalesOrigenIndustrial) {
        this.ccTieneRegistrosMedicionCaudalesOrigenIndustrial = ccTieneRegistrosMedicionCaudalesOrigenIndustrial;
    }

    public Long getCiudadId() {
        return ciudadId;
    }

    public void setCiudadId(Long ciudadId) {
        this.ciudadId = ciudadId;
    }

    public Double getCmdCaudalMaximoDiarioLts() {
        return cmdCaudalMaximoDiarioLts;
    }

    public void setCmdCaudalMaximoDiarioLts(Double cmdCaudalMaximoDiarioLts) {
        this.cmdCaudalMaximoDiarioLts = cmdCaudalMaximoDiarioLts;
    }

    public Double getCmdCaudalMaximoDiarioM3dia() {
        return cmdCaudalMaximoDiarioM3dia;
    }

    public void setCmdCaudalMaximoDiarioM3dia(Double cmdCaudalMaximoDiarioM3dia) {
        this.cmdCaudalMaximoDiarioM3dia = cmdCaudalMaximoDiarioM3dia;
    }

    public Double getCmdCaudalMaximoDiarioM3s() {
        return cmdCaudalMaximoDiarioM3s;
    }

    public void setCmdCaudalMaximoDiarioM3s(Double cmdCaudalMaximoDiarioM3s) {
        this.cmdCaudalMaximoDiarioM3s = cmdCaudalMaximoDiarioM3s;
    }

    public Double getCmdCaudalMedioDiarioLts() {
        return cmdCaudalMedioDiarioLts;
    }

    public void setCmdCaudalMedioDiarioLts(Double cmdCaudalMedioDiarioLts) {
        this.cmdCaudalMedioDiarioLts = cmdCaudalMedioDiarioLts;
    }

    public Double getCmdCaudalMedioDiarioM3dia() {
        return cmdCaudalMedioDiarioM3dia;
    }

    public void setCmdCaudalMedioDiarioM3dia(Double cmdCaudalMedioDiarioM3dia) {
        this.cmdCaudalMedioDiarioM3dia = cmdCaudalMedioDiarioM3dia;
    }

    public Double getCmdCaudalMedioDiarioM3s() {
        return cmdCaudalMedioDiarioM3s;
    }

    public void setCmdCaudalMedioDiarioM3s(Double cmdCaudalMedioDiarioM3s) {
        this.cmdCaudalMedioDiarioM3s = cmdCaudalMedioDiarioM3s;
    }

    public Double getCmdCaudalMinimoDiarioLts() {
        return cmdCaudalMinimoDiarioLts;
    }

    public void setCmdCaudalMinimoDiarioLts(Double cmdCaudalMinimoDiarioLts) {
        this.cmdCaudalMinimoDiarioLts = cmdCaudalMinimoDiarioLts;
    }

    public Double getCmdCaudalMinimoDiarioM3dia() {
        return cmdCaudalMinimoDiarioM3dia;
    }

    public void setCmdCaudalMinimoDiarioM3dia(Double cmdCaudalMinimoDiarioM3dia) {
        this.cmdCaudalMinimoDiarioM3dia = cmdCaudalMinimoDiarioM3dia;
    }

    public Double getCmdCaudalMinimoDiarioM3s() {
        return cmdCaudalMinimoDiarioM3s;
    }

    public void setCmdCaudalMinimoDiarioM3s(Double cmdCaudalMinimoDiarioM3s) {
        this.cmdCaudalMinimoDiarioM3s = cmdCaudalMinimoDiarioM3s;
    }

    public Double getCmdCoeficienteHorarioMenorConsumo() {
        return cmdCoeficienteHorarioMenorConsumo;
    }

    public void setCmdCoeficienteHorarioMenorConsumo(
        Double cmdCoeficienteHorarioMenorConsumo) {
        this.cmdCoeficienteHorarioMenorConsumo = cmdCoeficienteHorarioMenorConsumo;
    }

    public Double getCmdCoeficienteMayoracionVrh() {
        return cmdCoeficienteMayoracionVrh;
    }

    public void setCmdCoeficienteMayoracionVrh(
        Double cmdCoeficienteMayoracionVrh) {
        this.cmdCoeficienteMayoracionVrh = cmdCoeficienteMayoracionVrh;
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

    public Double getDeAnioCensoMasAntiguo() {
        return deAnioCensoMasAntiguo;
    }

    public void setDeAnioCensoMasAntiguo(Double deAnioCensoMasAntiguo) {
        this.deAnioCensoMasAntiguo = deAnioCensoMasAntiguo;
    }

    public Double getDeAnioCensoMasReciente() {
        return deAnioCensoMasReciente;
    }

    public void setDeAnioCensoMasReciente(Double deAnioCensoMasReciente) {
        this.deAnioCensoMasReciente = deAnioCensoMasReciente;
    }

    public Long getDeAnioProyecto() {
        return deAnioProyecto;
    }

    public void setDeAnioProyecto(Long deAnioProyecto) {
        this.deAnioProyecto = deAnioProyecto;
    }

    public Double getDeCaudalMaximoDiarioLts() {
        return deCaudalMaximoDiarioLts;
    }

    public void setDeCaudalMaximoDiarioLts(Double deCaudalMaximoDiarioLts) {
        this.deCaudalMaximoDiarioLts = deCaudalMaximoDiarioLts;
    }

    public Double getDeCaudalMaximoDiarioM3d() {
        return deCaudalMaximoDiarioM3d;
    }

    public void setDeCaudalMaximoDiarioM3d(Double deCaudalMaximoDiarioM3d) {
        this.deCaudalMaximoDiarioM3d = deCaudalMaximoDiarioM3d;
    }

    public Double getDeCaudalMaximoDiarioM3s() {
        return deCaudalMaximoDiarioM3s;
    }

    public void setDeCaudalMaximoDiarioM3s(Double deCaudalMaximoDiarioM3s) {
        this.deCaudalMaximoDiarioM3s = deCaudalMaximoDiarioM3s;
    }

    public Double getDeCaudalMedioDiarioLts() {
        return deCaudalMedioDiarioLts;
    }

    public void setDeCaudalMedioDiarioLts(Double deCaudalMedioDiarioLts) {
        this.deCaudalMedioDiarioLts = deCaudalMedioDiarioLts;
    }

    public Double getDeCaudalMedioDiarioM3d() {
        return deCaudalMedioDiarioM3d;
    }

    public void setDeCaudalMedioDiarioM3d(Double deCaudalMedioDiarioM3d) {
        this.deCaudalMedioDiarioM3d = deCaudalMedioDiarioM3d;
    }

    public Double getDeCaudalMedioDiarioM3s() {
        return deCaudalMedioDiarioM3s;
    }

    public void setDeCaudalMedioDiarioM3s(Double deCaudalMedioDiarioM3s) {
        this.deCaudalMedioDiarioM3s = deCaudalMedioDiarioM3s;
    }

    public Double getDeCaudalMinimoDiarioLts() {
        return deCaudalMinimoDiarioLts;
    }

    public void setDeCaudalMinimoDiarioLts(Double deCaudalMinimoDiarioLts) {
        this.deCaudalMinimoDiarioLts = deCaudalMinimoDiarioLts;
    }

    public Double getDeCaudalMinimoDiarioM3d() {
        return deCaudalMinimoDiarioM3d;
    }

    public void setDeCaudalMinimoDiarioM3d(Double deCaudalMinimoDiarioM3d) {
        this.deCaudalMinimoDiarioM3d = deCaudalMinimoDiarioM3d;
    }

    public Double getDeCaudalMinimoDiarioM3s() {
        return deCaudalMinimoDiarioM3s;
    }

    public void setDeCaudalMinimoDiarioM3s(Double deCaudalMinimoDiarioM3s) {
        this.deCaudalMinimoDiarioM3s = deCaudalMinimoDiarioM3s;
    }

    public Double getDeCoeficienteRetorno() {
        return deCoeficienteRetorno;
    }

    public void setDeCoeficienteRetorno(Double deCoeficienteRetorno) {
        this.deCoeficienteRetorno = deCoeficienteRetorno;
    }

    public Double getDeContribuccionAguaResidualOcuPermanentes() {
        return deContribuccionAguaResidualOcuPermanentes;
    }

    public void setDeContribuccionAguaResidualOcuPermanentes(
        Double deContribuccionAguaResidualOcuPermanentes) {
        this.deContribuccionAguaResidualOcuPermanentes = deContribuccionAguaResidualOcuPermanentes;
    }

    public Double getDeContribuccionAguaResidualOcuTemporales() {
        return deContribuccionAguaResidualOcuTemporales;
    }

    public void setDeContribuccionAguaResidualOcuTemporales(
        Double deContribuccionAguaResidualOcuTemporales) {
        this.deContribuccionAguaResidualOcuTemporales = deContribuccionAguaResidualOcuTemporales;
    }

    public Double getDeDotacionNetaAguaPotable() {
        return deDotacionNetaAguaPotable;
    }

    public void setDeDotacionNetaAguaPotable(Double deDotacionNetaAguaPotable) {
        this.deDotacionNetaAguaPotable = deDotacionNetaAguaPotable;
    }

    public Date getDeFechaProyecto() {
        return deFechaProyecto;
    }

    public void setDeFechaProyecto(Date deFechaProyecto) {
        this.deFechaProyecto = deFechaProyecto;
    }

    public Double getDeNumeroOcupantesPermanentes() {
        return deNumeroOcupantesPermanentes;
    }

    public void setDeNumeroOcupantesPermanentes(
        Double deNumeroOcupantesPermanentes) {
        this.deNumeroOcupantesPermanentes = deNumeroOcupantesPermanentes;
    }

    public Double getDeNumeroOcupantesTemporales() {
        return deNumeroOcupantesTemporales;
    }

    public void setDeNumeroOcupantesTemporales(
        Double deNumeroOcupantesTemporales) {
        this.deNumeroOcupantesTemporales = deNumeroOcupantesTemporales;
    }

    public Double getDePeriodoDisenoAnios() {
        return dePeriodoDisenoAnios;
    }

    public void setDePeriodoDisenoAnios(Double dePeriodoDisenoAnios) {
        this.dePeriodoDisenoAnios = dePeriodoDisenoAnios;
    }

    public Double getDePoblacionCensoMasAntiguo() {
        return dePoblacionCensoMasAntiguo;
    }

    public void setDePoblacionCensoMasAntiguo(Double dePoblacionCensoMasAntiguo) {
        this.dePoblacionCensoMasAntiguo = dePoblacionCensoMasAntiguo;
    }

    public Double getDePoblacionCensoMasReciente() {
        return dePoblacionCensoMasReciente;
    }

    public void setDePoblacionCensoMasReciente(
        Double dePoblacionCensoMasReciente) {
        this.dePoblacionCensoMasReciente = dePoblacionCensoMasReciente;
    }

    public Double getDeTemperaturaMediaLocalidad() {
        return deTemperaturaMediaLocalidad;
    }

    public void setDeTemperaturaMediaLocalidad(
        Double deTemperaturaMediaLocalidad) {
        this.deTemperaturaMediaLocalidad = deTemperaturaMediaLocalidad;
    }

    public String getDeTieneDatosCaudalesDiseno() {
        return deTieneDatosCaudalesDiseno;
    }

    public void setDeTieneDatosCaudalesDiseno(String deTieneDatosCaudalesDiseno) {
        this.deTieneDatosCaudalesDiseno = deTieneDatosCaudalesDiseno;
    }

    public String getDeTipoProyecto() {
        return deTipoProyecto;
    }

    public void setDeTipoProyecto(String deTipoProyecto) {
        this.deTipoProyecto = deTipoProyecto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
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

    public Double getPoblacion() {
        return poblacion;
    }

    public void setPoblacion(Double poblacion) {
        this.poblacion = poblacion;
    }

    public Double getPpAnioCensoAdicional1() {
        return ppAnioCensoAdicional1;
    }

    public void setPpAnioCensoAdicional1(Double ppAnioCensoAdicional1) {
        this.ppAnioCensoAdicional1 = ppAnioCensoAdicional1;
    }

    public Double getPpAnioCensoAdicional10() {
        return ppAnioCensoAdicional10;
    }

    public void setPpAnioCensoAdicional10(Double ppAnioCensoAdicional10) {
        this.ppAnioCensoAdicional10 = ppAnioCensoAdicional10;
    }

    public Double getPpAnioCensoAdicional2() {
        return ppAnioCensoAdicional2;
    }

    public void setPpAnioCensoAdicional2(Double ppAnioCensoAdicional2) {
        this.ppAnioCensoAdicional2 = ppAnioCensoAdicional2;
    }

    public Double getPpAnioCensoAdicional3() {
        return ppAnioCensoAdicional3;
    }

    public void setPpAnioCensoAdicional3(Double ppAnioCensoAdicional3) {
        this.ppAnioCensoAdicional3 = ppAnioCensoAdicional3;
    }

    public Double getPpAnioCensoAdicional4() {
        return ppAnioCensoAdicional4;
    }

    public void setPpAnioCensoAdicional4(Double ppAnioCensoAdicional4) {
        this.ppAnioCensoAdicional4 = ppAnioCensoAdicional4;
    }

    public Double getPpAnioCensoAdicional5() {
        return ppAnioCensoAdicional5;
    }

    public void setPpAnioCensoAdicional5(Double ppAnioCensoAdicional5) {
        this.ppAnioCensoAdicional5 = ppAnioCensoAdicional5;
    }

    public Double getPpAnioCensoAdicional6() {
        return ppAnioCensoAdicional6;
    }

    public void setPpAnioCensoAdicional6(Double ppAnioCensoAdicional6) {
        this.ppAnioCensoAdicional6 = ppAnioCensoAdicional6;
    }

    public Double getPpAnioCensoAdicional7() {
        return ppAnioCensoAdicional7;
    }

    public void setPpAnioCensoAdicional7(Double ppAnioCensoAdicional7) {
        this.ppAnioCensoAdicional7 = ppAnioCensoAdicional7;
    }

    public Double getPpAnioCensoAdicional8() {
        return ppAnioCensoAdicional8;
    }

    public void setPpAnioCensoAdicional8(Double ppAnioCensoAdicional8) {
        this.ppAnioCensoAdicional8 = ppAnioCensoAdicional8;
    }

    public Double getPpAnioCensoAdicional9() {
        return ppAnioCensoAdicional9;
    }

    public void setPpAnioCensoAdicional9(Double ppAnioCensoAdicional9) {
        this.ppAnioCensoAdicional9 = ppAnioCensoAdicional9;
    }

    public Double getPpPoblacionCensoAdicional1() {
        return ppPoblacionCensoAdicional1;
    }

    public void setPpPoblacionCensoAdicional1(Double ppPoblacionCensoAdicional1) {
        this.ppPoblacionCensoAdicional1 = ppPoblacionCensoAdicional1;
    }

    public Double getPpPoblacionCensoAdicional10() {
        return ppPoblacionCensoAdicional10;
    }

    public void setPpPoblacionCensoAdicional10(
        Double ppPoblacionCensoAdicional10) {
        this.ppPoblacionCensoAdicional10 = ppPoblacionCensoAdicional10;
    }

    public Double getPpPoblacionCensoAdicional2() {
        return ppPoblacionCensoAdicional2;
    }

    public void setPpPoblacionCensoAdicional2(Double ppPoblacionCensoAdicional2) {
        this.ppPoblacionCensoAdicional2 = ppPoblacionCensoAdicional2;
    }

    public Double getPpPoblacionCensoAdicional3() {
        return ppPoblacionCensoAdicional3;
    }

    public void setPpPoblacionCensoAdicional3(Double ppPoblacionCensoAdicional3) {
        this.ppPoblacionCensoAdicional3 = ppPoblacionCensoAdicional3;
    }

    public Double getPpPoblacionCensoAdicional4() {
        return ppPoblacionCensoAdicional4;
    }

    public void setPpPoblacionCensoAdicional4(Double ppPoblacionCensoAdicional4) {
        this.ppPoblacionCensoAdicional4 = ppPoblacionCensoAdicional4;
    }

    public Double getPpPoblacionCensoAdicional5() {
        return ppPoblacionCensoAdicional5;
    }

    public void setPpPoblacionCensoAdicional5(Double ppPoblacionCensoAdicional5) {
        this.ppPoblacionCensoAdicional5 = ppPoblacionCensoAdicional5;
    }

    public Double getPpPoblacionCensoAdicional6() {
        return ppPoblacionCensoAdicional6;
    }

    public void setPpPoblacionCensoAdicional6(Double ppPoblacionCensoAdicional6) {
        this.ppPoblacionCensoAdicional6 = ppPoblacionCensoAdicional6;
    }

    public Double getPpPoblacionCensoAdicional7() {
        return ppPoblacionCensoAdicional7;
    }

    public void setPpPoblacionCensoAdicional7(Double ppPoblacionCensoAdicional7) {
        this.ppPoblacionCensoAdicional7 = ppPoblacionCensoAdicional7;
    }

    public Double getPpPoblacionCensoAdicional8() {
        return ppPoblacionCensoAdicional8;
    }

    public void setPpPoblacionCensoAdicional8(Double ppPoblacionCensoAdicional8) {
        this.ppPoblacionCensoAdicional8 = ppPoblacionCensoAdicional8;
    }

    public Double getPpPoblacionCensoAdicional9() {
        return ppPoblacionCensoAdicional9;
    }

    public void setPpPoblacionCensoAdicional9(Double ppPoblacionCensoAdicional9) {
        this.ppPoblacionCensoAdicional9 = ppPoblacionCensoAdicional9;
    }

    public Double getPpPoblacionProyectadaFuturaMetodoAritmetico() {
        return ppPoblacionProyectadaFuturaMetodoAritmetico;
    }

    public void setPpPoblacionProyectadaFuturaMetodoAritmetico(
        Double ppPoblacionProyectadaFuturaMetodoAritmetico) {
        this.ppPoblacionProyectadaFuturaMetodoAritmetico = ppPoblacionProyectadaFuturaMetodoAritmetico;
    }

    public Double getPpPoblacionProyectadaFuturaMetodoGeometrico() {
        return ppPoblacionProyectadaFuturaMetodoGeometrico;
    }

    public void setPpPoblacionProyectadaFuturaMetodoGeometrico(
        Double ppPoblacionProyectadaFuturaMetodoGeometrico) {
        this.ppPoblacionProyectadaFuturaMetodoGeometrico = ppPoblacionProyectadaFuturaMetodoGeometrico;
    }

    public Double getPpPoblacionProyectadaFuturaMetodoLogaritmico() {
        return ppPoblacionProyectadaFuturaMetodoLogaritmico;
    }

    public void setPpPoblacionProyectadaFuturaMetodoLogaritmico(
        Double ppPoblacionProyectadaFuturaMetodoLogaritmico) {
        this.ppPoblacionProyectadaFuturaMetodoLogaritmico = ppPoblacionProyectadaFuturaMetodoLogaritmico;
    }

    public Double getPpPoblacionProyectadaFuturaPf() {
        return ppPoblacionProyectadaFuturaPf;
    }

    public void setPpPoblacionProyectadaFuturaPf(
        Double ppPoblacionProyectadaFuturaPf) {
        this.ppPoblacionProyectadaFuturaPf = ppPoblacionProyectadaFuturaPf;
    }

    public String getPpRegistrarCuartoCenso() {
        return ppRegistrarCuartoCenso;
    }

    public void setPpRegistrarCuartoCenso(String ppRegistrarCuartoCenso) {
        this.ppRegistrarCuartoCenso = ppRegistrarCuartoCenso;
    }

    public String getPpRegistrarNovenoCenso() {
        return ppRegistrarNovenoCenso;
    }

    public void setPpRegistrarNovenoCenso(String ppRegistrarNovenoCenso) {
        this.ppRegistrarNovenoCenso = ppRegistrarNovenoCenso;
    }

    public String getPpRegistrarOctavoCenso() {
        return ppRegistrarOctavoCenso;
    }

    public void setPpRegistrarOctavoCenso(String ppRegistrarOctavoCenso) {
        this.ppRegistrarOctavoCenso = ppRegistrarOctavoCenso;
    }

    public String getPpRegistrarQuintoCenso() {
        return ppRegistrarQuintoCenso;
    }

    public void setPpRegistrarQuintoCenso(String ppRegistrarQuintoCenso) {
        this.ppRegistrarQuintoCenso = ppRegistrarQuintoCenso;
    }

    public String getPpRegistrarSegundoCenso() {
        return ppRegistrarSegundoCenso;
    }

    public void setPpRegistrarSegundoCenso(String ppRegistrarSegundoCenso) {
        this.ppRegistrarSegundoCenso = ppRegistrarSegundoCenso;
    }

    public String getPpRegistrarSeptimoCenso() {
        return ppRegistrarSeptimoCenso;
    }

    public void setPpRegistrarSeptimoCenso(String ppRegistrarSeptimoCenso) {
        this.ppRegistrarSeptimoCenso = ppRegistrarSeptimoCenso;
    }

    public String getPpRegistrarSextoCenso() {
        return ppRegistrarSextoCenso;
    }

    public void setPpRegistrarSextoCenso(String ppRegistrarSextoCenso) {
        this.ppRegistrarSextoCenso = ppRegistrarSextoCenso;
    }

    public String getPpRegistrarTdecimoCenso10() {
        return ppRegistrarTdecimoCenso10;
    }

    public void setPpRegistrarTdecimoCenso10(String ppRegistrarTdecimoCenso10) {
        this.ppRegistrarTdecimoCenso10 = ppRegistrarTdecimoCenso10;
    }

    public String getPpRegistrarTercerCenso() {
        return ppRegistrarTercerCenso;
    }

    public void setPpRegistrarTercerCenso(String ppRegistrarTercerCenso) {
        this.ppRegistrarTercerCenso = ppRegistrarTercerCenso;
    }

    public Double getPpTasaCrecimientoPoblacionalK() {
        return ppTasaCrecimientoPoblacionalK;
    }

    public void setPpTasaCrecimientoPoblacionalK(
        Double ppTasaCrecimientoPoblacionalK) {
        this.ppTasaCrecimientoPoblacionalK = ppTasaCrecimientoPoblacionalK;
    }

    public Double getPpTasaCrecimientoPoblacionalK1() {
        return ppTasaCrecimientoPoblacionalK1;
    }

    public void setPpTasaCrecimientoPoblacionalK1(
        Double ppTasaCrecimientoPoblacionalK1) {
        this.ppTasaCrecimientoPoblacionalK1 = ppTasaCrecimientoPoblacionalK1;
    }

    public Double getPpTasaCrecimientoPoblacionalK2() {
        return ppTasaCrecimientoPoblacionalK2;
    }

    public void setPpTasaCrecimientoPoblacionalK2(
        Double ppTasaCrecimientoPoblacionalK2) {
        this.ppTasaCrecimientoPoblacionalK2 = ppTasaCrecimientoPoblacionalK2;
    }

    public Double getPpTasaCrecimientoPoblacionalK3() {
        return ppTasaCrecimientoPoblacionalK3;
    }

    public void setPpTasaCrecimientoPoblacionalK3(
        Double ppTasaCrecimientoPoblacionalK3) {
        this.ppTasaCrecimientoPoblacionalK3 = ppTasaCrecimientoPoblacionalK3;
    }

    public Double getPpTasaCrecimientoPoblacionalR() {
        return ppTasaCrecimientoPoblacionalR;
    }

    public void setPpTasaCrecimientoPoblacionalR(
        Double ppTasaCrecimientoPoblacionalR) {
        this.ppTasaCrecimientoPoblacionalR = ppTasaCrecimientoPoblacionalR;
    }

    public String getPpTipoMetodoCalculoPoblacionFutura() {
        return ppTipoMetodoCalculoPoblacionFutura;
    }

    public void setPpTipoMetodoCalculoPoblacionFutura(
        String ppTipoMetodoCalculoPoblacionFutura) {
        this.ppTipoMetodoCalculoPoblacionFutura = ppTipoMetodoCalculoPoblacionFutura;
    }

    public Long getProyectoId() {
        return proyectoId;
    }

    public void setProyectoId(Long proyectoId) {
        this.proyectoId = proyectoId;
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

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public Long getAnioFiscal() {
		return anioFiscal;
	}

	public void setAnioFiscal(Long anioFiscal) {
		this.anioFiscal = anioFiscal;
	}

	public String getSecuencia() {
		return secuencia;
	}

	public void setSecuencia(String secuencia) {
		this.secuencia = secuencia;
	}

	public Double getCensoAdicionales() {
		return censoAdicionales;
	}

	public void setCensoAdicionales(Double censoAdicionales) {
		this.censoAdicionales = censoAdicionales;
	}
}
