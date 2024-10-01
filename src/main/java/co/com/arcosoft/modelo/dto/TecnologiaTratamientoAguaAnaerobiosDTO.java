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
public class TecnologiaTratamientoAguaAnaerobiosDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaAnaerobiosDTO.class);
    
    private Double calculoareafinal;
	private Double distancialinderosparaarea;
    
    private Long alternativaStaId;
    private Double alturaDeExcavacionM;
    private Double alturaDelLechoM;
    private Double alturaTotalM;
    private Double alturaUtilM;
    private Double ancho;
    private Double apdcColiformesFecalesPercapitaUfchabdia;
    private Double apdcDbo5PercapitaKghabdia;
    private Double apdcDqoPercapitaKghabdia;
    private Double apdcEcoliPercapitaUfchabdia;
    private Double apdcHuevosHelmintosPercapitaHuevosl;
    private Double apdcNitrogenoTotalPercapitaKghabdia;
    private Double apdcSstPercapitaKghabdia;
    private Double apdcSulfatosPercapitaKghabdia;
    private Double areaDelFiltroM2;
    private Double bordeLibre;
    private Double caudalMaximoDiario;
    private Double caudalMaximoDiarioFdm;
    private Double caudalMaximoHorario;
    private Double caudalMaximoHorarioFdm;
    private Double caudalMaximoM3d;
    private Double caudalMaximoMensual;
    private Double caudalMaximoMensualFdm;
    private Double caudalMedioLs;
    private Double caudalMedioM3d;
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
    private Double chequeoTiempoDeRetencionH;
    private Long compania;
    private Double constante1;
    private Double constante2;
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
    private Double diametro;
    private Double diametroM;
    private Double diametroMfiltro;
    private Double dqoAfluenteMgl;
    private Double dqoEfluenteMgl;
    private Double eficienciaDeRemocionDqo5;
    private Double espesorDeLosaInferiorM;
    private Double espesorDeLosaSuperiorM;
    private Double espesorDeMurosM;
    private String estado;
    private Double falsoFondo;
    private Date fechaCreacion;
    private Date fechaModificacion;
    private Double fmd;
    private Double fmdCalcu;
    private Double fmh;
    private Double fmhCalcu;
    private Double fmm;
    private Double fmmCalcu;
    private Double largo;
    private Double numeroDeUnidades;
    private Double numeroDeUnidades2;
    private Double porcenAdministracion;
    private Double porcenImprevistos;
    private Double porcenIvaSobreUtilidad;
    private Double porcenUtilidad;
    private Double porosidadDelLecho;
    private Double relacionLargoAncho;
    private Double seccionCircular;
    private Double seccionRectangular;
    private Double sobrenadante;
    private Double subtotalCostoOcv;
    private Double subtotalCostoOcvAdministracion;
    private Double subtotalCostoOcvImprevistos;
    private Double subtotalCostoOcvIvaEquipos;
    private Double subtotalCostoOcvIvaSobreUtilidad;
    private Double subtotalCostoOcvUtilidad;
    private Double subtotalRecursos;
    private Long tecnologiaTratamientoAguaId;
    private Double tiempoDeRetencionH;
    private String tipoTecnologia;
    private Double totalCostoOcvPrimerAnio;
    private Double totalCostoOcvPrimerProyectado;
    private Double usruAlturaTotalM;
    private Double usruAlturaUtilM;
    private Double usruDistanciaALinderosM;
    private Double usruEspesorDeLosaM;
    private Double usruEspesorDeMurosM;
    private Double usruL1M;
    private Double usruProfundidadDeExcavacionM;
    private Long usuarioDigitacion;
    private Double volumenDeMaterialRequerido;
    private Double volumenDeVaciosDeCadaFiltroM3;
    private Double volumenRequeridoDeMedioFiltranteM3;

    public Long getAlternativaStaId() {
        return alternativaStaId;
    }

    public void setAlternativaStaId(Long alternativaStaId) {
        this.alternativaStaId = alternativaStaId;
    }

    public Double getAlturaDeExcavacionM() {
        return alturaDeExcavacionM;
    }

    public void setAlturaDeExcavacionM(Double alturaDeExcavacionM) {
        this.alturaDeExcavacionM = alturaDeExcavacionM;
    }

    public Double getAlturaDelLechoM() {
        return alturaDelLechoM;
    }

    public void setAlturaDelLechoM(Double alturaDelLechoM) {
        this.alturaDelLechoM = alturaDelLechoM;
    }

    public Double getAlturaTotalM() {
        return alturaTotalM;
    }

    public void setAlturaTotalM(Double alturaTotalM) {
        this.alturaTotalM = alturaTotalM;
    }

    public Double getAlturaUtilM() {
        return alturaUtilM;
    }

    public void setAlturaUtilM(Double alturaUtilM) {
        this.alturaUtilM = alturaUtilM;
    }

    public Double getAncho() {
        return ancho;
    }

    public void setAncho(Double ancho) {
        this.ancho = ancho;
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

    public Double getAreaDelFiltroM2() {
        return areaDelFiltroM2;
    }

    public void setAreaDelFiltroM2(Double areaDelFiltroM2) {
        this.areaDelFiltroM2 = areaDelFiltroM2;
    }

    public Double getBordeLibre() {
        return bordeLibre;
    }

    public void setBordeLibre(Double bordeLibre) {
        this.bordeLibre = bordeLibre;
    }

    public Double getCaudalMaximoDiario() {
        return caudalMaximoDiario;
    }

    public void setCaudalMaximoDiario(Double caudalMaximoDiario) {
        this.caudalMaximoDiario = caudalMaximoDiario;
    }

    public Double getCaudalMaximoDiarioFdm() {
        return caudalMaximoDiarioFdm;
    }

    public void setCaudalMaximoDiarioFdm(Double caudalMaximoDiarioFdm) {
        this.caudalMaximoDiarioFdm = caudalMaximoDiarioFdm;
    }

    public Double getCaudalMaximoHorario() {
        return caudalMaximoHorario;
    }

    public void setCaudalMaximoHorario(Double caudalMaximoHorario) {
        this.caudalMaximoHorario = caudalMaximoHorario;
    }

    public Double getCaudalMaximoHorarioFdm() {
        return caudalMaximoHorarioFdm;
    }

    public void setCaudalMaximoHorarioFdm(Double caudalMaximoHorarioFdm) {
        this.caudalMaximoHorarioFdm = caudalMaximoHorarioFdm;
    }

    public Double getCaudalMaximoM3d() {
        return caudalMaximoM3d;
    }

    public void setCaudalMaximoM3d(Double caudalMaximoM3d) {
        this.caudalMaximoM3d = caudalMaximoM3d;
    }

    public Double getCaudalMaximoMensual() {
        return caudalMaximoMensual;
    }

    public void setCaudalMaximoMensual(Double caudalMaximoMensual) {
        this.caudalMaximoMensual = caudalMaximoMensual;
    }

    public Double getCaudalMaximoMensualFdm() {
        return caudalMaximoMensualFdm;
    }

    public void setCaudalMaximoMensualFdm(Double caudalMaximoMensualFdm) {
        this.caudalMaximoMensualFdm = caudalMaximoMensualFdm;
    }

    public Double getCaudalMedioLs() {
        return caudalMedioLs;
    }

    public void setCaudalMedioLs(Double caudalMedioLs) {
        this.caudalMedioLs = caudalMedioLs;
    }

    public Double getCaudalMedioM3d() {
        return caudalMedioM3d;
    }

    public void setCaudalMedioM3d(Double caudalMedioM3d) {
        this.caudalMedioM3d = caudalMedioM3d;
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

    public Double getChequeoTiempoDeRetencionH() {
        return chequeoTiempoDeRetencionH;
    }

    public void setChequeoTiempoDeRetencionH(Double chequeoTiempoDeRetencionH) {
        this.chequeoTiempoDeRetencionH = chequeoTiempoDeRetencionH;
    }

    public Long getCompania() {
        return compania;
    }

    public void setCompania(Long compania) {
        this.compania = compania;
    }

    public Double getConstante1() {
        return constante1;
    }

    public void setConstante1(Double constante1) {
        this.constante1 = constante1;
    }

    public Double getConstante2() {
        return constante2;
    }

    public void setConstante2(Double constante2) {
        this.constante2 = constante2;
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

    public Double getDiametro() {
        return diametro;
    }

    public void setDiametro(Double diametro) {
        this.diametro = diametro;
    }

    public Double getDiametroM() {
        return diametroM;
    }

    public void setDiametroM(Double diametroM) {
        this.diametroM = diametroM;
    }

    public Double getDiametroMfiltro() {
        return diametroMfiltro;
    }

    public void setDiametroMfiltro(Double diametroMfiltro) {
        this.diametroMfiltro = diametroMfiltro;
    }

    public Double getDqoAfluenteMgl() {
        return dqoAfluenteMgl;
    }

    public void setDqoAfluenteMgl(Double dqoAfluenteMgl) {
        this.dqoAfluenteMgl = dqoAfluenteMgl;
    }

    public Double getDqoEfluenteMgl() {
        return dqoEfluenteMgl;
    }

    public void setDqoEfluenteMgl(Double dqoEfluenteMgl) {
        this.dqoEfluenteMgl = dqoEfluenteMgl;
    }

    public Double getEficienciaDeRemocionDqo5() {
        return eficienciaDeRemocionDqo5;
    }

    public void setEficienciaDeRemocionDqo5(Double eficienciaDeRemocionDqo5) {
        this.eficienciaDeRemocionDqo5 = eficienciaDeRemocionDqo5;
    }

    public Double getEspesorDeLosaInferiorM() {
        return espesorDeLosaInferiorM;
    }

    public void setEspesorDeLosaInferiorM(Double espesorDeLosaInferiorM) {
        this.espesorDeLosaInferiorM = espesorDeLosaInferiorM;
    }

    public Double getEspesorDeLosaSuperiorM() {
        return espesorDeLosaSuperiorM;
    }

    public void setEspesorDeLosaSuperiorM(Double espesorDeLosaSuperiorM) {
        this.espesorDeLosaSuperiorM = espesorDeLosaSuperiorM;
    }

    public Double getEspesorDeMurosM() {
        return espesorDeMurosM;
    }

    public void setEspesorDeMurosM(Double espesorDeMurosM) {
        this.espesorDeMurosM = espesorDeMurosM;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Double getFalsoFondo() {
        return falsoFondo;
    }

    public void setFalsoFondo(Double falsoFondo) {
        this.falsoFondo = falsoFondo;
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

    public Double getLargo() {
        return largo;
    }

    public void setLargo(Double largo) {
        this.largo = largo;
    }

    public Double getNumeroDeUnidades() {
        return numeroDeUnidades;
    }

    public void setNumeroDeUnidades(Double numeroDeUnidades) {
        this.numeroDeUnidades = numeroDeUnidades;
    }

    public Double getNumeroDeUnidades2() {
        return numeroDeUnidades2;
    }

    public void setNumeroDeUnidades2(Double numeroDeUnidades2) {
        this.numeroDeUnidades2 = numeroDeUnidades2;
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

    public Double getPorosidadDelLecho() {
        return porosidadDelLecho;
    }

    public void setPorosidadDelLecho(Double porosidadDelLecho) {
        this.porosidadDelLecho = porosidadDelLecho;
    }

    public Double getRelacionLargoAncho() {
        return relacionLargoAncho;
    }

    public void setRelacionLargoAncho(Double relacionLargoAncho) {
        this.relacionLargoAncho = relacionLargoAncho;
    }

    public Double getSeccionCircular() {
        return seccionCircular;
    }

    public void setSeccionCircular(Double seccionCircular) {
        this.seccionCircular = seccionCircular;
    }

    public Double getSeccionRectangular() {
        return seccionRectangular;
    }

    public void setSeccionRectangular(Double seccionRectangular) {
        this.seccionRectangular = seccionRectangular;
    }

    public Double getSobrenadante() {
        return sobrenadante;
    }

    public void setSobrenadante(Double sobrenadante) {
        this.sobrenadante = sobrenadante;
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

    public Double getTiempoDeRetencionH() {
        return tiempoDeRetencionH;
    }

    public void setTiempoDeRetencionH(Double tiempoDeRetencionH) {
        this.tiempoDeRetencionH = tiempoDeRetencionH;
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

    public Double getUsruAlturaTotalM() {
        return usruAlturaTotalM;
    }

    public void setUsruAlturaTotalM(Double usruAlturaTotalM) {
        this.usruAlturaTotalM = usruAlturaTotalM;
    }

    public Double getUsruAlturaUtilM() {
        return usruAlturaUtilM;
    }

    public void setUsruAlturaUtilM(Double usruAlturaUtilM) {
        this.usruAlturaUtilM = usruAlturaUtilM;
    }

    public Double getUsruDistanciaALinderosM() {
        return usruDistanciaALinderosM;
    }

    public void setUsruDistanciaALinderosM(Double usruDistanciaALinderosM) {
        this.usruDistanciaALinderosM = usruDistanciaALinderosM;
    }

    public Double getUsruEspesorDeLosaM() {
        return usruEspesorDeLosaM;
    }

    public void setUsruEspesorDeLosaM(Double usruEspesorDeLosaM) {
        this.usruEspesorDeLosaM = usruEspesorDeLosaM;
    }

    public Double getUsruEspesorDeMurosM() {
        return usruEspesorDeMurosM;
    }

    public void setUsruEspesorDeMurosM(Double usruEspesorDeMurosM) {
        this.usruEspesorDeMurosM = usruEspesorDeMurosM;
    }

    public Double getUsruL1M() {
        return usruL1M;
    }

    public void setUsruL1M(Double usruL1M) {
        this.usruL1M = usruL1M;
    }

    public Double getUsruProfundidadDeExcavacionM() {
        return usruProfundidadDeExcavacionM;
    }

    public void setUsruProfundidadDeExcavacionM(
        Double usruProfundidadDeExcavacionM) {
        this.usruProfundidadDeExcavacionM = usruProfundidadDeExcavacionM;
    }

    public Long getUsuarioDigitacion() {
        return usuarioDigitacion;
    }

    public void setUsuarioDigitacion(Long usuarioDigitacion) {
        this.usuarioDigitacion = usuarioDigitacion;
    }

    public Double getVolumenDeMaterialRequerido() {
        return volumenDeMaterialRequerido;
    }

    public void setVolumenDeMaterialRequerido(Double volumenDeMaterialRequerido) {
        this.volumenDeMaterialRequerido = volumenDeMaterialRequerido;
    }

    public Double getVolumenDeVaciosDeCadaFiltroM3() {
        return volumenDeVaciosDeCadaFiltroM3;
    }

    public void setVolumenDeVaciosDeCadaFiltroM3(
        Double volumenDeVaciosDeCadaFiltroM3) {
        this.volumenDeVaciosDeCadaFiltroM3 = volumenDeVaciosDeCadaFiltroM3;
    }

    public Double getVolumenRequeridoDeMedioFiltranteM3() {
        return volumenRequeridoDeMedioFiltranteM3;
    }

    public void setVolumenRequeridoDeMedioFiltranteM3(
        Double volumenRequeridoDeMedioFiltranteM3) {
        this.volumenRequeridoDeMedioFiltranteM3 = volumenRequeridoDeMedioFiltranteM3;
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
