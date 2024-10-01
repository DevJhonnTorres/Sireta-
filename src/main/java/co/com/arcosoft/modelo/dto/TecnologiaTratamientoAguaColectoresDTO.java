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
public class TecnologiaTratamientoAguaColectoresDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaColectoresDTO.class);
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
    private Double lcolectoresAlturaDeExcesoEntibado;
    private Double lcolectoresAnchoDeLaExcavacion;
    private Double lcolectoresCaidaEnCamara;
    private Double lcolectoresCaidaPorPendiente;
    private Double lcolectoresCaidaTotal;
    private Double lcolectoresCaidasEnCamaras;
    private Double lcolectoresCamaras1525;
    private Double lcolectoresCamaras2535;
    private Double lcolectoresCamarasDe3540;
    private Double lcolectoresCamrasDeMayor45;
    private Double lcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar;
    private Double lcolectoresDiametroCalculado;
    private Double lcolectoresDiametroComercialSeleccionado;
    private Double lcolectoresDiametroExterno;
    private Double lcolectoresDiasDeBombeoDeAgua;
    private Double lcolectoresDistDelPfinalDeRecoleccionASitioDePlanta;
    private Double lcolectoresEntibados;
    private Double lcolectoresFranjaTuberia;
    private Double lcolectoresLongitudDeEntibado;
    private Double lcolectoresNAsumido;
    private Double lcolectoresNumeroDeCamarasEstimado;
    private Double lcolectoresPorcDeLongitudDeExcavacionAMaquina;
    private Double lcolectoresPorcDeLongitudDeExcavacionBajoAgua;
    private Double lcolectoresPorcDeLongitudDeExcavacionEnSeco;
    private Double lcolectoresPorcDeLongitudDeExcavacionManual;
    private Double lcolectoresProfundidadDeLlegada;
    private Double lcolectoresProfundidadInicialColectorFinal;
    private Double lcolectoresQTuboLleno;
    private Double lcolectoresRelacionQQ;
    private Double lcolectoresRelacionYDAdoptada;
    private Double lcolectoresSAsumidaPendienteDeLaTuberia;
    private Double lcolectoresSeccionesDeCamaras;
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

    public Double getLcolectoresAlturaDeExcesoEntibado() {
        return lcolectoresAlturaDeExcesoEntibado;
    }

    public void setLcolectoresAlturaDeExcesoEntibado(
        Double lcolectoresAlturaDeExcesoEntibado) {
        this.lcolectoresAlturaDeExcesoEntibado = lcolectoresAlturaDeExcesoEntibado;
    }

    public Double getLcolectoresAnchoDeLaExcavacion() {
        return lcolectoresAnchoDeLaExcavacion;
    }

    public void setLcolectoresAnchoDeLaExcavacion(
        Double lcolectoresAnchoDeLaExcavacion) {
        this.lcolectoresAnchoDeLaExcavacion = lcolectoresAnchoDeLaExcavacion;
    }

    public Double getLcolectoresCaidaEnCamara() {
        return lcolectoresCaidaEnCamara;
    }

    public void setLcolectoresCaidaEnCamara(Double lcolectoresCaidaEnCamara) {
        this.lcolectoresCaidaEnCamara = lcolectoresCaidaEnCamara;
    }

    public Double getLcolectoresCaidaPorPendiente() {
        return lcolectoresCaidaPorPendiente;
    }

    public void setLcolectoresCaidaPorPendiente(
        Double lcolectoresCaidaPorPendiente) {
        this.lcolectoresCaidaPorPendiente = lcolectoresCaidaPorPendiente;
    }

    public Double getLcolectoresCaidaTotal() {
        return lcolectoresCaidaTotal;
    }

    public void setLcolectoresCaidaTotal(Double lcolectoresCaidaTotal) {
        this.lcolectoresCaidaTotal = lcolectoresCaidaTotal;
    }

    public Double getLcolectoresCaidasEnCamaras() {
        return lcolectoresCaidasEnCamaras;
    }

    public void setLcolectoresCaidasEnCamaras(Double lcolectoresCaidasEnCamaras) {
        this.lcolectoresCaidasEnCamaras = lcolectoresCaidasEnCamaras;
    }

    public Double getLcolectoresCamaras1525() {
        return lcolectoresCamaras1525;
    }

    public void setLcolectoresCamaras1525(Double lcolectoresCamaras1525) {
        this.lcolectoresCamaras1525 = lcolectoresCamaras1525;
    }

    public Double getLcolectoresCamaras2535() {
        return lcolectoresCamaras2535;
    }

    public void setLcolectoresCamaras2535(Double lcolectoresCamaras2535) {
        this.lcolectoresCamaras2535 = lcolectoresCamaras2535;
    }

    public Double getLcolectoresCamarasDe3540() {
        return lcolectoresCamarasDe3540;
    }

    public void setLcolectoresCamarasDe3540(Double lcolectoresCamarasDe3540) {
        this.lcolectoresCamarasDe3540 = lcolectoresCamarasDe3540;
    }

    public Double getLcolectoresCamrasDeMayor45() {
        return lcolectoresCamrasDeMayor45;
    }

    public void setLcolectoresCamrasDeMayor45(Double lcolectoresCamrasDeMayor45) {
        this.lcolectoresCamrasDeMayor45 = lcolectoresCamrasDeMayor45;
    }

    public Double getLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar() {
        return lcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar;
    }

    public void setLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar(
        Double lcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar) {
        this.lcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar = lcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar;
    }

    public Double getLcolectoresDiametroCalculado() {
        return lcolectoresDiametroCalculado;
    }

    public void setLcolectoresDiametroCalculado(
        Double lcolectoresDiametroCalculado) {
        this.lcolectoresDiametroCalculado = lcolectoresDiametroCalculado;
    }

    public Double getLcolectoresDiametroComercialSeleccionado() {
        return lcolectoresDiametroComercialSeleccionado;
    }

    public void setLcolectoresDiametroComercialSeleccionado(
        Double lcolectoresDiametroComercialSeleccionado) {
        this.lcolectoresDiametroComercialSeleccionado = lcolectoresDiametroComercialSeleccionado;
    }

    public Double getLcolectoresDiametroExterno() {
        return lcolectoresDiametroExterno;
    }

    public void setLcolectoresDiametroExterno(Double lcolectoresDiametroExterno) {
        this.lcolectoresDiametroExterno = lcolectoresDiametroExterno;
    }

    public Double getLcolectoresDiasDeBombeoDeAgua() {
        return lcolectoresDiasDeBombeoDeAgua;
    }

    public void setLcolectoresDiasDeBombeoDeAgua(
        Double lcolectoresDiasDeBombeoDeAgua) {
        this.lcolectoresDiasDeBombeoDeAgua = lcolectoresDiasDeBombeoDeAgua;
    }

    public Double getLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta() {
        return lcolectoresDistDelPfinalDeRecoleccionASitioDePlanta;
    }

    public void setLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta(
        Double lcolectoresDistDelPfinalDeRecoleccionASitioDePlanta) {
        this.lcolectoresDistDelPfinalDeRecoleccionASitioDePlanta = lcolectoresDistDelPfinalDeRecoleccionASitioDePlanta;
    }

    public Double getLcolectoresEntibados() {
        return lcolectoresEntibados;
    }

    public void setLcolectoresEntibados(Double lcolectoresEntibados) {
        this.lcolectoresEntibados = lcolectoresEntibados;
    }

    public Double getLcolectoresFranjaTuberia() {
        return lcolectoresFranjaTuberia;
    }

    public void setLcolectoresFranjaTuberia(Double lcolectoresFranjaTuberia) {
        this.lcolectoresFranjaTuberia = lcolectoresFranjaTuberia;
    }

    public Double getLcolectoresLongitudDeEntibado() {
        return lcolectoresLongitudDeEntibado;
    }

    public void setLcolectoresLongitudDeEntibado(
        Double lcolectoresLongitudDeEntibado) {
        this.lcolectoresLongitudDeEntibado = lcolectoresLongitudDeEntibado;
    }

    public Double getLcolectoresNAsumido() {
        return lcolectoresNAsumido;
    }

    public void setLcolectoresNAsumido(Double lcolectoresNAsumido) {
        this.lcolectoresNAsumido = lcolectoresNAsumido;
    }

    public Double getLcolectoresNumeroDeCamarasEstimado() {
        return lcolectoresNumeroDeCamarasEstimado;
    }

    public void setLcolectoresNumeroDeCamarasEstimado(
        Double lcolectoresNumeroDeCamarasEstimado) {
        this.lcolectoresNumeroDeCamarasEstimado = lcolectoresNumeroDeCamarasEstimado;
    }

    public Double getLcolectoresPorcDeLongitudDeExcavacionAMaquina() {
        return lcolectoresPorcDeLongitudDeExcavacionAMaquina;
    }

    public void setLcolectoresPorcDeLongitudDeExcavacionAMaquina(
        Double lcolectoresPorcDeLongitudDeExcavacionAMaquina) {
        this.lcolectoresPorcDeLongitudDeExcavacionAMaquina = lcolectoresPorcDeLongitudDeExcavacionAMaquina;
    }

    public Double getLcolectoresPorcDeLongitudDeExcavacionBajoAgua() {
        return lcolectoresPorcDeLongitudDeExcavacionBajoAgua;
    }

    public void setLcolectoresPorcDeLongitudDeExcavacionBajoAgua(
        Double lcolectoresPorcDeLongitudDeExcavacionBajoAgua) {
        this.lcolectoresPorcDeLongitudDeExcavacionBajoAgua = lcolectoresPorcDeLongitudDeExcavacionBajoAgua;
    }

    public Double getLcolectoresPorcDeLongitudDeExcavacionEnSeco() {
        return lcolectoresPorcDeLongitudDeExcavacionEnSeco;
    }

    public void setLcolectoresPorcDeLongitudDeExcavacionEnSeco(
        Double lcolectoresPorcDeLongitudDeExcavacionEnSeco) {
        this.lcolectoresPorcDeLongitudDeExcavacionEnSeco = lcolectoresPorcDeLongitudDeExcavacionEnSeco;
    }

    public Double getLcolectoresPorcDeLongitudDeExcavacionManual() {
        return lcolectoresPorcDeLongitudDeExcavacionManual;
    }

    public void setLcolectoresPorcDeLongitudDeExcavacionManual(
        Double lcolectoresPorcDeLongitudDeExcavacionManual) {
        this.lcolectoresPorcDeLongitudDeExcavacionManual = lcolectoresPorcDeLongitudDeExcavacionManual;
    }

    public Double getLcolectoresProfundidadDeLlegada() {
        return lcolectoresProfundidadDeLlegada;
    }

    public void setLcolectoresProfundidadDeLlegada(
        Double lcolectoresProfundidadDeLlegada) {
        this.lcolectoresProfundidadDeLlegada = lcolectoresProfundidadDeLlegada;
    }

    public Double getLcolectoresProfundidadInicialColectorFinal() {
        return lcolectoresProfundidadInicialColectorFinal;
    }

    public void setLcolectoresProfundidadInicialColectorFinal(
        Double lcolectoresProfundidadInicialColectorFinal) {
        this.lcolectoresProfundidadInicialColectorFinal = lcolectoresProfundidadInicialColectorFinal;
    }

    public Double getLcolectoresQTuboLleno() {
        return lcolectoresQTuboLleno;
    }

    public void setLcolectoresQTuboLleno(Double lcolectoresQTuboLleno) {
        this.lcolectoresQTuboLleno = lcolectoresQTuboLleno;
    }

    public Double getLcolectoresRelacionQQ() {
        return lcolectoresRelacionQQ;
    }

    public void setLcolectoresRelacionQQ(Double lcolectoresRelacionQQ) {
        this.lcolectoresRelacionQQ = lcolectoresRelacionQQ;
    }

    public Double getLcolectoresRelacionYDAdoptada() {
        return lcolectoresRelacionYDAdoptada;
    }

    public void setLcolectoresRelacionYDAdoptada(
        Double lcolectoresRelacionYDAdoptada) {
        this.lcolectoresRelacionYDAdoptada = lcolectoresRelacionYDAdoptada;
    }

    public Double getLcolectoresSAsumidaPendienteDeLaTuberia() {
        return lcolectoresSAsumidaPendienteDeLaTuberia;
    }

    public void setLcolectoresSAsumidaPendienteDeLaTuberia(
        Double lcolectoresSAsumidaPendienteDeLaTuberia) {
        this.lcolectoresSAsumidaPendienteDeLaTuberia = lcolectoresSAsumidaPendienteDeLaTuberia;
    }

    public Double getLcolectoresSeccionesDeCamaras() {
        return lcolectoresSeccionesDeCamaras;
    }

    public void setLcolectoresSeccionesDeCamaras(
        Double lcolectoresSeccionesDeCamaras) {
        this.lcolectoresSeccionesDeCamaras = lcolectoresSeccionesDeCamaras;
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
}
