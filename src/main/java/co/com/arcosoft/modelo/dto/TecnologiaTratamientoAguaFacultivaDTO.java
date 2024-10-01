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
public class TecnologiaTratamientoAguaFacultivaDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaFacultivaDTO.class);
    private Long alternativastaid;
    
    private Double calculoareafinal;
	private Double distancialinderosparaarea;
	
    private Double apdcColiformesFecalesPercapitaUfchabdia;
    private Double apdcDbo5PercapitaKghabdia;
    private Double apdcDqoPercapitaKghabdia;
    private Double apdcEcoliPercapitaUfchabdia;
    private Double apdcHuevosHelmintosPercapitaHuevosl;
    private Double apdcNitrogenoTotalPercapitaKghabdia;
    private Double apdcSstPercapitaKghabdia;
    private Double apdcSulfatosPercapitaKghabdia;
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
    private String estado;
    private Double facultivaAComp1;
    private Double facultivaAreaRequeridaHectareas;
    private Double facultivaAsCoronaM2;
    private Double facultivaAsLYB;
    private Double facultivaAsUtilM2;
    private Double facultivaBArribaUtilAsumido;
    private Double facultivaBEnElFondo;
    private Double facultivaBL;
    private Double facultivaBUtilM;
    private Double facultivaBordeLibre;
    private Double facultivaCargaOrganicaAAplicarDbo;
    private Double facultivaCargaOrganicaAAplicarDqo;
    private Double facultivaCargaOrganicaSuperficialDbohadia;
    private Double facultivaChequeoTrh;
    private String facultivaChequeoTrhCumple;
    private Double facultivaColiformesFecalesUfc100Ml;
    private Double facultivaConcretosIncRefuerzo;
    private Double facultivaDboEfluente;
    private Double facultivaDboFiltrada;
    private Double facultivaDboMgl;
    private Double facultivaDqoMgl;
    private Double facultivaEColiUfc100Ml;
    private Double facultivaEficiencia;
    private Double facultivaEquipoElectromecanico;
    private Double facultivaExcavaciones;
    private Double facultivaH;
    private Double facultivaHUtilM;
    private Double facultivaHuevosDeHelmintosHuevoslitro;
    private Double facultivaImpermeabilizaciones;
    private Double facultivaK1;
    private Double facultivaKt;
    private Double facultivaLArribaUtil;
    private Double facultivaLComp1;
    private Double facultivaLEnElFondo;
    private Double facultivaLUtilM;
    private Double facultivaManejoDeGases;
    private Double facultivaManejoDeLodos;
    private Double facultivaNitrogenoTotalMgl;
    private Double facultivaNuevoTrh;
    private Double facultivaNumeroDeUnidades;
    private Double facultivaPorcenRemCf;
    private Double facultivaPorcenRemDbo5;
    private Double facultivaPorcenRemHh;
    private Double facultivaQLs;
    private Double facultivaS;
    private Double facultivaSstMgl;
    private Double facultivaSulfatosMgl;
    private Double facultivaTalud;
    private Double facultivaTemperaturaC;
    private Double facultivaTrh;
    private Double facultivaTrhQf1;
    private Double facultivaTrhQf2;
    private Double facultivaTrhQf3;
    private Double facultivaTuberias;
    private Double facultivaVolComp1;
    private Double facultivaVolComp2;
    private Double facultivaVolComp3;
    private String facultivaVolumenRequerido;
    private Double facultivaVolumenUtil;
    private Double facultivaVolumenUtil2;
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
    private Long tecnologiaTratamientoAguaId;
    private String tipoTecnologia;
    private Double totalCostoOcvPrimerAnio;
    private Double totalCostoOcvPrimerProyectado;
    private Long usuarioDigitacion;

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

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Double getFacultivaAComp1() {
        return facultivaAComp1;
    }

    public void setFacultivaAComp1(Double facultivaAComp1) {
        this.facultivaAComp1 = facultivaAComp1;
    }

    public Double getFacultivaAreaRequeridaHectareas() {
        return facultivaAreaRequeridaHectareas;
    }

    public void setFacultivaAreaRequeridaHectareas(
        Double facultivaAreaRequeridaHectareas) {
        this.facultivaAreaRequeridaHectareas = facultivaAreaRequeridaHectareas;
    }

    public Double getFacultivaAsCoronaM2() {
        return facultivaAsCoronaM2;
    }

    public void setFacultivaAsCoronaM2(Double facultivaAsCoronaM2) {
        this.facultivaAsCoronaM2 = facultivaAsCoronaM2;
    }

    public Double getFacultivaAsLYB() {
        return facultivaAsLYB;
    }

    public void setFacultivaAsLYB(Double facultivaAsLYB) {
        this.facultivaAsLYB = facultivaAsLYB;
    }

    public Double getFacultivaAsUtilM2() {
        return facultivaAsUtilM2;
    }

    public void setFacultivaAsUtilM2(Double facultivaAsUtilM2) {
        this.facultivaAsUtilM2 = facultivaAsUtilM2;
    }

    public Double getFacultivaBArribaUtilAsumido() {
        return facultivaBArribaUtilAsumido;
    }

    public void setFacultivaBArribaUtilAsumido(
        Double facultivaBArribaUtilAsumido) {
        this.facultivaBArribaUtilAsumido = facultivaBArribaUtilAsumido;
    }

    public Double getFacultivaBEnElFondo() {
        return facultivaBEnElFondo;
    }

    public void setFacultivaBEnElFondo(Double facultivaBEnElFondo) {
        this.facultivaBEnElFondo = facultivaBEnElFondo;
    }

    public Double getFacultivaBL() {
        return facultivaBL;
    }

    public void setFacultivaBL(Double facultivaBL) {
        this.facultivaBL = facultivaBL;
    }

    public Double getFacultivaBUtilM() {
        return facultivaBUtilM;
    }

    public void setFacultivaBUtilM(Double facultivaBUtilM) {
        this.facultivaBUtilM = facultivaBUtilM;
    }

    public Double getFacultivaBordeLibre() {
        return facultivaBordeLibre;
    }

    public void setFacultivaBordeLibre(Double facultivaBordeLibre) {
        this.facultivaBordeLibre = facultivaBordeLibre;
    }

    public Double getFacultivaCargaOrganicaAAplicarDbo() {
        return facultivaCargaOrganicaAAplicarDbo;
    }

    public void setFacultivaCargaOrganicaAAplicarDbo(
        Double facultivaCargaOrganicaAAplicarDbo) {
        this.facultivaCargaOrganicaAAplicarDbo = facultivaCargaOrganicaAAplicarDbo;
    }

    public Double getFacultivaCargaOrganicaAAplicarDqo() {
        return facultivaCargaOrganicaAAplicarDqo;
    }

    public void setFacultivaCargaOrganicaAAplicarDqo(
        Double facultivaCargaOrganicaAAplicarDqo) {
        this.facultivaCargaOrganicaAAplicarDqo = facultivaCargaOrganicaAAplicarDqo;
    }

    public Double getFacultivaCargaOrganicaSuperficialDbohadia() {
        return facultivaCargaOrganicaSuperficialDbohadia;
    }

    public void setFacultivaCargaOrganicaSuperficialDbohadia(
        Double facultivaCargaOrganicaSuperficialDbohadia) {
        this.facultivaCargaOrganicaSuperficialDbohadia = facultivaCargaOrganicaSuperficialDbohadia;
    }

    public Double getFacultivaChequeoTrh() {
        return facultivaChequeoTrh;
    }

    public void setFacultivaChequeoTrh(Double facultivaChequeoTrh) {
        this.facultivaChequeoTrh = facultivaChequeoTrh;
    }

    public String getFacultivaChequeoTrhCumple() {
        return facultivaChequeoTrhCumple;
    }

    public void setFacultivaChequeoTrhCumple(String facultivaChequeoTrhCumple) {
        this.facultivaChequeoTrhCumple = facultivaChequeoTrhCumple;
    }

    public Double getFacultivaColiformesFecalesUfc100Ml() {
        return facultivaColiformesFecalesUfc100Ml;
    }

    public void setFacultivaColiformesFecalesUfc100Ml(
        Double facultivaColiformesFecalesUfc100Ml) {
        this.facultivaColiformesFecalesUfc100Ml = facultivaColiformesFecalesUfc100Ml;
    }

    public Double getFacultivaConcretosIncRefuerzo() {
        return facultivaConcretosIncRefuerzo;
    }

    public void setFacultivaConcretosIncRefuerzo(
        Double facultivaConcretosIncRefuerzo) {
        this.facultivaConcretosIncRefuerzo = facultivaConcretosIncRefuerzo;
    }

    public Double getFacultivaDboEfluente() {
        return facultivaDboEfluente;
    }

    public void setFacultivaDboEfluente(Double facultivaDboEfluente) {
        this.facultivaDboEfluente = facultivaDboEfluente;
    }

    public Double getFacultivaDboFiltrada() {
        return facultivaDboFiltrada;
    }

    public void setFacultivaDboFiltrada(Double facultivaDboFiltrada) {
        this.facultivaDboFiltrada = facultivaDboFiltrada;
    }

    public Double getFacultivaDboMgl() {
        return facultivaDboMgl;
    }

    public void setFacultivaDboMgl(Double facultivaDboMgl) {
        this.facultivaDboMgl = facultivaDboMgl;
    }

    public Double getFacultivaDqoMgl() {
        return facultivaDqoMgl;
    }

    public void setFacultivaDqoMgl(Double facultivaDqoMgl) {
        this.facultivaDqoMgl = facultivaDqoMgl;
    }

    public Double getFacultivaEColiUfc100Ml() {
        return facultivaEColiUfc100Ml;
    }

    public void setFacultivaEColiUfc100Ml(Double facultivaEColiUfc100Ml) {
        this.facultivaEColiUfc100Ml = facultivaEColiUfc100Ml;
    }

    public Double getFacultivaEficiencia() {
        return facultivaEficiencia;
    }

    public void setFacultivaEficiencia(Double facultivaEficiencia) {
        this.facultivaEficiencia = facultivaEficiencia;
    }

    public Double getFacultivaEquipoElectromecanico() {
        return facultivaEquipoElectromecanico;
    }

    public void setFacultivaEquipoElectromecanico(
        Double facultivaEquipoElectromecanico) {
        this.facultivaEquipoElectromecanico = facultivaEquipoElectromecanico;
    }

    public Double getFacultivaExcavaciones() {
        return facultivaExcavaciones;
    }

    public void setFacultivaExcavaciones(Double facultivaExcavaciones) {
        this.facultivaExcavaciones = facultivaExcavaciones;
    }

    public Double getFacultivaH() {
        return facultivaH;
    }

    public void setFacultivaH(Double facultivaH) {
        this.facultivaH = facultivaH;
    }

    public Double getFacultivaHUtilM() {
        return facultivaHUtilM;
    }

    public void setFacultivaHUtilM(Double facultivaHUtilM) {
        this.facultivaHUtilM = facultivaHUtilM;
    }

    public Double getFacultivaHuevosDeHelmintosHuevoslitro() {
        return facultivaHuevosDeHelmintosHuevoslitro;
    }

    public void setFacultivaHuevosDeHelmintosHuevoslitro(
        Double facultivaHuevosDeHelmintosHuevoslitro) {
        this.facultivaHuevosDeHelmintosHuevoslitro = facultivaHuevosDeHelmintosHuevoslitro;
    }

    public Double getFacultivaImpermeabilizaciones() {
        return facultivaImpermeabilizaciones;
    }

    public void setFacultivaImpermeabilizaciones(
        Double facultivaImpermeabilizaciones) {
        this.facultivaImpermeabilizaciones = facultivaImpermeabilizaciones;
    }

    public Double getFacultivaK1() {
        return facultivaK1;
    }

    public void setFacultivaK1(Double facultivaK1) {
        this.facultivaK1 = facultivaK1;
    }

    public Double getFacultivaKt() {
        return facultivaKt;
    }

    public void setFacultivaKt(Double facultivaKt) {
        this.facultivaKt = facultivaKt;
    }

    public Double getFacultivaLArribaUtil() {
        return facultivaLArribaUtil;
    }

    public void setFacultivaLArribaUtil(Double facultivaLArribaUtil) {
        this.facultivaLArribaUtil = facultivaLArribaUtil;
    }

    public Double getFacultivaLComp1() {
        return facultivaLComp1;
    }

    public void setFacultivaLComp1(Double facultivaLComp1) {
        this.facultivaLComp1 = facultivaLComp1;
    }

    public Double getFacultivaLEnElFondo() {
        return facultivaLEnElFondo;
    }

    public void setFacultivaLEnElFondo(Double facultivaLEnElFondo) {
        this.facultivaLEnElFondo = facultivaLEnElFondo;
    }

    public Double getFacultivaLUtilM() {
        return facultivaLUtilM;
    }

    public void setFacultivaLUtilM(Double facultivaLUtilM) {
        this.facultivaLUtilM = facultivaLUtilM;
    }

    public Double getFacultivaManejoDeGases() {
        return facultivaManejoDeGases;
    }

    public void setFacultivaManejoDeGases(Double facultivaManejoDeGases) {
        this.facultivaManejoDeGases = facultivaManejoDeGases;
    }

    public Double getFacultivaManejoDeLodos() {
        return facultivaManejoDeLodos;
    }

    public void setFacultivaManejoDeLodos(Double facultivaManejoDeLodos) {
        this.facultivaManejoDeLodos = facultivaManejoDeLodos;
    }

    public Double getFacultivaNitrogenoTotalMgl() {
        return facultivaNitrogenoTotalMgl;
    }

    public void setFacultivaNitrogenoTotalMgl(Double facultivaNitrogenoTotalMgl) {
        this.facultivaNitrogenoTotalMgl = facultivaNitrogenoTotalMgl;
    }

    public Double getFacultivaNuevoTrh() {
        return facultivaNuevoTrh;
    }

    public void setFacultivaNuevoTrh(Double facultivaNuevoTrh) {
        this.facultivaNuevoTrh = facultivaNuevoTrh;
    }

    public Double getFacultivaNumeroDeUnidades() {
        return facultivaNumeroDeUnidades;
    }

    public void setFacultivaNumeroDeUnidades(Double facultivaNumeroDeUnidades) {
        this.facultivaNumeroDeUnidades = facultivaNumeroDeUnidades;
    }

    public Double getFacultivaPorcenRemCf() {
        return facultivaPorcenRemCf;
    }

    public void setFacultivaPorcenRemCf(Double facultivaPorcenRemCf) {
        this.facultivaPorcenRemCf = facultivaPorcenRemCf;
    }

    public Double getFacultivaPorcenRemDbo5() {
        return facultivaPorcenRemDbo5;
    }

    public void setFacultivaPorcenRemDbo5(Double facultivaPorcenRemDbo5) {
        this.facultivaPorcenRemDbo5 = facultivaPorcenRemDbo5;
    }

    public Double getFacultivaPorcenRemHh() {
        return facultivaPorcenRemHh;
    }

    public void setFacultivaPorcenRemHh(Double facultivaPorcenRemHh) {
        this.facultivaPorcenRemHh = facultivaPorcenRemHh;
    }

    public Double getFacultivaQLs() {
        return facultivaQLs;
    }

    public void setFacultivaQLs(Double facultivaQLs) {
        this.facultivaQLs = facultivaQLs;
    }

    public Double getFacultivaS() {
        return facultivaS;
    }

    public void setFacultivaS(Double facultivaS) {
        this.facultivaS = facultivaS;
    }

    public Double getFacultivaSstMgl() {
        return facultivaSstMgl;
    }

    public void setFacultivaSstMgl(Double facultivaSstMgl) {
        this.facultivaSstMgl = facultivaSstMgl;
    }

    public Double getFacultivaSulfatosMgl() {
        return facultivaSulfatosMgl;
    }

    public void setFacultivaSulfatosMgl(Double facultivaSulfatosMgl) {
        this.facultivaSulfatosMgl = facultivaSulfatosMgl;
    }

    public Double getFacultivaTalud() {
        return facultivaTalud;
    }

    public void setFacultivaTalud(Double facultivaTalud) {
        this.facultivaTalud = facultivaTalud;
    }

    public Double getFacultivaTemperaturaC() {
        return facultivaTemperaturaC;
    }

    public void setFacultivaTemperaturaC(Double facultivaTemperaturaC) {
        this.facultivaTemperaturaC = facultivaTemperaturaC;
    }

    public Double getFacultivaTrh() {
        return facultivaTrh;
    }

    public void setFacultivaTrh(Double facultivaTrh) {
        this.facultivaTrh = facultivaTrh;
    }

    public Double getFacultivaTrhQf1() {
        return facultivaTrhQf1;
    }

    public void setFacultivaTrhQf1(Double facultivaTrhQf1) {
        this.facultivaTrhQf1 = facultivaTrhQf1;
    }

    public Double getFacultivaTrhQf2() {
        return facultivaTrhQf2;
    }

    public void setFacultivaTrhQf2(Double facultivaTrhQf2) {
        this.facultivaTrhQf2 = facultivaTrhQf2;
    }

    public Double getFacultivaTrhQf3() {
        return facultivaTrhQf3;
    }

    public void setFacultivaTrhQf3(Double facultivaTrhQf3) {
        this.facultivaTrhQf3 = facultivaTrhQf3;
    }

    public Double getFacultivaTuberias() {
        return facultivaTuberias;
    }

    public void setFacultivaTuberias(Double facultivaTuberias) {
        this.facultivaTuberias = facultivaTuberias;
    }

    public Double getFacultivaVolComp1() {
        return facultivaVolComp1;
    }

    public void setFacultivaVolComp1(Double facultivaVolComp1) {
        this.facultivaVolComp1 = facultivaVolComp1;
    }

    public Double getFacultivaVolComp2() {
        return facultivaVolComp2;
    }

    public void setFacultivaVolComp2(Double facultivaVolComp2) {
        this.facultivaVolComp2 = facultivaVolComp2;
    }

    public Double getFacultivaVolComp3() {
        return facultivaVolComp3;
    }

    public void setFacultivaVolComp3(Double facultivaVolComp3) {
        this.facultivaVolComp3 = facultivaVolComp3;
    }

    public String getFacultivaVolumenRequerido() {
        return facultivaVolumenRequerido;
    }

    public void setFacultivaVolumenRequerido(String facultivaVolumenRequerido) {
        this.facultivaVolumenRequerido = facultivaVolumenRequerido;
    }

    public Double getFacultivaVolumenUtil() {
        return facultivaVolumenUtil;
    }

    public void setFacultivaVolumenUtil(Double facultivaVolumenUtil) {
        this.facultivaVolumenUtil = facultivaVolumenUtil;
    }

    public Double getFacultivaVolumenUtil2() {
        return facultivaVolumenUtil2;
    }

    public void setFacultivaVolumenUtil2(Double facultivaVolumenUtil2) {
        this.facultivaVolumenUtil2 = facultivaVolumenUtil2;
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
