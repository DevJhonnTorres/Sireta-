package co.com.arcosoft. modelo.dto;
import java.util.Date;
import java.io.Serializable;
import java.sql.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


/**
* 
* @author Zathura Code Generator http://code.google.com/p/zathura/
* www.zathuracode.org
* 
*/
public class TecnologiaTratamientoAguaHumedalartificialDTO implements Serializable {

private static final long serialVersionUID = 1L;

private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaHumedalartificialDTO.class);

		private Double fmd;
		private Double fmdCalcu;
		private Double fmh;
		private Double fmhCalcu;
		private Double fmm;
		private Double fmmCalcu;
		private Double caudalMaximoDiario;
	    private Double caudalMaximoHorario;
	    private Double caudalMaximoMensual;
	
		private  Long alternativaStaId;	
		private  Double apdcColiformesFecalesPercapitaUfchabdia;	
		private  Double apdcDbo5PercapitaKghabdia;	
		private  Double apdcDqoPercapitaKghabdia;	
		private  Double apdcEcoliPercapitaUfchabdia;	
		private  Double apdcHuevosHelmintosPercapitaHuevosl;	
		private  Double apdcNitrogenoTotalPercapitaKghabdia;	
		private  Double apdcSstPercapitaKghabdia;	
		private  Double apdcSulfatosPercapitaKghabdia;	
		private  Double ccddDbo5AfluenteKgdia;	
		private  Double ccddDqoAfluenteKgdia;	
		private  Double ccddSstAfluenteKgdia;	
		private  Double ccddTaTemperaturaAmbienteoc;	
		private  Double ccddTitemperaturaAfluenteoc;	
		private  Double cdaColiformesFecalesUfc100ml;	
		private  Double cdaDbomgl;	
		private  Double cdaDqomlg;	
		private  Double cdaEcoliUfc100Ml;	
		private  Double cdaHuevosDeHelmintosHuevoslitro;	
		private  Double cdaNitrogenoTotalmgl;	
		private  Double cdaPh;	
		private  Double cdaSstmgl;	
		private  Double cdaSulfatosmgl;	
		private  Double cdaTemperatura;	
		private  Long compania;	
		private  Double ddAniocenso;	
		private  Double ddAreaComercial;	
		private  Double ddAreaIndustrial;	
		private  Double ddAreaInfiltracionHas;	
		private  Double ddAreaInstitucionales;	
		private  Double ddCaudalDeAguasResidualesComerciales;	
		private  Double ddCaudalDeAguasResidualesDomesticas;	
		private  Double ddCaudalDeAguasResidualesIndustriales;	
		private  Double ddCaudalDeAguasResidualesInstitucionales;	
		private  Double ddCaudalDeInfiltracionLs;	
		private  Double ddCaudalTotalDeAguasResiduales;	
		private  Double ddCenso2018;	
		private  Double ddCoberturaDeAlcantarillado;	
		private  Double ddDotacionNeta;	
		private  Double ddFactorDeRetorno;	
		private  Double ddFactorProduccionDeAguasResidualesComerciales;	
		private  Double ddFactorProduccionDeAguasResidualesIndustriales;	
		private  Double ddFactorProduccionDeAguasResidualesInstitucionales;	
		private  Double ddInfiltracionLshas;	
		private  String ddMunicipio;	
		private  Double ddNumeroDeHabitantesPorVivienda;	
		private  Double ddNumeroDeUsuarios;	
		private  Double ddPeriodoDeDisenio;	
		private  String ddPlanta;	
		private  Double ddPoblacionActual;	
		private  Double ddPoblacionEsperada;	
		private  Double ddQmedioLs;	
		private  Double ddTasaGeometrica;	
		private  Double ddcCaudalDeCadaReactor;	
		private  Double ddcCaudalDeDiseniols;	
		private  Double ddcCaudalMaximols;	
		private  Double ddcCaudalMediols;	
		private  Double ddcDboMgl;	
		private  Double ddcDqoMgl;	
		private  Double ddcNumeroDeUnidades;	
		private  Double ddcSstMgl;	
		private  String estado;	
		private  Date fechaCreacion;	
		private  Date fechaModificacion;	
		private  Double huarticalculosanchoM;	
		private  Double huarticalculosareaSuperficialM2;	
		private  Double huarticalculosareaTranversalM2;	
		private  Double huarticalculosconstanteCorregidaParaTemperaturaColifesD1ve;	
		private  Double huarticalculosconstanteCorregidaParaTemperaturaColiformesD1;	
		private  Double huarticalculosconstanteCorregidaParaTemperaturaDboD1;	
		private  Double huarticridisealturaDelMedioM;	
		private  Double huarticridisecargaHidraulicaCmd;	
		private  Double huarticridisecaudalM3d;	
		private  Double huarticridisedboAfluenteMgl;	
		private  Double huarticridisedboEfluenteEsperadoMgl;	
		private  Double huarticulos;	
		private  Double huarticuloscargaHidraulicaCmd;	
		private  Double huarticuloscargaHidraulicaCmd2;	
		private  Double huarticulosconstanteCorregidaParaTemperaturaND1;	
		private  Double huarticulosconstantePara20gcND1;	
		private  Double huarticulosdboEfluenteGm3;	
		private  Double huarticuloslargoM;	
		private  Double huarticulosnitrogenoAmoniacalEfluenteMgl;	
		private  Double huarticulosnoColiformesFecales100MlEfluente;	
		private  Double huarticulosnoColiformesFecales100MlEfluente2;	
		private  Double huarticulosporcentajeOcupadoPorLasRaicesEnElLecho;	
		private  Double huarticulosrelacionLargoancho;	
		private  Double huarticulosremocionColiformesFecalesPorcen;	
		private  Double huarticulosremocionColiformesFecalesPorcen2;	
		private  Double huarticulosremocionDbo5Porcen;	
		private  Double huarticulosremocionNPorcen;	
		private  Double huarticulosremocionSstPorcen;	
		private  Double huarticulosremocionSstPorcen2;	
		private  Double huarticulosstEfluenteMgl;	
		private  Double huarticulosstEfluenteMgl2;	
		private  Double huarticulostiempoDeRetencionHidraulicoD;	
		private  Double huarticulostiempoDeRetencionHidraulicoD2;	
		private  Double huartidatosentraalturaDelMedioM;	
		private  Double huartidatosentraconductividadHidraulicaDelLechoM3m2d;	
		private  Double huartidatosentraconstantePara20gcDboD1;	
		private  Double huartidatosentralargoDeLaRaizM;	
		private  Double huartidatosentrapendiente;	
		private  Double huartidatosentraporosidadDelMedio;	
		private  Double huartidatosentratemperaturaGc;	
		private  String huartidatosentratipoDeLecho;	
		private  Double porcenAdministracion;	
		private  Double porcenImprevistos;	
		private  Double porcenIvaSobreUtilidad;	
		private  Double porcenUtilidad;	
		private  Double subtotalCostoOcv;	
		private  Double subtotalCostoOcvAdministracion;	
		private  Double subtotalCostoOcvImprevistos;	
		private  Double subtotalCostoOcvIvaEquipos;	
		private  Double subtotalCostoOcvIvaSobreUtilidad;	
		private  Double subtotalCostoOcvUtilidad;	
		private  Double subtotalRecursos;	
		private  Long tecnologiaTratamientoAguaId;	
		private  String tipoTecnologia;	
		private  Double totalCostoOcvPrimerAnio;	
		private  Double totalCostoOcvPrimerProyectado;	
		private  Double usruAlturaTotalM;	
		private  Double usruAlturaUtilM;	
		private  Double usruDistanciaALinderosM;	
		private  Double usruEspesorDeLosaM;	
		private  Double usruEspesorDeMurosM;	
		private  Double usruL1M;	
		private  Double usruProfundidadDeExcavacionM;	
		private  Long usuarioDigitacion;	
		    
		
		public Long getAlternativaStaId (){
		 return alternativaStaId;
		}
		
		public void setAlternativaStaId (Long alternativaStaId ){
		this.alternativaStaId = alternativaStaId;
		}
		
		
		public Double getApdcColiformesFecalesPercapitaUfchabdia (){
		 return apdcColiformesFecalesPercapitaUfchabdia;
		}
		
		public void setApdcColiformesFecalesPercapitaUfchabdia (Double apdcColiformesFecalesPercapitaUfchabdia ){
		this.apdcColiformesFecalesPercapitaUfchabdia = apdcColiformesFecalesPercapitaUfchabdia;
		}
		
		
		public Double getApdcDbo5PercapitaKghabdia (){
		 return apdcDbo5PercapitaKghabdia;
		}
		
		public void setApdcDbo5PercapitaKghabdia (Double apdcDbo5PercapitaKghabdia ){
		this.apdcDbo5PercapitaKghabdia = apdcDbo5PercapitaKghabdia;
		}
		
		
		public Double getApdcDqoPercapitaKghabdia (){
		 return apdcDqoPercapitaKghabdia;
		}
		
		public void setApdcDqoPercapitaKghabdia (Double apdcDqoPercapitaKghabdia ){
		this.apdcDqoPercapitaKghabdia = apdcDqoPercapitaKghabdia;
		}
		
		
		public Double getApdcEcoliPercapitaUfchabdia (){
		 return apdcEcoliPercapitaUfchabdia;
		}
		
		public void setApdcEcoliPercapitaUfchabdia (Double apdcEcoliPercapitaUfchabdia ){
		this.apdcEcoliPercapitaUfchabdia = apdcEcoliPercapitaUfchabdia;
		}
		
		
		public Double getApdcHuevosHelmintosPercapitaHuevosl (){
		 return apdcHuevosHelmintosPercapitaHuevosl;
		}
		
		public void setApdcHuevosHelmintosPercapitaHuevosl (Double apdcHuevosHelmintosPercapitaHuevosl ){
		this.apdcHuevosHelmintosPercapitaHuevosl = apdcHuevosHelmintosPercapitaHuevosl;
		}
		
		
		public Double getApdcNitrogenoTotalPercapitaKghabdia (){
		 return apdcNitrogenoTotalPercapitaKghabdia;
		}
		
		public void setApdcNitrogenoTotalPercapitaKghabdia (Double apdcNitrogenoTotalPercapitaKghabdia ){
		this.apdcNitrogenoTotalPercapitaKghabdia = apdcNitrogenoTotalPercapitaKghabdia;
		}
		
		
		public Double getApdcSstPercapitaKghabdia (){
		 return apdcSstPercapitaKghabdia;
		}
		
		public void setApdcSstPercapitaKghabdia (Double apdcSstPercapitaKghabdia ){
		this.apdcSstPercapitaKghabdia = apdcSstPercapitaKghabdia;
		}
		
		
		public Double getApdcSulfatosPercapitaKghabdia (){
		 return apdcSulfatosPercapitaKghabdia;
		}
		
		public void setApdcSulfatosPercapitaKghabdia (Double apdcSulfatosPercapitaKghabdia ){
		this.apdcSulfatosPercapitaKghabdia = apdcSulfatosPercapitaKghabdia;
		}
		
		
		public Double getCcddDbo5AfluenteKgdia (){
		 return ccddDbo5AfluenteKgdia;
		}
		
		public void setCcddDbo5AfluenteKgdia (Double ccddDbo5AfluenteKgdia ){
		this.ccddDbo5AfluenteKgdia = ccddDbo5AfluenteKgdia;
		}
		
		
		public Double getCcddDqoAfluenteKgdia (){
		 return ccddDqoAfluenteKgdia;
		}
		
		public void setCcddDqoAfluenteKgdia (Double ccddDqoAfluenteKgdia ){
		this.ccddDqoAfluenteKgdia = ccddDqoAfluenteKgdia;
		}
		
		
		public Double getCcddSstAfluenteKgdia (){
		 return ccddSstAfluenteKgdia;
		}
		
		public void setCcddSstAfluenteKgdia (Double ccddSstAfluenteKgdia ){
		this.ccddSstAfluenteKgdia = ccddSstAfluenteKgdia;
		}
		
		
		public Double getCcddTaTemperaturaAmbienteoc (){
		 return ccddTaTemperaturaAmbienteoc;
		}
		
		public void setCcddTaTemperaturaAmbienteoc (Double ccddTaTemperaturaAmbienteoc ){
		this.ccddTaTemperaturaAmbienteoc = ccddTaTemperaturaAmbienteoc;
		}
		
		
		public Double getCcddTitemperaturaAfluenteoc (){
		 return ccddTitemperaturaAfluenteoc;
		}
		
		public void setCcddTitemperaturaAfluenteoc (Double ccddTitemperaturaAfluenteoc ){
		this.ccddTitemperaturaAfluenteoc = ccddTitemperaturaAfluenteoc;
		}
		
		
		public Double getCdaColiformesFecalesUfc100ml (){
		 return cdaColiformesFecalesUfc100ml;
		}
		
		public void setCdaColiformesFecalesUfc100ml (Double cdaColiformesFecalesUfc100ml ){
		this.cdaColiformesFecalesUfc100ml = cdaColiformesFecalesUfc100ml;
		}
		
		
		public Double getCdaDbomgl (){
		 return cdaDbomgl;
		}
		
		public void setCdaDbomgl (Double cdaDbomgl ){
		this.cdaDbomgl = cdaDbomgl;
		}
		
		
		public Double getCdaDqomlg (){
		 return cdaDqomlg;
		}
		
		public void setCdaDqomlg (Double cdaDqomlg ){
		this.cdaDqomlg = cdaDqomlg;
		}
		
		
		public Double getCdaEcoliUfc100Ml (){
		 return cdaEcoliUfc100Ml;
		}
		
		public void setCdaEcoliUfc100Ml (Double cdaEcoliUfc100Ml ){
		this.cdaEcoliUfc100Ml = cdaEcoliUfc100Ml;
		}
		
		
		public Double getCdaHuevosDeHelmintosHuevoslitro (){
		 return cdaHuevosDeHelmintosHuevoslitro;
		}
		
		public void setCdaHuevosDeHelmintosHuevoslitro (Double cdaHuevosDeHelmintosHuevoslitro ){
		this.cdaHuevosDeHelmintosHuevoslitro = cdaHuevosDeHelmintosHuevoslitro;
		}
		
		
		public Double getCdaNitrogenoTotalmgl (){
		 return cdaNitrogenoTotalmgl;
		}
		
		public void setCdaNitrogenoTotalmgl (Double cdaNitrogenoTotalmgl ){
		this.cdaNitrogenoTotalmgl = cdaNitrogenoTotalmgl;
		}
		
		
		public Double getCdaPh (){
		 return cdaPh;
		}
		
		public void setCdaPh (Double cdaPh ){
		this.cdaPh = cdaPh;
		}
		
		
		public Double getCdaSstmgl (){
		 return cdaSstmgl;
		}
		
		public void setCdaSstmgl (Double cdaSstmgl ){
		this.cdaSstmgl = cdaSstmgl;
		}
		
		
		public Double getCdaSulfatosmgl (){
		 return cdaSulfatosmgl;
		}
		
		public void setCdaSulfatosmgl (Double cdaSulfatosmgl ){
		this.cdaSulfatosmgl = cdaSulfatosmgl;
		}
		
		
		public Double getCdaTemperatura (){
		 return cdaTemperatura;
		}
		
		public void setCdaTemperatura (Double cdaTemperatura ){
		this.cdaTemperatura = cdaTemperatura;
		}
		
		
		public Long getCompania (){
		 return compania;
		}
		
		public void setCompania (Long compania ){
		this.compania = compania;
		}
		
		
		public Double getDdAniocenso (){
		 return ddAniocenso;
		}
		
		public void setDdAniocenso (Double ddAniocenso ){
		this.ddAniocenso = ddAniocenso;
		}
		
		
		public Double getDdAreaComercial (){
		 return ddAreaComercial;
		}
		
		public void setDdAreaComercial (Double ddAreaComercial ){
		this.ddAreaComercial = ddAreaComercial;
		}
		
		
		public Double getDdAreaIndustrial (){
		 return ddAreaIndustrial;
		}
		
		public void setDdAreaIndustrial (Double ddAreaIndustrial ){
		this.ddAreaIndustrial = ddAreaIndustrial;
		}
		
		
		public Double getDdAreaInfiltracionHas (){
		 return ddAreaInfiltracionHas;
		}
		
		public void setDdAreaInfiltracionHas (Double ddAreaInfiltracionHas ){
		this.ddAreaInfiltracionHas = ddAreaInfiltracionHas;
		}
		
		
		public Double getDdAreaInstitucionales (){
		 return ddAreaInstitucionales;
		}
		
		public void setDdAreaInstitucionales (Double ddAreaInstitucionales ){
		this.ddAreaInstitucionales = ddAreaInstitucionales;
		}
		
		
		public Double getDdCaudalDeAguasResidualesComerciales (){
		 return ddCaudalDeAguasResidualesComerciales;
		}
		
		public void setDdCaudalDeAguasResidualesComerciales (Double ddCaudalDeAguasResidualesComerciales ){
		this.ddCaudalDeAguasResidualesComerciales = ddCaudalDeAguasResidualesComerciales;
		}
		
		
		public Double getDdCaudalDeAguasResidualesDomesticas (){
		 return ddCaudalDeAguasResidualesDomesticas;
		}
		
		public void setDdCaudalDeAguasResidualesDomesticas (Double ddCaudalDeAguasResidualesDomesticas ){
		this.ddCaudalDeAguasResidualesDomesticas = ddCaudalDeAguasResidualesDomesticas;
		}
		
		
		public Double getDdCaudalDeAguasResidualesIndustriales (){
		 return ddCaudalDeAguasResidualesIndustriales;
		}
		
		public void setDdCaudalDeAguasResidualesIndustriales (Double ddCaudalDeAguasResidualesIndustriales ){
		this.ddCaudalDeAguasResidualesIndustriales = ddCaudalDeAguasResidualesIndustriales;
		}
		
		
		public Double getDdCaudalDeAguasResidualesInstitucionales (){
		 return ddCaudalDeAguasResidualesInstitucionales;
		}
		
		public void setDdCaudalDeAguasResidualesInstitucionales (Double ddCaudalDeAguasResidualesInstitucionales ){
		this.ddCaudalDeAguasResidualesInstitucionales = ddCaudalDeAguasResidualesInstitucionales;
		}
		
		
		public Double getDdCaudalDeInfiltracionLs (){
		 return ddCaudalDeInfiltracionLs;
		}
		
		public void setDdCaudalDeInfiltracionLs (Double ddCaudalDeInfiltracionLs ){
		this.ddCaudalDeInfiltracionLs = ddCaudalDeInfiltracionLs;
		}
		
		
		public Double getDdCaudalTotalDeAguasResiduales (){
		 return ddCaudalTotalDeAguasResiduales;
		}
		
		public void setDdCaudalTotalDeAguasResiduales (Double ddCaudalTotalDeAguasResiduales ){
		this.ddCaudalTotalDeAguasResiduales = ddCaudalTotalDeAguasResiduales;
		}
		
		
		public Double getDdCenso2018 (){
		 return ddCenso2018;
		}
		
		public void setDdCenso2018 (Double ddCenso2018 ){
		this.ddCenso2018 = ddCenso2018;
		}
		
		
		public Double getDdCoberturaDeAlcantarillado (){
		 return ddCoberturaDeAlcantarillado;
		}
		
		public void setDdCoberturaDeAlcantarillado (Double ddCoberturaDeAlcantarillado ){
		this.ddCoberturaDeAlcantarillado = ddCoberturaDeAlcantarillado;
		}
		
		
		public Double getDdDotacionNeta (){
		 return ddDotacionNeta;
		}
		
		public void setDdDotacionNeta (Double ddDotacionNeta ){
		this.ddDotacionNeta = ddDotacionNeta;
		}
		
		
		public Double getDdFactorDeRetorno (){
		 return ddFactorDeRetorno;
		}
		
		public void setDdFactorDeRetorno (Double ddFactorDeRetorno ){
		this.ddFactorDeRetorno = ddFactorDeRetorno;
		}
		
		
		public Double getDdFactorProduccionDeAguasResidualesComerciales (){
		 return ddFactorProduccionDeAguasResidualesComerciales;
		}
		
		public void setDdFactorProduccionDeAguasResidualesComerciales (Double ddFactorProduccionDeAguasResidualesComerciales ){
		this.ddFactorProduccionDeAguasResidualesComerciales = ddFactorProduccionDeAguasResidualesComerciales;
		}
		
		
		public Double getDdFactorProduccionDeAguasResidualesIndustriales (){
		 return ddFactorProduccionDeAguasResidualesIndustriales;
		}
		
		public void setDdFactorProduccionDeAguasResidualesIndustriales (Double ddFactorProduccionDeAguasResidualesIndustriales ){
		this.ddFactorProduccionDeAguasResidualesIndustriales = ddFactorProduccionDeAguasResidualesIndustriales;
		}
		
		
		public Double getDdFactorProduccionDeAguasResidualesInstitucionales (){
		 return ddFactorProduccionDeAguasResidualesInstitucionales;
		}
		
		public void setDdFactorProduccionDeAguasResidualesInstitucionales (Double ddFactorProduccionDeAguasResidualesInstitucionales ){
		this.ddFactorProduccionDeAguasResidualesInstitucionales = ddFactorProduccionDeAguasResidualesInstitucionales;
		}
		
		
		public Double getDdInfiltracionLshas (){
		 return ddInfiltracionLshas;
		}
		
		public void setDdInfiltracionLshas (Double ddInfiltracionLshas ){
		this.ddInfiltracionLshas = ddInfiltracionLshas;
		}
		
		
		public String getDdMunicipio (){
		 return ddMunicipio;
		}
		
		public void setDdMunicipio (String ddMunicipio ){
		this.ddMunicipio = ddMunicipio;
		}
		
		
		public Double getDdNumeroDeHabitantesPorVivienda (){
		 return ddNumeroDeHabitantesPorVivienda;
		}
		
		public void setDdNumeroDeHabitantesPorVivienda (Double ddNumeroDeHabitantesPorVivienda ){
		this.ddNumeroDeHabitantesPorVivienda = ddNumeroDeHabitantesPorVivienda;
		}
		
		
		public Double getDdNumeroDeUsuarios (){
		 return ddNumeroDeUsuarios;
		}
		
		public void setDdNumeroDeUsuarios (Double ddNumeroDeUsuarios ){
		this.ddNumeroDeUsuarios = ddNumeroDeUsuarios;
		}
		
		
		public Double getDdPeriodoDeDisenio (){
		 return ddPeriodoDeDisenio;
		}
		
		public void setDdPeriodoDeDisenio (Double ddPeriodoDeDisenio ){
		this.ddPeriodoDeDisenio = ddPeriodoDeDisenio;
		}
		
		
		public String getDdPlanta (){
		 return ddPlanta;
		}
		
		public void setDdPlanta (String ddPlanta ){
		this.ddPlanta = ddPlanta;
		}
		
		
		public Double getDdPoblacionActual (){
		 return ddPoblacionActual;
		}
		
		public void setDdPoblacionActual (Double ddPoblacionActual ){
		this.ddPoblacionActual = ddPoblacionActual;
		}
		
		
		public Double getDdPoblacionEsperada (){
		 return ddPoblacionEsperada;
		}
		
		public void setDdPoblacionEsperada (Double ddPoblacionEsperada ){
		this.ddPoblacionEsperada = ddPoblacionEsperada;
		}
		
		
		public Double getDdQmedioLs (){
		 return ddQmedioLs;
		}
		
		public void setDdQmedioLs (Double ddQmedioLs ){
		this.ddQmedioLs = ddQmedioLs;
		}
		
		
		public Double getDdTasaGeometrica (){
		 return ddTasaGeometrica;
		}
		
		public void setDdTasaGeometrica (Double ddTasaGeometrica ){
		this.ddTasaGeometrica = ddTasaGeometrica;
		}
		
		
		public Double getDdcCaudalDeCadaReactor (){
		 return ddcCaudalDeCadaReactor;
		}
		
		public void setDdcCaudalDeCadaReactor (Double ddcCaudalDeCadaReactor ){
		this.ddcCaudalDeCadaReactor = ddcCaudalDeCadaReactor;
		}
		
		
		public Double getDdcCaudalDeDiseniols (){
		 return ddcCaudalDeDiseniols;
		}
		
		public void setDdcCaudalDeDiseniols (Double ddcCaudalDeDiseniols ){
		this.ddcCaudalDeDiseniols = ddcCaudalDeDiseniols;
		}
		
		
		public Double getDdcCaudalMaximols (){
		 return ddcCaudalMaximols;
		}
		
		public void setDdcCaudalMaximols (Double ddcCaudalMaximols ){
		this.ddcCaudalMaximols = ddcCaudalMaximols;
		}
		
		
		public Double getDdcCaudalMediols (){
		 return ddcCaudalMediols;
		}
		
		public void setDdcCaudalMediols (Double ddcCaudalMediols ){
		this.ddcCaudalMediols = ddcCaudalMediols;
		}
		
		
		public Double getDdcDboMgl (){
		 return ddcDboMgl;
		}
		
		public void setDdcDboMgl (Double ddcDboMgl ){
		this.ddcDboMgl = ddcDboMgl;
		}
		
		
		public Double getDdcDqoMgl (){
		 return ddcDqoMgl;
		}
		
		public void setDdcDqoMgl (Double ddcDqoMgl ){
		this.ddcDqoMgl = ddcDqoMgl;
		}
		
		
		public Double getDdcNumeroDeUnidades (){
		 return ddcNumeroDeUnidades;
		}
		
		public void setDdcNumeroDeUnidades (Double ddcNumeroDeUnidades ){
		this.ddcNumeroDeUnidades = ddcNumeroDeUnidades;
		}
		
		
		public Double getDdcSstMgl (){
		 return ddcSstMgl;
		}
		
		public void setDdcSstMgl (Double ddcSstMgl ){
		this.ddcSstMgl = ddcSstMgl;
		}
		
		
		public String getEstado (){
		 return estado;
		}
		
		public void setEstado (String estado ){
		this.estado = estado;
		}
		
		
		public Date getFechaCreacion (){
		 return fechaCreacion;
		}
		
		public void setFechaCreacion (Date fechaCreacion ){
		this.fechaCreacion = fechaCreacion;
		}
		
		
		public Date getFechaModificacion (){
		 return fechaModificacion;
		}
		
		public void setFechaModificacion (Date fechaModificacion ){
		this.fechaModificacion = fechaModificacion;
		}
		
		
		public Double getHuarticalculosanchoM (){
		 return huarticalculosanchoM;
		}
		
		public void setHuarticalculosanchoM (Double huarticalculosanchoM ){
		this.huarticalculosanchoM = huarticalculosanchoM;
		}
		
		
		public Double getHuarticalculosareaSuperficialM2 (){
		 return huarticalculosareaSuperficialM2;
		}
		
		public void setHuarticalculosareaSuperficialM2 (Double huarticalculosareaSuperficialM2 ){
		this.huarticalculosareaSuperficialM2 = huarticalculosareaSuperficialM2;
		}
		
		
		public Double getHuarticalculosareaTranversalM2 (){
		 return huarticalculosareaTranversalM2;
		}
		
		public void setHuarticalculosareaTranversalM2 (Double huarticalculosareaTranversalM2 ){
		this.huarticalculosareaTranversalM2 = huarticalculosareaTranversalM2;
		}
		
		
		public Double getHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve (){
		 return huarticalculosconstanteCorregidaParaTemperaturaColifesD1ve;
		}
		
		public void setHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve (Double huarticalculosconstanteCorregidaParaTemperaturaColifesD1ve ){
		this.huarticalculosconstanteCorregidaParaTemperaturaColifesD1ve = huarticalculosconstanteCorregidaParaTemperaturaColifesD1ve;
		}
		
		
		public Double getHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1 (){
		 return huarticalculosconstanteCorregidaParaTemperaturaColiformesD1;
		}
		
		public void setHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1 (Double huarticalculosconstanteCorregidaParaTemperaturaColiformesD1 ){
		this.huarticalculosconstanteCorregidaParaTemperaturaColiformesD1 = huarticalculosconstanteCorregidaParaTemperaturaColiformesD1;
		}
		
		
		public Double getHuarticalculosconstanteCorregidaParaTemperaturaDboD1 (){
		 return huarticalculosconstanteCorregidaParaTemperaturaDboD1;
		}
		
		public void setHuarticalculosconstanteCorregidaParaTemperaturaDboD1 (Double huarticalculosconstanteCorregidaParaTemperaturaDboD1 ){
		this.huarticalculosconstanteCorregidaParaTemperaturaDboD1 = huarticalculosconstanteCorregidaParaTemperaturaDboD1;
		}
		
		
		public Double getHuarticridisealturaDelMedioM (){
		 return huarticridisealturaDelMedioM;
		}
		
		public void setHuarticridisealturaDelMedioM (Double huarticridisealturaDelMedioM ){
		this.huarticridisealturaDelMedioM = huarticridisealturaDelMedioM;
		}
		
		
		public Double getHuarticridisecargaHidraulicaCmd (){
		 return huarticridisecargaHidraulicaCmd;
		}
		
		public void setHuarticridisecargaHidraulicaCmd (Double huarticridisecargaHidraulicaCmd ){
		this.huarticridisecargaHidraulicaCmd = huarticridisecargaHidraulicaCmd;
		}
		
		
		public Double getHuarticridisecaudalM3d (){
		 return huarticridisecaudalM3d;
		}
		
		public void setHuarticridisecaudalM3d (Double huarticridisecaudalM3d ){
		this.huarticridisecaudalM3d = huarticridisecaudalM3d;
		}
		
		
		public Double getHuarticridisedboAfluenteMgl (){
		 return huarticridisedboAfluenteMgl;
		}
		
		public void setHuarticridisedboAfluenteMgl (Double huarticridisedboAfluenteMgl ){
		this.huarticridisedboAfluenteMgl = huarticridisedboAfluenteMgl;
		}
		
		
		public Double getHuarticridisedboEfluenteEsperadoMgl (){
		 return huarticridisedboEfluenteEsperadoMgl;
		}
		
		public void setHuarticridisedboEfluenteEsperadoMgl (Double huarticridisedboEfluenteEsperadoMgl ){
		this.huarticridisedboEfluenteEsperadoMgl = huarticridisedboEfluenteEsperadoMgl;
		}
		
		
		public Double getHuarticulos (){
		 return huarticulos;
		}
		
		public void setHuarticulos (Double huarticulos ){
		this.huarticulos = huarticulos;
		}
		
		
		public Double getHuarticuloscargaHidraulicaCmd (){
		 return huarticuloscargaHidraulicaCmd;
		}
		
		public void setHuarticuloscargaHidraulicaCmd (Double huarticuloscargaHidraulicaCmd ){
		this.huarticuloscargaHidraulicaCmd = huarticuloscargaHidraulicaCmd;
		}
		
		
		public Double getHuarticuloscargaHidraulicaCmd2 (){
		 return huarticuloscargaHidraulicaCmd2;
		}
		
		public void setHuarticuloscargaHidraulicaCmd2 (Double huarticuloscargaHidraulicaCmd2 ){
		this.huarticuloscargaHidraulicaCmd2 = huarticuloscargaHidraulicaCmd2;
		}
		
		
		public Double getHuarticulosconstanteCorregidaParaTemperaturaND1 (){
		 return huarticulosconstanteCorregidaParaTemperaturaND1;
		}
		
		public void setHuarticulosconstanteCorregidaParaTemperaturaND1 (Double huarticulosconstanteCorregidaParaTemperaturaND1 ){
		this.huarticulosconstanteCorregidaParaTemperaturaND1 = huarticulosconstanteCorregidaParaTemperaturaND1;
		}
		
		
		public Double getHuarticulosconstantePara20gcND1 (){
		 return huarticulosconstantePara20gcND1;
		}
		
		public void setHuarticulosconstantePara20gcND1 (Double huarticulosconstantePara20gcND1 ){
		this.huarticulosconstantePara20gcND1 = huarticulosconstantePara20gcND1;
		}
		
		
		public Double getHuarticulosdboEfluenteGm3 (){
		 return huarticulosdboEfluenteGm3;
		}
		
		public void setHuarticulosdboEfluenteGm3 (Double huarticulosdboEfluenteGm3 ){
		this.huarticulosdboEfluenteGm3 = huarticulosdboEfluenteGm3;
		}
		
		
		public Double getHuarticuloslargoM (){
		 return huarticuloslargoM;
		}
		
		public void setHuarticuloslargoM (Double huarticuloslargoM ){
		this.huarticuloslargoM = huarticuloslargoM;
		}
		
		
		public Double getHuarticulosnitrogenoAmoniacalEfluenteMgl (){
		 return huarticulosnitrogenoAmoniacalEfluenteMgl;
		}
		
		public void setHuarticulosnitrogenoAmoniacalEfluenteMgl (Double huarticulosnitrogenoAmoniacalEfluenteMgl ){
		this.huarticulosnitrogenoAmoniacalEfluenteMgl = huarticulosnitrogenoAmoniacalEfluenteMgl;
		}
		
		
		public Double getHuarticulosnoColiformesFecales100MlEfluente (){
		 return huarticulosnoColiformesFecales100MlEfluente;
		}
		
		public void setHuarticulosnoColiformesFecales100MlEfluente (Double huarticulosnoColiformesFecales100MlEfluente ){
		this.huarticulosnoColiformesFecales100MlEfluente = huarticulosnoColiformesFecales100MlEfluente;
		}
		
		
		public Double getHuarticulosnoColiformesFecales100MlEfluente2 (){
		 return huarticulosnoColiformesFecales100MlEfluente2;
		}
		
		public void setHuarticulosnoColiformesFecales100MlEfluente2 (Double huarticulosnoColiformesFecales100MlEfluente2 ){
		this.huarticulosnoColiformesFecales100MlEfluente2 = huarticulosnoColiformesFecales100MlEfluente2;
		}
		
		
		public Double getHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho (){
		 return huarticulosporcentajeOcupadoPorLasRaicesEnElLecho;
		}
		
		public void setHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho (Double huarticulosporcentajeOcupadoPorLasRaicesEnElLecho ){
		this.huarticulosporcentajeOcupadoPorLasRaicesEnElLecho = huarticulosporcentajeOcupadoPorLasRaicesEnElLecho;
		}
		
		
		public Double getHuarticulosrelacionLargoancho (){
		 return huarticulosrelacionLargoancho;
		}
		
		public void setHuarticulosrelacionLargoancho (Double huarticulosrelacionLargoancho ){
		this.huarticulosrelacionLargoancho = huarticulosrelacionLargoancho;
		}
		
		
		public Double getHuarticulosremocionColiformesFecalesPorcen (){
		 return huarticulosremocionColiformesFecalesPorcen;
		}
		
		public void setHuarticulosremocionColiformesFecalesPorcen (Double huarticulosremocionColiformesFecalesPorcen ){
		this.huarticulosremocionColiformesFecalesPorcen = huarticulosremocionColiformesFecalesPorcen;
		}
		
		
		public Double getHuarticulosremocionColiformesFecalesPorcen2 (){
		 return huarticulosremocionColiformesFecalesPorcen2;
		}
		
		public void setHuarticulosremocionColiformesFecalesPorcen2 (Double huarticulosremocionColiformesFecalesPorcen2 ){
		this.huarticulosremocionColiformesFecalesPorcen2 = huarticulosremocionColiformesFecalesPorcen2;
		}
		
		
		public Double getHuarticulosremocionDbo5Porcen (){
		 return huarticulosremocionDbo5Porcen;
		}
		
		public void setHuarticulosremocionDbo5Porcen (Double huarticulosremocionDbo5Porcen ){
		this.huarticulosremocionDbo5Porcen = huarticulosremocionDbo5Porcen;
		}
		
		
		public Double getHuarticulosremocionNPorcen (){
		 return huarticulosremocionNPorcen;
		}
		
		public void setHuarticulosremocionNPorcen (Double huarticulosremocionNPorcen ){
		this.huarticulosremocionNPorcen = huarticulosremocionNPorcen;
		}
		
		
		public Double getHuarticulosremocionSstPorcen (){
		 return huarticulosremocionSstPorcen;
		}
		
		public void setHuarticulosremocionSstPorcen (Double huarticulosremocionSstPorcen ){
		this.huarticulosremocionSstPorcen = huarticulosremocionSstPorcen;
		}
		
		
		public Double getHuarticulosremocionSstPorcen2 (){
		 return huarticulosremocionSstPorcen2;
		}
		
		public void setHuarticulosremocionSstPorcen2 (Double huarticulosremocionSstPorcen2 ){
		this.huarticulosremocionSstPorcen2 = huarticulosremocionSstPorcen2;
		}
		
		
		public Double getHuarticulosstEfluenteMgl (){
		 return huarticulosstEfluenteMgl;
		}
		
		public void setHuarticulosstEfluenteMgl (Double huarticulosstEfluenteMgl ){
		this.huarticulosstEfluenteMgl = huarticulosstEfluenteMgl;
		}
		
		
		public Double getHuarticulosstEfluenteMgl2 (){
		 return huarticulosstEfluenteMgl2;
		}
		
		public void setHuarticulosstEfluenteMgl2 (Double huarticulosstEfluenteMgl2 ){
		this.huarticulosstEfluenteMgl2 = huarticulosstEfluenteMgl2;
		}
		
		
		public Double getHuarticulostiempoDeRetencionHidraulicoD (){
		 return huarticulostiempoDeRetencionHidraulicoD;
		}
		
		public void setHuarticulostiempoDeRetencionHidraulicoD (Double huarticulostiempoDeRetencionHidraulicoD ){
		this.huarticulostiempoDeRetencionHidraulicoD = huarticulostiempoDeRetencionHidraulicoD;
		}
		
		
		public Double getHuarticulostiempoDeRetencionHidraulicoD2 (){
		 return huarticulostiempoDeRetencionHidraulicoD2;
		}
		
		public void setHuarticulostiempoDeRetencionHidraulicoD2 (Double huarticulostiempoDeRetencionHidraulicoD2 ){
		this.huarticulostiempoDeRetencionHidraulicoD2 = huarticulostiempoDeRetencionHidraulicoD2;
		}
		
		
		public Double getHuartidatosentraalturaDelMedioM (){
		 return huartidatosentraalturaDelMedioM;
		}
		
		public void setHuartidatosentraalturaDelMedioM (Double huartidatosentraalturaDelMedioM ){
		this.huartidatosentraalturaDelMedioM = huartidatosentraalturaDelMedioM;
		}
		
		
		public Double getHuartidatosentraconductividadHidraulicaDelLechoM3m2d (){
		 return huartidatosentraconductividadHidraulicaDelLechoM3m2d;
		}
		
		public void setHuartidatosentraconductividadHidraulicaDelLechoM3m2d (Double huartidatosentraconductividadHidraulicaDelLechoM3m2d ){
		this.huartidatosentraconductividadHidraulicaDelLechoM3m2d = huartidatosentraconductividadHidraulicaDelLechoM3m2d;
		}
		
		
		public Double getHuartidatosentraconstantePara20gcDboD1 (){
		 return huartidatosentraconstantePara20gcDboD1;
		}
		
		public void setHuartidatosentraconstantePara20gcDboD1 (Double huartidatosentraconstantePara20gcDboD1 ){
		this.huartidatosentraconstantePara20gcDboD1 = huartidatosentraconstantePara20gcDboD1;
		}
		
		
		public Double getHuartidatosentralargoDeLaRaizM (){
		 return huartidatosentralargoDeLaRaizM;
		}
		
		public void setHuartidatosentralargoDeLaRaizM (Double huartidatosentralargoDeLaRaizM ){
		this.huartidatosentralargoDeLaRaizM = huartidatosentralargoDeLaRaizM;
		}
		
		
		public Double getHuartidatosentrapendiente (){
		 return huartidatosentrapendiente;
		}
		
		public void setHuartidatosentrapendiente (Double huartidatosentrapendiente ){
		this.huartidatosentrapendiente = huartidatosentrapendiente;
		}
		
		
		public Double getHuartidatosentraporosidadDelMedio (){
		 return huartidatosentraporosidadDelMedio;
		}
		
		public void setHuartidatosentraporosidadDelMedio (Double huartidatosentraporosidadDelMedio ){
		this.huartidatosentraporosidadDelMedio = huartidatosentraporosidadDelMedio;
		}
		
		
		public Double getHuartidatosentratemperaturaGc (){
		 return huartidatosentratemperaturaGc;
		}
		
		public void setHuartidatosentratemperaturaGc (Double huartidatosentratemperaturaGc ){
		this.huartidatosentratemperaturaGc = huartidatosentratemperaturaGc;
		}
		
		
		public String getHuartidatosentratipoDeLecho (){
		 return huartidatosentratipoDeLecho;
		}
		
		public void setHuartidatosentratipoDeLecho (String huartidatosentratipoDeLecho ){
		this.huartidatosentratipoDeLecho = huartidatosentratipoDeLecho;
		}
		
		
		public Double getPorcenAdministracion (){
		 return porcenAdministracion;
		}
		
		public void setPorcenAdministracion (Double porcenAdministracion ){
		this.porcenAdministracion = porcenAdministracion;
		}
		
		
		public Double getPorcenImprevistos (){
		 return porcenImprevistos;
		}
		
		public void setPorcenImprevistos (Double porcenImprevistos ){
		this.porcenImprevistos = porcenImprevistos;
		}
		
		
		public Double getPorcenIvaSobreUtilidad (){
		 return porcenIvaSobreUtilidad;
		}
		
		public void setPorcenIvaSobreUtilidad (Double porcenIvaSobreUtilidad ){
		this.porcenIvaSobreUtilidad = porcenIvaSobreUtilidad;
		}
		
		
		public Double getPorcenUtilidad (){
		 return porcenUtilidad;
		}
		
		public void setPorcenUtilidad (Double porcenUtilidad ){
		this.porcenUtilidad = porcenUtilidad;
		}
		
		
		public Double getSubtotalCostoOcv (){
		 return subtotalCostoOcv;
		}
		
		public void setSubtotalCostoOcv (Double subtotalCostoOcv ){
		this.subtotalCostoOcv = subtotalCostoOcv;
		}
		
		
		public Double getSubtotalCostoOcvAdministracion (){
		 return subtotalCostoOcvAdministracion;
		}
		
		public void setSubtotalCostoOcvAdministracion (Double subtotalCostoOcvAdministracion ){
		this.subtotalCostoOcvAdministracion = subtotalCostoOcvAdministracion;
		}
		
		
		public Double getSubtotalCostoOcvImprevistos (){
		 return subtotalCostoOcvImprevistos;
		}
		
		public void setSubtotalCostoOcvImprevistos (Double subtotalCostoOcvImprevistos ){
		this.subtotalCostoOcvImprevistos = subtotalCostoOcvImprevistos;
		}
		
		
		public Double getSubtotalCostoOcvIvaEquipos (){
		 return subtotalCostoOcvIvaEquipos;
		}
		
		public void setSubtotalCostoOcvIvaEquipos (Double subtotalCostoOcvIvaEquipos ){
		this.subtotalCostoOcvIvaEquipos = subtotalCostoOcvIvaEquipos;
		}
		
		
		public Double getSubtotalCostoOcvIvaSobreUtilidad (){
		 return subtotalCostoOcvIvaSobreUtilidad;
		}
		
		public void setSubtotalCostoOcvIvaSobreUtilidad (Double subtotalCostoOcvIvaSobreUtilidad ){
		this.subtotalCostoOcvIvaSobreUtilidad = subtotalCostoOcvIvaSobreUtilidad;
		}
		
		
		public Double getSubtotalCostoOcvUtilidad (){
		 return subtotalCostoOcvUtilidad;
		}
		
		public void setSubtotalCostoOcvUtilidad (Double subtotalCostoOcvUtilidad ){
		this.subtotalCostoOcvUtilidad = subtotalCostoOcvUtilidad;
		}
		
		
		public Double getSubtotalRecursos (){
		 return subtotalRecursos;
		}
		
		public void setSubtotalRecursos (Double subtotalRecursos ){
		this.subtotalRecursos = subtotalRecursos;
		}
		
		
		public Long getTecnologiaTratamientoAguaId (){
		 return tecnologiaTratamientoAguaId;
		}
		
		public void setTecnologiaTratamientoAguaId (Long tecnologiaTratamientoAguaId ){
		this.tecnologiaTratamientoAguaId = tecnologiaTratamientoAguaId;
		}
		
		
		public String getTipoTecnologia (){
		 return tipoTecnologia;
		}
		
		public void setTipoTecnologia (String tipoTecnologia ){
		this.tipoTecnologia = tipoTecnologia;
		}
		
		
		public Double getTotalCostoOcvPrimerAnio (){
		 return totalCostoOcvPrimerAnio;
		}
		
		public void setTotalCostoOcvPrimerAnio (Double totalCostoOcvPrimerAnio ){
		this.totalCostoOcvPrimerAnio = totalCostoOcvPrimerAnio;
		}
		
		
		public Double getTotalCostoOcvPrimerProyectado (){
		 return totalCostoOcvPrimerProyectado;
		}
		
		public void setTotalCostoOcvPrimerProyectado (Double totalCostoOcvPrimerProyectado ){
		this.totalCostoOcvPrimerProyectado = totalCostoOcvPrimerProyectado;
		}
		
		
		public Double getUsruAlturaTotalM (){
		 return usruAlturaTotalM;
		}
		
		public void setUsruAlturaTotalM (Double usruAlturaTotalM ){
		this.usruAlturaTotalM = usruAlturaTotalM;
		}
		
		
		public Double getUsruAlturaUtilM (){
		 return usruAlturaUtilM;
		}
		
		public void setUsruAlturaUtilM (Double usruAlturaUtilM ){
		this.usruAlturaUtilM = usruAlturaUtilM;
		}
		
		
		public Double getUsruDistanciaALinderosM (){
		 return usruDistanciaALinderosM;
		}
		
		public void setUsruDistanciaALinderosM (Double usruDistanciaALinderosM ){
		this.usruDistanciaALinderosM = usruDistanciaALinderosM;
		}
		
		
		public Double getUsruEspesorDeLosaM (){
		 return usruEspesorDeLosaM;
		}
		
		public void setUsruEspesorDeLosaM (Double usruEspesorDeLosaM ){
		this.usruEspesorDeLosaM = usruEspesorDeLosaM;
		}
		
		
		public Double getUsruEspesorDeMurosM (){
		 return usruEspesorDeMurosM;
		}
		
		public void setUsruEspesorDeMurosM (Double usruEspesorDeMurosM ){
		this.usruEspesorDeMurosM = usruEspesorDeMurosM;
		}
		
		
		public Double getUsruL1M (){
		 return usruL1M;
		}
		
		public void setUsruL1M (Double usruL1M ){
		this.usruL1M = usruL1M;
		}
		
		
		public Double getUsruProfundidadDeExcavacionM (){
		 return usruProfundidadDeExcavacionM;
		}
		
		public void setUsruProfundidadDeExcavacionM (Double usruProfundidadDeExcavacionM ){
		this.usruProfundidadDeExcavacionM = usruProfundidadDeExcavacionM;
		}
		
		
		public Long getUsuarioDigitacion (){
		 return usuarioDigitacion;
		}
		
		public void setUsuarioDigitacion (Long usuarioDigitacion ){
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
		
		
	
    }
