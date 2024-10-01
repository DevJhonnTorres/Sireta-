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
public class AlternativaStaDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(AlternativaStaDTO.class);
    private Long alternativaStaId;
    private Double anioBase;
    private Double anioProyeccion;
    private Double apdcColiformesFecalesPercapitaUfchabdia;
    private Double apdcDbo5PercapitaKghabdia;
    private Double apdcDqoPercapitaKghabdia;
    private Double apdcEcoliPercapitaUfchabdia;
    private Double apdcHuevosHelmintosPercapitaHuevosl;
    private Double apdcNitrogenoTotalPercapitaKghabdia;
    private Double apdcSstPercapitaKghabdia;
    private Double apdcSulfatosPercapitaKghabdia;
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
    private Double cddAreaComercial;
    private Double cddAreaIndustrial;
    private Double cddAreaInfiltracionHas;
    private Double cddAreaInstitucionales;
    private Double cddCaudalDeAguasResidualesComerciales;
    private Double cddCaudalDeAguasResidualesDomesticas;
    private Double cddCaudalDeAguasResidualesIndustriales;
    private Double cddCaudalDeAguasResidualesInstitucionales;
    private Double cddCaudalDeInfiltracionLs;
    private Double cddCaudalTotalDeAguasResiduales;
    private Double cddCoberturaDeAlcantarillado;
    private Double cddDotacionNeta;
    private Double cddFactorDeRetorno;
    private Double cddFactorProduccionDeAguasResidualesComerciales;
    private Double cddFactorProduccionDeAguasResidualesIndustriales;
    private Double cddFactorProduccionDeAguasResidualesInstitucionales;
    private Double cddInfiltracionLshas;
    private Double cddQmedioLs;
    private String codigo;
    private String primariosecun;
    private String tipotecnologia2;
    private Double coeficienteDeInfiltracion;
    private Double coeficienteDeInfiltracionProy;
    private Double coeficonDeRetorno;
    private Double coeficonDeRetornoProy;
    private Long compania;
    private Double costoInversionAlcantarillado;
    private Double costoInversionPtar;
    private Double costoOM;
    private Double costoOm;
    private Double dbo;
    private Double dboProy;
    private Double ddAniocenso;
    private Double ddCenso2018;
    private String ddMunicipio;
    private Double ddNumeroDeHabitantesPorVivienda;
    private Double ddNumeroDeUsuarios;
    private Double ddPeriodoDeDisenio;
    private String ddPlanta;
    private Double ddPoblacionActual;
    private Double ddPoblacionEsperada;
    private Double ddTasaGeometrica;
    private Double ddcCaudalDeCadaReactor;
    private Double ddcCaudalDeDiseniols;
    private Double ddcCaudalMaximols;
    private Double ddcCaudalMediols;
    private Double ddcDboMgl;
    private Double ddcDqoMgl;
    private Double ddcNumeroDeUnidades;
    private Double ddcSstMgl;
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
    private String tieneSubAlternativas;
    private String tipoTecnologia;
    private Double totalCostoInversion;
    private Long usuarioCreacion;
    private Long usuarioModificacion;

    
    private Double fmd;
    private Double fmdCalcu;
    private Double fmh;
    private Double fmhCalcu;
    private Double fmm;
    private Double fmmCalcu;
    private Double caudalMaximoDiario;
    private Double caudalMaximoHorario;
    private Double caudalMaximoMensual;
    
    
    private String color;
    
    public String getPrimariosecun() {
		return primariosecun;
	}

	public void setPrimariosecun(String primariosecun) {
		this.primariosecun = primariosecun;
	}

	public String getTipotecnologia2() {
		return tipotecnologia2;
	}

	public void setTipotecnologia2(String tipotecnologia2) {
		this.tipotecnologia2 = tipotecnologia2;
	}

	public Long getAlternativaStaId() {
        return alternativaStaId;
    }

    public void setAlternativaStaId(Long alternativaStaId) {
        this.alternativaStaId = alternativaStaId;
    }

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

    public Double getCddAreaComercial() {
        return cddAreaComercial;
    }

    public void setCddAreaComercial(Double cddAreaComercial) {
        this.cddAreaComercial = cddAreaComercial;
    }

    public Double getCddAreaIndustrial() {
        return cddAreaIndustrial;
    }

    public void setCddAreaIndustrial(Double cddAreaIndustrial) {
        this.cddAreaIndustrial = cddAreaIndustrial;
    }

    public Double getCddAreaInfiltracionHas() {
        return cddAreaInfiltracionHas;
    }

    public void setCddAreaInfiltracionHas(Double cddAreaInfiltracionHas) {
        this.cddAreaInfiltracionHas = cddAreaInfiltracionHas;
    }

    public Double getCddAreaInstitucionales() {
        return cddAreaInstitucionales;
    }

    public void setCddAreaInstitucionales(Double cddAreaInstitucionales) {
        this.cddAreaInstitucionales = cddAreaInstitucionales;
    }

    public Double getCddCaudalDeAguasResidualesComerciales() {
        return cddCaudalDeAguasResidualesComerciales;
    }

    public void setCddCaudalDeAguasResidualesComerciales(
        Double cddCaudalDeAguasResidualesComerciales) {
        this.cddCaudalDeAguasResidualesComerciales = cddCaudalDeAguasResidualesComerciales;
    }

    public Double getCddCaudalDeAguasResidualesDomesticas() {
        return cddCaudalDeAguasResidualesDomesticas;
    }

    public void setCddCaudalDeAguasResidualesDomesticas(
        Double cddCaudalDeAguasResidualesDomesticas) {
        this.cddCaudalDeAguasResidualesDomesticas = cddCaudalDeAguasResidualesDomesticas;
    }

    public Double getCddCaudalDeAguasResidualesIndustriales() {
        return cddCaudalDeAguasResidualesIndustriales;
    }

    public void setCddCaudalDeAguasResidualesIndustriales(
        Double cddCaudalDeAguasResidualesIndustriales) {
        this.cddCaudalDeAguasResidualesIndustriales = cddCaudalDeAguasResidualesIndustriales;
    }

    public Double getCddCaudalDeAguasResidualesInstitucionales() {
        return cddCaudalDeAguasResidualesInstitucionales;
    }

    public void setCddCaudalDeAguasResidualesInstitucionales(
        Double cddCaudalDeAguasResidualesInstitucionales) {
        this.cddCaudalDeAguasResidualesInstitucionales = cddCaudalDeAguasResidualesInstitucionales;
    }

    public Double getCddCaudalDeInfiltracionLs() {
        return cddCaudalDeInfiltracionLs;
    }

    public void setCddCaudalDeInfiltracionLs(Double cddCaudalDeInfiltracionLs) {
        this.cddCaudalDeInfiltracionLs = cddCaudalDeInfiltracionLs;
    }

    public Double getCddCaudalTotalDeAguasResiduales() {
        return cddCaudalTotalDeAguasResiduales;
    }

    public void setCddCaudalTotalDeAguasResiduales(
        Double cddCaudalTotalDeAguasResiduales) {
        this.cddCaudalTotalDeAguasResiduales = cddCaudalTotalDeAguasResiduales;
    }

    public Double getCddCoberturaDeAlcantarillado() {
        return cddCoberturaDeAlcantarillado;
    }

    public void setCddCoberturaDeAlcantarillado(
        Double cddCoberturaDeAlcantarillado) {
        this.cddCoberturaDeAlcantarillado = cddCoberturaDeAlcantarillado;
    }

    public Double getCddDotacionNeta() {
        return cddDotacionNeta;
    }

    public void setCddDotacionNeta(Double cddDotacionNeta) {
        this.cddDotacionNeta = cddDotacionNeta;
    }

    public Double getCddFactorDeRetorno() {
        return cddFactorDeRetorno;
    }

    public void setCddFactorDeRetorno(Double cddFactorDeRetorno) {
        this.cddFactorDeRetorno = cddFactorDeRetorno;
    }

    public Double getCddFactorProduccionDeAguasResidualesComerciales() {
        return cddFactorProduccionDeAguasResidualesComerciales;
    }

    public void setCddFactorProduccionDeAguasResidualesComerciales(
        Double cddFactorProduccionDeAguasResidualesComerciales) {
        this.cddFactorProduccionDeAguasResidualesComerciales = cddFactorProduccionDeAguasResidualesComerciales;
    }

    public Double getCddFactorProduccionDeAguasResidualesIndustriales() {
        return cddFactorProduccionDeAguasResidualesIndustriales;
    }

    public void setCddFactorProduccionDeAguasResidualesIndustriales(
        Double cddFactorProduccionDeAguasResidualesIndustriales) {
        this.cddFactorProduccionDeAguasResidualesIndustriales = cddFactorProduccionDeAguasResidualesIndustriales;
    }

    public Double getCddFactorProduccionDeAguasResidualesInstitucionales() {
        return cddFactorProduccionDeAguasResidualesInstitucionales;
    }

    public void setCddFactorProduccionDeAguasResidualesInstitucionales(
        Double cddFactorProduccionDeAguasResidualesInstitucionales) {
        this.cddFactorProduccionDeAguasResidualesInstitucionales = cddFactorProduccionDeAguasResidualesInstitucionales;
    }

    public Double getCddInfiltracionLshas() {
        return cddInfiltracionLshas;
    }

    public void setCddInfiltracionLshas(Double cddInfiltracionLshas) {
        this.cddInfiltracionLshas = cddInfiltracionLshas;
    }

    public Double getCddQmedioLs() {
        return cddQmedioLs;
    }

    public void setCddQmedioLs(Double cddQmedioLs) {
        this.cddQmedioLs = cddQmedioLs;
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

    public Long getCompania() {
        return compania;
    }

    public void setCompania(Long compania) {
        this.compania = compania;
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

    public Double getDdAniocenso() {
        return ddAniocenso;
    }

    public void setDdAniocenso(Double ddAniocenso) {
        this.ddAniocenso = ddAniocenso;
    }

    public Double getDdCenso2018() {
        return ddCenso2018;
    }

    public void setDdCenso2018(Double ddCenso2018) {
        this.ddCenso2018 = ddCenso2018;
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

    public String getTieneSubAlternativas() {
        return tieneSubAlternativas;
    }

    public void setTieneSubAlternativas(String tieneSubAlternativas) {
        this.tieneSubAlternativas = tieneSubAlternativas;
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

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	
	
	
}
