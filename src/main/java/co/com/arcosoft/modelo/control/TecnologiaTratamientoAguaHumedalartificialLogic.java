package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaAnaerobiosDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaDetalleDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaHumedalartificialDTO;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;
import java.util.Set;
import java.math.BigDecimal;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.dataaccess.dao.*;
import co.com.arcosoft.utilities.Utilities;
import co.com.arcosoft.modelo.*;

/**
 * @author Zathura Code Generator http://code.google.com/p/zathura/
 *         www.zathuracode.org
 * 
 */
@Scope("singleton")
@Service("TecnologiaTratamientoAguaHumedalartificialLogic")
public class TecnologiaTratamientoAguaHumedalartificialLogic
		implements ITecnologiaTratamientoAguaHumedalartificialLogic {

	private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaHumedalartificialLogic.class);

	/**
	 * DAO injected by Spring that manages
	 * TecnologiaTratamientoAguaHumedalartificial entities
	 * 
	 */
	@Autowired
	private ITecnologiaTratamientoAguaHumedalartificialDAO tecnologiaTratamientoAguaHumedalartificialDAO;

	@Transactional(readOnly = true)
	public List<TecnologiaTratamientoAguaHumedalartificial> getTecnologiaTratamientoAguaHumedalartificial()
			throws Exception {
		log.debug("finding all TecnologiaTratamientoAguaHumedalartificial instances");
		List<TecnologiaTratamientoAguaHumedalartificial> list = new ArrayList<TecnologiaTratamientoAguaHumedalartificial>();

		try {
			list = tecnologiaTratamientoAguaHumedalartificialDAO.findAll();
		} catch (Exception e) {
			log.error("finding all TecnologiaTratamientoAguaHumedalartificial failed", e);
			throw new ZMessManager().new GettingException(
					ZMessManager.ALL + "TecnologiaTratamientoAguaHumedalartificial");
		} finally {
		}
		return list;
	}

	@Transactional(readOnly = false, propagation = Propagation.REQUIRED)
	public void saveTecnologiaTratamientoAguaHumedalartificial(TecnologiaTratamientoAguaHumedalartificial entity,List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle)
			throws Exception {

		log.debug("saving TecnologiaTratamientoAguaHumedalartificial instance");

		try {

			if (entity.getApdcColiformesFecalesPercapitaUfchabdia() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getApdcColiformesFecalesPercapitaUfchabdia(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("apdcColiformesFecalesPercapitaUfchabdia");
			}
			if (entity.getApdcDbo5PercapitaKghabdia() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getApdcDbo5PercapitaKghabdia(), 8,
							4) == false) {
				throw new ZMessManager().new NotValidFormatException("apdcDbo5PercapitaKghabdia");
			}
			if (entity.getApdcDqoPercapitaKghabdia() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getApdcDqoPercapitaKghabdia(), 8,
							4) == false) {
				throw new ZMessManager().new NotValidFormatException("apdcDqoPercapitaKghabdia");
			}
			if (entity.getApdcEcoliPercapitaUfchabdia() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getApdcEcoliPercapitaUfchabdia(),
							8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("apdcEcoliPercapitaUfchabdia");
			}
			if (entity.getApdcHuevosHelmintosPercapitaHuevosl() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getApdcHuevosHelmintosPercapitaHuevosl(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("apdcHuevosHelmintosPercapitaHuevosl");
			}
			if (entity.getApdcNitrogenoTotalPercapitaKghabdia() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getApdcNitrogenoTotalPercapitaKghabdia(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("apdcNitrogenoTotalPercapitaKghabdia");
			}
			if (entity.getApdcSstPercapitaKghabdia() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getApdcSstPercapitaKghabdia(), 8,
							4) == false) {
				throw new ZMessManager().new NotValidFormatException("apdcSstPercapitaKghabdia");
			}
			if (entity.getApdcSulfatosPercapitaKghabdia() != null && Utilities.checkNumberAndCheckWithPrecisionAndScale(
					"" + entity.getApdcSulfatosPercapitaKghabdia(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("apdcSulfatosPercapitaKghabdia");
			}
			if (entity.getCcddDbo5AfluenteKgdia() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getCcddDbo5AfluenteKgdia(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ccddDbo5AfluenteKgdia");
			}
			if (entity.getCcddDqoAfluenteKgdia() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getCcddDqoAfluenteKgdia(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ccddDqoAfluenteKgdia");
			}
			if (entity.getCcddSstAfluenteKgdia() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getCcddSstAfluenteKgdia(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ccddSstAfluenteKgdia");
			}
			if (entity.getCcddTaTemperaturaAmbienteoc() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getCcddTaTemperaturaAmbienteoc(),
							8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ccddTaTemperaturaAmbienteoc");
			}
			if (entity.getCcddTitemperaturaAfluenteoc() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getCcddTitemperaturaAfluenteoc(),
							8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ccddTitemperaturaAfluenteoc");
			}
			if (entity.getCdaColiformesFecalesUfc100ml() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getCdaColiformesFecalesUfc100ml(),
							8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("cdaColiformesFecalesUfc100ml");
			}
			if (entity.getCdaDbomgl() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getCdaDbomgl(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("cdaDbomgl");
			}
			if (entity.getCdaDqomlg() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getCdaDqomlg(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("cdaDqomlg");
			}
			if (entity.getCdaEcoliUfc100Ml() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getCdaEcoliUfc100Ml(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("cdaEcoliUfc100Ml");
			}
			if (entity.getCdaHuevosDeHelmintosHuevoslitro() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getCdaHuevosDeHelmintosHuevoslitro(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("cdaHuevosDeHelmintosHuevoslitro");
			}
			if (entity.getCdaNitrogenoTotalmgl() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getCdaNitrogenoTotalmgl(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("cdaNitrogenoTotalmgl");
			}
			if (entity.getCdaPh() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getCdaPh(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("cdaPh");
			}
			if (entity.getCdaSstmgl() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getCdaSstmgl(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("cdaSstmgl");
			}
			if (entity.getCdaSulfatosmgl() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getCdaSulfatosmgl(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("cdaSulfatosmgl");
			}
			if (entity.getCdaTemperatura() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getCdaTemperatura(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("cdaTemperatura");
			}
			if (entity.getDdAniocenso() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdAniocenso(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddAniocenso");
			}
			if (entity.getDdAreaComercial() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdAreaComercial(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddAreaComercial");
			}
			if (entity.getDdAreaIndustrial() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdAreaIndustrial(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddAreaIndustrial");
			}
			if (entity.getDdAreaInfiltracionHas() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdAreaInfiltracionHas(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddAreaInfiltracionHas");
			}
			if (entity.getDdAreaInstitucionales() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdAreaInstitucionales(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddAreaInstitucionales");
			}
			if (entity.getDdCaudalDeAguasResidualesComerciales() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getDdCaudalDeAguasResidualesComerciales(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddCaudalDeAguasResidualesComerciales");
			}
			if (entity.getDdCaudalDeAguasResidualesDomesticas() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getDdCaudalDeAguasResidualesDomesticas(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddCaudalDeAguasResidualesDomesticas");
			}
			if (entity.getDdCaudalDeAguasResidualesIndustriales() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getDdCaudalDeAguasResidualesIndustriales(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddCaudalDeAguasResidualesIndustriales");
			}
			if (entity.getDdCaudalDeAguasResidualesInstitucionales() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getDdCaudalDeAguasResidualesInstitucionales(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddCaudalDeAguasResidualesInstitucionales");
			}
			if (entity.getDdCaudalDeInfiltracionLs() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdCaudalDeInfiltracionLs(), 8,
							4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddCaudalDeInfiltracionLs");
			}
			if (entity.getDdCaudalTotalDeAguasResiduales() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getDdCaudalTotalDeAguasResiduales(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddCaudalTotalDeAguasResiduales");
			}
			if (entity.getDdCenso2018() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdCenso2018(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddCenso2018");
			}
			if (entity.getDdCoberturaDeAlcantarillado() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdCoberturaDeAlcantarillado(),
							8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddCoberturaDeAlcantarillado");
			}
			if (entity.getDdDotacionNeta() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdDotacionNeta(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddDotacionNeta");
			}
			if (entity.getDdFactorDeRetorno() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdFactorDeRetorno(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddFactorDeRetorno");
			}
			if (entity.getDdFactorProduccionDeAguasResidualesComerciales() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getDdFactorProduccionDeAguasResidualesComerciales(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddFactorProduccionDeAguasResidualesComerciales");
			}
			if (entity.getDdFactorProduccionDeAguasResidualesIndustriales() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getDdFactorProduccionDeAguasResidualesIndustriales(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddFactorProduccionDeAguasResidualesIndustriales");
			}
			if (entity.getDdFactorProduccionDeAguasResidualesInstitucionales() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getDdFactorProduccionDeAguasResidualesInstitucionales(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException(
						"ddFactorProduccionDeAguasResidualesInstitucionales");
			}
			if (entity.getDdInfiltracionLshas() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdInfiltracionLshas(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddInfiltracionLshas");
			}
			if (entity.getDdMunicipio() != null
					&& Utilities.checkWordAndCheckWithlength(entity.getDdMunicipio(), 100) == false) {
				throw new ZMessManager().new NotValidFormatException("ddMunicipio");
			}
			if (entity.getDdNumeroDeHabitantesPorVivienda() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getDdNumeroDeHabitantesPorVivienda(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddNumeroDeHabitantesPorVivienda");
			}
			if (entity.getDdNumeroDeUsuarios() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdNumeroDeUsuarios(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddNumeroDeUsuarios");
			}
			if (entity.getDdPeriodoDeDisenio() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdPeriodoDeDisenio(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddPeriodoDeDisenio");
			}
			if (entity.getDdPlanta() != null
					&& Utilities.checkWordAndCheckWithlength(entity.getDdPlanta(), 100) == false) {
				throw new ZMessManager().new NotValidFormatException("ddPlanta");
			}
			if (entity.getDdPoblacionActual() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdPoblacionActual(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddPoblacionActual");
			}
			if (entity.getDdPoblacionEsperada() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdPoblacionEsperada(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddPoblacionEsperada");
			}
			if (entity.getDdQmedioLs() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdQmedioLs(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddQmedioLs");
			}
			if (entity.getDdTasaGeometrica() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdTasaGeometrica(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddTasaGeometrica");
			}
			if (entity.getDdcCaudalDeCadaReactor() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdcCaudalDeCadaReactor(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddcCaudalDeCadaReactor");
			}
			if (entity.getDdcCaudalDeDiseniols() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdcCaudalDeDiseniols(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddcCaudalDeDiseniols");
			}
			if (entity.getDdcCaudalMaximols() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdcCaudalMaximols(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddcCaudalMaximols");
			}
			if (entity.getDdcCaudalMediols() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdcCaudalMediols(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddcCaudalMediols");
			}
			if (entity.getDdcDboMgl() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdcDboMgl(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddcDboMgl");
			}
			if (entity.getDdcDqoMgl() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdcDqoMgl(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddcDqoMgl");
			}
			if (entity.getDdcNumeroDeUnidades() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdcNumeroDeUnidades(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddcNumeroDeUnidades");
			}
			if (entity.getDdcSstMgl() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdcSstMgl(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddcSstMgl");
			}
			if (entity.getEstado() != null && Utilities.checkWordAndCheckWithlength(entity.getEstado(), 1) == false) {
				throw new ZMessManager().new NotValidFormatException("estado");
			}
			if (entity.getHuarticalculosanchoM() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getHuarticalculosanchoM(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticalculosanchoM");
			}
			if (entity.getHuarticalculosareaSuperficialM2() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticalculosareaSuperficialM2(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticalculosareaSuperficialM2");
			}
			if (entity.getHuarticalculosareaTranversalM2() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticalculosareaTranversalM2(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticalculosareaTranversalM2");
			}
			if (entity.getHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve(), 8,
							4) == false) {
				throw new ZMessManager().new NotValidFormatException(
						"huarticalculosconstanteCorregidaParaTemperaturaColifesD1ve");
			}
			if (entity.getHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1(), 8,
							4) == false) {
				throw new ZMessManager().new NotValidFormatException(
						"huarticalculosconstanteCorregidaParaTemperaturaColiformesD1");
			}
			if (entity.getHuarticalculosconstanteCorregidaParaTemperaturaDboD1() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticalculosconstanteCorregidaParaTemperaturaDboD1(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException(
						"huarticalculosconstanteCorregidaParaTemperaturaDboD1");
			}
			if (entity.getHuarticridisealturaDelMedioM() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getHuarticridisealturaDelMedioM(),
							8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticridisealturaDelMedioM");
			}
			if (entity.getHuarticridisecargaHidraulicaCmd() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticridisecargaHidraulicaCmd(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticridisecargaHidraulicaCmd");
			}
			if (entity.getHuarticridisecaudalM3d() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getHuarticridisecaudalM3d(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticridisecaudalM3d");
			}
			if (entity.getHuarticridisedboAfluenteMgl() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getHuarticridisedboAfluenteMgl(),
							8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticridisedboAfluenteMgl");
			}
			if (entity.getHuarticridisedboEfluenteEsperadoMgl() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticridisedboEfluenteEsperadoMgl(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticridisedboEfluenteEsperadoMgl");
			}
			if (entity.getHuarticulos() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getHuarticulos(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulos");
			}
			if (entity.getHuarticuloscargaHidraulicaCmd() != null && Utilities.checkNumberAndCheckWithPrecisionAndScale(
					"" + entity.getHuarticuloscargaHidraulicaCmd(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticuloscargaHidraulicaCmd");
			}
			if (entity.getHuarticuloscargaHidraulicaCmd2() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticuloscargaHidraulicaCmd2(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticuloscargaHidraulicaCmd2");
			}
			if (entity.getHuarticulosconstanteCorregidaParaTemperaturaND1() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticulosconstanteCorregidaParaTemperaturaND1(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulosconstanteCorregidaParaTemperaturaND1");
			}
			if (entity.getHuarticulosconstantePara20gcND1() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticulosconstantePara20gcND1(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulosconstantePara20gcND1");
			}
			if (entity.getHuarticulosdboEfluenteGm3() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getHuarticulosdboEfluenteGm3(), 8,
							4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulosdboEfluenteGm3");
			}
			if (entity.getHuarticuloslargoM() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getHuarticuloslargoM(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticuloslargoM");
			}
			if (entity.getHuarticulosnitrogenoAmoniacalEfluenteMgl() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticulosnitrogenoAmoniacalEfluenteMgl(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulosnitr�genoAmoniacalEfluenteMgl");
			}
			if (entity.getHuarticulosnoColiformesFecales100MlEfluente() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticulosnoColiformesFecales100MlEfluente(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulosnoColiformesFecales100MlEfluente");
			}
			if (entity.getHuarticulosnoColiformesFecales100MlEfluente2() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticulosnoColiformesFecales100MlEfluente2(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulosnoColiformesFecales100MlEfluente2");
			}
			if (entity.getHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException(
						"huarticulosporcentajeOcupadoPorLasRaicesEnElLecho");
			}
			if (entity.getHuarticulosrelacionLargoancho() != null && Utilities.checkNumberAndCheckWithPrecisionAndScale(
					"" + entity.getHuarticulosrelacionLargoancho(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulosrelacionLargoancho");
			}
			if (entity.getHuarticulosremocionColiformesFecalesPorcen() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticulosremocionColiformesFecalesPorcen(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulosremocionColiformesFecalesPorcen");
			}
			if (entity.getHuarticulosremocionColiformesFecalesPorcen2() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticulosremocionColiformesFecalesPorcen2(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulosremocionColiformesFecalesPorcen2");
			}
			if (entity.getHuarticulosremocionDbo5Porcen() != null && Utilities.checkNumberAndCheckWithPrecisionAndScale(
					"" + entity.getHuarticulosremocionDbo5Porcen(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulosremocionDbo5Porcen");
			}
			if (entity.getHuarticulosremocionNPorcen() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getHuarticulosremocionNPorcen(),
							8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulosremocionNPorcen");
			}
			if (entity.getHuarticulosremocionSstPorcen() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getHuarticulosremocionSstPorcen(),
							8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulosremocionSstPorcen");
			}
			if (entity.getHuarticulosremocionSstPorcen2() != null && Utilities.checkNumberAndCheckWithPrecisionAndScale(
					"" + entity.getHuarticulosremocionSstPorcen2(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulosremocionSstPorcen2");
			}
			if (entity.getHuarticulosstEfluenteMgl() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getHuarticulosstEfluenteMgl(), 8,
							4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulosstEfluenteMgl");
			}
			if (entity.getHuarticulosstEfluenteMgl2() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getHuarticulosstEfluenteMgl2(), 8,
							4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulosstEfluenteMgl2");
			}
			if (entity.getHuarticulostiempoDeRetencionHidraulicoD() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticulostiempoDeRetencionHidraulicoD(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulostiempoDeRetencionHidraulicoD");
			}
			if (entity.getHuarticulostiempoDeRetencionHidraulicoD2() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticulostiempoDeRetencionHidraulicoD2(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulostiempoDeRetencionHidraulicoD2");
			}
			if (entity.getHuartidatosentraalturaDelMedioM() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuartidatosentraalturaDelMedioM(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huartidatosentraalturaDelMedioM");
			}
			if (entity.getHuartidatosentraconductividadHidraulicaDelLechoM3m2d() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuartidatosentraconductividadHidraulicaDelLechoM3m2d(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException(
						"huartidatosentraconductividadHidraulicaDelLechoM3m2d");
			}
			if (entity.getHuartidatosentraconstantePara20gcDboD1() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuartidatosentraconstantePara20gcDboD1(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huartidatosentraconstantePara20gcDboD1");
			}
			if (entity.getHuartidatosentralargoDeLaRaizM() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuartidatosentralargoDeLaRaizM(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huartidatosentralargoDeLaRaizM");
			}
			if (entity.getHuartidatosentrapendiente() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getHuartidatosentrapendiente(), 8,
							4) == false) {
				throw new ZMessManager().new NotValidFormatException("huartidatosentrapendiente");
			}
			if (entity.getHuartidatosentraporosidadDelMedio() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuartidatosentraporosidadDelMedio(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huartidatosentraporosidadDelMedio");
			}
			if (entity.getHuartidatosentratemperaturaGc() != null && Utilities.checkNumberAndCheckWithPrecisionAndScale(
					"" + entity.getHuartidatosentratemperaturaGc(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huartidatosentratemperaturaGc");
			}
			if (entity.getHuartidatosentratipoDeLecho() != null
					&& Utilities.checkWordAndCheckWithlength(entity.getHuartidatosentratipoDeLecho(), 100) == false) {
				throw new ZMessManager().new NotValidFormatException("huartidatosentratipoDeLecho");
			}
			if (entity.getPorcenAdministracion() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getPorcenAdministracion(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("porcenAdministracion");
			}
			if (entity.getPorcenImprevistos() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getPorcenImprevistos(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("porcenImprevistos");
			}
			if (entity.getPorcenIvaSobreUtilidad() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getPorcenIvaSobreUtilidad(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("porcenIvaSobreUtilidad");
			}
			if (entity.getPorcenUtilidad() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getPorcenUtilidad(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("porcenUtilidad");
			}
			if (entity.getSubtotalCostoOcv() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getSubtotalCostoOcv(), 12, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("subtotalCostoOcv");
			}
			if (entity.getSubtotalCostoOcvAdministracion() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getSubtotalCostoOcvAdministracion(), 12, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("subtotalCostoOcvAdministracion");
			}
			if (entity.getSubtotalCostoOcvImprevistos() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getSubtotalCostoOcvImprevistos(),
							12, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("subtotalCostoOcvImprevistos");
			}
			if (entity.getSubtotalCostoOcvIvaEquipos() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getSubtotalCostoOcvIvaEquipos(),
							12, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("subtotalCostoOcvIvaEquipos");
			}
			if (entity.getSubtotalCostoOcvIvaSobreUtilidad() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getSubtotalCostoOcvIvaSobreUtilidad(), 12, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("subtotalCostoOcvIvaSobreUtilidad");
			}
			if (entity.getSubtotalCostoOcvUtilidad() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getSubtotalCostoOcvUtilidad(), 12,
							4) == false) {
				throw new ZMessManager().new NotValidFormatException("subtotalCostoOcvUtilidad");
			}
			if (entity.getSubtotalRecursos() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getSubtotalRecursos(), 12, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("subtotalRecursos");
			}
			if (entity.getTipoTecnologia() != null
					&& Utilities.checkWordAndCheckWithlength(entity.getTipoTecnologia(), 100) == false) {
				throw new ZMessManager().new NotValidFormatException("tipoTecnologia");
			}
			if (entity.getTotalCostoOcvPrimerAnio() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getTotalCostoOcvPrimerAnio(), 12,
							4) == false) {
				throw new ZMessManager().new NotValidFormatException("totalCostoOcvPrimerAnio");
			}
			if (entity.getTotalCostoOcvPrimerProyectado() != null && Utilities.checkNumberAndCheckWithPrecisionAndScale(
					"" + entity.getTotalCostoOcvPrimerProyectado(), 12, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("totalCostoOcvPrimerProyectado");
			}
			if (entity.getUsruAlturaTotalM() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getUsruAlturaTotalM(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("usruAlturaTotalM");
			}
			if (entity.getUsruAlturaUtilM() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getUsruAlturaUtilM(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("usruAlturaUtilM");
			}
			if (entity.getUsruDistanciaALinderosM() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getUsruDistanciaALinderosM(), 8,
							4) == false) {
				throw new ZMessManager().new NotValidFormatException("usruDistanciaALinderosM");
			}
			if (entity.getUsruEspesorDeLosaM() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getUsruEspesorDeLosaM(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("usruEspesorDeLosaM");
			}
			if (entity.getUsruEspesorDeMurosM() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getUsruEspesorDeMurosM(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("usruEspesorDeMurosM");
			}
			if (entity.getUsruL1M() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getUsruL1M(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("usruL1M");
			}
			if (entity.getUsruProfundidadDeExcavacionM() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getUsruProfundidadDeExcavacionM(),
							8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("usruProfundidadDeExcavacionM");
			}

			if (getTecnologiaTratamientoAguaHumedalartificial(entity.getTecnologiaTratamientoAguaId()) != null) {
				throw new ZMessManager(ZMessManager.ENTITY_WITHSAMEKEY);
			}

			tecnologiaTratamientoAguaHumedalartificialDAO.save(entity);

			log.debug("save TecnologiaTratamientoAguaHumedalartificial successful");
		} catch (Exception e) {
			log.error("save TecnologiaTratamientoAguaHumedalartificial failed", e);
			throw e;
		} finally {
		}
	}

	@Transactional(readOnly = false, propagation = Propagation.REQUIRED)
	public void deleteTecnologiaTratamientoAguaHumedalartificial(TecnologiaTratamientoAguaHumedalartificial entity)
			throws Exception {

		log.debug("deleting TecnologiaTratamientoAguaHumedalartificial instance");

		if (entity == null) {
			throw new ZMessManager().new NullEntityExcepcion("TecnologiaTratamientoAguaHumedalartificial");
		}

		if (entity.getTecnologiaTratamientoAguaId() == null) {
			throw new ZMessManager().new EmptyFieldException("tecnologiaTratamientoAguaId");
		}

		try {

			tecnologiaTratamientoAguaHumedalartificialDAO.delete(entity);

			log.debug("delete TecnologiaTratamientoAguaHumedalartificial successful");

		} catch (Exception e) {
			log.error("delete TecnologiaTratamientoAguaHumedalartificial failed", e);
			throw e;
		} finally {
		}
	}

	@Transactional(readOnly = false, propagation = Propagation.REQUIRED)
	public void updateTecnologiaTratamientoAguaHumedalartificial(TecnologiaTratamientoAguaHumedalartificial entity)
			throws Exception {
		log.debug("updating TecnologiaTratamientoAguaHumedalartificial instance");

		try {

			if (entity == null) {
				throw new ZMessManager().new NullEntityExcepcion("TecnologiaTratamientoAguaHumedalartificial");
			}

			if (entity.getApdcColiformesFecalesPercapitaUfchabdia() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getApdcColiformesFecalesPercapitaUfchabdia(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("apdcColiformesFecalesPercapitaUfchabdia");
			}
			if (entity.getApdcDbo5PercapitaKghabdia() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getApdcDbo5PercapitaKghabdia(), 8,
							4) == false) {
				throw new ZMessManager().new NotValidFormatException("apdcDbo5PercapitaKghabdia");
			}
			if (entity.getApdcDqoPercapitaKghabdia() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getApdcDqoPercapitaKghabdia(), 8,
							4) == false) {
				throw new ZMessManager().new NotValidFormatException("apdcDqoPercapitaKghabdia");
			}
			if (entity.getApdcEcoliPercapitaUfchabdia() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getApdcEcoliPercapitaUfchabdia(),
							8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("apdcEcoliPercapitaUfchabdia");
			}
			if (entity.getApdcHuevosHelmintosPercapitaHuevosl() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getApdcHuevosHelmintosPercapitaHuevosl(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("apdcHuevosHelmintosPercapitaHuevosl");
			}
			if (entity.getApdcNitrogenoTotalPercapitaKghabdia() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getApdcNitrogenoTotalPercapitaKghabdia(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("apdcNitrogenoTotalPercapitaKghabdia");
			}
			if (entity.getApdcSstPercapitaKghabdia() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getApdcSstPercapitaKghabdia(), 8,
							4) == false) {
				throw new ZMessManager().new NotValidFormatException("apdcSstPercapitaKghabdia");
			}
			if (entity.getApdcSulfatosPercapitaKghabdia() != null && Utilities.checkNumberAndCheckWithPrecisionAndScale(
					"" + entity.getApdcSulfatosPercapitaKghabdia(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("apdcSulfatosPercapitaKghabdia");
			}
			if (entity.getCcddDbo5AfluenteKgdia() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getCcddDbo5AfluenteKgdia(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ccddDbo5AfluenteKgdia");
			}
			if (entity.getCcddDqoAfluenteKgdia() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getCcddDqoAfluenteKgdia(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ccddDqoAfluenteKgdia");
			}
			if (entity.getCcddSstAfluenteKgdia() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getCcddSstAfluenteKgdia(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ccddSstAfluenteKgdia");
			}
			if (entity.getCcddTaTemperaturaAmbienteoc() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getCcddTaTemperaturaAmbienteoc(),
							8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ccddTaTemperaturaAmbienteoc");
			}
			if (entity.getCcddTitemperaturaAfluenteoc() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getCcddTitemperaturaAfluenteoc(),
							8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ccddTitemperaturaAfluenteoc");
			}
			if (entity.getCdaColiformesFecalesUfc100ml() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getCdaColiformesFecalesUfc100ml(),
							8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("cdaColiformesFecalesUfc100ml");
			}
			if (entity.getCdaDbomgl() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getCdaDbomgl(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("cdaDbomgl");
			}
			if (entity.getCdaDqomlg() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getCdaDqomlg(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("cdaDqomlg");
			}
			if (entity.getCdaEcoliUfc100Ml() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getCdaEcoliUfc100Ml(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("cdaEcoliUfc100Ml");
			}
			if (entity.getCdaHuevosDeHelmintosHuevoslitro() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getCdaHuevosDeHelmintosHuevoslitro(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("cdaHuevosDeHelmintosHuevoslitro");
			}
			if (entity.getCdaNitrogenoTotalmgl() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getCdaNitrogenoTotalmgl(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("cdaNitrogenoTotalmgl");
			}
			if (entity.getCdaPh() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getCdaPh(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("cdaPh");
			}
			if (entity.getCdaSstmgl() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getCdaSstmgl(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("cdaSstmgl");
			}
			if (entity.getCdaSulfatosmgl() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getCdaSulfatosmgl(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("cdaSulfatosmgl");
			}
			if (entity.getCdaTemperatura() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getCdaTemperatura(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("cdaTemperatura");
			}
			if (entity.getDdAniocenso() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdAniocenso(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddAniocenso");
			}
			if (entity.getDdAreaComercial() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdAreaComercial(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddAreaComercial");
			}
			if (entity.getDdAreaIndustrial() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdAreaIndustrial(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddAreaIndustrial");
			}
			if (entity.getDdAreaInfiltracionHas() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdAreaInfiltracionHas(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddAreaInfiltracionHas");
			}
			if (entity.getDdAreaInstitucionales() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdAreaInstitucionales(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddAreaInstitucionales");
			}
			if (entity.getDdCaudalDeAguasResidualesComerciales() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getDdCaudalDeAguasResidualesComerciales(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddCaudalDeAguasResidualesComerciales");
			}
			if (entity.getDdCaudalDeAguasResidualesDomesticas() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getDdCaudalDeAguasResidualesDomesticas(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddCaudalDeAguasResidualesDomesticas");
			}
			if (entity.getDdCaudalDeAguasResidualesIndustriales() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getDdCaudalDeAguasResidualesIndustriales(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddCaudalDeAguasResidualesIndustriales");
			}
			if (entity.getDdCaudalDeAguasResidualesInstitucionales() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getDdCaudalDeAguasResidualesInstitucionales(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddCaudalDeAguasResidualesInstitucionales");
			}
			if (entity.getDdCaudalDeInfiltracionLs() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdCaudalDeInfiltracionLs(), 8,
							4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddCaudalDeInfiltracionLs");
			}
			if (entity.getDdCaudalTotalDeAguasResiduales() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getDdCaudalTotalDeAguasResiduales(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddCaudalTotalDeAguasResiduales");
			}
			if (entity.getDdCenso2018() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdCenso2018(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddCenso2018");
			}
			if (entity.getDdCoberturaDeAlcantarillado() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdCoberturaDeAlcantarillado(),
							8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddCoberturaDeAlcantarillado");
			}
			if (entity.getDdDotacionNeta() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdDotacionNeta(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddDotacionNeta");
			}
			if (entity.getDdFactorDeRetorno() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdFactorDeRetorno(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddFactorDeRetorno");
			}
			if (entity.getDdFactorProduccionDeAguasResidualesComerciales() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getDdFactorProduccionDeAguasResidualesComerciales(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddFactorProduccionDeAguasResidualesComerciales");
			}
			if (entity.getDdFactorProduccionDeAguasResidualesIndustriales() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getDdFactorProduccionDeAguasResidualesIndustriales(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddFactorProduccionDeAguasResidualesIndustriales");
			}
			if (entity.getDdFactorProduccionDeAguasResidualesInstitucionales() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getDdFactorProduccionDeAguasResidualesInstitucionales(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException(
						"ddFactorProduccionDeAguasResidualesInstitucionales");
			}
			if (entity.getDdInfiltracionLshas() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdInfiltracionLshas(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddInfiltracionLshas");
			}
			if (entity.getDdMunicipio() != null
					&& Utilities.checkWordAndCheckWithlength(entity.getDdMunicipio(), 100) == false) {
				throw new ZMessManager().new NotValidFormatException("ddMunicipio");
			}
			if (entity.getDdNumeroDeHabitantesPorVivienda() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getDdNumeroDeHabitantesPorVivienda(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddNumeroDeHabitantesPorVivienda");
			}
			if (entity.getDdNumeroDeUsuarios() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdNumeroDeUsuarios(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddNumeroDeUsuarios");
			}
			if (entity.getDdPeriodoDeDisenio() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdPeriodoDeDisenio(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddPeriodoDeDisenio");
			}
			if (entity.getDdPlanta() != null
					&& Utilities.checkWordAndCheckWithlength(entity.getDdPlanta(), 100) == false) {
				throw new ZMessManager().new NotValidFormatException("ddPlanta");
			}
			if (entity.getDdPoblacionActual() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdPoblacionActual(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddPoblacionActual");
			}
			if (entity.getDdPoblacionEsperada() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdPoblacionEsperada(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddPoblacionEsperada");
			}
			if (entity.getDdQmedioLs() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdQmedioLs(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddQmedioLs");
			}
			if (entity.getDdTasaGeometrica() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdTasaGeometrica(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddTasaGeometrica");
			}
			if (entity.getDdcCaudalDeCadaReactor() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdcCaudalDeCadaReactor(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddcCaudalDeCadaReactor");
			}
			if (entity.getDdcCaudalDeDiseniols() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdcCaudalDeDiseniols(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddcCaudalDeDiseniols");
			}
			if (entity.getDdcCaudalMaximols() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdcCaudalMaximols(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddcCaudalMaximols");
			}
			if (entity.getDdcCaudalMediols() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdcCaudalMediols(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddcCaudalMediols");
			}
			if (entity.getDdcDboMgl() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdcDboMgl(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddcDboMgl");
			}
			if (entity.getDdcDqoMgl() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdcDqoMgl(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddcDqoMgl");
			}
			if (entity.getDdcNumeroDeUnidades() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdcNumeroDeUnidades(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddcNumeroDeUnidades");
			}
			if (entity.getDdcSstMgl() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getDdcSstMgl(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("ddcSstMgl");
			}
			if (entity.getEstado() != null && Utilities.checkWordAndCheckWithlength(entity.getEstado(), 1) == false) {
				throw new ZMessManager().new NotValidFormatException("estado");
			}
			if (entity.getHuarticalculosanchoM() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getHuarticalculosanchoM(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticalculosanchoM");
			}
			if (entity.getHuarticalculosareaSuperficialM2() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticalculosareaSuperficialM2(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticalculosareaSuperficialM2");
			}
			if (entity.getHuarticalculosareaTranversalM2() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticalculosareaTranversalM2(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticalculosareaTranversalM2");
			}
			if (entity.getHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve(), 8,
							4) == false) {
				throw new ZMessManager().new NotValidFormatException(
						"huarticalculosconstanteCorregidaParaTemperaturaColifesD1ve");
			}
			if (entity.getHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1(), 8,
							4) == false) {
				throw new ZMessManager().new NotValidFormatException(
						"huarticalculosconstanteCorregidaParaTemperaturaColiformesD1");
			}
			if (entity.getHuarticalculosconstanteCorregidaParaTemperaturaDboD1() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticalculosconstanteCorregidaParaTemperaturaDboD1(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException(
						"huarticalculosconstanteCorregidaParaTemperaturaDboD1");
			}
			if (entity.getHuarticridisealturaDelMedioM() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getHuarticridisealturaDelMedioM(),
							8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticridisealturaDelMedioM");
			}
			if (entity.getHuarticridisecargaHidraulicaCmd() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticridisecargaHidraulicaCmd(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticridisecargaHidraulicaCmd");
			}
			if (entity.getHuarticridisecaudalM3d() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getHuarticridisecaudalM3d(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticridisecaudalM3d");
			}
			if (entity.getHuarticridisedboAfluenteMgl() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getHuarticridisedboAfluenteMgl(),
							8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticridisedboAfluenteMgl");
			}
			if (entity.getHuarticridisedboEfluenteEsperadoMgl() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticridisedboEfluenteEsperadoMgl(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticridisedboEfluenteEsperadoMgl");
			}
			if (entity.getHuarticulos() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getHuarticulos(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulos");
			}
			if (entity.getHuarticuloscargaHidraulicaCmd() != null && Utilities.checkNumberAndCheckWithPrecisionAndScale(
					"" + entity.getHuarticuloscargaHidraulicaCmd(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticuloscargaHidraulicaCmd");
			}
			if (entity.getHuarticuloscargaHidraulicaCmd2() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticuloscargaHidraulicaCmd2(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticuloscargaHidraulicaCmd2");
			}
			if (entity.getHuarticulosconstanteCorregidaParaTemperaturaND1() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticulosconstanteCorregidaParaTemperaturaND1(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulosconstanteCorregidaParaTemperaturaND1");
			}
			if (entity.getHuarticulosconstantePara20gcND1() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticulosconstantePara20gcND1(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulosconstantePara20gcND1");
			}
			if (entity.getHuarticulosdboEfluenteGm3() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getHuarticulosdboEfluenteGm3(), 8,
							4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulosdboEfluenteGm3");
			}
			if (entity.getHuarticuloslargoM() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getHuarticuloslargoM(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticuloslargoM");
			}
			if (entity.getHuarticulosnitrogenoAmoniacalEfluenteMgl() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticulosnitrogenoAmoniacalEfluenteMgl(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulosnitr�genoAmoniacalEfluenteMgl");
			}
			if (entity.getHuarticulosnoColiformesFecales100MlEfluente() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticulosnoColiformesFecales100MlEfluente(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulosnoColiformesFecales100MlEfluente");
			}
			if (entity.getHuarticulosnoColiformesFecales100MlEfluente2() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticulosnoColiformesFecales100MlEfluente2(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulosnoColiformesFecales100MlEfluente2");
			}
			if (entity.getHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException(
						"huarticulosporcentajeOcupadoPorLasRaicesEnElLecho");
			}
			if (entity.getHuarticulosrelacionLargoancho() != null && Utilities.checkNumberAndCheckWithPrecisionAndScale(
					"" + entity.getHuarticulosrelacionLargoancho(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulosrelacionLargoancho");
			}
			if (entity.getHuarticulosremocionColiformesFecalesPorcen() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticulosremocionColiformesFecalesPorcen(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulosremocionColiformesFecalesPorcen");
			}
			if (entity.getHuarticulosremocionColiformesFecalesPorcen2() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticulosremocionColiformesFecalesPorcen2(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulosremocionColiformesFecalesPorcen2");
			}
			if (entity.getHuarticulosremocionDbo5Porcen() != null && Utilities.checkNumberAndCheckWithPrecisionAndScale(
					"" + entity.getHuarticulosremocionDbo5Porcen(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulosremocionDbo5Porcen");
			}
			if (entity.getHuarticulosremocionNPorcen() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getHuarticulosremocionNPorcen(),
							8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulosremocionNPorcen");
			}
			if (entity.getHuarticulosremocionSstPorcen() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getHuarticulosremocionSstPorcen(),
							8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulosremocionSstPorcen");
			}
			if (entity.getHuarticulosremocionSstPorcen2() != null && Utilities.checkNumberAndCheckWithPrecisionAndScale(
					"" + entity.getHuarticulosremocionSstPorcen2(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulosremocionSstPorcen2");
			}
			if (entity.getHuarticulosstEfluenteMgl() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getHuarticulosstEfluenteMgl(), 8,
							4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulosstEfluenteMgl");
			}
			if (entity.getHuarticulosstEfluenteMgl2() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getHuarticulosstEfluenteMgl2(), 8,
							4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulosstEfluenteMgl2");
			}
			if (entity.getHuarticulostiempoDeRetencionHidraulicoD() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticulostiempoDeRetencionHidraulicoD(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulostiempoDeRetencionHidraulicoD");
			}
			if (entity.getHuarticulostiempoDeRetencionHidraulicoD2() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuarticulostiempoDeRetencionHidraulicoD2(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huarticulostiempoDeRetencionHidraulicoD2");
			}
			if (entity.getHuartidatosentraalturaDelMedioM() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuartidatosentraalturaDelMedioM(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huartidatosentraalturaDelMedioM");
			}
			if (entity.getHuartidatosentraconductividadHidraulicaDelLechoM3m2d() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuartidatosentraconductividadHidraulicaDelLechoM3m2d(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException(
						"huartidatosentraconductividadHidraulicaDelLechoM3m2d");
			}
			if (entity.getHuartidatosentraconstantePara20gcDboD1() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuartidatosentraconstantePara20gcDboD1(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huartidatosentraconstantePara20gcDboD1");
			}
			if (entity.getHuartidatosentralargoDeLaRaizM() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuartidatosentralargoDeLaRaizM(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huartidatosentralargoDeLaRaizM");
			}
			if (entity.getHuartidatosentrapendiente() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getHuartidatosentrapendiente(), 8,
							4) == false) {
				throw new ZMessManager().new NotValidFormatException("huartidatosentrapendiente");
			}
			if (entity.getHuartidatosentraporosidadDelMedio() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getHuartidatosentraporosidadDelMedio(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huartidatosentraporosidadDelMedio");
			}
			if (entity.getHuartidatosentratemperaturaGc() != null && Utilities.checkNumberAndCheckWithPrecisionAndScale(
					"" + entity.getHuartidatosentratemperaturaGc(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("huartidatosentratemperaturaGc");
			}
			if (entity.getHuartidatosentratipoDeLecho() != null
					&& Utilities.checkWordAndCheckWithlength(entity.getHuartidatosentratipoDeLecho(), 100) == false) {
				throw new ZMessManager().new NotValidFormatException("huartidatosentratipoDeLecho");
			}
			if (entity.getPorcenAdministracion() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getPorcenAdministracion(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("porcenAdministracion");
			}
			if (entity.getPorcenImprevistos() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getPorcenImprevistos(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("porcenImprevistos");
			}
			if (entity.getPorcenIvaSobreUtilidad() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getPorcenIvaSobreUtilidad(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("porcenIvaSobreUtilidad");
			}
			if (entity.getPorcenUtilidad() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getPorcenUtilidad(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("porcenUtilidad");
			}
			if (entity.getSubtotalCostoOcv() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getSubtotalCostoOcv(), 12, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("subtotalCostoOcv");
			}
			if (entity.getSubtotalCostoOcvAdministracion() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getSubtotalCostoOcvAdministracion(), 12, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("subtotalCostoOcvAdministracion");
			}
			if (entity.getSubtotalCostoOcvImprevistos() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getSubtotalCostoOcvImprevistos(),
							12, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("subtotalCostoOcvImprevistos");
			}
			if (entity.getSubtotalCostoOcvIvaEquipos() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getSubtotalCostoOcvIvaEquipos(),
							12, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("subtotalCostoOcvIvaEquipos");
			}
			if (entity.getSubtotalCostoOcvIvaSobreUtilidad() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale(
							"" + entity.getSubtotalCostoOcvIvaSobreUtilidad(), 12, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("subtotalCostoOcvIvaSobreUtilidad");
			}
			if (entity.getSubtotalCostoOcvUtilidad() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getSubtotalCostoOcvUtilidad(), 12,
							4) == false) {
				throw new ZMessManager().new NotValidFormatException("subtotalCostoOcvUtilidad");
			}
			if (entity.getSubtotalRecursos() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getSubtotalRecursos(), 12, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("subtotalRecursos");
			}
			if (entity.getTipoTecnologia() != null
					&& Utilities.checkWordAndCheckWithlength(entity.getTipoTecnologia(), 100) == false) {
				throw new ZMessManager().new NotValidFormatException("tipoTecnologia");
			}
			if (entity.getTotalCostoOcvPrimerAnio() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getTotalCostoOcvPrimerAnio(), 12,
							4) == false) {
				throw new ZMessManager().new NotValidFormatException("totalCostoOcvPrimerAnio");
			}
			if (entity.getTotalCostoOcvPrimerProyectado() != null && Utilities.checkNumberAndCheckWithPrecisionAndScale(
					"" + entity.getTotalCostoOcvPrimerProyectado(), 12, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("totalCostoOcvPrimerProyectado");
			}
			if (entity.getUsruAlturaTotalM() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getUsruAlturaTotalM(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("usruAlturaTotalM");
			}
			if (entity.getUsruAlturaUtilM() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getUsruAlturaUtilM(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("usruAlturaUtilM");
			}
			if (entity.getUsruDistanciaALinderosM() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getUsruDistanciaALinderosM(), 8,
							4) == false) {
				throw new ZMessManager().new NotValidFormatException("usruDistanciaALinderosM");
			}
			if (entity.getUsruEspesorDeLosaM() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getUsruEspesorDeLosaM(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("usruEspesorDeLosaM");
			}
			if (entity.getUsruEspesorDeMurosM() != null && Utilities
					.checkNumberAndCheckWithPrecisionAndScale("" + entity.getUsruEspesorDeMurosM(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("usruEspesorDeMurosM");
			}
			if (entity.getUsruL1M() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getUsruL1M(), 8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("usruL1M");
			}
			if (entity.getUsruProfundidadDeExcavacionM() != null
					&& Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getUsruProfundidadDeExcavacionM(),
							8, 4) == false) {
				throw new ZMessManager().new NotValidFormatException("usruProfundidadDeExcavacionM");
			}

			tecnologiaTratamientoAguaHumedalartificialDAO.update(entity);

			log.debug("update TecnologiaTratamientoAguaHumedalartificial successful");

		} catch (Exception e) {
			log.error("update TecnologiaTratamientoAguaHumedalartificial failed", e);
			throw e;
		} finally {
		}
	}

	@Transactional(readOnly = true)
	public List<TecnologiaTratamientoAguaHumedalartificialDTO> getDataTecnologiaTratamientoAguaHumedalartificial()
			throws Exception {
		try {
			List<TecnologiaTratamientoAguaHumedalartificial> tecnologiaTratamientoAguaHumedalartificial = tecnologiaTratamientoAguaHumedalartificialDAO
					.findAll();

			List<TecnologiaTratamientoAguaHumedalartificialDTO> tecnologiaTratamientoAguaHumedalartificialDTO = new ArrayList<TecnologiaTratamientoAguaHumedalartificialDTO>();
			for (TecnologiaTratamientoAguaHumedalartificial tecnologiaTratamientoAguaHumedalartificialTmp : tecnologiaTratamientoAguaHumedalartificial) {
				TecnologiaTratamientoAguaHumedalartificialDTO tecnologiaTratamientoAguaHumedalartificialDTO2 = new TecnologiaTratamientoAguaHumedalartificialDTO();

				tecnologiaTratamientoAguaHumedalartificialDTO2.setTecnologiaTratamientoAguaId(
						tecnologiaTratamientoAguaHumedalartificialTmp.getTecnologiaTratamientoAguaId());
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setAlternativaStaId(tecnologiaTratamientoAguaHumedalartificialTmp.getAlternativaStaId() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getAlternativaStaId()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setApdcColiformesFecalesPercapitaUfchabdia(tecnologiaTratamientoAguaHumedalartificialTmp
								.getApdcColiformesFecalesPercapitaUfchabdia() != null
										? tecnologiaTratamientoAguaHumedalartificialTmp
												.getApdcColiformesFecalesPercapitaUfchabdia()
										: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setApdcDbo5PercapitaKghabdia(
						tecnologiaTratamientoAguaHumedalartificialTmp.getApdcDbo5PercapitaKghabdia() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getApdcDbo5PercapitaKghabdia()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setApdcDqoPercapitaKghabdia(
						tecnologiaTratamientoAguaHumedalartificialTmp.getApdcDqoPercapitaKghabdia() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getApdcDqoPercapitaKghabdia()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setApdcEcoliPercapitaUfchabdia(
						tecnologiaTratamientoAguaHumedalartificialTmp.getApdcEcoliPercapitaUfchabdia() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getApdcEcoliPercapitaUfchabdia()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setApdcHuevosHelmintosPercapitaHuevosl(
						tecnologiaTratamientoAguaHumedalartificialTmp.getApdcHuevosHelmintosPercapitaHuevosl() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getApdcHuevosHelmintosPercapitaHuevosl()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setApdcNitrogenoTotalPercapitaKghabdia(
						tecnologiaTratamientoAguaHumedalartificialTmp.getApdcNitrogenoTotalPercapitaKghabdia() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getApdcNitrogenoTotalPercapitaKghabdia()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setApdcSstPercapitaKghabdia(
						tecnologiaTratamientoAguaHumedalartificialTmp.getApdcSstPercapitaKghabdia() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getApdcSstPercapitaKghabdia()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setApdcSulfatosPercapitaKghabdia(
						tecnologiaTratamientoAguaHumedalartificialTmp.getApdcSulfatosPercapitaKghabdia() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getApdcSulfatosPercapitaKghabdia()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setCcddDbo5AfluenteKgdia(
						tecnologiaTratamientoAguaHumedalartificialTmp.getCcddDbo5AfluenteKgdia() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getCcddDbo5AfluenteKgdia()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setCcddDqoAfluenteKgdia(
						tecnologiaTratamientoAguaHumedalartificialTmp.getCcddDqoAfluenteKgdia() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getCcddDqoAfluenteKgdia()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setCcddSstAfluenteKgdia(
						tecnologiaTratamientoAguaHumedalartificialTmp.getCcddSstAfluenteKgdia() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getCcddSstAfluenteKgdia()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setCcddTaTemperaturaAmbienteoc(
						tecnologiaTratamientoAguaHumedalartificialTmp.getCcddTaTemperaturaAmbienteoc() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getCcddTaTemperaturaAmbienteoc()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setCcddTitemperaturaAfluenteoc(
						tecnologiaTratamientoAguaHumedalartificialTmp.getCcddTitemperaturaAfluenteoc() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getCcddTitemperaturaAfluenteoc()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setCdaColiformesFecalesUfc100ml(
						tecnologiaTratamientoAguaHumedalartificialTmp.getCdaColiformesFecalesUfc100ml() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getCdaColiformesFecalesUfc100ml()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setCdaDbomgl(tecnologiaTratamientoAguaHumedalartificialTmp.getCdaDbomgl() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getCdaDbomgl()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setCdaDqomlg(tecnologiaTratamientoAguaHumedalartificialTmp.getCdaDqomlg() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getCdaDqomlg()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setCdaEcoliUfc100Ml(tecnologiaTratamientoAguaHumedalartificialTmp.getCdaEcoliUfc100Ml() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getCdaEcoliUfc100Ml()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setCdaHuevosDeHelmintosHuevoslitro(
						tecnologiaTratamientoAguaHumedalartificialTmp.getCdaHuevosDeHelmintosHuevoslitro() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getCdaHuevosDeHelmintosHuevoslitro()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setCdaNitrogenoTotalmgl(
						tecnologiaTratamientoAguaHumedalartificialTmp.getCdaNitrogenoTotalmgl() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getCdaNitrogenoTotalmgl()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setCdaPh(tecnologiaTratamientoAguaHumedalartificialTmp.getCdaPh() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getCdaPh()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setCdaSstmgl(tecnologiaTratamientoAguaHumedalartificialTmp.getCdaSstmgl() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getCdaSstmgl()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setCdaSulfatosmgl(tecnologiaTratamientoAguaHumedalartificialTmp.getCdaSulfatosmgl() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getCdaSulfatosmgl()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setCdaTemperatura(tecnologiaTratamientoAguaHumedalartificialTmp.getCdaTemperatura() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getCdaTemperatura()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setCompania(tecnologiaTratamientoAguaHumedalartificialTmp.getCompania() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getCompania()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setDdAniocenso(tecnologiaTratamientoAguaHumedalartificialTmp.getDdAniocenso() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getDdAniocenso()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setDdAreaComercial(tecnologiaTratamientoAguaHumedalartificialTmp.getDdAreaComercial() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getDdAreaComercial()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setDdAreaIndustrial(tecnologiaTratamientoAguaHumedalartificialTmp.getDdAreaIndustrial() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getDdAreaIndustrial()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setDdAreaInfiltracionHas(
						tecnologiaTratamientoAguaHumedalartificialTmp.getDdAreaInfiltracionHas() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getDdAreaInfiltracionHas()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setDdAreaInstitucionales(
						tecnologiaTratamientoAguaHumedalartificialTmp.getDdAreaInstitucionales() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getDdAreaInstitucionales()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setDdCaudalDeAguasResidualesComerciales(
						tecnologiaTratamientoAguaHumedalartificialTmp.getDdCaudalDeAguasResidualesComerciales() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp
										.getDdCaudalDeAguasResidualesComerciales()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setDdCaudalDeAguasResidualesDomesticas(
						tecnologiaTratamientoAguaHumedalartificialTmp.getDdCaudalDeAguasResidualesDomesticas() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getDdCaudalDeAguasResidualesDomesticas()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setDdCaudalDeAguasResidualesIndustriales(
						tecnologiaTratamientoAguaHumedalartificialTmp.getDdCaudalDeAguasResidualesIndustriales() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp
										.getDdCaudalDeAguasResidualesIndustriales()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setDdCaudalDeAguasResidualesInstitucionales(tecnologiaTratamientoAguaHumedalartificialTmp
								.getDdCaudalDeAguasResidualesInstitucionales() != null
										? tecnologiaTratamientoAguaHumedalartificialTmp
												.getDdCaudalDeAguasResidualesInstitucionales()
										: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setDdCaudalDeInfiltracionLs(
						tecnologiaTratamientoAguaHumedalartificialTmp.getDdCaudalDeInfiltracionLs() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getDdCaudalDeInfiltracionLs()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setDdCaudalTotalDeAguasResiduales(
						tecnologiaTratamientoAguaHumedalartificialTmp.getDdCaudalTotalDeAguasResiduales() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getDdCaudalTotalDeAguasResiduales()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setDdCenso2018(tecnologiaTratamientoAguaHumedalartificialTmp.getDdCenso2018() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getDdCenso2018()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setDdCoberturaDeAlcantarillado(
						tecnologiaTratamientoAguaHumedalartificialTmp.getDdCoberturaDeAlcantarillado() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getDdCoberturaDeAlcantarillado()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setDdDotacionNeta(tecnologiaTratamientoAguaHumedalartificialTmp.getDdDotacionNeta() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getDdDotacionNeta()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setDdFactorDeRetorno(
						tecnologiaTratamientoAguaHumedalartificialTmp.getDdFactorDeRetorno() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getDdFactorDeRetorno()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setDdFactorProduccionDeAguasResidualesComerciales(tecnologiaTratamientoAguaHumedalartificialTmp
								.getDdFactorProduccionDeAguasResidualesComerciales() != null
										? tecnologiaTratamientoAguaHumedalartificialTmp
												.getDdFactorProduccionDeAguasResidualesComerciales()
										: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setDdFactorProduccionDeAguasResidualesIndustriales(
						tecnologiaTratamientoAguaHumedalartificialTmp
								.getDdFactorProduccionDeAguasResidualesIndustriales() != null
										? tecnologiaTratamientoAguaHumedalartificialTmp
												.getDdFactorProduccionDeAguasResidualesIndustriales()
										: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setDdFactorProduccionDeAguasResidualesInstitucionales(
						tecnologiaTratamientoAguaHumedalartificialTmp
								.getDdFactorProduccionDeAguasResidualesInstitucionales() != null
										? tecnologiaTratamientoAguaHumedalartificialTmp
												.getDdFactorProduccionDeAguasResidualesInstitucionales()
										: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setDdInfiltracionLshas(
						tecnologiaTratamientoAguaHumedalartificialTmp.getDdInfiltracionLshas() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getDdInfiltracionLshas()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setDdMunicipio(tecnologiaTratamientoAguaHumedalartificialTmp.getDdMunicipio() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getDdMunicipio()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setDdNumeroDeHabitantesPorVivienda(
						tecnologiaTratamientoAguaHumedalartificialTmp.getDdNumeroDeHabitantesPorVivienda() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getDdNumeroDeHabitantesPorVivienda()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setDdNumeroDeUsuarios(
						tecnologiaTratamientoAguaHumedalartificialTmp.getDdNumeroDeUsuarios() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getDdNumeroDeUsuarios()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setDdPeriodoDeDisenio(
						tecnologiaTratamientoAguaHumedalartificialTmp.getDdPeriodoDeDisenio() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getDdPeriodoDeDisenio()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setDdPlanta(tecnologiaTratamientoAguaHumedalartificialTmp.getDdPlanta() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getDdPlanta()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setDdPoblacionActual(
						tecnologiaTratamientoAguaHumedalartificialTmp.getDdPoblacionActual() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getDdPoblacionActual()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setDdPoblacionEsperada(
						tecnologiaTratamientoAguaHumedalartificialTmp.getDdPoblacionEsperada() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getDdPoblacionEsperada()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setDdQmedioLs(tecnologiaTratamientoAguaHumedalartificialTmp.getDdQmedioLs() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getDdQmedioLs()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setDdTasaGeometrica(tecnologiaTratamientoAguaHumedalartificialTmp.getDdTasaGeometrica() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getDdTasaGeometrica()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setDdcCaudalDeCadaReactor(
						tecnologiaTratamientoAguaHumedalartificialTmp.getDdcCaudalDeCadaReactor() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getDdcCaudalDeCadaReactor()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setDdcCaudalDeDiseniols(
						tecnologiaTratamientoAguaHumedalartificialTmp.getDdcCaudalDeDiseniols() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getDdcCaudalDeDiseniols()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setDdcCaudalMaximols(
						tecnologiaTratamientoAguaHumedalartificialTmp.getDdcCaudalMaximols() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getDdcCaudalMaximols()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setDdcCaudalMediols(tecnologiaTratamientoAguaHumedalartificialTmp.getDdcCaudalMediols() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getDdcCaudalMediols()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setDdcDboMgl(tecnologiaTratamientoAguaHumedalartificialTmp.getDdcDboMgl() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getDdcDboMgl()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setDdcDqoMgl(tecnologiaTratamientoAguaHumedalartificialTmp.getDdcDqoMgl() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getDdcDqoMgl()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setDdcNumeroDeUnidades(
						tecnologiaTratamientoAguaHumedalartificialTmp.getDdcNumeroDeUnidades() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getDdcNumeroDeUnidades()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setDdcSstMgl(tecnologiaTratamientoAguaHumedalartificialTmp.getDdcSstMgl() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getDdcSstMgl()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setEstado(tecnologiaTratamientoAguaHumedalartificialTmp.getEstado() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getEstado()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setFechaCreacion(tecnologiaTratamientoAguaHumedalartificialTmp.getFechaCreacion());
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setFechaModificacion(tecnologiaTratamientoAguaHumedalartificialTmp.getFechaModificacion());
				tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticalculosanchoM(
						tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticalculosanchoM() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticalculosanchoM()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticalculosareaSuperficialM2(
						tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticalculosareaSuperficialM2() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticalculosareaSuperficialM2()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticalculosareaTranversalM2(
						tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticalculosareaTranversalM2() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticalculosareaTranversalM2()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve(
								tecnologiaTratamientoAguaHumedalartificialTmp
										.getHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve() != null
												? tecnologiaTratamientoAguaHumedalartificialTmp
														.getHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve()
												: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1(
								tecnologiaTratamientoAguaHumedalartificialTmp
										.getHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1() != null
												? tecnologiaTratamientoAguaHumedalartificialTmp
														.getHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1()
												: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticalculosconstanteCorregidaParaTemperaturaDboD1(
						tecnologiaTratamientoAguaHumedalartificialTmp
								.getHuarticalculosconstanteCorregidaParaTemperaturaDboD1() != null
										? tecnologiaTratamientoAguaHumedalartificialTmp
												.getHuarticalculosconstanteCorregidaParaTemperaturaDboD1()
										: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticridisealturaDelMedioM(
						tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticridisealturaDelMedioM() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticridisealturaDelMedioM()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticridisecargaHidraulicaCmd(
						tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticridisecargaHidraulicaCmd() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticridisecargaHidraulicaCmd()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticridisecaudalM3d(
						tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticridisecaudalM3d() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticridisecaudalM3d()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticridisedboAfluenteMgl(
						tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticridisedboAfluenteMgl() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticridisedboAfluenteMgl()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticridisedboEfluenteEsperadoMgl(
						tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticridisedboEfluenteEsperadoMgl() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticridisedboEfluenteEsperadoMgl()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setHuarticulos(tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulos() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulos()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticuloscargaHidraulicaCmd(
						tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticuloscargaHidraulicaCmd() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticuloscargaHidraulicaCmd()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticuloscargaHidraulicaCmd2(
						tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticuloscargaHidraulicaCmd2() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticuloscargaHidraulicaCmd2()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticulosconstanteCorregidaParaTemperaturaND1(
						tecnologiaTratamientoAguaHumedalartificialTmp
								.getHuarticulosconstanteCorregidaParaTemperaturaND1() != null
										? tecnologiaTratamientoAguaHumedalartificialTmp
												.getHuarticulosconstanteCorregidaParaTemperaturaND1()
										: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticulosconstantePara20gcND1(
						tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosconstantePara20gcND1() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosconstantePara20gcND1()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticulosdboEfluenteGm3(
						tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosdboEfluenteGm3() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosdboEfluenteGm3()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticuloslargoM(
						tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticuloslargoM() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticuloslargoM()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setHuarticulosnitrogenoAmoniacalEfluenteMgl(tecnologiaTratamientoAguaHumedalartificialTmp
								.getHuarticulosnitrogenoAmoniacalEfluenteMgl() != null
										? tecnologiaTratamientoAguaHumedalartificialTmp
												.getHuarticulosnitrogenoAmoniacalEfluenteMgl()
										: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setHuarticulosnoColiformesFecales100MlEfluente(tecnologiaTratamientoAguaHumedalartificialTmp
								.getHuarticulosnoColiformesFecales100MlEfluente() != null
										? tecnologiaTratamientoAguaHumedalartificialTmp
												.getHuarticulosnoColiformesFecales100MlEfluente()
										: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setHuarticulosnoColiformesFecales100MlEfluente2(tecnologiaTratamientoAguaHumedalartificialTmp
								.getHuarticulosnoColiformesFecales100MlEfluente2() != null
										? tecnologiaTratamientoAguaHumedalartificialTmp
												.getHuarticulosnoColiformesFecales100MlEfluente2()
										: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho(
						tecnologiaTratamientoAguaHumedalartificialTmp
								.getHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho() != null
										? tecnologiaTratamientoAguaHumedalartificialTmp
												.getHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho()
										: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticulosrelacionLargoancho(
						tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosrelacionLargoancho() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosrelacionLargoancho()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setHuarticulosremocionColiformesFecalesPorcen(tecnologiaTratamientoAguaHumedalartificialTmp
								.getHuarticulosremocionColiformesFecalesPorcen() != null
										? tecnologiaTratamientoAguaHumedalartificialTmp
												.getHuarticulosremocionColiformesFecalesPorcen()
										: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setHuarticulosremocionColiformesFecalesPorcen2(tecnologiaTratamientoAguaHumedalartificialTmp
								.getHuarticulosremocionColiformesFecalesPorcen2() != null
										? tecnologiaTratamientoAguaHumedalartificialTmp
												.getHuarticulosremocionColiformesFecalesPorcen2()
										: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticulosremocionDbo5Porcen(
						tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosremocionDbo5Porcen() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosremocionDbo5Porcen()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticulosremocionNPorcen(
						tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosremocionNPorcen() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosremocionNPorcen()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticulosremocionSstPorcen(
						tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosremocionSstPorcen() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosremocionSstPorcen()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticulosremocionSstPorcen2(
						tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosremocionSstPorcen2() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosremocionSstPorcen2()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticulosstEfluenteMgl(
						tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosstEfluenteMgl() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosstEfluenteMgl()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticulosstEfluenteMgl2(
						tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosstEfluenteMgl2() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosstEfluenteMgl2()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setHuarticulostiempoDeRetencionHidraulicoD(tecnologiaTratamientoAguaHumedalartificialTmp
								.getHuarticulostiempoDeRetencionHidraulicoD() != null
										? tecnologiaTratamientoAguaHumedalartificialTmp
												.getHuarticulostiempoDeRetencionHidraulicoD()
										: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setHuarticulostiempoDeRetencionHidraulicoD2(tecnologiaTratamientoAguaHumedalartificialTmp
								.getHuarticulostiempoDeRetencionHidraulicoD2() != null
										? tecnologiaTratamientoAguaHumedalartificialTmp
												.getHuarticulostiempoDeRetencionHidraulicoD2()
										: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setHuartidatosentraalturaDelMedioM(
						tecnologiaTratamientoAguaHumedalartificialTmp.getHuartidatosentraalturaDelMedioM() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getHuartidatosentraalturaDelMedioM()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setHuartidatosentraconductividadHidraulicaDelLechoM3m2d(
						tecnologiaTratamientoAguaHumedalartificialTmp
								.getHuartidatosentraconductividadHidraulicaDelLechoM3m2d() != null
										? tecnologiaTratamientoAguaHumedalartificialTmp
												.getHuartidatosentraconductividadHidraulicaDelLechoM3m2d()
										: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setHuartidatosentraconstantePara20gcDboD1(tecnologiaTratamientoAguaHumedalartificialTmp
								.getHuartidatosentraconstantePara20gcDboD1() != null
										? tecnologiaTratamientoAguaHumedalartificialTmp
												.getHuartidatosentraconstantePara20gcDboD1()
										: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setHuartidatosentralargoDeLaRaizM(
						tecnologiaTratamientoAguaHumedalartificialTmp.getHuartidatosentralargoDeLaRaizM() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getHuartidatosentralargoDeLaRaizM()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setHuartidatosentrapendiente(
						tecnologiaTratamientoAguaHumedalartificialTmp.getHuartidatosentrapendiente() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getHuartidatosentrapendiente()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setHuartidatosentraporosidadDelMedio(
						tecnologiaTratamientoAguaHumedalartificialTmp.getHuartidatosentraporosidadDelMedio() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getHuartidatosentraporosidadDelMedio()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setHuartidatosentratemperaturaGc(
						tecnologiaTratamientoAguaHumedalartificialTmp.getHuartidatosentratemperaturaGc() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getHuartidatosentratemperaturaGc()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setHuartidatosentratipoDeLecho(
						tecnologiaTratamientoAguaHumedalartificialTmp.getHuartidatosentratipoDeLecho() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getHuartidatosentratipoDeLecho()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setPorcenAdministracion(
						tecnologiaTratamientoAguaHumedalartificialTmp.getPorcenAdministracion() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getPorcenAdministracion()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setPorcenImprevistos(
						tecnologiaTratamientoAguaHumedalartificialTmp.getPorcenImprevistos() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getPorcenImprevistos()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setPorcenIvaSobreUtilidad(
						tecnologiaTratamientoAguaHumedalartificialTmp.getPorcenIvaSobreUtilidad() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getPorcenIvaSobreUtilidad()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setPorcenUtilidad(tecnologiaTratamientoAguaHumedalartificialTmp.getPorcenUtilidad() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getPorcenUtilidad()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setSubtotalCostoOcv(tecnologiaTratamientoAguaHumedalartificialTmp.getSubtotalCostoOcv() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getSubtotalCostoOcv()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setSubtotalCostoOcvAdministracion(
						tecnologiaTratamientoAguaHumedalartificialTmp.getSubtotalCostoOcvAdministracion() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getSubtotalCostoOcvAdministracion()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setSubtotalCostoOcvImprevistos(
						tecnologiaTratamientoAguaHumedalartificialTmp.getSubtotalCostoOcvImprevistos() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getSubtotalCostoOcvImprevistos()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setSubtotalCostoOcvIvaEquipos(
						tecnologiaTratamientoAguaHumedalartificialTmp.getSubtotalCostoOcvIvaEquipos() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getSubtotalCostoOcvIvaEquipos()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setSubtotalCostoOcvIvaSobreUtilidad(
						tecnologiaTratamientoAguaHumedalartificialTmp.getSubtotalCostoOcvIvaSobreUtilidad() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getSubtotalCostoOcvIvaSobreUtilidad()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setSubtotalCostoOcvUtilidad(
						tecnologiaTratamientoAguaHumedalartificialTmp.getSubtotalCostoOcvUtilidad() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getSubtotalCostoOcvUtilidad()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setSubtotalRecursos(tecnologiaTratamientoAguaHumedalartificialTmp.getSubtotalRecursos() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getSubtotalRecursos()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setTipoTecnologia(tecnologiaTratamientoAguaHumedalartificialTmp.getTipoTecnologia() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getTipoTecnologia()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setTotalCostoOcvPrimerAnio(
						tecnologiaTratamientoAguaHumedalartificialTmp.getTotalCostoOcvPrimerAnio() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getTotalCostoOcvPrimerAnio()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setTotalCostoOcvPrimerProyectado(
						tecnologiaTratamientoAguaHumedalartificialTmp.getTotalCostoOcvPrimerProyectado() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getTotalCostoOcvPrimerProyectado()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setUsruAlturaTotalM(tecnologiaTratamientoAguaHumedalartificialTmp.getUsruAlturaTotalM() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getUsruAlturaTotalM()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setUsruAlturaUtilM(tecnologiaTratamientoAguaHumedalartificialTmp.getUsruAlturaUtilM() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getUsruAlturaUtilM()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setUsruDistanciaALinderosM(
						tecnologiaTratamientoAguaHumedalartificialTmp.getUsruDistanciaALinderosM() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getUsruDistanciaALinderosM()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setUsruEspesorDeLosaM(
						tecnologiaTratamientoAguaHumedalartificialTmp.getUsruEspesorDeLosaM() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getUsruEspesorDeLosaM()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setUsruEspesorDeMurosM(
						tecnologiaTratamientoAguaHumedalartificialTmp.getUsruEspesorDeMurosM() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getUsruEspesorDeMurosM()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setUsruL1M(tecnologiaTratamientoAguaHumedalartificialTmp.getUsruL1M() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getUsruL1M()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setUsruProfundidadDeExcavacionM(
						tecnologiaTratamientoAguaHumedalartificialTmp.getUsruProfundidadDeExcavacionM() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getUsruProfundidadDeExcavacionM()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setUsuarioDigitacion(
						tecnologiaTratamientoAguaHumedalartificialTmp.getUsuarioDigitacion() != null
								? tecnologiaTratamientoAguaHumedalartificialTmp.getUsuarioDigitacion()
								: null);

				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setFmd((tecnologiaTratamientoAguaHumedalartificialTmp.getFmd() != null)
								? tecnologiaTratamientoAguaHumedalartificialTmp.getFmd()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setFmdCalcu((tecnologiaTratamientoAguaHumedalartificialTmp.getFmdCalcu() != null)
								? tecnologiaTratamientoAguaHumedalartificialTmp.getFmdCalcu()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setFmh((tecnologiaTratamientoAguaHumedalartificialTmp.getFmh() != null)
								? tecnologiaTratamientoAguaHumedalartificialTmp.getFmh()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setFmhCalcu((tecnologiaTratamientoAguaHumedalartificialTmp.getFmhCalcu() != null)
								? tecnologiaTratamientoAguaHumedalartificialTmp.getFmhCalcu()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setFmm((tecnologiaTratamientoAguaHumedalartificialTmp.getFmm() != null)
								? tecnologiaTratamientoAguaHumedalartificialTmp.getFmm()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2
						.setFmmCalcu((tecnologiaTratamientoAguaHumedalartificialTmp.getFmmCalcu() != null)
								? tecnologiaTratamientoAguaHumedalartificialTmp.getFmmCalcu()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setPorcenAdministracion(
						(tecnologiaTratamientoAguaHumedalartificialTmp.getPorcenAdministracion() != null)
								? tecnologiaTratamientoAguaHumedalartificialTmp.getPorcenAdministracion()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setCaudalMaximoDiario(
						(tecnologiaTratamientoAguaHumedalartificialTmp.getCaudalMaximoDiario() != null)
								? tecnologiaTratamientoAguaHumedalartificialTmp.getCaudalMaximoDiario()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setCaudalMaximoHorario(
						(tecnologiaTratamientoAguaHumedalartificialTmp.getCaudalMaximoHorario() != null)
								? tecnologiaTratamientoAguaHumedalartificialTmp.getCaudalMaximoHorario()
								: null);
				tecnologiaTratamientoAguaHumedalartificialDTO2.setCaudalMaximoMensual(
						(tecnologiaTratamientoAguaHumedalartificialTmp.getCaudalMaximoMensual() != null)
								? tecnologiaTratamientoAguaHumedalartificialTmp.getCaudalMaximoMensual()
								: null);

				tecnologiaTratamientoAguaHumedalartificialDTO.add(tecnologiaTratamientoAguaHumedalartificialDTO2);
			}

			return tecnologiaTratamientoAguaHumedalartificialDTO;

		} catch (Exception e) {
			throw e;
		}

	}

	@Transactional(readOnly = true)
	public TecnologiaTratamientoAguaHumedalartificial getTecnologiaTratamientoAguaHumedalartificial(
			Long tecnologiaTratamientoAguaId) throws Exception {

		log.debug("getting TecnologiaTratamientoAguaHumedalartificial instance");

		TecnologiaTratamientoAguaHumedalartificial entity = null;
		try {
			entity = tecnologiaTratamientoAguaHumedalartificialDAO.findById(tecnologiaTratamientoAguaId);
		} catch (Exception e) {
			log.error("get TecnologiaTratamientoAguaHumedalartificial failed", e);
			throw new ZMessManager().new FindingException("TecnologiaTratamientoAguaHumedalartificial");
		} finally {
		}
		return entity;
	}

	@Transactional(readOnly = true)
	public List<TecnologiaTratamientoAguaHumedalartificial> findPageTecnologiaTratamientoAguaHumedalartificial(
			String sortColumnName, boolean sortAscending, int startRow, int maxResults) throws Exception {
		List<TecnologiaTratamientoAguaHumedalartificial> entity = null;
		try {
			entity = tecnologiaTratamientoAguaHumedalartificialDAO.findPage(sortColumnName, sortAscending, startRow,
					maxResults);
		} catch (Exception e) {
			throw new ZMessManager().new FindingException("TecnologiaTratamientoAguaHumedalartificial Count");
		} finally {
		}
		return entity;
	}

	@Transactional(readOnly = true)
	public Long findTotalNumberTecnologiaTratamientoAguaHumedalartificial() throws Exception {
		Long entity = null;
		try {
			entity = tecnologiaTratamientoAguaHumedalartificialDAO.count();
		} catch (Exception e) {
			throw new ZMessManager().new FindingException("TecnologiaTratamientoAguaHumedalartificial Count");
		} finally {
		}
		return entity;
	}

	/**
	 * 
	 * @param varibles                 este arreglo debera tener:
	 * 
	 *                                 [0] = String variable = (String) varibles[i];
	 *                                 representa como se llama la variable en el
	 *                                 pojo
	 * 
	 *                                 [1] = Boolean booVariable = (Boolean)
	 *                                 varibles[i + 1]; representa si el valor
	 *                                 necesita o no ''(comillas simples)usado para
	 *                                 campos de tipo string
	 * 
	 *                                 [2] = Object value = varibles[i + 2];
	 *                                 representa el valor que se va a buscar en la
	 *                                 BD
	 * 
	 *                                 [3] = String comparator = (String) varibles[i
	 *                                 + 3]; representa que tipo de busqueda voy a
	 *                                 hacer.., ejemplo: where nombre=william o
	 *                                 where nombre<>william, en este campo iria el
	 *                                 tipo de comparador que quiero si es = o <>
	 * 
	 *                                 Se itera de 4 en 4..., entonces 4 registros
	 *                                 del arreglo representan 1 busqueda en un
	 *                                 campo, si se ponen mas pues el continuara
	 *                                 buscando en lo que se le ingresen en los
	 *                                 otros 4
	 * 
	 * 
	 * @param variablesBetween
	 * 
	 *                                 la diferencia son estas dos posiciones
	 * 
	 *                                 [0] = String variable = (String) varibles[j];
	 *                                 la variable ne la BD que va a ser buscada en
	 *                                 un rango
	 * 
	 *                                 [1] = Object value = varibles[j + 1]; valor 1
	 *                                 para buscar en un rango
	 * 
	 *                                 [2] = Object value2 = varibles[j + 2]; valor
	 *                                 2 para buscar en un rango ejempolo: a > 1 and
	 *                                 a < 5 --> 1 seria value y 5 seria value2
	 * 
	 *                                 [3] = String comparator1 = (String)
	 *                                 varibles[j + 3]; comparador 1 ejemplo: a
	 *                                 comparator1 1 and a < 5
	 * 
	 *                                 [4] = String comparator2 = (String)
	 *                                 varibles[j + 4]; comparador 2 ejemplo: a
	 *                                 comparador1>1 and a comparador2<5 (el
	 *                                 original: a > 1 and a < 5) *
	 * @param variablesBetweenDates(en este caso solo para mysql) [0] = String
	 *                                 variable = (String) varibles[k]; el nombre de
	 *                                 la variable que hace referencia a una fecha
	 * 
	 *                                 [1] = Object object1 = varibles[k + 2]; fecha
	 *                                 1 a comparar(deben ser dates)
	 * 
	 *                                 [2] = Object object2 = varibles[k + 3]; fecha
	 *                                 2 a comparar(deben ser dates)
	 * 
	 *                                 esto hace un between entre las dos fechas.
	 * 
	 * @return lista con los objetos que se necesiten
	 * @throws Exception
	 */
	@Transactional(readOnly = true)
	public List<TecnologiaTratamientoAguaHumedalartificial> findByCriteria(Object[] variables,
			Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception {
		List<TecnologiaTratamientoAguaHumedalartificial> list = new ArrayList<TecnologiaTratamientoAguaHumedalartificial>();
		String where = new String();
		String tempWhere = new String();
		if (variables != null) {
			for (int i = 0; i < variables.length; i++) {
				if (variables[i] != null && variables[i + 1] != null && variables[i + 2] != null
						&& variables[i + 3] != null) {
					String variable = (String) variables[i];
					Boolean booVariable = (Boolean) variables[i + 1];
					Object value = variables[i + 2];
					String comparator = (String) variables[i + 3];
					if (booVariable.booleanValue()) {
						tempWhere = (tempWhere.length() == 0)
								? ("(model." + variable + " " + comparator + " \'" + value + "\' )")
								: (tempWhere + " AND (model." + variable + " " + comparator + " \'" + value + "\' )");
					} else {
						tempWhere = (tempWhere.length() == 0)
								? ("(model." + variable + " " + comparator + " " + value + " )")
								: (tempWhere + " AND (model." + variable + " " + comparator + " " + value + " )");
					}
				}
				i = i + 3;
			}
		}
		if (variablesBetween != null) {
			for (int j = 0; j < variablesBetween.length; j++) {
				if (variablesBetween[j] != null && variablesBetween[j + 1] != null && variablesBetween[j + 2] != null
						&& variablesBetween[j + 3] != null && variablesBetween[j + 4] != null) {
					String variable = (String) variablesBetween[j];
					Object value = variablesBetween[j + 1];
					Object value2 = variablesBetween[j + 2];
					String comparator1 = (String) variablesBetween[j + 3];
					String comparator2 = (String) variablesBetween[j + 4];
					tempWhere = (tempWhere.length() == 0)
							? ("(" + value + " " + comparator1 + " " + variable + " and " + variable + " " + comparator2
									+ " " + value2 + " )")
							: (tempWhere + " AND (" + value + " " + comparator1 + " " + variable + " and " + variable
									+ " " + comparator2 + " " + value2 + " )");
				}
				j = j + 4;
			}
		}
		if (variablesBetweenDates != null) {
			for (int k = 0; k < variablesBetweenDates.length; k++) {
				if (variablesBetweenDates[k] != null && variablesBetweenDates[k + 1] != null
						&& variablesBetweenDates[k + 2] != null) {
					String variable = (String) variablesBetweenDates[k];
					Object object1 = variablesBetweenDates[k + 1];
					Object object2 = variablesBetweenDates[k + 2];
					String value = null;
					String value2 = null;
					try {
						Date date1 = (Date) object1;
						Date date2 = (Date) object2;
						value = Utilities.formatDateWithoutTimeInAStringForBetweenWhere(date1);
						value2 = Utilities.formatDateWithoutTimeInAStringForBetweenWhere(date2);
					} catch (Exception e) {
						list = null;
						throw e;
					}
					tempWhere = (tempWhere.length() == 0)
							? ("(model." + variable + " between \'" + value + "\' and \'" + value2 + "\')")
							: (tempWhere + " AND (model." + variable + " between \'" + value + "\' and \'" + value2
									+ "\')");
				}
				k = k + 2;
			}
		}
		if (tempWhere.length() == 0) {
			where = null;
		} else {
			where = "(" + tempWhere + ")";
		}
		try {
			list = tecnologiaTratamientoAguaHumedalartificialDAO.findByCriteria(where);
		} catch (Exception e) {
			throw new Exception(e.getMessage());
		} finally {
		}
		return list;
	}
	
	  @Transactional(readOnly = true)
	    public List<TecnologiaTratamientoAguaHumedalartificialDTO> getDataTratamientoAguaHumedalByFiltros( String tipoTecno)
	        throws Exception {
	        try {
	            List<TecnologiaTratamientoAguaHumedalartificial> tecnologiaTratamientoAguaHumedalartificial = tecnologiaTratamientoAguaHumedalartificialDAO.findByCriteria(" case when " + "'"+ tipoTecno +"'" +" = '0' then "+" tipoTecnologia "+ " else " + "'"+ tipoTecno+"'" +" end = tipoTecnologia " );

	            List<TecnologiaTratamientoAguaHumedalartificialDTO> tecnologiaTratamientoAguaHumedalartificialDTO = new ArrayList<TecnologiaTratamientoAguaHumedalartificialDTO>();

	            for (TecnologiaTratamientoAguaHumedalartificial tecnologiaTratamientoAguaHumedalartificialTmp : tecnologiaTratamientoAguaHumedalartificial) {
	            	TecnologiaTratamientoAguaHumedalartificialDTO tecnologiaTratamientoAguaHumedalartificialDTO2 = new TecnologiaTratamientoAguaHumedalartificialDTO();
	                
	            	tecnologiaTratamientoAguaHumedalartificialDTO2.setTecnologiaTratamientoAguaId(
							tecnologiaTratamientoAguaHumedalartificialTmp.getTecnologiaTratamientoAguaId());
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setAlternativaStaId(tecnologiaTratamientoAguaHumedalartificialTmp.getAlternativaStaId() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getAlternativaStaId()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setApdcColiformesFecalesPercapitaUfchabdia(tecnologiaTratamientoAguaHumedalartificialTmp
									.getApdcColiformesFecalesPercapitaUfchabdia() != null
											? tecnologiaTratamientoAguaHumedalartificialTmp
													.getApdcColiformesFecalesPercapitaUfchabdia()
											: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setApdcDbo5PercapitaKghabdia(
							tecnologiaTratamientoAguaHumedalartificialTmp.getApdcDbo5PercapitaKghabdia() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getApdcDbo5PercapitaKghabdia()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setApdcDqoPercapitaKghabdia(
							tecnologiaTratamientoAguaHumedalartificialTmp.getApdcDqoPercapitaKghabdia() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getApdcDqoPercapitaKghabdia()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setApdcEcoliPercapitaUfchabdia(
							tecnologiaTratamientoAguaHumedalartificialTmp.getApdcEcoliPercapitaUfchabdia() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getApdcEcoliPercapitaUfchabdia()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setApdcHuevosHelmintosPercapitaHuevosl(
							tecnologiaTratamientoAguaHumedalartificialTmp.getApdcHuevosHelmintosPercapitaHuevosl() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getApdcHuevosHelmintosPercapitaHuevosl()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setApdcNitrogenoTotalPercapitaKghabdia(
							tecnologiaTratamientoAguaHumedalartificialTmp.getApdcNitrogenoTotalPercapitaKghabdia() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getApdcNitrogenoTotalPercapitaKghabdia()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setApdcSstPercapitaKghabdia(
							tecnologiaTratamientoAguaHumedalartificialTmp.getApdcSstPercapitaKghabdia() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getApdcSstPercapitaKghabdia()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setApdcSulfatosPercapitaKghabdia(
							tecnologiaTratamientoAguaHumedalartificialTmp.getApdcSulfatosPercapitaKghabdia() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getApdcSulfatosPercapitaKghabdia()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setCcddDbo5AfluenteKgdia(
							tecnologiaTratamientoAguaHumedalartificialTmp.getCcddDbo5AfluenteKgdia() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getCcddDbo5AfluenteKgdia()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setCcddDqoAfluenteKgdia(
							tecnologiaTratamientoAguaHumedalartificialTmp.getCcddDqoAfluenteKgdia() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getCcddDqoAfluenteKgdia()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setCcddSstAfluenteKgdia(
							tecnologiaTratamientoAguaHumedalartificialTmp.getCcddSstAfluenteKgdia() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getCcddSstAfluenteKgdia()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setCcddTaTemperaturaAmbienteoc(
							tecnologiaTratamientoAguaHumedalartificialTmp.getCcddTaTemperaturaAmbienteoc() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getCcddTaTemperaturaAmbienteoc()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setCcddTitemperaturaAfluenteoc(
							tecnologiaTratamientoAguaHumedalartificialTmp.getCcddTitemperaturaAfluenteoc() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getCcddTitemperaturaAfluenteoc()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setCdaColiformesFecalesUfc100ml(
							tecnologiaTratamientoAguaHumedalartificialTmp.getCdaColiformesFecalesUfc100ml() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getCdaColiformesFecalesUfc100ml()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setCdaDbomgl(tecnologiaTratamientoAguaHumedalartificialTmp.getCdaDbomgl() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getCdaDbomgl()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setCdaDqomlg(tecnologiaTratamientoAguaHumedalartificialTmp.getCdaDqomlg() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getCdaDqomlg()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setCdaEcoliUfc100Ml(tecnologiaTratamientoAguaHumedalartificialTmp.getCdaEcoliUfc100Ml() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getCdaEcoliUfc100Ml()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setCdaHuevosDeHelmintosHuevoslitro(
							tecnologiaTratamientoAguaHumedalartificialTmp.getCdaHuevosDeHelmintosHuevoslitro() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getCdaHuevosDeHelmintosHuevoslitro()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setCdaNitrogenoTotalmgl(
							tecnologiaTratamientoAguaHumedalartificialTmp.getCdaNitrogenoTotalmgl() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getCdaNitrogenoTotalmgl()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setCdaPh(tecnologiaTratamientoAguaHumedalartificialTmp.getCdaPh() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getCdaPh()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setCdaSstmgl(tecnologiaTratamientoAguaHumedalartificialTmp.getCdaSstmgl() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getCdaSstmgl()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setCdaSulfatosmgl(tecnologiaTratamientoAguaHumedalartificialTmp.getCdaSulfatosmgl() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getCdaSulfatosmgl()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setCdaTemperatura(tecnologiaTratamientoAguaHumedalartificialTmp.getCdaTemperatura() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getCdaTemperatura()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setCompania(tecnologiaTratamientoAguaHumedalartificialTmp.getCompania() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getCompania()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setDdAniocenso(tecnologiaTratamientoAguaHumedalartificialTmp.getDdAniocenso() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getDdAniocenso()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setDdAreaComercial(tecnologiaTratamientoAguaHumedalartificialTmp.getDdAreaComercial() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getDdAreaComercial()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setDdAreaIndustrial(tecnologiaTratamientoAguaHumedalartificialTmp.getDdAreaIndustrial() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getDdAreaIndustrial()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setDdAreaInfiltracionHas(
							tecnologiaTratamientoAguaHumedalartificialTmp.getDdAreaInfiltracionHas() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getDdAreaInfiltracionHas()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setDdAreaInstitucionales(
							tecnologiaTratamientoAguaHumedalartificialTmp.getDdAreaInstitucionales() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getDdAreaInstitucionales()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setDdCaudalDeAguasResidualesComerciales(
							tecnologiaTratamientoAguaHumedalartificialTmp.getDdCaudalDeAguasResidualesComerciales() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp
											.getDdCaudalDeAguasResidualesComerciales()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setDdCaudalDeAguasResidualesDomesticas(
							tecnologiaTratamientoAguaHumedalartificialTmp.getDdCaudalDeAguasResidualesDomesticas() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getDdCaudalDeAguasResidualesDomesticas()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setDdCaudalDeAguasResidualesIndustriales(
							tecnologiaTratamientoAguaHumedalartificialTmp.getDdCaudalDeAguasResidualesIndustriales() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp
											.getDdCaudalDeAguasResidualesIndustriales()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setDdCaudalDeAguasResidualesInstitucionales(tecnologiaTratamientoAguaHumedalartificialTmp
									.getDdCaudalDeAguasResidualesInstitucionales() != null
											? tecnologiaTratamientoAguaHumedalartificialTmp
													.getDdCaudalDeAguasResidualesInstitucionales()
											: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setDdCaudalDeInfiltracionLs(
							tecnologiaTratamientoAguaHumedalartificialTmp.getDdCaudalDeInfiltracionLs() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getDdCaudalDeInfiltracionLs()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setDdCaudalTotalDeAguasResiduales(
							tecnologiaTratamientoAguaHumedalartificialTmp.getDdCaudalTotalDeAguasResiduales() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getDdCaudalTotalDeAguasResiduales()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setDdCenso2018(tecnologiaTratamientoAguaHumedalartificialTmp.getDdCenso2018() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getDdCenso2018()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setDdCoberturaDeAlcantarillado(
							tecnologiaTratamientoAguaHumedalartificialTmp.getDdCoberturaDeAlcantarillado() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getDdCoberturaDeAlcantarillado()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setDdDotacionNeta(tecnologiaTratamientoAguaHumedalartificialTmp.getDdDotacionNeta() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getDdDotacionNeta()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setDdFactorDeRetorno(
							tecnologiaTratamientoAguaHumedalartificialTmp.getDdFactorDeRetorno() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getDdFactorDeRetorno()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setDdFactorProduccionDeAguasResidualesComerciales(tecnologiaTratamientoAguaHumedalartificialTmp
									.getDdFactorProduccionDeAguasResidualesComerciales() != null
											? tecnologiaTratamientoAguaHumedalartificialTmp
													.getDdFactorProduccionDeAguasResidualesComerciales()
											: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setDdFactorProduccionDeAguasResidualesIndustriales(
							tecnologiaTratamientoAguaHumedalartificialTmp
									.getDdFactorProduccionDeAguasResidualesIndustriales() != null
											? tecnologiaTratamientoAguaHumedalartificialTmp
													.getDdFactorProduccionDeAguasResidualesIndustriales()
											: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setDdFactorProduccionDeAguasResidualesInstitucionales(
							tecnologiaTratamientoAguaHumedalartificialTmp
									.getDdFactorProduccionDeAguasResidualesInstitucionales() != null
											? tecnologiaTratamientoAguaHumedalartificialTmp
													.getDdFactorProduccionDeAguasResidualesInstitucionales()
											: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setDdInfiltracionLshas(
							tecnologiaTratamientoAguaHumedalartificialTmp.getDdInfiltracionLshas() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getDdInfiltracionLshas()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setDdMunicipio(tecnologiaTratamientoAguaHumedalartificialTmp.getDdMunicipio() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getDdMunicipio()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setDdNumeroDeHabitantesPorVivienda(
							tecnologiaTratamientoAguaHumedalartificialTmp.getDdNumeroDeHabitantesPorVivienda() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getDdNumeroDeHabitantesPorVivienda()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setDdNumeroDeUsuarios(
							tecnologiaTratamientoAguaHumedalartificialTmp.getDdNumeroDeUsuarios() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getDdNumeroDeUsuarios()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setDdPeriodoDeDisenio(
							tecnologiaTratamientoAguaHumedalartificialTmp.getDdPeriodoDeDisenio() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getDdPeriodoDeDisenio()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setDdPlanta(tecnologiaTratamientoAguaHumedalartificialTmp.getDdPlanta() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getDdPlanta()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setDdPoblacionActual(
							tecnologiaTratamientoAguaHumedalartificialTmp.getDdPoblacionActual() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getDdPoblacionActual()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setDdPoblacionEsperada(
							tecnologiaTratamientoAguaHumedalartificialTmp.getDdPoblacionEsperada() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getDdPoblacionEsperada()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setDdQmedioLs(tecnologiaTratamientoAguaHumedalartificialTmp.getDdQmedioLs() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getDdQmedioLs()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setDdTasaGeometrica(tecnologiaTratamientoAguaHumedalartificialTmp.getDdTasaGeometrica() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getDdTasaGeometrica()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setDdcCaudalDeCadaReactor(
							tecnologiaTratamientoAguaHumedalartificialTmp.getDdcCaudalDeCadaReactor() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getDdcCaudalDeCadaReactor()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setDdcCaudalDeDiseniols(
							tecnologiaTratamientoAguaHumedalartificialTmp.getDdcCaudalDeDiseniols() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getDdcCaudalDeDiseniols()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setDdcCaudalMaximols(
							tecnologiaTratamientoAguaHumedalartificialTmp.getDdcCaudalMaximols() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getDdcCaudalMaximols()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setDdcCaudalMediols(tecnologiaTratamientoAguaHumedalartificialTmp.getDdcCaudalMediols() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getDdcCaudalMediols()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setDdcDboMgl(tecnologiaTratamientoAguaHumedalartificialTmp.getDdcDboMgl() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getDdcDboMgl()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setDdcDqoMgl(tecnologiaTratamientoAguaHumedalartificialTmp.getDdcDqoMgl() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getDdcDqoMgl()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setDdcNumeroDeUnidades(
							tecnologiaTratamientoAguaHumedalartificialTmp.getDdcNumeroDeUnidades() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getDdcNumeroDeUnidades()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setDdcSstMgl(tecnologiaTratamientoAguaHumedalartificialTmp.getDdcSstMgl() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getDdcSstMgl()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setEstado(tecnologiaTratamientoAguaHumedalartificialTmp.getEstado() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getEstado()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setFechaCreacion(tecnologiaTratamientoAguaHumedalartificialTmp.getFechaCreacion());
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setFechaModificacion(tecnologiaTratamientoAguaHumedalartificialTmp.getFechaModificacion());
					tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticalculosanchoM(
							tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticalculosanchoM() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticalculosanchoM()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticalculosareaSuperficialM2(
							tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticalculosareaSuperficialM2() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticalculosareaSuperficialM2()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticalculosareaTranversalM2(
							tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticalculosareaTranversalM2() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticalculosareaTranversalM2()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve(
									tecnologiaTratamientoAguaHumedalartificialTmp
											.getHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve() != null
													? tecnologiaTratamientoAguaHumedalartificialTmp
															.getHuarticalculosconstanteCorregidaParaTemperaturaColifesD1ve()
													: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1(
									tecnologiaTratamientoAguaHumedalartificialTmp
											.getHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1() != null
													? tecnologiaTratamientoAguaHumedalartificialTmp
															.getHuarticalculosconstanteCorregidaParaTemperaturaColiformesD1()
													: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticalculosconstanteCorregidaParaTemperaturaDboD1(
							tecnologiaTratamientoAguaHumedalartificialTmp
									.getHuarticalculosconstanteCorregidaParaTemperaturaDboD1() != null
											? tecnologiaTratamientoAguaHumedalartificialTmp
													.getHuarticalculosconstanteCorregidaParaTemperaturaDboD1()
											: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticridisealturaDelMedioM(
							tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticridisealturaDelMedioM() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticridisealturaDelMedioM()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticridisecargaHidraulicaCmd(
							tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticridisecargaHidraulicaCmd() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticridisecargaHidraulicaCmd()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticridisecaudalM3d(
							tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticridisecaudalM3d() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticridisecaudalM3d()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticridisedboAfluenteMgl(
							tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticridisedboAfluenteMgl() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticridisedboAfluenteMgl()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticridisedboEfluenteEsperadoMgl(
							tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticridisedboEfluenteEsperadoMgl() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticridisedboEfluenteEsperadoMgl()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setHuarticulos(tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulos() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulos()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticuloscargaHidraulicaCmd(
							tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticuloscargaHidraulicaCmd() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticuloscargaHidraulicaCmd()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticuloscargaHidraulicaCmd2(
							tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticuloscargaHidraulicaCmd2() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticuloscargaHidraulicaCmd2()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticulosconstanteCorregidaParaTemperaturaND1(
							tecnologiaTratamientoAguaHumedalartificialTmp
									.getHuarticulosconstanteCorregidaParaTemperaturaND1() != null
											? tecnologiaTratamientoAguaHumedalartificialTmp
													.getHuarticulosconstanteCorregidaParaTemperaturaND1()
											: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticulosconstantePara20gcND1(
							tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosconstantePara20gcND1() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosconstantePara20gcND1()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticulosdboEfluenteGm3(
							tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosdboEfluenteGm3() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosdboEfluenteGm3()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticuloslargoM(
							tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticuloslargoM() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticuloslargoM()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setHuarticulosnitrogenoAmoniacalEfluenteMgl(tecnologiaTratamientoAguaHumedalartificialTmp
									.getHuarticulosnitrogenoAmoniacalEfluenteMgl() != null
											? tecnologiaTratamientoAguaHumedalartificialTmp
													.getHuarticulosnitrogenoAmoniacalEfluenteMgl()
											: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setHuarticulosnoColiformesFecales100MlEfluente(tecnologiaTratamientoAguaHumedalartificialTmp
									.getHuarticulosnoColiformesFecales100MlEfluente() != null
											? tecnologiaTratamientoAguaHumedalartificialTmp
													.getHuarticulosnoColiformesFecales100MlEfluente()
											: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setHuarticulosnoColiformesFecales100MlEfluente2(tecnologiaTratamientoAguaHumedalartificialTmp
									.getHuarticulosnoColiformesFecales100MlEfluente2() != null
											? tecnologiaTratamientoAguaHumedalartificialTmp
													.getHuarticulosnoColiformesFecales100MlEfluente2()
											: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho(
							tecnologiaTratamientoAguaHumedalartificialTmp
									.getHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho() != null
											? tecnologiaTratamientoAguaHumedalartificialTmp
													.getHuarticulosporcentajeOcupadoPorLasRaicesEnElLecho()
											: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticulosrelacionLargoancho(
							tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosrelacionLargoancho() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosrelacionLargoancho()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setHuarticulosremocionColiformesFecalesPorcen(tecnologiaTratamientoAguaHumedalartificialTmp
									.getHuarticulosremocionColiformesFecalesPorcen() != null
											? tecnologiaTratamientoAguaHumedalartificialTmp
													.getHuarticulosremocionColiformesFecalesPorcen()
											: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setHuarticulosremocionColiformesFecalesPorcen2(tecnologiaTratamientoAguaHumedalartificialTmp
									.getHuarticulosremocionColiformesFecalesPorcen2() != null
											? tecnologiaTratamientoAguaHumedalartificialTmp
													.getHuarticulosremocionColiformesFecalesPorcen2()
											: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticulosremocionDbo5Porcen(
							tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosremocionDbo5Porcen() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosremocionDbo5Porcen()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticulosremocionNPorcen(
							tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosremocionNPorcen() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosremocionNPorcen()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticulosremocionSstPorcen(
							tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosremocionSstPorcen() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosremocionSstPorcen()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticulosremocionSstPorcen2(
							tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosremocionSstPorcen2() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosremocionSstPorcen2()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticulosstEfluenteMgl(
							tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosstEfluenteMgl() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosstEfluenteMgl()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setHuarticulosstEfluenteMgl2(
							tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosstEfluenteMgl2() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getHuarticulosstEfluenteMgl2()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setHuarticulostiempoDeRetencionHidraulicoD(tecnologiaTratamientoAguaHumedalartificialTmp
									.getHuarticulostiempoDeRetencionHidraulicoD() != null
											? tecnologiaTratamientoAguaHumedalartificialTmp
													.getHuarticulostiempoDeRetencionHidraulicoD()
											: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setHuarticulostiempoDeRetencionHidraulicoD2(tecnologiaTratamientoAguaHumedalartificialTmp
									.getHuarticulostiempoDeRetencionHidraulicoD2() != null
											? tecnologiaTratamientoAguaHumedalartificialTmp
													.getHuarticulostiempoDeRetencionHidraulicoD2()
											: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setHuartidatosentraalturaDelMedioM(
							tecnologiaTratamientoAguaHumedalartificialTmp.getHuartidatosentraalturaDelMedioM() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getHuartidatosentraalturaDelMedioM()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setHuartidatosentraconductividadHidraulicaDelLechoM3m2d(
							tecnologiaTratamientoAguaHumedalartificialTmp
									.getHuartidatosentraconductividadHidraulicaDelLechoM3m2d() != null
											? tecnologiaTratamientoAguaHumedalartificialTmp
													.getHuartidatosentraconductividadHidraulicaDelLechoM3m2d()
											: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setHuartidatosentraconstantePara20gcDboD1(tecnologiaTratamientoAguaHumedalartificialTmp
									.getHuartidatosentraconstantePara20gcDboD1() != null
											? tecnologiaTratamientoAguaHumedalartificialTmp
													.getHuartidatosentraconstantePara20gcDboD1()
											: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setHuartidatosentralargoDeLaRaizM(
							tecnologiaTratamientoAguaHumedalartificialTmp.getHuartidatosentralargoDeLaRaizM() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getHuartidatosentralargoDeLaRaizM()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setHuartidatosentrapendiente(
							tecnologiaTratamientoAguaHumedalartificialTmp.getHuartidatosentrapendiente() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getHuartidatosentrapendiente()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setHuartidatosentraporosidadDelMedio(
							tecnologiaTratamientoAguaHumedalartificialTmp.getHuartidatosentraporosidadDelMedio() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getHuartidatosentraporosidadDelMedio()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setHuartidatosentratemperaturaGc(
							tecnologiaTratamientoAguaHumedalartificialTmp.getHuartidatosentratemperaturaGc() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getHuartidatosentratemperaturaGc()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setHuartidatosentratipoDeLecho(
							tecnologiaTratamientoAguaHumedalartificialTmp.getHuartidatosentratipoDeLecho() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getHuartidatosentratipoDeLecho()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setPorcenAdministracion(
							tecnologiaTratamientoAguaHumedalartificialTmp.getPorcenAdministracion() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getPorcenAdministracion()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setPorcenImprevistos(
							tecnologiaTratamientoAguaHumedalartificialTmp.getPorcenImprevistos() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getPorcenImprevistos()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setPorcenIvaSobreUtilidad(
							tecnologiaTratamientoAguaHumedalartificialTmp.getPorcenIvaSobreUtilidad() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getPorcenIvaSobreUtilidad()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setPorcenUtilidad(tecnologiaTratamientoAguaHumedalartificialTmp.getPorcenUtilidad() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getPorcenUtilidad()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setSubtotalCostoOcv(tecnologiaTratamientoAguaHumedalartificialTmp.getSubtotalCostoOcv() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getSubtotalCostoOcv()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setSubtotalCostoOcvAdministracion(
							tecnologiaTratamientoAguaHumedalartificialTmp.getSubtotalCostoOcvAdministracion() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getSubtotalCostoOcvAdministracion()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setSubtotalCostoOcvImprevistos(
							tecnologiaTratamientoAguaHumedalartificialTmp.getSubtotalCostoOcvImprevistos() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getSubtotalCostoOcvImprevistos()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setSubtotalCostoOcvIvaEquipos(
							tecnologiaTratamientoAguaHumedalartificialTmp.getSubtotalCostoOcvIvaEquipos() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getSubtotalCostoOcvIvaEquipos()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setSubtotalCostoOcvIvaSobreUtilidad(
							tecnologiaTratamientoAguaHumedalartificialTmp.getSubtotalCostoOcvIvaSobreUtilidad() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getSubtotalCostoOcvIvaSobreUtilidad()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setSubtotalCostoOcvUtilidad(
							tecnologiaTratamientoAguaHumedalartificialTmp.getSubtotalCostoOcvUtilidad() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getSubtotalCostoOcvUtilidad()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setSubtotalRecursos(tecnologiaTratamientoAguaHumedalartificialTmp.getSubtotalRecursos() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getSubtotalRecursos()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setTipoTecnologia(tecnologiaTratamientoAguaHumedalartificialTmp.getTipoTecnologia() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getTipoTecnologia()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setTotalCostoOcvPrimerAnio(
							tecnologiaTratamientoAguaHumedalartificialTmp.getTotalCostoOcvPrimerAnio() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getTotalCostoOcvPrimerAnio()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setTotalCostoOcvPrimerProyectado(
							tecnologiaTratamientoAguaHumedalartificialTmp.getTotalCostoOcvPrimerProyectado() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getTotalCostoOcvPrimerProyectado()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setUsruAlturaTotalM(tecnologiaTratamientoAguaHumedalartificialTmp.getUsruAlturaTotalM() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getUsruAlturaTotalM()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setUsruAlturaUtilM(tecnologiaTratamientoAguaHumedalartificialTmp.getUsruAlturaUtilM() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getUsruAlturaUtilM()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setUsruDistanciaALinderosM(
							tecnologiaTratamientoAguaHumedalartificialTmp.getUsruDistanciaALinderosM() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getUsruDistanciaALinderosM()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setUsruEspesorDeLosaM(
							tecnologiaTratamientoAguaHumedalartificialTmp.getUsruEspesorDeLosaM() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getUsruEspesorDeLosaM()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setUsruEspesorDeMurosM(
							tecnologiaTratamientoAguaHumedalartificialTmp.getUsruEspesorDeMurosM() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getUsruEspesorDeMurosM()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setUsruL1M(tecnologiaTratamientoAguaHumedalartificialTmp.getUsruL1M() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getUsruL1M()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setUsruProfundidadDeExcavacionM(
							tecnologiaTratamientoAguaHumedalartificialTmp.getUsruProfundidadDeExcavacionM() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getUsruProfundidadDeExcavacionM()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setUsuarioDigitacion(
							tecnologiaTratamientoAguaHumedalartificialTmp.getUsuarioDigitacion() != null
									? tecnologiaTratamientoAguaHumedalartificialTmp.getUsuarioDigitacion()
									: null);

					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setFmd((tecnologiaTratamientoAguaHumedalartificialTmp.getFmd() != null)
									? tecnologiaTratamientoAguaHumedalartificialTmp.getFmd()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setFmdCalcu((tecnologiaTratamientoAguaHumedalartificialTmp.getFmdCalcu() != null)
									? tecnologiaTratamientoAguaHumedalartificialTmp.getFmdCalcu()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setFmh((tecnologiaTratamientoAguaHumedalartificialTmp.getFmh() != null)
									? tecnologiaTratamientoAguaHumedalartificialTmp.getFmh()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setFmhCalcu((tecnologiaTratamientoAguaHumedalartificialTmp.getFmhCalcu() != null)
									? tecnologiaTratamientoAguaHumedalartificialTmp.getFmhCalcu()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setFmm((tecnologiaTratamientoAguaHumedalartificialTmp.getFmm() != null)
									? tecnologiaTratamientoAguaHumedalartificialTmp.getFmm()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2
							.setFmmCalcu((tecnologiaTratamientoAguaHumedalartificialTmp.getFmmCalcu() != null)
									? tecnologiaTratamientoAguaHumedalartificialTmp.getFmmCalcu()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setPorcenAdministracion(
							(tecnologiaTratamientoAguaHumedalartificialTmp.getPorcenAdministracion() != null)
									? tecnologiaTratamientoAguaHumedalartificialTmp.getPorcenAdministracion()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setCaudalMaximoDiario(
							(tecnologiaTratamientoAguaHumedalartificialTmp.getCaudalMaximoDiario() != null)
									? tecnologiaTratamientoAguaHumedalartificialTmp.getCaudalMaximoDiario()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setCaudalMaximoHorario(
							(tecnologiaTratamientoAguaHumedalartificialTmp.getCaudalMaximoHorario() != null)
									? tecnologiaTratamientoAguaHumedalartificialTmp.getCaudalMaximoHorario()
									: null);
					tecnologiaTratamientoAguaHumedalartificialDTO2.setCaudalMaximoMensual(
							(tecnologiaTratamientoAguaHumedalartificialTmp.getCaudalMaximoMensual() != null)
									? tecnologiaTratamientoAguaHumedalartificialTmp.getCaudalMaximoMensual()
									: null);

					tecnologiaTratamientoAguaHumedalartificialDTO.add(tecnologiaTratamientoAguaHumedalartificialDTO2);
				}

				return tecnologiaTratamientoAguaHumedalartificialDTO;

			} catch (Exception e) {
				throw e;
			}

		}
	
}
