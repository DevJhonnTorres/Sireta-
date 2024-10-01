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
public class TecnologiaTratamientoAguaDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaDTO.class);
    private Long alternativastaid;
    private Double apdcColiformesFecalesPercapitaUfchabdia;
    private Double apdcDbo5PercapitaKghabdia;
    private Double apdcDqoPercapitaKghabdia;
    private Double apdcEcoliPercapitaUfchabdia;
    private Double apdcHuevosHelmintosPercapitaHuevosl;
    private Double apdcNitrogenoTotalPercapitaKghabdia;
    private Double apdcSstPercapitaKghabdia;
    private Double apdcSulfatosPercapitaKghabdia;
    private Double arVariable1;
    private Double arVariable10;
    private Double arVariable2;
    private Double arVariable3;
    private Double arVariable4;
    private Double arVariable5;
    private Double arVariable6;
    private Double arVariable7;
    private Double arVariable8;
    private Double arVariable9;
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
    private Double cdeColiformesFecalesEfluenteUfc100ml;
    private Double cdeDboEfluentemgl;
    private Double cdeDqoEfluenteMgl;
    private Double cdeHuevosDeHelmintosl;
    private Double cdeSstEfluenteMgl;
    private Double ckgColiformesFecalesEfluenteUfc100ml;
    private Double ckgDboEfluenteKgd;
    private Double ckgDqoEfluenteKgd;
    private Double ckgHuevosDeHelmintosdia;
    private Double ckgSstEfluenteKgd;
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
    private Double deVariable1;
    private Double deVariable10;
    private Double deVariable2;
    private Double deVariable3;
    private Double deVariable4;
    private Double deVariable5;
    private Double deVariable6;
    private Double deVariable7;
    private Double deVariable8;
    private Double deVariable9;
    private Double dzmAlturam;
    private Double dzmAnchom;
    private Double dzmAreaM2;
    private Double dzmCargaOrganicaKgDbom3;
    private Double dzmDiametrobm;
    private Double dzmLargom;
    private Double dzmRelacionlb;
    private Double dzmTiempoDeRetencionTotalenLaathoras;
    private Double dzmTiempoRetencionh;
    private Double dzmVelocidadmh;
    private Double dzmVolumenm3;
    private Double dzsAnchoSuperiorm;
    private Double dzsLargoTotalAsumidom;
    private Double dzsLargoTotalConAnchoCalculadom3;
    private Double dzsProfundidadZonaDeSedimentacionm;
    private Double dzsRelacionlbArriba;
    private Double dzsTalud;
    private Double dzsTiempoDeRetencionhoras;
    private Double dzsVolumenRequeridom3;
    private Double dzsVolumenTotalCalculadom3;
    private Double dzsVolumenTotalConAnchoCalculadom3;
    private String estado;
    private Date fechaCreacion;
    private Date fechaModificacion;
    private Double fmd;
    private Double fmdCalcu;
    private Double fmh;
    private Double fmhCalcu;
    private Double fmm;
    private Double fmmCalcu;
    private Double rmKt;
    private Double rmRemocionColiformesFecalesporcen;
    private Double rmRemocionCqoporcen;
    private Double rmRemocionDboporcen;
    private Double rmRemocionHuevosh;
    private Double rmRemocionSst;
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
    private Double tsrVariable1;
    private Double tsrVariable2;
    private Double tsrVariable3;
    private Double tsrVariable4;
    private Double usruAlturaTotalM;
    private Double usruAlturaUtilM;
    private Double usruDistanciaALinderosM;
    private Double usruEspesorDeLosaM;
    private Double usruEspesorDeMurosM;
    private Double usruL1M;
    private Double usruProfundidadDeExcavacionM;
    private Long usuarioDigitacion;
    private Double vlteVariable1;
    private Double vlteVariable2;
    private Double vlteVariable3;
    private Double zaeVariable1;
    private Double zaldVariable1;
    private Double zaldVariable2;
    private Double zdVariable1;
    private Double zdVariable2;
    private Double zsVariable1;
    private Double zsVariable2;
    private Double subtotalOM;
    
    
   

	public Double getSubtotalOM() {
		return subtotalOM;
	}

	public void setSubtotalOM(Double subtotalOM) {
		this.subtotalOM = subtotalOM;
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

    public Double getArVariable1() {
        return arVariable1;
    }

    public void setArVariable1(Double arVariable1) {
        this.arVariable1 = arVariable1;
    }

    public Double getArVariable10() {
        return arVariable10;
    }

    public void setArVariable10(Double arVariable10) {
        this.arVariable10 = arVariable10;
    }

    public Double getArVariable2() {
        return arVariable2;
    }

    public void setArVariable2(Double arVariable2) {
        this.arVariable2 = arVariable2;
    }

    public Double getArVariable3() {
        return arVariable3;
    }

    public void setArVariable3(Double arVariable3) {
        this.arVariable3 = arVariable3;
    }

    public Double getArVariable4() {
        return arVariable4;
    }

    public void setArVariable4(Double arVariable4) {
        this.arVariable4 = arVariable4;
    }

    public Double getArVariable5() {
        return arVariable5;
    }

    public void setArVariable5(Double arVariable5) {
        this.arVariable5 = arVariable5;
    }

    public Double getArVariable6() {
        return arVariable6;
    }

    public void setArVariable6(Double arVariable6) {
        this.arVariable6 = arVariable6;
    }

    public Double getArVariable7() {
        return arVariable7;
    }

    public void setArVariable7(Double arVariable7) {
        this.arVariable7 = arVariable7;
    }

    public Double getArVariable8() {
        return arVariable8;
    }

    public void setArVariable8(Double arVariable8) {
        this.arVariable8 = arVariable8;
    }

    public Double getArVariable9() {
        return arVariable9;
    }

    public void setArVariable9(Double arVariable9) {
        this.arVariable9 = arVariable9;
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

    public Double getCdeColiformesFecalesEfluenteUfc100ml() {
        return cdeColiformesFecalesEfluenteUfc100ml;
    }

    public void setCdeColiformesFecalesEfluenteUfc100ml(
        Double cdeColiformesFecalesEfluenteUfc100ml) {
        this.cdeColiformesFecalesEfluenteUfc100ml = cdeColiformesFecalesEfluenteUfc100ml;
    }

    public Double getCdeDboEfluentemgl() {
        return cdeDboEfluentemgl;
    }

    public void setCdeDboEfluentemgl(Double cdeDboEfluentemgl) {
        this.cdeDboEfluentemgl = cdeDboEfluentemgl;
    }

    public Double getCdeDqoEfluenteMgl() {
        return cdeDqoEfluenteMgl;
    }

    public void setCdeDqoEfluenteMgl(Double cdeDqoEfluenteMgl) {
        this.cdeDqoEfluenteMgl = cdeDqoEfluenteMgl;
    }

    public Double getCdeHuevosDeHelmintosl() {
        return cdeHuevosDeHelmintosl;
    }

    public void setCdeHuevosDeHelmintosl(Double cdeHuevosDeHelmintosl) {
        this.cdeHuevosDeHelmintosl = cdeHuevosDeHelmintosl;
    }

    public Double getCdeSstEfluenteMgl() {
        return cdeSstEfluenteMgl;
    }

    public void setCdeSstEfluenteMgl(Double cdeSstEfluenteMgl) {
        this.cdeSstEfluenteMgl = cdeSstEfluenteMgl;
    }

    public Double getCkgColiformesFecalesEfluenteUfc100ml() {
        return ckgColiformesFecalesEfluenteUfc100ml;
    }

    public void setCkgColiformesFecalesEfluenteUfc100ml(
        Double ckgColiformesFecalesEfluenteUfc100ml) {
        this.ckgColiformesFecalesEfluenteUfc100ml = ckgColiformesFecalesEfluenteUfc100ml;
    }

    public Double getCkgDboEfluenteKgd() {
        return ckgDboEfluenteKgd;
    }

    public void setCkgDboEfluenteKgd(Double ckgDboEfluenteKgd) {
        this.ckgDboEfluenteKgd = ckgDboEfluenteKgd;
    }

    public Double getCkgDqoEfluenteKgd() {
        return ckgDqoEfluenteKgd;
    }

    public void setCkgDqoEfluenteKgd(Double ckgDqoEfluenteKgd) {
        this.ckgDqoEfluenteKgd = ckgDqoEfluenteKgd;
    }

    public Double getCkgHuevosDeHelmintosdia() {
        return ckgHuevosDeHelmintosdia;
    }

    public void setCkgHuevosDeHelmintosdia(Double ckgHuevosDeHelmintosdia) {
        this.ckgHuevosDeHelmintosdia = ckgHuevosDeHelmintosdia;
    }

    public Double getCkgSstEfluenteKgd() {
        return ckgSstEfluenteKgd;
    }

    public void setCkgSstEfluenteKgd(Double ckgSstEfluenteKgd) {
        this.ckgSstEfluenteKgd = ckgSstEfluenteKgd;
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

    public Double getDeVariable1() {
        return deVariable1;
    }

    public void setDeVariable1(Double deVariable1) {
        this.deVariable1 = deVariable1;
    }

    public Double getDeVariable10() {
        return deVariable10;
    }

    public void setDeVariable10(Double deVariable10) {
        this.deVariable10 = deVariable10;
    }

    public Double getDeVariable2() {
        return deVariable2;
    }

    public void setDeVariable2(Double deVariable2) {
        this.deVariable2 = deVariable2;
    }

    public Double getDeVariable3() {
        return deVariable3;
    }

    public void setDeVariable3(Double deVariable3) {
        this.deVariable3 = deVariable3;
    }

    public Double getDeVariable4() {
        return deVariable4;
    }

    public void setDeVariable4(Double deVariable4) {
        this.deVariable4 = deVariable4;
    }

    public Double getDeVariable5() {
        return deVariable5;
    }

    public void setDeVariable5(Double deVariable5) {
        this.deVariable5 = deVariable5;
    }

    public Double getDeVariable6() {
        return deVariable6;
    }

    public void setDeVariable6(Double deVariable6) {
        this.deVariable6 = deVariable6;
    }

    public Double getDeVariable7() {
        return deVariable7;
    }

    public void setDeVariable7(Double deVariable7) {
        this.deVariable7 = deVariable7;
    }

    public Double getDeVariable8() {
        return deVariable8;
    }

    public void setDeVariable8(Double deVariable8) {
        this.deVariable8 = deVariable8;
    }

    public Double getDeVariable9() {
        return deVariable9;
    }

    public void setDeVariable9(Double deVariable9) {
        this.deVariable9 = deVariable9;
    }

    public Double getDzmAlturam() {
        return dzmAlturam;
    }

    public void setDzmAlturam(Double dzmAlturam) {
        this.dzmAlturam = dzmAlturam;
    }

    public Double getDzmAnchom() {
        return dzmAnchom;
    }

    public void setDzmAnchom(Double dzmAnchom) {
        this.dzmAnchom = dzmAnchom;
    }

    public Double getDzmAreaM2() {
        return dzmAreaM2;
    }

    public void setDzmAreaM2(Double dzmAreaM2) {
        this.dzmAreaM2 = dzmAreaM2;
    }

    public Double getDzmCargaOrganicaKgDbom3() {
        return dzmCargaOrganicaKgDbom3;
    }

    public void setDzmCargaOrganicaKgDbom3(Double dzmCargaOrganicaKgDbom3) {
        this.dzmCargaOrganicaKgDbom3 = dzmCargaOrganicaKgDbom3;
    }

    public Double getDzmDiametrobm() {
        return dzmDiametrobm;
    }

    public void setDzmDiametrobm(Double dzmDiametrobm) {
        this.dzmDiametrobm = dzmDiametrobm;
    }

    public Double getDzmLargom() {
        return dzmLargom;
    }

    public void setDzmLargom(Double dzmLargom) {
        this.dzmLargom = dzmLargom;
    }

    public Double getDzmRelacionlb() {
        return dzmRelacionlb;
    }

    public void setDzmRelacionlb(Double dzmRelacionlb) {
        this.dzmRelacionlb = dzmRelacionlb;
    }

    public Double getDzmTiempoDeRetencionTotalenLaathoras() {
        return dzmTiempoDeRetencionTotalenLaathoras;
    }

    public void setDzmTiempoDeRetencionTotalenLaathoras(
        Double dzmTiempoDeRetencionTotalenLaathoras) {
        this.dzmTiempoDeRetencionTotalenLaathoras = dzmTiempoDeRetencionTotalenLaathoras;
    }

    public Double getDzmTiempoRetencionh() {
        return dzmTiempoRetencionh;
    }

    public void setDzmTiempoRetencionh(Double dzmTiempoRetencionh) {
        this.dzmTiempoRetencionh = dzmTiempoRetencionh;
    }

    public Double getDzmVelocidadmh() {
        return dzmVelocidadmh;
    }

    public void setDzmVelocidadmh(Double dzmVelocidadmh) {
        this.dzmVelocidadmh = dzmVelocidadmh;
    }

    public Double getDzmVolumenm3() {
        return dzmVolumenm3;
    }

    public void setDzmVolumenm3(Double dzmVolumenm3) {
        this.dzmVolumenm3 = dzmVolumenm3;
    }

    public Double getDzsAnchoSuperiorm() {
        return dzsAnchoSuperiorm;
    }

    public void setDzsAnchoSuperiorm(Double dzsAnchoSuperiorm) {
        this.dzsAnchoSuperiorm = dzsAnchoSuperiorm;
    }

    public Double getDzsLargoTotalAsumidom() {
        return dzsLargoTotalAsumidom;
    }

    public void setDzsLargoTotalAsumidom(Double dzsLargoTotalAsumidom) {
        this.dzsLargoTotalAsumidom = dzsLargoTotalAsumidom;
    }

    public Double getDzsLargoTotalConAnchoCalculadom3() {
        return dzsLargoTotalConAnchoCalculadom3;
    }

    public void setDzsLargoTotalConAnchoCalculadom3(
        Double dzsLargoTotalConAnchoCalculadom3) {
        this.dzsLargoTotalConAnchoCalculadom3 = dzsLargoTotalConAnchoCalculadom3;
    }

    public Double getDzsProfundidadZonaDeSedimentacionm() {
        return dzsProfundidadZonaDeSedimentacionm;
    }

    public void setDzsProfundidadZonaDeSedimentacionm(
        Double dzsProfundidadZonaDeSedimentacionm) {
        this.dzsProfundidadZonaDeSedimentacionm = dzsProfundidadZonaDeSedimentacionm;
    }

    public Double getDzsRelacionlbArriba() {
        return dzsRelacionlbArriba;
    }

    public void setDzsRelacionlbArriba(Double dzsRelacionlbArriba) {
        this.dzsRelacionlbArriba = dzsRelacionlbArriba;
    }

    public Double getDzsTalud() {
        return dzsTalud;
    }

    public void setDzsTalud(Double dzsTalud) {
        this.dzsTalud = dzsTalud;
    }

    public Double getDzsTiempoDeRetencionhoras() {
        return dzsTiempoDeRetencionhoras;
    }

    public void setDzsTiempoDeRetencionhoras(Double dzsTiempoDeRetencionhoras) {
        this.dzsTiempoDeRetencionhoras = dzsTiempoDeRetencionhoras;
    }

    public Double getDzsVolumenRequeridom3() {
        return dzsVolumenRequeridom3;
    }

    public void setDzsVolumenRequeridom3(Double dzsVolumenRequeridom3) {
        this.dzsVolumenRequeridom3 = dzsVolumenRequeridom3;
    }

    public Double getDzsVolumenTotalCalculadom3() {
        return dzsVolumenTotalCalculadom3;
    }

    public void setDzsVolumenTotalCalculadom3(Double dzsVolumenTotalCalculadom3) {
        this.dzsVolumenTotalCalculadom3 = dzsVolumenTotalCalculadom3;
    }

    public Double getDzsVolumenTotalConAnchoCalculadom3() {
        return dzsVolumenTotalConAnchoCalculadom3;
    }

    public void setDzsVolumenTotalConAnchoCalculadom3(
        Double dzsVolumenTotalConAnchoCalculadom3) {
        this.dzsVolumenTotalConAnchoCalculadom3 = dzsVolumenTotalConAnchoCalculadom3;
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

    public Double getRmKt() {
        return rmKt;
    }

    public void setRmKt(Double rmKt) {
        this.rmKt = rmKt;
    }

    public Double getRmRemocionColiformesFecalesporcen() {
        return rmRemocionColiformesFecalesporcen;
    }

    public void setRmRemocionColiformesFecalesporcen(
        Double rmRemocionColiformesFecalesporcen) {
        this.rmRemocionColiformesFecalesporcen = rmRemocionColiformesFecalesporcen;
    }

    public Double getRmRemocionCqoporcen() {
        return rmRemocionCqoporcen;
    }

    public void setRmRemocionCqoporcen(Double rmRemocionCqoporcen) {
        this.rmRemocionCqoporcen = rmRemocionCqoporcen;
    }

    public Double getRmRemocionDboporcen() {
        return rmRemocionDboporcen;
    }

    public void setRmRemocionDboporcen(Double rmRemocionDboporcen) {
        this.rmRemocionDboporcen = rmRemocionDboporcen;
    }

    public Double getRmRemocionHuevosh() {
        return rmRemocionHuevosh;
    }

    public void setRmRemocionHuevosh(Double rmRemocionHuevosh) {
        this.rmRemocionHuevosh = rmRemocionHuevosh;
    }

    public Double getRmRemocionSst() {
        return rmRemocionSst;
    }

    public void setRmRemocionSst(Double rmRemocionSst) {
        this.rmRemocionSst = rmRemocionSst;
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

    public Double getTsrVariable1() {
        return tsrVariable1;
    }

    public void setTsrVariable1(Double tsrVariable1) {
        this.tsrVariable1 = tsrVariable1;
    }

    public Double getTsrVariable2() {
        return tsrVariable2;
    }

    public void setTsrVariable2(Double tsrVariable2) {
        this.tsrVariable2 = tsrVariable2;
    }

    public Double getTsrVariable3() {
        return tsrVariable3;
    }

    public void setTsrVariable3(Double tsrVariable3) {
        this.tsrVariable3 = tsrVariable3;
    }

    public Double getTsrVariable4() {
        return tsrVariable4;
    }

    public void setTsrVariable4(Double tsrVariable4) {
        this.tsrVariable4 = tsrVariable4;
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

    public Double getVlteVariable1() {
        return vlteVariable1;
    }

    public void setVlteVariable1(Double vlteVariable1) {
        this.vlteVariable1 = vlteVariable1;
    }

    public Double getVlteVariable2() {
        return vlteVariable2;
    }

    public void setVlteVariable2(Double vlteVariable2) {
        this.vlteVariable2 = vlteVariable2;
    }

    public Double getVlteVariable3() {
        return vlteVariable3;
    }

    public void setVlteVariable3(Double vlteVariable3) {
        this.vlteVariable3 = vlteVariable3;
    }

    public Double getZaeVariable1() {
        return zaeVariable1;
    }

    public void setZaeVariable1(Double zaeVariable1) {
        this.zaeVariable1 = zaeVariable1;
    }

    public Double getZaldVariable1() {
        return zaldVariable1;
    }

    public void setZaldVariable1(Double zaldVariable1) {
        this.zaldVariable1 = zaldVariable1;
    }

    public Double getZaldVariable2() {
        return zaldVariable2;
    }

    public void setZaldVariable2(Double zaldVariable2) {
        this.zaldVariable2 = zaldVariable2;
    }

    public Double getZdVariable1() {
        return zdVariable1;
    }

    public void setZdVariable1(Double zdVariable1) {
        this.zdVariable1 = zdVariable1;
    }

    public Double getZdVariable2() {
        return zdVariable2;
    }

    public void setZdVariable2(Double zdVariable2) {
        this.zdVariable2 = zdVariable2;
    }

    public Double getZsVariable1() {
        return zsVariable1;
    }

    public void setZsVariable1(Double zsVariable1) {
        this.zsVariable1 = zsVariable1;
    }

    public Double getZsVariable2() {
        return zsVariable2;
    }

    public void setZsVariable2(Double zsVariable2) {
        this.zsVariable2 = zsVariable2;
    }

	public Long getAlternativastaid() {
		return alternativastaid;
	}

	public void setAlternativastaid(Long alternativastaid) {
		this.alternativastaid = alternativastaid;
	}
    
    
}
