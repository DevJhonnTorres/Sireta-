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
public class TecnologiaTratamientoAguaSediSecundarioDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaSediSecundarioDTO.class);
    private Long alternativaStaId;
    private Double apdcColiformesFecalesPercapitaUfchabdia;
    private Double apdcDbo5PercapitaKghabdia;
    private Double apdcDqoPercapitaKghabdia;
    private Double apdcEcoliPercapitaUfchabdia;
    private Double apdcHuevosHelmintosPercapitaHuevosl;
    private Double apdcNitrogenoTotalPercapitaKghabdia;
    private Double apdcSstPercapitaKghabdia;
    private Double apdcSulfatosPercapitaKghabdia;
    private Double calculoAreaFinal;
    private Double caudalMaximoDiario;
    private Double caudalMaximoHorario;
    private Double caudalMaximoMensual;
    private Double ccddDbo5AfluenteKgdia;
    private Double ccddDqoAfluenteKgdia;
    private Double ccddSstAfluenteKgdia;
    private Double ccddTaTemperaturaAmbienteoc;
    private Double ccddTitemperaturaAfluenteoc;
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
    private Long compania;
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
    private Double distanciaLinderosParaarea;
    private String estado;
    private Date fechaCreacion;
    private Date fechaModificacion;
    private Double fmd;
    private Double fmdCalcu;
    private Double fmh;
    private Double fmhCalcu;
    private Double fmm;
    private Double fmmCalcu;
    private Double porcenAdministracion;
    private Double porcenImprevistos;
    private Double porcenIvaSobreUtilidad;
    private Double porcenUtilidad;
    private Double ssecundarioAlturaDeExcavacionM;
    private Double ssecundarioAlturaM;
    private Double ssecundarioAlturaTotalM;
    private Double ssecundarioAlturaUtil;
    private Double ssecundarioAreaUnidad;
    private Double ssecundarioCargaAplicadaParaCaudalMaximo;
    private Double ssecundarioCargaSobreElVertederoM3MDia;
    private Double ssecundarioCargaSobreVerteCaudalMaximo;
    private Double ssecundarioCargaSuperficialAplicadaM3M2D;
    private Double ssecundarioCaudalPorUnidad;
    private Double ssecundarioColiformesFecalesUfc100Ml;
    private Double ssecundarioDbo5EfluenteMgL;
    private Double ssecundarioDiametroM;
    private Double ssecundarioDimensionamientoAlturaUtil;
    private Double ssecundarioDqoEfluenteMgL;
    private Double ssecundarioEColiUfc100Ml;
    private Double ssecundarioEspesorDeMurosM;
    private Double ssecundarioEspesorLosaM;
    private Double ssecundarioHuevosDeHelmintosHuevosL;
    private Double ssecundarioL1M;
    private Double ssecundarioNitrogenoTotalMgL;
    private Double ssecundarioNumeroDeUnidades;
    private Double ssecundarioRemdbo5;
    private Double ssecundarioRemdqo;
    private Double ssecundarioRemocioncoliformesFecales;
    private Double ssecundarioRemocionecoli;
    private Double ssecundarioRemocionhuevosDeHelmintos;
    private Double ssecundarioRemocionnitrogenoTotal;
    private Double ssecundarioRemsst;
    private Double ssecundarioRemsulfatos;
    private Double ssecundarioSeccion;
    private Double ssecundarioSstEfluenteMgL;
    private Double ssecundarioSulfatosEfluenteMgL;
    private Double ssecundarioTiempoDeReteHidraCaudalMaximo;
    private Double ssecundarioTiempoDeRetencion;
    private Double ssecundarioTiempoDeRetencionMinimoHoras;
    private Double ssecundarioVolumen;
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

    public Long getAlternativaStaId() {
        return alternativaStaId;
    }

    public void setAlternativaStaId(Long alternativaStaId) {
        this.alternativaStaId = alternativaStaId;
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

    public Double getCalculoAreaFinal() {
        return calculoAreaFinal;
    }

    public void setCalculoAreaFinal(Double calculoAreaFinal) {
        this.calculoAreaFinal = calculoAreaFinal;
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

    public Long getCompania() {
        return compania;
    }

    public void setCompania(Long compania) {
        this.compania = compania;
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

    public Double getDistanciaLinderosParaarea() {
        return distanciaLinderosParaarea;
    }

    public void setDistanciaLinderosParaarea(Double distanciaLinderosParaarea) {
        this.distanciaLinderosParaarea = distanciaLinderosParaarea;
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

    public Double getPorcenAdministracion() {
        return porcenAdministracion;
    }

    public void setPorcenAdministracion(Double porcenAdministracion) {
        this.porcenAdministracion = porcenAdministracion;
    }

    public Double getPorcenImprevistos() {
        return porcenImprevistos;
    }

    public void setPorcenImprevistos(Double porcenImprevistos) {
        this.porcenImprevistos = porcenImprevistos;
    }

    public Double getPorcenIvaSobreUtilidad() {
        return porcenIvaSobreUtilidad;
    }

    public void setPorcenIvaSobreUtilidad(Double porcenIvaSobreUtilidad) {
        this.porcenIvaSobreUtilidad = porcenIvaSobreUtilidad;
    }

    public Double getPorcenUtilidad() {
        return porcenUtilidad;
    }

    public void setPorcenUtilidad(Double porcenUtilidad) {
        this.porcenUtilidad = porcenUtilidad;
    }

    public Double getSsecundarioAlturaDeExcavacionM() {
        return ssecundarioAlturaDeExcavacionM;
    }

    public void setSsecundarioAlturaDeExcavacionM(
        Double ssecundarioAlturaDeExcavacionM) {
        this.ssecundarioAlturaDeExcavacionM = ssecundarioAlturaDeExcavacionM;
    }

    public Double getSsecundarioAlturaM() {
        return ssecundarioAlturaM;
    }

    public void setSsecundarioAlturaM(Double ssecundarioAlturaM) {
        this.ssecundarioAlturaM = ssecundarioAlturaM;
    }

    public Double getSsecundarioAlturaTotalM() {
        return ssecundarioAlturaTotalM;
    }

    public void setSsecundarioAlturaTotalM(Double ssecundarioAlturaTotalM) {
        this.ssecundarioAlturaTotalM = ssecundarioAlturaTotalM;
    }

    public Double getSsecundarioAlturaUtil() {
        return ssecundarioAlturaUtil;
    }

    public void setSsecundarioAlturaUtil(Double ssecundarioAlturaUtil) {
        this.ssecundarioAlturaUtil = ssecundarioAlturaUtil;
    }

    public Double getSsecundarioAreaUnidad() {
        return ssecundarioAreaUnidad;
    }

    public void setSsecundarioAreaUnidad(Double ssecundarioAreaUnidad) {
        this.ssecundarioAreaUnidad = ssecundarioAreaUnidad;
    }

    public Double getSsecundarioCargaAplicadaParaCaudalMaximo() {
        return ssecundarioCargaAplicadaParaCaudalMaximo;
    }

    public void setSsecundarioCargaAplicadaParaCaudalMaximo(
        Double ssecundarioCargaAplicadaParaCaudalMaximo) {
        this.ssecundarioCargaAplicadaParaCaudalMaximo = ssecundarioCargaAplicadaParaCaudalMaximo;
    }

    public Double getSsecundarioCargaSobreElVertederoM3MDia() {
        return ssecundarioCargaSobreElVertederoM3MDia;
    }

    public void setSsecundarioCargaSobreElVertederoM3MDia(
        Double ssecundarioCargaSobreElVertederoM3MDia) {
        this.ssecundarioCargaSobreElVertederoM3MDia = ssecundarioCargaSobreElVertederoM3MDia;
    }

    public Double getSsecundarioCargaSobreVerteCaudalMaximo() {
        return ssecundarioCargaSobreVerteCaudalMaximo;
    }

    public void setSsecundarioCargaSobreVerteCaudalMaximo(
        Double ssecundarioCargaSobreVerteCaudalMaximo) {
        this.ssecundarioCargaSobreVerteCaudalMaximo = ssecundarioCargaSobreVerteCaudalMaximo;
    }

    public Double getSsecundarioCargaSuperficialAplicadaM3M2D() {
        return ssecundarioCargaSuperficialAplicadaM3M2D;
    }

    public void setSsecundarioCargaSuperficialAplicadaM3M2D(
        Double ssecundarioCargaSuperficialAplicadaM3M2D) {
        this.ssecundarioCargaSuperficialAplicadaM3M2D = ssecundarioCargaSuperficialAplicadaM3M2D;
    }

    public Double getSsecundarioCaudalPorUnidad() {
        return ssecundarioCaudalPorUnidad;
    }

    public void setSsecundarioCaudalPorUnidad(Double ssecundarioCaudalPorUnidad) {
        this.ssecundarioCaudalPorUnidad = ssecundarioCaudalPorUnidad;
    }

    public Double getSsecundarioColiformesFecalesUfc100Ml() {
        return ssecundarioColiformesFecalesUfc100Ml;
    }

    public void setSsecundarioColiformesFecalesUfc100Ml(
        Double ssecundarioColiformesFecalesUfc100Ml) {
        this.ssecundarioColiformesFecalesUfc100Ml = ssecundarioColiformesFecalesUfc100Ml;
    }

    public Double getSsecundarioDbo5EfluenteMgL() {
        return ssecundarioDbo5EfluenteMgL;
    }

    public void setSsecundarioDbo5EfluenteMgL(Double ssecundarioDbo5EfluenteMgL) {
        this.ssecundarioDbo5EfluenteMgL = ssecundarioDbo5EfluenteMgL;
    }

    public Double getSsecundarioDiametroM() {
        return ssecundarioDiametroM;
    }

    public void setSsecundarioDiametroM(Double ssecundarioDiametroM) {
        this.ssecundarioDiametroM = ssecundarioDiametroM;
    }

    public Double getSsecundarioDimensionamientoAlturaUtil() {
        return ssecundarioDimensionamientoAlturaUtil;
    }

    public void setSsecundarioDimensionamientoAlturaUtil(
        Double ssecundarioDimensionamientoAlturaUtil) {
        this.ssecundarioDimensionamientoAlturaUtil = ssecundarioDimensionamientoAlturaUtil;
    }

    public Double getSsecundarioDqoEfluenteMgL() {
        return ssecundarioDqoEfluenteMgL;
    }

    public void setSsecundarioDqoEfluenteMgL(Double ssecundarioDqoEfluenteMgL) {
        this.ssecundarioDqoEfluenteMgL = ssecundarioDqoEfluenteMgL;
    }

    public Double getSsecundarioEColiUfc100Ml() {
        return ssecundarioEColiUfc100Ml;
    }

    public void setSsecundarioEColiUfc100Ml(Double ssecundarioEColiUfc100Ml) {
        this.ssecundarioEColiUfc100Ml = ssecundarioEColiUfc100Ml;
    }

    public Double getSsecundarioEspesorDeMurosM() {
        return ssecundarioEspesorDeMurosM;
    }

    public void setSsecundarioEspesorDeMurosM(Double ssecundarioEspesorDeMurosM) {
        this.ssecundarioEspesorDeMurosM = ssecundarioEspesorDeMurosM;
    }

    public Double getSsecundarioEspesorLosaM() {
        return ssecundarioEspesorLosaM;
    }

    public void setSsecundarioEspesorLosaM(Double ssecundarioEspesorLosaM) {
        this.ssecundarioEspesorLosaM = ssecundarioEspesorLosaM;
    }

    public Double getSsecundarioHuevosDeHelmintosHuevosL() {
        return ssecundarioHuevosDeHelmintosHuevosL;
    }

    public void setSsecundarioHuevosDeHelmintosHuevosL(
        Double ssecundarioHuevosDeHelmintosHuevosL) {
        this.ssecundarioHuevosDeHelmintosHuevosL = ssecundarioHuevosDeHelmintosHuevosL;
    }

    public Double getSsecundarioL1M() {
        return ssecundarioL1M;
    }

    public void setSsecundarioL1M(Double ssecundarioL1M) {
        this.ssecundarioL1M = ssecundarioL1M;
    }

    public Double getSsecundarioNitrogenoTotalMgL() {
        return ssecundarioNitrogenoTotalMgL;
    }

    public void setSsecundarioNitrogenoTotalMgL(
        Double ssecundarioNitrogenoTotalMgL) {
        this.ssecundarioNitrogenoTotalMgL = ssecundarioNitrogenoTotalMgL;
    }

    public Double getSsecundarioNumeroDeUnidades() {
        return ssecundarioNumeroDeUnidades;
    }

    public void setSsecundarioNumeroDeUnidades(
        Double ssecundarioNumeroDeUnidades) {
        this.ssecundarioNumeroDeUnidades = ssecundarioNumeroDeUnidades;
    }

    public Double getSsecundarioRemdbo5() {
        return ssecundarioRemdbo5;
    }

    public void setSsecundarioRemdbo5(Double ssecundarioRemdbo5) {
        this.ssecundarioRemdbo5 = ssecundarioRemdbo5;
    }

    public Double getSsecundarioRemdqo() {
        return ssecundarioRemdqo;
    }

    public void setSsecundarioRemdqo(Double ssecundarioRemdqo) {
        this.ssecundarioRemdqo = ssecundarioRemdqo;
    }

    public Double getSsecundarioRemocioncoliformesFecales() {
        return ssecundarioRemocioncoliformesFecales;
    }

    public void setSsecundarioRemocioncoliformesFecales(
        Double ssecundarioRemocioncoliformesFecales) {
        this.ssecundarioRemocioncoliformesFecales = ssecundarioRemocioncoliformesFecales;
    }

    public Double getSsecundarioRemocionecoli() {
        return ssecundarioRemocionecoli;
    }

    public void setSsecundarioRemocionecoli(Double ssecundarioRemocionecoli) {
        this.ssecundarioRemocionecoli = ssecundarioRemocionecoli;
    }

    public Double getSsecundarioRemocionhuevosDeHelmintos() {
        return ssecundarioRemocionhuevosDeHelmintos;
    }

    public void setSsecundarioRemocionhuevosDeHelmintos(
        Double ssecundarioRemocionhuevosDeHelmintos) {
        this.ssecundarioRemocionhuevosDeHelmintos = ssecundarioRemocionhuevosDeHelmintos;
    }

    public Double getSsecundarioRemocionnitrogenoTotal() {
        return ssecundarioRemocionnitrogenoTotal;
    }

    public void setSsecundarioRemocionnitrogenoTotal(
        Double ssecundarioRemocionnitrogenoTotal) {
        this.ssecundarioRemocionnitrogenoTotal = ssecundarioRemocionnitrogenoTotal;
    }

    public Double getSsecundarioRemsst() {
        return ssecundarioRemsst;
    }

    public void setSsecundarioRemsst(Double ssecundarioRemsst) {
        this.ssecundarioRemsst = ssecundarioRemsst;
    }

    public Double getSsecundarioRemsulfatos() {
        return ssecundarioRemsulfatos;
    }

    public void setSsecundarioRemsulfatos(Double ssecundarioRemsulfatos) {
        this.ssecundarioRemsulfatos = ssecundarioRemsulfatos;
    }

    public Double getSsecundarioSeccion() {
        return ssecundarioSeccion;
    }

    public void setSsecundarioSeccion(Double ssecundarioSeccion) {
        this.ssecundarioSeccion = ssecundarioSeccion;
    }

    public Double getSsecundarioSstEfluenteMgL() {
        return ssecundarioSstEfluenteMgL;
    }

    public void setSsecundarioSstEfluenteMgL(Double ssecundarioSstEfluenteMgL) {
        this.ssecundarioSstEfluenteMgL = ssecundarioSstEfluenteMgL;
    }

    public Double getSsecundarioSulfatosEfluenteMgL() {
        return ssecundarioSulfatosEfluenteMgL;
    }

    public void setSsecundarioSulfatosEfluenteMgL(
        Double ssecundarioSulfatosEfluenteMgL) {
        this.ssecundarioSulfatosEfluenteMgL = ssecundarioSulfatosEfluenteMgL;
    }

    public Double getSsecundarioTiempoDeReteHidraCaudalMaximo() {
        return ssecundarioTiempoDeReteHidraCaudalMaximo;
    }

    public void setSsecundarioTiempoDeReteHidraCaudalMaximo(
        Double ssecundarioTiempoDeReteHidraCaudalMaximo) {
        this.ssecundarioTiempoDeReteHidraCaudalMaximo = ssecundarioTiempoDeReteHidraCaudalMaximo;
    }

    public Double getSsecundarioTiempoDeRetencion() {
        return ssecundarioTiempoDeRetencion;
    }

    public void setSsecundarioTiempoDeRetencion(
        Double ssecundarioTiempoDeRetencion) {
        this.ssecundarioTiempoDeRetencion = ssecundarioTiempoDeRetencion;
    }

    public Double getSsecundarioTiempoDeRetencionMinimoHoras() {
        return ssecundarioTiempoDeRetencionMinimoHoras;
    }

    public void setSsecundarioTiempoDeRetencionMinimoHoras(
        Double ssecundarioTiempoDeRetencionMinimoHoras) {
        this.ssecundarioTiempoDeRetencionMinimoHoras = ssecundarioTiempoDeRetencionMinimoHoras;
    }

    public Double getSsecundarioVolumen() {
        return ssecundarioVolumen;
    }

    public void setSsecundarioVolumen(Double ssecundarioVolumen) {
        this.ssecundarioVolumen = ssecundarioVolumen;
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
}
