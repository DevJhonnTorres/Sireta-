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
public class TecnologiaTratamientoAguaUasbcircuDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaUasbcircuDTO.class);
    private Long alternativastaid;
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
    private Double uasbDboEfluenteMgL;
    private Double uasbDqoEfluenteMgL;
    private Double uasbRemocionDboporcen;
    private Double uasbRemocionDqoporcen;
    private Double uasbSstEfluenteMgL;
    private Double uasbapccColiformesFecalesPercapita;
    private Double uasbapccDbo5PercapitaKgHab;
    private Double uasbapccDqoPercapitaKgHab;
    private Double uasbapccEColiPercapitaUfcHab;
    private Double uasbapccHuevosDeHelmintosPercapita;
    private Double uasbapccNitrogenoTotalPercapitaKg;
    private Double uasbapccSstPercapitaKgHab;
    private Double uasbapccSulfatosPercapitaKgHab;
    private Double uasbccdDbo5AfluenteKgDia;
    private Double uasbccdDqoAfluenteKgDia;
    private Double uasbccdSstAfluenteKgDia;
    private Double uasbccdTaTemperaturaAmbienteOc;
    private Double uasbccdTitemperaturaAfluenteOc;
    private Double uasbcdaColiformesFecalesUfc100Ml;
    private Double uasbcdaDboMgl;
    private Double uasbcdaDqoMgl;
    private Double uasbcdaEColiUfc100Ml;
    private Double uasbcdaHuevosDeHelmintosHuevosLitro;
    private Double uasbcdaNitogenoTotalMgl;
    private Double uasbcdaSstMgl;
    private Double uasbcdaSulfatosMgl;
    private Double uasbcirAlturaDeExcavacionM;
    private Double uasbcirAlturaTotalM;
    private Double uasbcirAlturaUtilM;
    private Double uasbcirDiametroInteriorM;
    private Double uasbcirEspesorDeLosaM;
    private Double uasbcirEspesorDeMurosM;
    private Double uasbcirL1M;
    private Double uasbdatosCaudalDeCadaReactorLs;
    private Double uasbdatosCaudalDeDisenioLs;
    private Double uasbdatosCaudalMaximoLs;
    private Double uasbdatosCaudalMedioLs;
    private Double uasbdatosDboMgL;
    private Double uasbdatosDqoMgL;
    private Double uasbdatosNumeroDeUnidades;
    private Double uasbdatosSstMgL;
    private Double uasbdimenAlturaM;
    private Double uasbdimenAnchoM;
    private Double uasbdimenAreaM2;
    private Double uasbdimenCargaOrganicaKgdqo;
    private Double uasbdimenDiametroM;
    private Double uasbdimenLargoM;
    private Double uasbdimenRelacionLb;
    private Double uasbdimenTiempoRetencionH;
    private Double uasbdimenVelocidadMh;
    private Double uasbdimenVolumenM3;
    private Double usruAlturaTotalM;
    private Double usruAlturaUtilM;
    private Double usruDistanciaALinderosM;
    private Double usruEspesorDeLosaM;
    private Double usruEspesorDeMurosM;
    private Double usruL1M;
    private Double usruProfundidadDeExcavacionM;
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

    public Double getUasbDboEfluenteMgL() {
        return uasbDboEfluenteMgL;
    }

    public void setUasbDboEfluenteMgL(Double uasbDboEfluenteMgL) {
        this.uasbDboEfluenteMgL = uasbDboEfluenteMgL;
    }

    public Double getUasbDqoEfluenteMgL() {
        return uasbDqoEfluenteMgL;
    }

    public void setUasbDqoEfluenteMgL(Double uasbDqoEfluenteMgL) {
        this.uasbDqoEfluenteMgL = uasbDqoEfluenteMgL;
    }

    public Double getUasbRemocionDboporcen() {
        return uasbRemocionDboporcen;
    }

    public void setUasbRemocionDboporcen(Double uasbRemocionDboporcen) {
        this.uasbRemocionDboporcen = uasbRemocionDboporcen;
    }

    public Double getUasbRemocionDqoporcen() {
        return uasbRemocionDqoporcen;
    }

    public void setUasbRemocionDqoporcen(Double uasbRemocionDqoporcen) {
        this.uasbRemocionDqoporcen = uasbRemocionDqoporcen;
    }

    public Double getUasbSstEfluenteMgL() {
        return uasbSstEfluenteMgL;
    }

    public void setUasbSstEfluenteMgL(Double uasbSstEfluenteMgL) {
        this.uasbSstEfluenteMgL = uasbSstEfluenteMgL;
    }

    public Double getUasbapccColiformesFecalesPercapita() {
        return uasbapccColiformesFecalesPercapita;
    }

    public void setUasbapccColiformesFecalesPercapita(
        Double uasbapccColiformesFecalesPercapita) {
        this.uasbapccColiformesFecalesPercapita = uasbapccColiformesFecalesPercapita;
    }

    public Double getUasbapccDbo5PercapitaKgHab() {
        return uasbapccDbo5PercapitaKgHab;
    }

    public void setUasbapccDbo5PercapitaKgHab(Double uasbapccDbo5PercapitaKgHab) {
        this.uasbapccDbo5PercapitaKgHab = uasbapccDbo5PercapitaKgHab;
    }

    public Double getUasbapccDqoPercapitaKgHab() {
        return uasbapccDqoPercapitaKgHab;
    }

    public void setUasbapccDqoPercapitaKgHab(Double uasbapccDqoPercapitaKgHab) {
        this.uasbapccDqoPercapitaKgHab = uasbapccDqoPercapitaKgHab;
    }

    public Double getUasbapccEColiPercapitaUfcHab() {
        return uasbapccEColiPercapitaUfcHab;
    }

    public void setUasbapccEColiPercapitaUfcHab(
        Double uasbapccEColiPercapitaUfcHab) {
        this.uasbapccEColiPercapitaUfcHab = uasbapccEColiPercapitaUfcHab;
    }

    public Double getUasbapccHuevosDeHelmintosPercapita() {
        return uasbapccHuevosDeHelmintosPercapita;
    }

    public void setUasbapccHuevosDeHelmintosPercapita(
        Double uasbapccHuevosDeHelmintosPercapita) {
        this.uasbapccHuevosDeHelmintosPercapita = uasbapccHuevosDeHelmintosPercapita;
    }

    public Double getUasbapccNitrogenoTotalPercapitaKg() {
        return uasbapccNitrogenoTotalPercapitaKg;
    }

    public void setUasbapccNitrogenoTotalPercapitaKg(
        Double uasbapccNitrogenoTotalPercapitaKg) {
        this.uasbapccNitrogenoTotalPercapitaKg = uasbapccNitrogenoTotalPercapitaKg;
    }

    public Double getUasbapccSstPercapitaKgHab() {
        return uasbapccSstPercapitaKgHab;
    }

    public void setUasbapccSstPercapitaKgHab(Double uasbapccSstPercapitaKgHab) {
        this.uasbapccSstPercapitaKgHab = uasbapccSstPercapitaKgHab;
    }

    public Double getUasbapccSulfatosPercapitaKgHab() {
        return uasbapccSulfatosPercapitaKgHab;
    }

    public void setUasbapccSulfatosPercapitaKgHab(
        Double uasbapccSulfatosPercapitaKgHab) {
        this.uasbapccSulfatosPercapitaKgHab = uasbapccSulfatosPercapitaKgHab;
    }

    public Double getUasbccdDbo5AfluenteKgDia() {
        return uasbccdDbo5AfluenteKgDia;
    }

    public void setUasbccdDbo5AfluenteKgDia(Double uasbccdDbo5AfluenteKgDia) {
        this.uasbccdDbo5AfluenteKgDia = uasbccdDbo5AfluenteKgDia;
    }

    public Double getUasbccdDqoAfluenteKgDia() {
        return uasbccdDqoAfluenteKgDia;
    }

    public void setUasbccdDqoAfluenteKgDia(Double uasbccdDqoAfluenteKgDia) {
        this.uasbccdDqoAfluenteKgDia = uasbccdDqoAfluenteKgDia;
    }

    public Double getUasbccdSstAfluenteKgDia() {
        return uasbccdSstAfluenteKgDia;
    }

    public void setUasbccdSstAfluenteKgDia(Double uasbccdSstAfluenteKgDia) {
        this.uasbccdSstAfluenteKgDia = uasbccdSstAfluenteKgDia;
    }

    public Double getUasbccdTaTemperaturaAmbienteOc() {
        return uasbccdTaTemperaturaAmbienteOc;
    }

    public void setUasbccdTaTemperaturaAmbienteOc(
        Double uasbccdTaTemperaturaAmbienteOc) {
        this.uasbccdTaTemperaturaAmbienteOc = uasbccdTaTemperaturaAmbienteOc;
    }

    public Double getUasbccdTitemperaturaAfluenteOc() {
        return uasbccdTitemperaturaAfluenteOc;
    }

    public void setUasbccdTitemperaturaAfluenteOc(
        Double uasbccdTitemperaturaAfluenteOc) {
        this.uasbccdTitemperaturaAfluenteOc = uasbccdTitemperaturaAfluenteOc;
    }

    public Double getUasbcdaColiformesFecalesUfc100Ml() {
        return uasbcdaColiformesFecalesUfc100Ml;
    }

    public void setUasbcdaColiformesFecalesUfc100Ml(
        Double uasbcdaColiformesFecalesUfc100Ml) {
        this.uasbcdaColiformesFecalesUfc100Ml = uasbcdaColiformesFecalesUfc100Ml;
    }

    public Double getUasbcdaDboMgl() {
        return uasbcdaDboMgl;
    }

    public void setUasbcdaDboMgl(Double uasbcdaDboMgl) {
        this.uasbcdaDboMgl = uasbcdaDboMgl;
    }

    public Double getUasbcdaDqoMgl() {
        return uasbcdaDqoMgl;
    }

    public void setUasbcdaDqoMgl(Double uasbcdaDqoMgl) {
        this.uasbcdaDqoMgl = uasbcdaDqoMgl;
    }

    public Double getUasbcdaEColiUfc100Ml() {
        return uasbcdaEColiUfc100Ml;
    }

    public void setUasbcdaEColiUfc100Ml(Double uasbcdaEColiUfc100Ml) {
        this.uasbcdaEColiUfc100Ml = uasbcdaEColiUfc100Ml;
    }

    public Double getUasbcdaHuevosDeHelmintosHuevosLitro() {
        return uasbcdaHuevosDeHelmintosHuevosLitro;
    }

    public void setUasbcdaHuevosDeHelmintosHuevosLitro(
        Double uasbcdaHuevosDeHelmintosHuevosLitro) {
        this.uasbcdaHuevosDeHelmintosHuevosLitro = uasbcdaHuevosDeHelmintosHuevosLitro;
    }

    public Double getUasbcdaNitogenoTotalMgl() {
        return uasbcdaNitogenoTotalMgl;
    }

    public void setUasbcdaNitogenoTotalMgl(Double uasbcdaNitogenoTotalMgl) {
        this.uasbcdaNitogenoTotalMgl = uasbcdaNitogenoTotalMgl;
    }

    public Double getUasbcdaSstMgl() {
        return uasbcdaSstMgl;
    }

    public void setUasbcdaSstMgl(Double uasbcdaSstMgl) {
        this.uasbcdaSstMgl = uasbcdaSstMgl;
    }

    public Double getUasbcdaSulfatosMgl() {
        return uasbcdaSulfatosMgl;
    }

    public void setUasbcdaSulfatosMgl(Double uasbcdaSulfatosMgl) {
        this.uasbcdaSulfatosMgl = uasbcdaSulfatosMgl;
    }

    public Double getUasbcirAlturaDeExcavacionM() {
        return uasbcirAlturaDeExcavacionM;
    }

    public void setUasbcirAlturaDeExcavacionM(Double uasbcirAlturaDeExcavacionM) {
        this.uasbcirAlturaDeExcavacionM = uasbcirAlturaDeExcavacionM;
    }

    public Double getUasbcirAlturaTotalM() {
        return uasbcirAlturaTotalM;
    }

    public void setUasbcirAlturaTotalM(Double uasbcirAlturaTotalM) {
        this.uasbcirAlturaTotalM = uasbcirAlturaTotalM;
    }

    public Double getUasbcirAlturaUtilM() {
        return uasbcirAlturaUtilM;
    }

    public void setUasbcirAlturaUtilM(Double uasbcirAlturaUtilM) {
        this.uasbcirAlturaUtilM = uasbcirAlturaUtilM;
    }

    public Double getUasbcirDiametroInteriorM() {
        return uasbcirDiametroInteriorM;
    }

    public void setUasbcirDiametroInteriorM(Double uasbcirDiametroInteriorM) {
        this.uasbcirDiametroInteriorM = uasbcirDiametroInteriorM;
    }

    public Double getUasbcirEspesorDeLosaM() {
        return uasbcirEspesorDeLosaM;
    }

    public void setUasbcirEspesorDeLosaM(Double uasbcirEspesorDeLosaM) {
        this.uasbcirEspesorDeLosaM = uasbcirEspesorDeLosaM;
    }

    public Double getUasbcirEspesorDeMurosM() {
        return uasbcirEspesorDeMurosM;
    }

    public void setUasbcirEspesorDeMurosM(Double uasbcirEspesorDeMurosM) {
        this.uasbcirEspesorDeMurosM = uasbcirEspesorDeMurosM;
    }

    public Double getUasbcirL1M() {
        return uasbcirL1M;
    }

    public void setUasbcirL1M(Double uasbcirL1M) {
        this.uasbcirL1M = uasbcirL1M;
    }

    public Double getUasbdatosCaudalDeCadaReactorLs() {
        return uasbdatosCaudalDeCadaReactorLs;
    }

    public void setUasbdatosCaudalDeCadaReactorLs(
        Double uasbdatosCaudalDeCadaReactorLs) {
        this.uasbdatosCaudalDeCadaReactorLs = uasbdatosCaudalDeCadaReactorLs;
    }

    public Double getUasbdatosCaudalDeDisenioLs() {
        return uasbdatosCaudalDeDisenioLs;
    }

    public void setUasbdatosCaudalDeDisenioLs(Double uasbdatosCaudalDeDisenioLs) {
        this.uasbdatosCaudalDeDisenioLs = uasbdatosCaudalDeDisenioLs;
    }

    public Double getUasbdatosCaudalMaximoLs() {
        return uasbdatosCaudalMaximoLs;
    }

    public void setUasbdatosCaudalMaximoLs(Double uasbdatosCaudalMaximoLs) {
        this.uasbdatosCaudalMaximoLs = uasbdatosCaudalMaximoLs;
    }

    public Double getUasbdatosCaudalMedioLs() {
        return uasbdatosCaudalMedioLs;
    }

    public void setUasbdatosCaudalMedioLs(Double uasbdatosCaudalMedioLs) {
        this.uasbdatosCaudalMedioLs = uasbdatosCaudalMedioLs;
    }

    public Double getUasbdatosDboMgL() {
        return uasbdatosDboMgL;
    }

    public void setUasbdatosDboMgL(Double uasbdatosDboMgL) {
        this.uasbdatosDboMgL = uasbdatosDboMgL;
    }

    public Double getUasbdatosDqoMgL() {
        return uasbdatosDqoMgL;
    }

    public void setUasbdatosDqoMgL(Double uasbdatosDqoMgL) {
        this.uasbdatosDqoMgL = uasbdatosDqoMgL;
    }

    public Double getUasbdatosNumeroDeUnidades() {
        return uasbdatosNumeroDeUnidades;
    }

    public void setUasbdatosNumeroDeUnidades(Double uasbdatosNumeroDeUnidades) {
        this.uasbdatosNumeroDeUnidades = uasbdatosNumeroDeUnidades;
    }

    public Double getUasbdatosSstMgL() {
        return uasbdatosSstMgL;
    }

    public void setUasbdatosSstMgL(Double uasbdatosSstMgL) {
        this.uasbdatosSstMgL = uasbdatosSstMgL;
    }

    public Double getUasbdimenAlturaM() {
        return uasbdimenAlturaM;
    }

    public void setUasbdimenAlturaM(Double uasbdimenAlturaM) {
        this.uasbdimenAlturaM = uasbdimenAlturaM;
    }

    public Double getUasbdimenAnchoM() {
        return uasbdimenAnchoM;
    }

    public void setUasbdimenAnchoM(Double uasbdimenAnchoM) {
        this.uasbdimenAnchoM = uasbdimenAnchoM;
    }

    public Double getUasbdimenAreaM2() {
        return uasbdimenAreaM2;
    }

    public void setUasbdimenAreaM2(Double uasbdimenAreaM2) {
        this.uasbdimenAreaM2 = uasbdimenAreaM2;
    }

    public Double getUasbdimenCargaOrganicaKgdqo() {
        return uasbdimenCargaOrganicaKgdqo;
    }

    public void setUasbdimenCargaOrganicaKgdqo(
        Double uasbdimenCargaOrganicaKgdqo) {
        this.uasbdimenCargaOrganicaKgdqo = uasbdimenCargaOrganicaKgdqo;
    }

    public Double getUasbdimenDiametroM() {
        return uasbdimenDiametroM;
    }

    public void setUasbdimenDiametroM(Double uasbdimenDiametroM) {
        this.uasbdimenDiametroM = uasbdimenDiametroM;
    }

    public Double getUasbdimenLargoM() {
        return uasbdimenLargoM;
    }

    public void setUasbdimenLargoM(Double uasbdimenLargoM) {
        this.uasbdimenLargoM = uasbdimenLargoM;
    }

    public Double getUasbdimenRelacionLb() {
        return uasbdimenRelacionLb;
    }

    public void setUasbdimenRelacionLb(Double uasbdimenRelacionLb) {
        this.uasbdimenRelacionLb = uasbdimenRelacionLb;
    }

    public Double getUasbdimenTiempoRetencionH() {
        return uasbdimenTiempoRetencionH;
    }

    public void setUasbdimenTiempoRetencionH(Double uasbdimenTiempoRetencionH) {
        this.uasbdimenTiempoRetencionH = uasbdimenTiempoRetencionH;
    }

    public Double getUasbdimenVelocidadMh() {
        return uasbdimenVelocidadMh;
    }

    public void setUasbdimenVelocidadMh(Double uasbdimenVelocidadMh) {
        this.uasbdimenVelocidadMh = uasbdimenVelocidadMh;
    }

    public Double getUasbdimenVolumenM3() {
        return uasbdimenVolumenM3;
    }

    public void setUasbdimenVolumenM3(Double uasbdimenVolumenM3) {
        this.uasbdimenVolumenM3 = uasbdimenVolumenM3;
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

	public Long getAlternativastaid() {
		return alternativastaid;
	}

	public void setAlternativastaid(Long alternativastaid) {
		this.alternativastaid = alternativastaid;
	}
    
    
}
