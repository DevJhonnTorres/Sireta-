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
public class TecnologiaTratamientoAguaTbiodigestorDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaTbiodigestorDTO.class);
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
    private Double subtotalCostoOcv;
    private Double subtotalCostoOcvAdministracion;
    private Double subtotalCostoOcvImprevistos;
    private Double subtotalCostoOcvIvaEquipos;
    private Double subtotalCostoOcvIvaSobreUtilidad;
    private Double subtotalCostoOcvUtilidad;
    private Double subtotalRecursos;
    private Double tbiodigestorAlturaDeExcavacionM;
    private Double tbiodigestorAlturaTotalM;
    private Double tbiodigestorAnchoM;
    private Double tbiodigestorAnchoMUnidad;
    private Double tbiodigestorCalculoDeArea;
    private Double tbiodigestorColiformesFecalesUfc100Ml;
    private Double tbiodigestorDboMgL;
    private Double tbiodigestorDistanciaALinderos;
    private Double tbiodigestorDqoMgL;
    private Double tbiodigestorEColiUfc100Ml;
    private Double tbiodigestorEficienciaSedimentadorPrimario;
    private Double tbiodigestorEficienciaSedimentadorSecundario;
    private Double tbiodigestorEspesorDeMurosM;
    private Double tbiodigestorEspesorLosaM;
    private Double tbiodigestorHuevosDeHelmintosHuevosLitro;
    private Double tbiodigestorLongitudM;
    private Double tbiodigestorLongitudMUnidad;
    private Double tbiodigestorNitogenoTotalMgL;
    private Double tbiodigestorNumeroDeUnidades;
    private Double tbiodigestorProfundidadUtilMUnidad;
    private Double tbiodigestorQLS;
    private Double tbiodigestorSprimarioConcentracionPorc;
    private Double tbiodigestorSprimarioProduccionDeLodosKgDia;
    private Double tbiodigestorSprimarioProduccionDeLodosM3Dia;
    private Double tbiodigestorSsecundarioConcentracionPorc;
    private Double tbiodigestorSsecundarioProduccionDeLodosKgDia;
    private Double tbiodigestorSsecundarioProduccionDeLodosM3Dia;
    private Double tbiodigestorSstMgL;
    private Double tbiodigestorSulfatosMgL;
    private Double tbiodigestorTemperaturaC;
    private Double tbiodigestorTiempoDeDigestionAnaerobia;
    private Double tbiodigestorTrh;
    private Double tbiodigestorVolumenDelTanqueDeBiodigestor;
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

    public Double getTbiodigestorAlturaDeExcavacionM() {
        return tbiodigestorAlturaDeExcavacionM;
    }

    public void setTbiodigestorAlturaDeExcavacionM(
        Double tbiodigestorAlturaDeExcavacionM) {
        this.tbiodigestorAlturaDeExcavacionM = tbiodigestorAlturaDeExcavacionM;
    }

    public Double getTbiodigestorAlturaTotalM() {
        return tbiodigestorAlturaTotalM;
    }

    public void setTbiodigestorAlturaTotalM(Double tbiodigestorAlturaTotalM) {
        this.tbiodigestorAlturaTotalM = tbiodigestorAlturaTotalM;
    }

    public Double getTbiodigestorAnchoM() {
        return tbiodigestorAnchoM;
    }

    public void setTbiodigestorAnchoM(Double tbiodigestorAnchoM) {
        this.tbiodigestorAnchoM = tbiodigestorAnchoM;
    }

    public Double getTbiodigestorAnchoMUnidad() {
        return tbiodigestorAnchoMUnidad;
    }

    public void setTbiodigestorAnchoMUnidad(Double tbiodigestorAnchoMUnidad) {
        this.tbiodigestorAnchoMUnidad = tbiodigestorAnchoMUnidad;
    }

    public Double getTbiodigestorCalculoDeArea() {
        return tbiodigestorCalculoDeArea;
    }

    public void setTbiodigestorCalculoDeArea(Double tbiodigestorCalculoDeArea) {
        this.tbiodigestorCalculoDeArea = tbiodigestorCalculoDeArea;
    }

    public Double getTbiodigestorColiformesFecalesUfc100Ml() {
        return tbiodigestorColiformesFecalesUfc100Ml;
    }

    public void setTbiodigestorColiformesFecalesUfc100Ml(
        Double tbiodigestorColiformesFecalesUfc100Ml) {
        this.tbiodigestorColiformesFecalesUfc100Ml = tbiodigestorColiformesFecalesUfc100Ml;
    }

    public Double getTbiodigestorDboMgL() {
        return tbiodigestorDboMgL;
    }

    public void setTbiodigestorDboMgL(Double tbiodigestorDboMgL) {
        this.tbiodigestorDboMgL = tbiodigestorDboMgL;
    }

    public Double getTbiodigestorDistanciaALinderos() {
        return tbiodigestorDistanciaALinderos;
    }

    public void setTbiodigestorDistanciaALinderos(
        Double tbiodigestorDistanciaALinderos) {
        this.tbiodigestorDistanciaALinderos = tbiodigestorDistanciaALinderos;
    }

    public Double getTbiodigestorDqoMgL() {
        return tbiodigestorDqoMgL;
    }

    public void setTbiodigestorDqoMgL(Double tbiodigestorDqoMgL) {
        this.tbiodigestorDqoMgL = tbiodigestorDqoMgL;
    }

    public Double getTbiodigestorEColiUfc100Ml() {
        return tbiodigestorEColiUfc100Ml;
    }

    public void setTbiodigestorEColiUfc100Ml(Double tbiodigestorEColiUfc100Ml) {
        this.tbiodigestorEColiUfc100Ml = tbiodigestorEColiUfc100Ml;
    }

    public Double getTbiodigestorEficienciaSedimentadorPrimario() {
        return tbiodigestorEficienciaSedimentadorPrimario;
    }

    public void setTbiodigestorEficienciaSedimentadorPrimario(
        Double tbiodigestorEficienciaSedimentadorPrimario) {
        this.tbiodigestorEficienciaSedimentadorPrimario = tbiodigestorEficienciaSedimentadorPrimario;
    }

    public Double getTbiodigestorEficienciaSedimentadorSecundario() {
        return tbiodigestorEficienciaSedimentadorSecundario;
    }

    public void setTbiodigestorEficienciaSedimentadorSecundario(
        Double tbiodigestorEficienciaSedimentadorSecundario) {
        this.tbiodigestorEficienciaSedimentadorSecundario = tbiodigestorEficienciaSedimentadorSecundario;
    }

    public Double getTbiodigestorEspesorDeMurosM() {
        return tbiodigestorEspesorDeMurosM;
    }

    public void setTbiodigestorEspesorDeMurosM(
        Double tbiodigestorEspesorDeMurosM) {
        this.tbiodigestorEspesorDeMurosM = tbiodigestorEspesorDeMurosM;
    }

    public Double getTbiodigestorEspesorLosaM() {
        return tbiodigestorEspesorLosaM;
    }

    public void setTbiodigestorEspesorLosaM(Double tbiodigestorEspesorLosaM) {
        this.tbiodigestorEspesorLosaM = tbiodigestorEspesorLosaM;
    }

    public Double getTbiodigestorHuevosDeHelmintosHuevosLitro() {
        return tbiodigestorHuevosDeHelmintosHuevosLitro;
    }

    public void setTbiodigestorHuevosDeHelmintosHuevosLitro(
        Double tbiodigestorHuevosDeHelmintosHuevosLitro) {
        this.tbiodigestorHuevosDeHelmintosHuevosLitro = tbiodigestorHuevosDeHelmintosHuevosLitro;
    }

    public Double getTbiodigestorLongitudM() {
        return tbiodigestorLongitudM;
    }

    public void setTbiodigestorLongitudM(Double tbiodigestorLongitudM) {
        this.tbiodigestorLongitudM = tbiodigestorLongitudM;
    }

    public Double getTbiodigestorLongitudMUnidad() {
        return tbiodigestorLongitudMUnidad;
    }

    public void setTbiodigestorLongitudMUnidad(
        Double tbiodigestorLongitudMUnidad) {
        this.tbiodigestorLongitudMUnidad = tbiodigestorLongitudMUnidad;
    }

    public Double getTbiodigestorNitogenoTotalMgL() {
        return tbiodigestorNitogenoTotalMgL;
    }

    public void setTbiodigestorNitogenoTotalMgL(
        Double tbiodigestorNitogenoTotalMgL) {
        this.tbiodigestorNitogenoTotalMgL = tbiodigestorNitogenoTotalMgL;
    }

    public Double getTbiodigestorNumeroDeUnidades() {
        return tbiodigestorNumeroDeUnidades;
    }

    public void setTbiodigestorNumeroDeUnidades(
        Double tbiodigestorNumeroDeUnidades) {
        this.tbiodigestorNumeroDeUnidades = tbiodigestorNumeroDeUnidades;
    }

    public Double getTbiodigestorProfundidadUtilMUnidad() {
        return tbiodigestorProfundidadUtilMUnidad;
    }

    public void setTbiodigestorProfundidadUtilMUnidad(
        Double tbiodigestorProfundidadUtilMUnidad) {
        this.tbiodigestorProfundidadUtilMUnidad = tbiodigestorProfundidadUtilMUnidad;
    }

    public Double getTbiodigestorQLS() {
        return tbiodigestorQLS;
    }

    public void setTbiodigestorQLS(Double tbiodigestorQLS) {
        this.tbiodigestorQLS = tbiodigestorQLS;
    }

    public Double getTbiodigestorSprimarioConcentracionPorc() {
        return tbiodigestorSprimarioConcentracionPorc;
    }

    public void setTbiodigestorSprimarioConcentracionPorc(
        Double tbiodigestorSprimarioConcentracionPorc) {
        this.tbiodigestorSprimarioConcentracionPorc = tbiodigestorSprimarioConcentracionPorc;
    }

    public Double getTbiodigestorSprimarioProduccionDeLodosKgDia() {
        return tbiodigestorSprimarioProduccionDeLodosKgDia;
    }

    public void setTbiodigestorSprimarioProduccionDeLodosKgDia(
        Double tbiodigestorSprimarioProduccionDeLodosKgDia) {
        this.tbiodigestorSprimarioProduccionDeLodosKgDia = tbiodigestorSprimarioProduccionDeLodosKgDia;
    }

    public Double getTbiodigestorSprimarioProduccionDeLodosM3Dia() {
        return tbiodigestorSprimarioProduccionDeLodosM3Dia;
    }

    public void setTbiodigestorSprimarioProduccionDeLodosM3Dia(
        Double tbiodigestorSprimarioProduccionDeLodosM3Dia) {
        this.tbiodigestorSprimarioProduccionDeLodosM3Dia = tbiodigestorSprimarioProduccionDeLodosM3Dia;
    }

    public Double getTbiodigestorSsecundarioConcentracionPorc() {
        return tbiodigestorSsecundarioConcentracionPorc;
    }

    public void setTbiodigestorSsecundarioConcentracionPorc(
        Double tbiodigestorSsecundarioConcentracionPorc) {
        this.tbiodigestorSsecundarioConcentracionPorc = tbiodigestorSsecundarioConcentracionPorc;
    }

    public Double getTbiodigestorSsecundarioProduccionDeLodosKgDia() {
        return tbiodigestorSsecundarioProduccionDeLodosKgDia;
    }

    public void setTbiodigestorSsecundarioProduccionDeLodosKgDia(
        Double tbiodigestorSsecundarioProduccionDeLodosKgDia) {
        this.tbiodigestorSsecundarioProduccionDeLodosKgDia = tbiodigestorSsecundarioProduccionDeLodosKgDia;
    }

    public Double getTbiodigestorSsecundarioProduccionDeLodosM3Dia() {
        return tbiodigestorSsecundarioProduccionDeLodosM3Dia;
    }

    public void setTbiodigestorSsecundarioProduccionDeLodosM3Dia(
        Double tbiodigestorSsecundarioProduccionDeLodosM3Dia) {
        this.tbiodigestorSsecundarioProduccionDeLodosM3Dia = tbiodigestorSsecundarioProduccionDeLodosM3Dia;
    }

    public Double getTbiodigestorSstMgL() {
        return tbiodigestorSstMgL;
    }

    public void setTbiodigestorSstMgL(Double tbiodigestorSstMgL) {
        this.tbiodigestorSstMgL = tbiodigestorSstMgL;
    }

    public Double getTbiodigestorSulfatosMgL() {
        return tbiodigestorSulfatosMgL;
    }

    public void setTbiodigestorSulfatosMgL(Double tbiodigestorSulfatosMgL) {
        this.tbiodigestorSulfatosMgL = tbiodigestorSulfatosMgL;
    }

    public Double getTbiodigestorTemperaturaC() {
        return tbiodigestorTemperaturaC;
    }

    public void setTbiodigestorTemperaturaC(Double tbiodigestorTemperaturaC) {
        this.tbiodigestorTemperaturaC = tbiodigestorTemperaturaC;
    }

    public Double getTbiodigestorTiempoDeDigestionAnaerobia() {
        return tbiodigestorTiempoDeDigestionAnaerobia;
    }

    public void setTbiodigestorTiempoDeDigestionAnaerobia(
        Double tbiodigestorTiempoDeDigestionAnaerobia) {
        this.tbiodigestorTiempoDeDigestionAnaerobia = tbiodigestorTiempoDeDigestionAnaerobia;
    }

    public Double getTbiodigestorTrh() {
        return tbiodigestorTrh;
    }

    public void setTbiodigestorTrh(Double tbiodigestorTrh) {
        this.tbiodigestorTrh = tbiodigestorTrh;
    }

    public Double getTbiodigestorVolumenDelTanqueDeBiodigestor() {
        return tbiodigestorVolumenDelTanqueDeBiodigestor;
    }

    public void setTbiodigestorVolumenDelTanqueDeBiodigestor(
        Double tbiodigestorVolumenDelTanqueDeBiodigestor) {
        this.tbiodigestorVolumenDelTanqueDeBiodigestor = tbiodigestorVolumenDelTanqueDeBiodigestor;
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
