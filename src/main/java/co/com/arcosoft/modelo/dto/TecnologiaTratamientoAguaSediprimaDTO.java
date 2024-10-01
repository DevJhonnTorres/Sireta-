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
public class TecnologiaTratamientoAguaSediprimaDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaSediprimaDTO.class);
    
    private Double calculoareafinal;
	private Double distancialinderosparaarea;
    
    private Long alternativastaid;
    private Double apccsediColiformesFecalesPercapitaUfchabdia;
    private Double apccsediDbo5PercapitaKghabdia;
    private Double apccsediDqoPercapitaKghabdia;
    private Double apccsediEColiPercapitaUfchabdia;
    private Double apccsediHuevosDeHelmintosPercapitaHuevoshabdia;
    private Double apccsediNitrogenoTotalPercapitaKghabdia;
    private Double apccsediSstPercapitaKghabdia;
    private Double apccsediSulfatosPercapitaKghabdia;
    private Double apdcColiformesFecalesPercapitaUfchabdia;
    private Double apdcDbo5PercapitaKghabdia;
    private Double apdcDqoPercapitaKghabdia;
    private Double apdcEcoliPercapitaUfchabdia;
    private Double apdcHuevosHelmintosPercapitaHuevosl;
    private Double apdcNitrogenoTotalPercapitaKghabdia;
    private Double apdcSstPercapitaKghabdia;
    private Double apdcSulfatosPercapitaKghabdia;
    private Double calsediAlturaUtil;
    private Double calsediAreaUnidad;
    private Double calsediCaudalPorUnidad;
    private Double calsediRemdbo5;
    private Double calsediRemdqo;
    private Double calsediRemocionColiformesFecales;
    private Double calsediRemocionEcoli;
    private Double calsediRemocionHuevosDeHelmintos;
    private Double calsediRemocionNitrogenoTotal;
    private Double calsediRemsst;
    private Double calsediRemsulfatos;
    private String calsediSeccion;
    private Double calsediTiempoDeRetencion;
    private Double calsediVolumen;
    private Double ccddDbo5AfluenteKgdia;
    private Double ccddDqoAfluenteKgdia;
    private Double ccddSstAfluenteKgdia;
    private Double ccddTaTemperaturaAmbienteoc;
    private Double ccddTitemperaturaAfluenteoc;
    private Double ccdsediDbo5AfluenteKgdia;
    private Double ccdsediDqoAfluenteKgdia;
    private Double ccdsediSstAfluenteKgdia;
    private Double ccdsediTaTemperaturaAmbienteOc;
    private Double ccdsediTiTemperaturaAfluenteOc;
    private Double cdaColiformesFecalesUfc100ml;
    private Double cdaDbomgl;
    private Double cdaDqomlg;
    private Double cdaEcoliUfc100Ml;
    private Double cdaHuevosDeHelmintosHuevoslitro;
    private Double cdaNitrogenoTotalmgl;
    private Double cdaPh;
    private Double cdaSstmgl;
    private Double cdaSulfatosmgl;
    private Double cdaTemperatura;
    private Double cdasediColiformesFecalesUfc100Ml;
    private Double cdasediDboMgl;
    private Double cdasediDqoMgl;
    private Double cdasediEColiUfc100Ml;
    private Double cdasediHuevosDeHelmintosHuevosLitro;
    private Double cdasediNitrogenoTotalMgl;
    private Double cdasediSstMgl;
    private Double cdasediSulfatosMgl;
    private Double cdasediTemperaturaGradosC;
    private String cheqsediCargaAplicadaParaCaudalMaximo;
    private String cheqsediCargaSobreVertederosParaCaudalMaximo;
    private String cheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo;
    private Long compania;
    private Double crisediAlturaM;
    private Double crisediCargaSobreElVertederoM3mDia;
    private Double crisediCargaSuperficialAplicadaM3m2d;
    private Double crisediNumeroDeUnidades;
    private Double crisediTiempoDeRetencionMinimoHoras;
    private Double ddAniocenso;
    private Double ddAreaComercial;
    private Double ddAreaIndustrial;
    private Double ddAreaInfiltracionHas;
    private Double ddAreaInstitucionales;
    private Double ddCaudalDeAguasResidualesComerciales;
    private Double ddCaudalDeAguasResidualesDomesticas;
    private Double ddCaudalDeAguasResidualesIndustriales;
    private Double ddCaudalDeAguasResidualesInstitucionales;
    private Double ddCaudalDeInfiltracionLs;
    private Double ddCaudalTotalDeAguasResiduales;
    private Double ddCenso2018;
    private Double ddCoberturaDeAlcantarillado;
    private Double ddDotacionNeta;
    private Double ddFactorDeRetorno;
    private Double ddFactorProduccionDeAguasResidualesComerciales;
    private Double ddFactorProduccionDeAguasResidualesIndustriales;
    private Double ddFactorProduccionDeAguasResidualesInstitucionales;
    private Double ddInfiltracionLshas;
    private String ddMunicipio;
    private Double ddNumeroDeHabitantesPorVivienda;
    private Double ddNumeroDeUsuarios;
    private Double ddPeriodoDeDisenio;
    private String ddPlanta;
    private Double ddPoblacionActual;
    private Double ddPoblacionEsperada;
    private Double ddQmedioLs;
    private Double ddTasaGeometrica;
    private Double ddcCaudalDeCadaReactor;
    private Double ddcCaudalDeDiseniols;
    private Double ddcCaudalMaximols;
    private Double ddcCaudalMediols;
    private Double ddcDboMgl;
    private Double ddcDqoMgl;
    private Double ddcNumeroDeUnidades;
    private Double ddcSstMgl;
    private Double dscsediAlturaDeExcavacionM;
    private Double dscsediAlturaTotalM;
    private Double dscsediAlturaUtil;
    private Double dscsediDiametroM;
    private Double dscsediEspesorDeMurosM;
    private Double dscsediEspesorLosaM;
    private Double dscsediL1M;
    private String estado;
    private Date fechaCreacion;
    private Date fechaModificacion;
    private Double remosediColiformesFecalesUfc100Ml;
    private Double remosediDbo5EfluenteMgl;
    private Double remosediDqoEfluenteMgl;
    private Double remosediEColiUfc100Ml;
    private Double remosediHuevosDeHelmintosHuevosl;
    private Double remosediNitrogenoTotalMgl;
    private Double remosediSstEfluenteMgl;
    private Double remosediSulfatosEfluenteMgl;
    private Double subtotalCostoOcv;
    private Double subtotalCostoOcvAdministracion;
    private Double subtotalCostoOcvImprevistos;
    private Double subtotalCostoOcvIvaEquipos;
    private Double subtotalCostoOcvIvaSobreUtilidad;
    private Double subtotalCostoOcvUtilidad;
    private Double subtotalRecursos;
    private Long tecnologiaTratamientoAguaId;
    private String tipoTecnologia;
    private Double totalCostoOcvPrimerAnio;
    private Double totalCostoOcvPrimerProyectado;
    private Long usuarioDigitacion;
    
    private Double fmd;
    private Double fmdCalcu;
    private Double fmh;
    private Double fmhCalcu;
    private Double fmm;
    private Double fmmCalcu;
    private Double caudalMaximoDiario;
    private Double caudalMaximoHorario;
    private Double caudalMaximoMensual;

    public Double getApccsediColiformesFecalesPercapitaUfchabdia() {
        return apccsediColiformesFecalesPercapitaUfchabdia;
    }

    public void setApccsediColiformesFecalesPercapitaUfchabdia(
        Double apccsediColiformesFecalesPercapitaUfchabdia) {
        this.apccsediColiformesFecalesPercapitaUfchabdia = apccsediColiformesFecalesPercapitaUfchabdia;
    }

    public Double getApccsediDbo5PercapitaKghabdia() {
        return apccsediDbo5PercapitaKghabdia;
    }

    public void setApccsediDbo5PercapitaKghabdia(
        Double apccsediDbo5PercapitaKghabdia) {
        this.apccsediDbo5PercapitaKghabdia = apccsediDbo5PercapitaKghabdia;
    }

    public Double getApccsediDqoPercapitaKghabdia() {
        return apccsediDqoPercapitaKghabdia;
    }

    public void setApccsediDqoPercapitaKghabdia(
        Double apccsediDqoPercapitaKghabdia) {
        this.apccsediDqoPercapitaKghabdia = apccsediDqoPercapitaKghabdia;
    }

    public Double getApccsediEColiPercapitaUfchabdia() {
        return apccsediEColiPercapitaUfchabdia;
    }

    public void setApccsediEColiPercapitaUfchabdia(
        Double apccsediEColiPercapitaUfchabdia) {
        this.apccsediEColiPercapitaUfchabdia = apccsediEColiPercapitaUfchabdia;
    }

    public Double getApccsediHuevosDeHelmintosPercapitaHuevoshabdia() {
        return apccsediHuevosDeHelmintosPercapitaHuevoshabdia;
    }

    public void setApccsediHuevosDeHelmintosPercapitaHuevoshabdia(
        Double apccsediHuevosDeHelmintosPercapitaHuevoshabdia) {
        this.apccsediHuevosDeHelmintosPercapitaHuevoshabdia = apccsediHuevosDeHelmintosPercapitaHuevoshabdia;
    }

    public Double getApccsediNitrogenoTotalPercapitaKghabdia() {
        return apccsediNitrogenoTotalPercapitaKghabdia;
    }

    public void setApccsediNitrogenoTotalPercapitaKghabdia(
        Double apccsediNitrogenoTotalPercapitaKghabdia) {
        this.apccsediNitrogenoTotalPercapitaKghabdia = apccsediNitrogenoTotalPercapitaKghabdia;
    }

    public Double getApccsediSstPercapitaKghabdia() {
        return apccsediSstPercapitaKghabdia;
    }

    public void setApccsediSstPercapitaKghabdia(
        Double apccsediSstPercapitaKghabdia) {
        this.apccsediSstPercapitaKghabdia = apccsediSstPercapitaKghabdia;
    }

    public Double getApccsediSulfatosPercapitaKghabdia() {
        return apccsediSulfatosPercapitaKghabdia;
    }

    public void setApccsediSulfatosPercapitaKghabdia(
        Double apccsediSulfatosPercapitaKghabdia) {
        this.apccsediSulfatosPercapitaKghabdia = apccsediSulfatosPercapitaKghabdia;
    }

    public Double getApdcColiformesFecalesPercapitaUfchabdia() {
        return apdcColiformesFecalesPercapitaUfchabdia;
    }

    public void setApdcColiformesFecalesPercapitaUfchabdia(
        Double apdcColiformesFecalesPercapitaUfchabdia) {
        this.apdcColiformesFecalesPercapitaUfchabdia = apdcColiformesFecalesPercapitaUfchabdia;
    }

    public Double getApdcDbo5PercapitaKghabdia() {
        return apdcDbo5PercapitaKghabdia;
    }

    public void setApdcDbo5PercapitaKghabdia(Double apdcDbo5PercapitaKghabdia) {
        this.apdcDbo5PercapitaKghabdia = apdcDbo5PercapitaKghabdia;
    }

    public Double getApdcDqoPercapitaKghabdia() {
        return apdcDqoPercapitaKghabdia;
    }

    public void setApdcDqoPercapitaKghabdia(Double apdcDqoPercapitaKghabdia) {
        this.apdcDqoPercapitaKghabdia = apdcDqoPercapitaKghabdia;
    }

    public Double getApdcEcoliPercapitaUfchabdia() {
        return apdcEcoliPercapitaUfchabdia;
    }

    public void setApdcEcoliPercapitaUfchabdia(
        Double apdcEcoliPercapitaUfchabdia) {
        this.apdcEcoliPercapitaUfchabdia = apdcEcoliPercapitaUfchabdia;
    }

    public Double getApdcHuevosHelmintosPercapitaHuevosl() {
        return apdcHuevosHelmintosPercapitaHuevosl;
    }

    public void setApdcHuevosHelmintosPercapitaHuevosl(
        Double apdcHuevosHelmintosPercapitaHuevosl) {
        this.apdcHuevosHelmintosPercapitaHuevosl = apdcHuevosHelmintosPercapitaHuevosl;
    }

    public Double getApdcNitrogenoTotalPercapitaKghabdia() {
        return apdcNitrogenoTotalPercapitaKghabdia;
    }

    public void setApdcNitrogenoTotalPercapitaKghabdia(
        Double apdcNitrogenoTotalPercapitaKghabdia) {
        this.apdcNitrogenoTotalPercapitaKghabdia = apdcNitrogenoTotalPercapitaKghabdia;
    }

    public Double getApdcSstPercapitaKghabdia() {
        return apdcSstPercapitaKghabdia;
    }

    public void setApdcSstPercapitaKghabdia(Double apdcSstPercapitaKghabdia) {
        this.apdcSstPercapitaKghabdia = apdcSstPercapitaKghabdia;
    }

    public Double getApdcSulfatosPercapitaKghabdia() {
        return apdcSulfatosPercapitaKghabdia;
    }

    public void setApdcSulfatosPercapitaKghabdia(
        Double apdcSulfatosPercapitaKghabdia) {
        this.apdcSulfatosPercapitaKghabdia = apdcSulfatosPercapitaKghabdia;
    }

    public Double getCalsediAlturaUtil() {
        return calsediAlturaUtil;
    }

    public void setCalsediAlturaUtil(Double calsediAlturaUtil) {
        this.calsediAlturaUtil = calsediAlturaUtil;
    }

    public Double getCalsediAreaUnidad() {
        return calsediAreaUnidad;
    }

    public void setCalsediAreaUnidad(Double calsediAreaUnidad) {
        this.calsediAreaUnidad = calsediAreaUnidad;
    }

    public Double getCalsediCaudalPorUnidad() {
        return calsediCaudalPorUnidad;
    }

    public void setCalsediCaudalPorUnidad(Double calsediCaudalPorUnidad) {
        this.calsediCaudalPorUnidad = calsediCaudalPorUnidad;
    }

    public Double getCalsediRemdbo5() {
        return calsediRemdbo5;
    }

    public void setCalsediRemdbo5(Double calsediRemdbo5) {
        this.calsediRemdbo5 = calsediRemdbo5;
    }

    public Double getCalsediRemdqo() {
        return calsediRemdqo;
    }

    public void setCalsediRemdqo(Double calsediRemdqo) {
        this.calsediRemdqo = calsediRemdqo;
    }

    public Double getCalsediRemocionColiformesFecales() {
        return calsediRemocionColiformesFecales;
    }

    public void setCalsediRemocionColiformesFecales(
        Double calsediRemocionColiformesFecales) {
        this.calsediRemocionColiformesFecales = calsediRemocionColiformesFecales;
    }

    public Double getCalsediRemocionEcoli() {
        return calsediRemocionEcoli;
    }

    public void setCalsediRemocionEcoli(Double calsediRemocionEcoli) {
        this.calsediRemocionEcoli = calsediRemocionEcoli;
    }

    public Double getCalsediRemocionHuevosDeHelmintos() {
        return calsediRemocionHuevosDeHelmintos;
    }

    public void setCalsediRemocionHuevosDeHelmintos(
        Double calsediRemocionHuevosDeHelmintos) {
        this.calsediRemocionHuevosDeHelmintos = calsediRemocionHuevosDeHelmintos;
    }

    public Double getCalsediRemocionNitrogenoTotal() {
        return calsediRemocionNitrogenoTotal;
    }

    public void setCalsediRemocionNitrogenoTotal(
        Double calsediRemocionNitrogenoTotal) {
        this.calsediRemocionNitrogenoTotal = calsediRemocionNitrogenoTotal;
    }

    public Double getCalsediRemsst() {
        return calsediRemsst;
    }

    public void setCalsediRemsst(Double calsediRemsst) {
        this.calsediRemsst = calsediRemsst;
    }

    public Double getCalsediRemsulfatos() {
        return calsediRemsulfatos;
    }

    public void setCalsediRemsulfatos(Double calsediRemsulfatos) {
        this.calsediRemsulfatos = calsediRemsulfatos;
    }

    public String getCalsediSeccion() {
        return calsediSeccion;
    }

    public void setCalsediSeccion(String calsediSeccion) {
        this.calsediSeccion = calsediSeccion;
    }

    public Double getCalsediTiempoDeRetencion() {
        return calsediTiempoDeRetencion;
    }

    public void setCalsediTiempoDeRetencion(Double calsediTiempoDeRetencion) {
        this.calsediTiempoDeRetencion = calsediTiempoDeRetencion;
    }

    public Double getCalsediVolumen() {
        return calsediVolumen;
    }

    public void setCalsediVolumen(Double calsediVolumen) {
        this.calsediVolumen = calsediVolumen;
    }

    public Double getCcddDbo5AfluenteKgdia() {
        return ccddDbo5AfluenteKgdia;
    }

    public void setCcddDbo5AfluenteKgdia(Double ccddDbo5AfluenteKgdia) {
        this.ccddDbo5AfluenteKgdia = ccddDbo5AfluenteKgdia;
    }

    public Double getCcddDqoAfluenteKgdia() {
        return ccddDqoAfluenteKgdia;
    }

    public void setCcddDqoAfluenteKgdia(Double ccddDqoAfluenteKgdia) {
        this.ccddDqoAfluenteKgdia = ccddDqoAfluenteKgdia;
    }

    public Double getCcddSstAfluenteKgdia() {
        return ccddSstAfluenteKgdia;
    }

    public void setCcddSstAfluenteKgdia(Double ccddSstAfluenteKgdia) {
        this.ccddSstAfluenteKgdia = ccddSstAfluenteKgdia;
    }

    public Double getCcddTaTemperaturaAmbienteoc() {
        return ccddTaTemperaturaAmbienteoc;
    }

    public void setCcddTaTemperaturaAmbienteoc(
        Double ccddTaTemperaturaAmbienteoc) {
        this.ccddTaTemperaturaAmbienteoc = ccddTaTemperaturaAmbienteoc;
    }

    public Double getCcddTitemperaturaAfluenteoc() {
        return ccddTitemperaturaAfluenteoc;
    }

    public void setCcddTitemperaturaAfluenteoc(
        Double ccddTitemperaturaAfluenteoc) {
        this.ccddTitemperaturaAfluenteoc = ccddTitemperaturaAfluenteoc;
    }

    public Double getCcdsediDbo5AfluenteKgdia() {
        return ccdsediDbo5AfluenteKgdia;
    }

    public void setCcdsediDbo5AfluenteKgdia(Double ccdsediDbo5AfluenteKgdia) {
        this.ccdsediDbo5AfluenteKgdia = ccdsediDbo5AfluenteKgdia;
    }

    public Double getCcdsediDqoAfluenteKgdia() {
        return ccdsediDqoAfluenteKgdia;
    }

    public void setCcdsediDqoAfluenteKgdia(Double ccdsediDqoAfluenteKgdia) {
        this.ccdsediDqoAfluenteKgdia = ccdsediDqoAfluenteKgdia;
    }

    public Double getCcdsediSstAfluenteKgdia() {
        return ccdsediSstAfluenteKgdia;
    }

    public void setCcdsediSstAfluenteKgdia(Double ccdsediSstAfluenteKgdia) {
        this.ccdsediSstAfluenteKgdia = ccdsediSstAfluenteKgdia;
    }

    public Double getCcdsediTaTemperaturaAmbienteOc() {
        return ccdsediTaTemperaturaAmbienteOc;
    }

    public void setCcdsediTaTemperaturaAmbienteOc(
        Double ccdsediTaTemperaturaAmbienteOc) {
        this.ccdsediTaTemperaturaAmbienteOc = ccdsediTaTemperaturaAmbienteOc;
    }

    public Double getCcdsediTiTemperaturaAfluenteOc() {
        return ccdsediTiTemperaturaAfluenteOc;
    }

    public void setCcdsediTiTemperaturaAfluenteOc(
        Double ccdsediTiTemperaturaAfluenteOc) {
        this.ccdsediTiTemperaturaAfluenteOc = ccdsediTiTemperaturaAfluenteOc;
    }

    public Double getCdaColiformesFecalesUfc100ml() {
        return cdaColiformesFecalesUfc100ml;
    }

    public void setCdaColiformesFecalesUfc100ml(
        Double cdaColiformesFecalesUfc100ml) {
        this.cdaColiformesFecalesUfc100ml = cdaColiformesFecalesUfc100ml;
    }

    public Double getCdaDbomgl() {
        return cdaDbomgl;
    }

    public void setCdaDbomgl(Double cdaDbomgl) {
        this.cdaDbomgl = cdaDbomgl;
    }

    public Double getCdaDqomlg() {
        return cdaDqomlg;
    }

    public void setCdaDqomlg(Double cdaDqomlg) {
        this.cdaDqomlg = cdaDqomlg;
    }

    public Double getCdaEcoliUfc100Ml() {
        return cdaEcoliUfc100Ml;
    }

    public void setCdaEcoliUfc100Ml(Double cdaEcoliUfc100Ml) {
        this.cdaEcoliUfc100Ml = cdaEcoliUfc100Ml;
    }

    public Double getCdaHuevosDeHelmintosHuevoslitro() {
        return cdaHuevosDeHelmintosHuevoslitro;
    }

    public void setCdaHuevosDeHelmintosHuevoslitro(
        Double cdaHuevosDeHelmintosHuevoslitro) {
        this.cdaHuevosDeHelmintosHuevoslitro = cdaHuevosDeHelmintosHuevoslitro;
    }

    public Double getCdaNitrogenoTotalmgl() {
        return cdaNitrogenoTotalmgl;
    }

    public void setCdaNitrogenoTotalmgl(Double cdaNitrogenoTotalmgl) {
        this.cdaNitrogenoTotalmgl = cdaNitrogenoTotalmgl;
    }

    public Double getCdaPh() {
        return cdaPh;
    }

    public void setCdaPh(Double cdaPh) {
        this.cdaPh = cdaPh;
    }

    public Double getCdaSstmgl() {
        return cdaSstmgl;
    }

    public void setCdaSstmgl(Double cdaSstmgl) {
        this.cdaSstmgl = cdaSstmgl;
    }

    public Double getCdaSulfatosmgl() {
        return cdaSulfatosmgl;
    }

    public void setCdaSulfatosmgl(Double cdaSulfatosmgl) {
        this.cdaSulfatosmgl = cdaSulfatosmgl;
    }

    public Double getCdaTemperatura() {
        return cdaTemperatura;
    }

    public void setCdaTemperatura(Double cdaTemperatura) {
        this.cdaTemperatura = cdaTemperatura;
    }

    public Double getCdasediColiformesFecalesUfc100Ml() {
        return cdasediColiformesFecalesUfc100Ml;
    }

    public void setCdasediColiformesFecalesUfc100Ml(
        Double cdasediColiformesFecalesUfc100Ml) {
        this.cdasediColiformesFecalesUfc100Ml = cdasediColiformesFecalesUfc100Ml;
    }

    public Double getCdasediDboMgl() {
        return cdasediDboMgl;
    }

    public void setCdasediDboMgl(Double cdasediDboMgl) {
        this.cdasediDboMgl = cdasediDboMgl;
    }

    public Double getCdasediDqoMgl() {
        return cdasediDqoMgl;
    }

    public void setCdasediDqoMgl(Double cdasediDqoMgl) {
        this.cdasediDqoMgl = cdasediDqoMgl;
    }

    public Double getCdasediEColiUfc100Ml() {
        return cdasediEColiUfc100Ml;
    }

    public void setCdasediEColiUfc100Ml(Double cdasediEColiUfc100Ml) {
        this.cdasediEColiUfc100Ml = cdasediEColiUfc100Ml;
    }

    public Double getCdasediHuevosDeHelmintosHuevosLitro() {
        return cdasediHuevosDeHelmintosHuevosLitro;
    }

    public void setCdasediHuevosDeHelmintosHuevosLitro(
        Double cdasediHuevosDeHelmintosHuevosLitro) {
        this.cdasediHuevosDeHelmintosHuevosLitro = cdasediHuevosDeHelmintosHuevosLitro;
    }

    public Double getCdasediNitrogenoTotalMgl() {
        return cdasediNitrogenoTotalMgl;
    }

    public void setCdasediNitrogenoTotalMgl(Double cdasediNitrogenoTotalMgl) {
        this.cdasediNitrogenoTotalMgl = cdasediNitrogenoTotalMgl;
    }

    public Double getCdasediSstMgl() {
        return cdasediSstMgl;
    }

    public void setCdasediSstMgl(Double cdasediSstMgl) {
        this.cdasediSstMgl = cdasediSstMgl;
    }

    public Double getCdasediSulfatosMgl() {
        return cdasediSulfatosMgl;
    }

    public void setCdasediSulfatosMgl(Double cdasediSulfatosMgl) {
        this.cdasediSulfatosMgl = cdasediSulfatosMgl;
    }

    public Double getCdasediTemperaturaGradosC() {
        return cdasediTemperaturaGradosC;
    }

    public void setCdasediTemperaturaGradosC(Double cdasediTemperaturaGradosC) {
        this.cdasediTemperaturaGradosC = cdasediTemperaturaGradosC;
    }

    public String getCheqsediCargaAplicadaParaCaudalMaximo() {
        return cheqsediCargaAplicadaParaCaudalMaximo;
    }

    public void setCheqsediCargaAplicadaParaCaudalMaximo(
        String cheqsediCargaAplicadaParaCaudalMaximo) {
        this.cheqsediCargaAplicadaParaCaudalMaximo = cheqsediCargaAplicadaParaCaudalMaximo;
    }

    public String getCheqsediCargaSobreVertederosParaCaudalMaximo() {
        return cheqsediCargaSobreVertederosParaCaudalMaximo;
    }

    public void setCheqsediCargaSobreVertederosParaCaudalMaximo(
        String cheqsediCargaSobreVertederosParaCaudalMaximo) {
        this.cheqsediCargaSobreVertederosParaCaudalMaximo = cheqsediCargaSobreVertederosParaCaudalMaximo;
    }

    public String getCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo() {
        return cheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo;
    }

    public void setCheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo(
        String cheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo) {
        this.cheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo = cheqsediTiempoDeRetencionHidraulicaParaCaudalMaximo;
    }

    public Long getCompania() {
        return compania;
    }

    public void setCompania(Long compania) {
        this.compania = compania;
    }

    public Double getCrisediAlturaM() {
        return crisediAlturaM;
    }

    public void setCrisediAlturaM(Double crisediAlturaM) {
        this.crisediAlturaM = crisediAlturaM;
    }

    public Double getCrisediCargaSobreElVertederoM3mDia() {
        return crisediCargaSobreElVertederoM3mDia;
    }

    public void setCrisediCargaSobreElVertederoM3mDia(
        Double crisediCargaSobreElVertederoM3mDia) {
        this.crisediCargaSobreElVertederoM3mDia = crisediCargaSobreElVertederoM3mDia;
    }

    public Double getCrisediCargaSuperficialAplicadaM3m2d() {
        return crisediCargaSuperficialAplicadaM3m2d;
    }

    public void setCrisediCargaSuperficialAplicadaM3m2d(
        Double crisediCargaSuperficialAplicadaM3m2d) {
        this.crisediCargaSuperficialAplicadaM3m2d = crisediCargaSuperficialAplicadaM3m2d;
    }

    public Double getCrisediNumeroDeUnidades() {
        return crisediNumeroDeUnidades;
    }

    public void setCrisediNumeroDeUnidades(Double crisediNumeroDeUnidades) {
        this.crisediNumeroDeUnidades = crisediNumeroDeUnidades;
    }

    public Double getCrisediTiempoDeRetencionMinimoHoras() {
        return crisediTiempoDeRetencionMinimoHoras;
    }

    public void setCrisediTiempoDeRetencionMinimoHoras(
        Double crisediTiempoDeRetencionMinimoHoras) {
        this.crisediTiempoDeRetencionMinimoHoras = crisediTiempoDeRetencionMinimoHoras;
    }

    public Double getDdAniocenso() {
        return ddAniocenso;
    }

    public void setDdAniocenso(Double ddAniocenso) {
        this.ddAniocenso = ddAniocenso;
    }

    public Double getDdAreaComercial() {
        return ddAreaComercial;
    }

    public void setDdAreaComercial(Double ddAreaComercial) {
        this.ddAreaComercial = ddAreaComercial;
    }

    public Double getDdAreaIndustrial() {
        return ddAreaIndustrial;
    }

    public void setDdAreaIndustrial(Double ddAreaIndustrial) {
        this.ddAreaIndustrial = ddAreaIndustrial;
    }

    public Double getDdAreaInfiltracionHas() {
        return ddAreaInfiltracionHas;
    }

    public void setDdAreaInfiltracionHas(Double ddAreaInfiltracionHas) {
        this.ddAreaInfiltracionHas = ddAreaInfiltracionHas;
    }

    public Double getDdAreaInstitucionales() {
        return ddAreaInstitucionales;
    }

    public void setDdAreaInstitucionales(Double ddAreaInstitucionales) {
        this.ddAreaInstitucionales = ddAreaInstitucionales;
    }

    public Double getDdCaudalDeAguasResidualesComerciales() {
        return ddCaudalDeAguasResidualesComerciales;
    }

    public void setDdCaudalDeAguasResidualesComerciales(
        Double ddCaudalDeAguasResidualesComerciales) {
        this.ddCaudalDeAguasResidualesComerciales = ddCaudalDeAguasResidualesComerciales;
    }

    public Double getDdCaudalDeAguasResidualesDomesticas() {
        return ddCaudalDeAguasResidualesDomesticas;
    }

    public void setDdCaudalDeAguasResidualesDomesticas(
        Double ddCaudalDeAguasResidualesDomesticas) {
        this.ddCaudalDeAguasResidualesDomesticas = ddCaudalDeAguasResidualesDomesticas;
    }

    public Double getDdCaudalDeAguasResidualesIndustriales() {
        return ddCaudalDeAguasResidualesIndustriales;
    }

    public void setDdCaudalDeAguasResidualesIndustriales(
        Double ddCaudalDeAguasResidualesIndustriales) {
        this.ddCaudalDeAguasResidualesIndustriales = ddCaudalDeAguasResidualesIndustriales;
    }

    public Double getDdCaudalDeAguasResidualesInstitucionales() {
        return ddCaudalDeAguasResidualesInstitucionales;
    }

    public void setDdCaudalDeAguasResidualesInstitucionales(
        Double ddCaudalDeAguasResidualesInstitucionales) {
        this.ddCaudalDeAguasResidualesInstitucionales = ddCaudalDeAguasResidualesInstitucionales;
    }

    public Double getDdCaudalDeInfiltracionLs() {
        return ddCaudalDeInfiltracionLs;
    }

    public void setDdCaudalDeInfiltracionLs(Double ddCaudalDeInfiltracionLs) {
        this.ddCaudalDeInfiltracionLs = ddCaudalDeInfiltracionLs;
    }

    public Double getDdCaudalTotalDeAguasResiduales() {
        return ddCaudalTotalDeAguasResiduales;
    }

    public void setDdCaudalTotalDeAguasResiduales(
        Double ddCaudalTotalDeAguasResiduales) {
        this.ddCaudalTotalDeAguasResiduales = ddCaudalTotalDeAguasResiduales;
    }

    public Double getDdCenso2018() {
        return ddCenso2018;
    }

    public void setDdCenso2018(Double ddCenso2018) {
        this.ddCenso2018 = ddCenso2018;
    }

    public Double getDdCoberturaDeAlcantarillado() {
        return ddCoberturaDeAlcantarillado;
    }

    public void setDdCoberturaDeAlcantarillado(
        Double ddCoberturaDeAlcantarillado) {
        this.ddCoberturaDeAlcantarillado = ddCoberturaDeAlcantarillado;
    }

    public Double getDdDotacionNeta() {
        return ddDotacionNeta;
    }

    public void setDdDotacionNeta(Double ddDotacionNeta) {
        this.ddDotacionNeta = ddDotacionNeta;
    }

    public Double getDdFactorDeRetorno() {
        return ddFactorDeRetorno;
    }

    public void setDdFactorDeRetorno(Double ddFactorDeRetorno) {
        this.ddFactorDeRetorno = ddFactorDeRetorno;
    }

    public Double getDdFactorProduccionDeAguasResidualesComerciales() {
        return ddFactorProduccionDeAguasResidualesComerciales;
    }

    public void setDdFactorProduccionDeAguasResidualesComerciales(
        Double ddFactorProduccionDeAguasResidualesComerciales) {
        this.ddFactorProduccionDeAguasResidualesComerciales = ddFactorProduccionDeAguasResidualesComerciales;
    }

    public Double getDdFactorProduccionDeAguasResidualesIndustriales() {
        return ddFactorProduccionDeAguasResidualesIndustriales;
    }

    public void setDdFactorProduccionDeAguasResidualesIndustriales(
        Double ddFactorProduccionDeAguasResidualesIndustriales) {
        this.ddFactorProduccionDeAguasResidualesIndustriales = ddFactorProduccionDeAguasResidualesIndustriales;
    }

    public Double getDdFactorProduccionDeAguasResidualesInstitucionales() {
        return ddFactorProduccionDeAguasResidualesInstitucionales;
    }

    public void setDdFactorProduccionDeAguasResidualesInstitucionales(
        Double ddFactorProduccionDeAguasResidualesInstitucionales) {
        this.ddFactorProduccionDeAguasResidualesInstitucionales = ddFactorProduccionDeAguasResidualesInstitucionales;
    }

    public Double getDdInfiltracionLshas() {
        return ddInfiltracionLshas;
    }

    public void setDdInfiltracionLshas(Double ddInfiltracionLshas) {
        this.ddInfiltracionLshas = ddInfiltracionLshas;
    }

    public String getDdMunicipio() {
        return ddMunicipio;
    }

    public void setDdMunicipio(String ddMunicipio) {
        this.ddMunicipio = ddMunicipio;
    }

    public Double getDdNumeroDeHabitantesPorVivienda() {
        return ddNumeroDeHabitantesPorVivienda;
    }

    public void setDdNumeroDeHabitantesPorVivienda(
        Double ddNumeroDeHabitantesPorVivienda) {
        this.ddNumeroDeHabitantesPorVivienda = ddNumeroDeHabitantesPorVivienda;
    }

    public Double getDdNumeroDeUsuarios() {
        return ddNumeroDeUsuarios;
    }

    public void setDdNumeroDeUsuarios(Double ddNumeroDeUsuarios) {
        this.ddNumeroDeUsuarios = ddNumeroDeUsuarios;
    }

    public Double getDdPeriodoDeDisenio() {
        return ddPeriodoDeDisenio;
    }

    public void setDdPeriodoDeDisenio(Double ddPeriodoDeDisenio) {
        this.ddPeriodoDeDisenio = ddPeriodoDeDisenio;
    }

    public String getDdPlanta() {
        return ddPlanta;
    }

    public void setDdPlanta(String ddPlanta) {
        this.ddPlanta = ddPlanta;
    }

    public Double getDdPoblacionActual() {
        return ddPoblacionActual;
    }

    public void setDdPoblacionActual(Double ddPoblacionActual) {
        this.ddPoblacionActual = ddPoblacionActual;
    }

    public Double getDdPoblacionEsperada() {
        return ddPoblacionEsperada;
    }

    public void setDdPoblacionEsperada(Double ddPoblacionEsperada) {
        this.ddPoblacionEsperada = ddPoblacionEsperada;
    }

    public Double getDdQmedioLs() {
        return ddQmedioLs;
    }

    public void setDdQmedioLs(Double ddQmedioLs) {
        this.ddQmedioLs = ddQmedioLs;
    }

    public Double getDdTasaGeometrica() {
        return ddTasaGeometrica;
    }

    public void setDdTasaGeometrica(Double ddTasaGeometrica) {
        this.ddTasaGeometrica = ddTasaGeometrica;
    }

    public Double getDdcCaudalDeCadaReactor() {
        return ddcCaudalDeCadaReactor;
    }

    public void setDdcCaudalDeCadaReactor(Double ddcCaudalDeCadaReactor) {
        this.ddcCaudalDeCadaReactor = ddcCaudalDeCadaReactor;
    }

    public Double getDdcCaudalDeDiseniols() {
        return ddcCaudalDeDiseniols;
    }

    public void setDdcCaudalDeDiseniols(Double ddcCaudalDeDiseniols) {
        this.ddcCaudalDeDiseniols = ddcCaudalDeDiseniols;
    }

    public Double getDdcCaudalMaximols() {
        return ddcCaudalMaximols;
    }

    public void setDdcCaudalMaximols(Double ddcCaudalMaximols) {
        this.ddcCaudalMaximols = ddcCaudalMaximols;
    }

    public Double getDdcCaudalMediols() {
        return ddcCaudalMediols;
    }

    public void setDdcCaudalMediols(Double ddcCaudalMediols) {
        this.ddcCaudalMediols = ddcCaudalMediols;
    }

    public Double getDdcDboMgl() {
        return ddcDboMgl;
    }

    public void setDdcDboMgl(Double ddcDboMgl) {
        this.ddcDboMgl = ddcDboMgl;
    }

    public Double getDdcDqoMgl() {
        return ddcDqoMgl;
    }

    public void setDdcDqoMgl(Double ddcDqoMgl) {
        this.ddcDqoMgl = ddcDqoMgl;
    }

    public Double getDdcNumeroDeUnidades() {
        return ddcNumeroDeUnidades;
    }

    public void setDdcNumeroDeUnidades(Double ddcNumeroDeUnidades) {
        this.ddcNumeroDeUnidades = ddcNumeroDeUnidades;
    }

    public Double getDdcSstMgl() {
        return ddcSstMgl;
    }

    public void setDdcSstMgl(Double ddcSstMgl) {
        this.ddcSstMgl = ddcSstMgl;
    }

    public Double getDscsediAlturaDeExcavacionM() {
        return dscsediAlturaDeExcavacionM;
    }

    public void setDscsediAlturaDeExcavacionM(Double dscsediAlturaDeExcavacionM) {
        this.dscsediAlturaDeExcavacionM = dscsediAlturaDeExcavacionM;
    }

    public Double getDscsediAlturaTotalM() {
        return dscsediAlturaTotalM;
    }

    public void setDscsediAlturaTotalM(Double dscsediAlturaTotalM) {
        this.dscsediAlturaTotalM = dscsediAlturaTotalM;
    }

    public Double getDscsediAlturaUtil() {
        return dscsediAlturaUtil;
    }

    public void setDscsediAlturaUtil(Double dscsediAlturaUtil) {
        this.dscsediAlturaUtil = dscsediAlturaUtil;
    }

    public Double getDscsediDiametroM() {
        return dscsediDiametroM;
    }

    public void setDscsediDiametroM(Double dscsediDiametroM) {
        this.dscsediDiametroM = dscsediDiametroM;
    }

    public Double getDscsediEspesorDeMurosM() {
        return dscsediEspesorDeMurosM;
    }

    public void setDscsediEspesorDeMurosM(Double dscsediEspesorDeMurosM) {
        this.dscsediEspesorDeMurosM = dscsediEspesorDeMurosM;
    }

    public Double getDscsediEspesorLosaM() {
        return dscsediEspesorLosaM;
    }

    public void setDscsediEspesorLosaM(Double dscsediEspesorLosaM) {
        this.dscsediEspesorLosaM = dscsediEspesorLosaM;
    }

    public Double getDscsediL1M() {
        return dscsediL1M;
    }

    public void setDscsediL1M(Double dscsediL1M) {
        this.dscsediL1M = dscsediL1M;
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

    public Double getRemosediColiformesFecalesUfc100Ml() {
        return remosediColiformesFecalesUfc100Ml;
    }

    public void setRemosediColiformesFecalesUfc100Ml(
        Double remosediColiformesFecalesUfc100Ml) {
        this.remosediColiformesFecalesUfc100Ml = remosediColiformesFecalesUfc100Ml;
    }

    public Double getRemosediDbo5EfluenteMgl() {
        return remosediDbo5EfluenteMgl;
    }

    public void setRemosediDbo5EfluenteMgl(Double remosediDbo5EfluenteMgl) {
        this.remosediDbo5EfluenteMgl = remosediDbo5EfluenteMgl;
    }

    public Double getRemosediDqoEfluenteMgl() {
        return remosediDqoEfluenteMgl;
    }

    public void setRemosediDqoEfluenteMgl(Double remosediDqoEfluenteMgl) {
        this.remosediDqoEfluenteMgl = remosediDqoEfluenteMgl;
    }

    public Double getRemosediEColiUfc100Ml() {
        return remosediEColiUfc100Ml;
    }

    public void setRemosediEColiUfc100Ml(Double remosediEColiUfc100Ml) {
        this.remosediEColiUfc100Ml = remosediEColiUfc100Ml;
    }

    public Double getRemosediHuevosDeHelmintosHuevosl() {
        return remosediHuevosDeHelmintosHuevosl;
    }

    public void setRemosediHuevosDeHelmintosHuevosl(
        Double remosediHuevosDeHelmintosHuevosl) {
        this.remosediHuevosDeHelmintosHuevosl = remosediHuevosDeHelmintosHuevosl;
    }

    public Double getRemosediNitrogenoTotalMgl() {
        return remosediNitrogenoTotalMgl;
    }

    public void setRemosediNitrogenoTotalMgl(Double remosediNitrogenoTotalMgl) {
        this.remosediNitrogenoTotalMgl = remosediNitrogenoTotalMgl;
    }

    public Double getRemosediSstEfluenteMgl() {
        return remosediSstEfluenteMgl;
    }

    public void setRemosediSstEfluenteMgl(Double remosediSstEfluenteMgl) {
        this.remosediSstEfluenteMgl = remosediSstEfluenteMgl;
    }

    public Double getRemosediSulfatosEfluenteMgl() {
        return remosediSulfatosEfluenteMgl;
    }

    public void setRemosediSulfatosEfluenteMgl(
        Double remosediSulfatosEfluenteMgl) {
        this.remosediSulfatosEfluenteMgl = remosediSulfatosEfluenteMgl;
    }

    public Double getSubtotalCostoOcv() {
        return subtotalCostoOcv;
    }

    public void setSubtotalCostoOcv(Double subtotalCostoOcv) {
        this.subtotalCostoOcv = subtotalCostoOcv;
    }

    public Double getSubtotalCostoOcvAdministracion() {
        return subtotalCostoOcvAdministracion;
    }

    public void setSubtotalCostoOcvAdministracion(
        Double subtotalCostoOcvAdministracion) {
        this.subtotalCostoOcvAdministracion = subtotalCostoOcvAdministracion;
    }

    public Double getSubtotalCostoOcvImprevistos() {
        return subtotalCostoOcvImprevistos;
    }

    public void setSubtotalCostoOcvImprevistos(
        Double subtotalCostoOcvImprevistos) {
        this.subtotalCostoOcvImprevistos = subtotalCostoOcvImprevistos;
    }

    public Double getSubtotalCostoOcvIvaEquipos() {
        return subtotalCostoOcvIvaEquipos;
    }

    public void setSubtotalCostoOcvIvaEquipos(Double subtotalCostoOcvIvaEquipos) {
        this.subtotalCostoOcvIvaEquipos = subtotalCostoOcvIvaEquipos;
    }

    public Double getSubtotalCostoOcvIvaSobreUtilidad() {
        return subtotalCostoOcvIvaSobreUtilidad;
    }

    public void setSubtotalCostoOcvIvaSobreUtilidad(
        Double subtotalCostoOcvIvaSobreUtilidad) {
        this.subtotalCostoOcvIvaSobreUtilidad = subtotalCostoOcvIvaSobreUtilidad;
    }

    public Double getSubtotalCostoOcvUtilidad() {
        return subtotalCostoOcvUtilidad;
    }

    public void setSubtotalCostoOcvUtilidad(Double subtotalCostoOcvUtilidad) {
        this.subtotalCostoOcvUtilidad = subtotalCostoOcvUtilidad;
    }

    public Double getSubtotalRecursos() {
        return subtotalRecursos;
    }

    public void setSubtotalRecursos(Double subtotalRecursos) {
        this.subtotalRecursos = subtotalRecursos;
    }

    public Long getTecnologiaTratamientoAguaId() {
        return tecnologiaTratamientoAguaId;
    }

    public void setTecnologiaTratamientoAguaId(Long tecnologiaTratamientoAguaId) {
        this.tecnologiaTratamientoAguaId = tecnologiaTratamientoAguaId;
    }

    public String getTipoTecnologia() {
        return tipoTecnologia;
    }

    public void setTipoTecnologia(String tipoTecnologia) {
        this.tipoTecnologia = tipoTecnologia;
    }

    public Double getTotalCostoOcvPrimerAnio() {
        return totalCostoOcvPrimerAnio;
    }

    public void setTotalCostoOcvPrimerAnio(Double totalCostoOcvPrimerAnio) {
        this.totalCostoOcvPrimerAnio = totalCostoOcvPrimerAnio;
    }

    public Double getTotalCostoOcvPrimerProyectado() {
        return totalCostoOcvPrimerProyectado;
    }

    public void setTotalCostoOcvPrimerProyectado(
        Double totalCostoOcvPrimerProyectado) {
        this.totalCostoOcvPrimerProyectado = totalCostoOcvPrimerProyectado;
    }

    public Long getUsuarioDigitacion() {
        return usuarioDigitacion;
    }

    public void setUsuarioDigitacion(Long usuarioDigitacion) {
        this.usuarioDigitacion = usuarioDigitacion;
    }

	public Double getFmd() {
		return fmd;
	}

	public void setFmd(Double fmd) {
		this.fmd = fmd;
	}

	public Double getFmdCalcu() {
		return fmdCalcu;
	}

	public void setFmdCalcu(Double fmdCalcu) {
		this.fmdCalcu = fmdCalcu;
	}

	public Double getFmh() {
		return fmh;
	}

	public void setFmh(Double fmh) {
		this.fmh = fmh;
	}

	public Double getFmhCalcu() {
		return fmhCalcu;
	}

	public void setFmhCalcu(Double fmhCalcu) {
		this.fmhCalcu = fmhCalcu;
	}

	public Double getFmm() {
		return fmm;
	}

	public void setFmm(Double fmm) {
		this.fmm = fmm;
	}

	public Double getFmmCalcu() {
		return fmmCalcu;
	}

	public void setFmmCalcu(Double fmmCalcu) {
		this.fmmCalcu = fmmCalcu;
	}

	public Double getCaudalMaximoDiario() {
		return caudalMaximoDiario;
	}

	public void setCaudalMaximoDiario(Double caudalMaximoDiario) {
		this.caudalMaximoDiario = caudalMaximoDiario;
	}

	public Double getCaudalMaximoHorario() {
		return caudalMaximoHorario;
	}

	public void setCaudalMaximoHorario(Double caudalMaximoHorario) {
		this.caudalMaximoHorario = caudalMaximoHorario;
	}

	public Double getCaudalMaximoMensual() {
		return caudalMaximoMensual;
	}

	public void setCaudalMaximoMensual(Double caudalMaximoMensual) {
		this.caudalMaximoMensual = caudalMaximoMensual;
	}

	public Long getAlternativastaid() {
		return alternativastaid;
	}

	public void setAlternativastaid(Long alternativastaid) {
		this.alternativastaid = alternativastaid;
	}
    
	public Double getCalculoareafinal() {
		return calculoareafinal;
	}

	public void setCalculoareafinal(Double calculoareafinal) {
		this.calculoareafinal = calculoareafinal;
	}

	public Double getDistancialinderosparaarea() {
		return distancialinderosparaarea;
	}

	public void setDistancialinderosparaarea(Double distancialinderosparaarea) {
		this.distancialinderosparaarea = distancialinderosparaarea;
	}
     
    
}
