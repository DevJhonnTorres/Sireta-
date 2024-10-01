package co.com.arcosoft.modelo.control;

import co.com.arcosoft.dataaccess.dao.*;
import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaColectoresDTO;
import co.com.arcosoft.utilities.Utilities;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.context.annotation.Scope;

import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;


/**
* @author Zathura Code Generator http://code.google.com/p/zathura
* www.zathuracode.org
*
*/
@Scope("singleton")
@Service("TecnologiaTratamientoAguaColectoresLogic")
public class TecnologiaTratamientoAguaColectoresLogic
    implements ITecnologiaTratamientoAguaColectoresLogic {
    private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaColectoresLogic.class);

    /**
     * DAO injected by Spring that manages TecnologiaTratamientoAguaColectores entities
     *
     */
    @Autowired
    private ITecnologiaTratamientoAguaColectoresDAO tecnologiaTratamientoAguaColectoresDAO;

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaColectores> getTecnologiaTratamientoAguaColectores()
        throws Exception {
        log.debug("finding all TecnologiaTratamientoAguaColectores instances");

        List<TecnologiaTratamientoAguaColectores> list = new ArrayList<TecnologiaTratamientoAguaColectores>();

        try {
            list = tecnologiaTratamientoAguaColectoresDAO.findAll();
        } catch (Exception e) {
            log.error("finding all TecnologiaTratamientoAguaColectores failed",
                e);
            throw new ZMessManager().new GettingException(ZMessManager.ALL +
                "TecnologiaTratamientoAguaColectores");
        } finally {
        }

        return list;
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void saveTecnologiaTratamientoAguaColectores(
        TecnologiaTratamientoAguaColectores entity) throws Exception {
        log.debug("saving TecnologiaTratamientoAguaColectores instance");

        try {
            if ((entity.getApdcColiformesFecalesPercapitaUfchabdia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getApdcColiformesFecalesPercapitaUfchabdia(), 8,
                        4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "apdcColiformesFecalesPercapitaUfchabdia");
            }

            if ((entity.getApdcDbo5PercapitaKghabdia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getApdcDbo5PercapitaKghabdia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "apdcDbo5PercapitaKghabdia");
            }

            if ((entity.getApdcDqoPercapitaKghabdia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getApdcDqoPercapitaKghabdia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "apdcDqoPercapitaKghabdia");
            }

            if ((entity.getApdcEcoliPercapitaUfchabdia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getApdcEcoliPercapitaUfchabdia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "apdcEcoliPercapitaUfchabdia");
            }

            if ((entity.getApdcHuevosHelmintosPercapitaHuevosl() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getApdcHuevosHelmintosPercapitaHuevosl(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "apdcHuevosHelmintosPercapitaHuevosl");
            }

            if ((entity.getApdcNitrogenoTotalPercapitaKghabdia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getApdcNitrogenoTotalPercapitaKghabdia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "apdcNitrogenoTotalPercapitaKghabdia");
            }

            if ((entity.getApdcSstPercapitaKghabdia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getApdcSstPercapitaKghabdia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "apdcSstPercapitaKghabdia");
            }

            if ((entity.getApdcSulfatosPercapitaKghabdia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getApdcSulfatosPercapitaKghabdia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "apdcSulfatosPercapitaKghabdia");
            }

            if ((entity.getCalculoAreaFinal() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCalculoAreaFinal(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "calculoAreaFinal");
            }

            if ((entity.getCaudalMaximoDiario() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCaudalMaximoDiario(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "caudalMaximoDiario");
            }

            if ((entity.getCaudalMaximoHorario() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCaudalMaximoHorario(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "caudalMaximoHorario");
            }

            if ((entity.getCaudalMaximoMensual() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCaudalMaximoMensual(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "caudalMaximoMensual");
            }

            if ((entity.getCcddDbo5AfluenteKgdia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcddDbo5AfluenteKgdia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccddDbo5AfluenteKgdia");
            }

            if ((entity.getCcddDqoAfluenteKgdia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcddDqoAfluenteKgdia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccddDqoAfluenteKgdia");
            }

            if ((entity.getCcddSstAfluenteKgdia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcddSstAfluenteKgdia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccddSstAfluenteKgdia");
            }

            if ((entity.getCcddTaTemperaturaAmbienteoc() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcddTaTemperaturaAmbienteoc(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccddTaTemperaturaAmbienteoc");
            }

            if ((entity.getCcddTitemperaturaAfluenteoc() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcddTitemperaturaAfluenteoc(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccddTitemperaturaAfluenteoc");
            }

            if ((entity.getCdaColiformesFecalesUfc100ml() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCdaColiformesFecalesUfc100ml(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cdaColiformesFecalesUfc100ml");
            }

            if ((entity.getCdaDbomgl() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCdaDbomgl(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cdaDbomgl");
            }

            if ((entity.getCdaDqomlg() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCdaDqomlg(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cdaDqomlg");
            }

            if ((entity.getCdaEcoliUfc100Ml() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCdaEcoliUfc100Ml(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cdaEcoliUfc100Ml");
            }

            if ((entity.getCdaHuevosDeHelmintosHuevoslitro() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCdaHuevosDeHelmintosHuevoslitro(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cdaHuevosDeHelmintosHuevoslitro");
            }

            if ((entity.getCdaNitrogenoTotalmgl() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCdaNitrogenoTotalmgl(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cdaNitrogenoTotalmgl");
            }

            if ((entity.getCdaPh() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCdaPh(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("cdaPh");
            }

            if ((entity.getCdaSstmgl() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCdaSstmgl(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cdaSstmgl");
            }

            if ((entity.getCdaSulfatosmgl() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCdaSulfatosmgl(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cdaSulfatosmgl");
            }

            if ((entity.getCdaTemperatura() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCdaTemperatura(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cdaTemperatura");
            }

            if ((entity.getDdAniocenso() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdAniocenso(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddAniocenso");
            }

            if ((entity.getDdAreaComercial() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdAreaComercial(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddAreaComercial");
            }

            if ((entity.getDdAreaIndustrial() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdAreaIndustrial(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddAreaIndustrial");
            }

            if ((entity.getDdAreaInfiltracionHas() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdAreaInfiltracionHas(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddAreaInfiltracionHas");
            }

            if ((entity.getDdAreaInstitucionales() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdAreaInstitucionales(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddAreaInstitucionales");
            }

            if ((entity.getDdCaudalDeAguasResidualesComerciales() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdCaudalDeAguasResidualesComerciales(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddCaudalDeAguasResidualesComerciales");
            }

            if ((entity.getDdCaudalDeAguasResidualesDomesticas() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdCaudalDeAguasResidualesDomesticas(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddCaudalDeAguasResidualesDomesticas");
            }

            if ((entity.getDdCaudalDeAguasResidualesIndustriales() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdCaudalDeAguasResidualesIndustriales(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddCaudalDeAguasResidualesIndustriales");
            }

            if ((entity.getDdCaudalDeAguasResidualesInstitucionales() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdCaudalDeAguasResidualesInstitucionales(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddCaudalDeAguasResidualesInstitucionales");
            }

            if ((entity.getDdCaudalDeInfiltracionLs() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdCaudalDeInfiltracionLs(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddCaudalDeInfiltracionLs");
            }

            if ((entity.getDdCaudalTotalDeAguasResiduales() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdCaudalTotalDeAguasResiduales(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddCaudalTotalDeAguasResiduales");
            }

            if ((entity.getDdCenso2018() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdCenso2018(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddCenso2018");
            }

            if ((entity.getDdCoberturaDeAlcantarillado() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdCoberturaDeAlcantarillado(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddCoberturaDeAlcantarillado");
            }

            if ((entity.getDdDotacionNeta() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdDotacionNeta(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddDotacionNeta");
            }

            if ((entity.getDdFactorDeRetorno() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdFactorDeRetorno(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddFactorDeRetorno");
            }

            if ((entity.getDdFactorProduccionDeAguasResidualesComerciales() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdFactorProduccionDeAguasResidualesComerciales(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddFactorProduccionDeAguasResidualesComerciales");
            }

            if ((entity.getDdFactorProduccionDeAguasResidualesIndustriales() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdFactorProduccionDeAguasResidualesIndustriales(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddFactorProduccionDeAguasResidualesIndustriales");
            }

            if ((entity.getDdFactorProduccionDeAguasResidualesInstitucionales() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdFactorProduccionDeAguasResidualesInstitucionales(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddFactorProduccionDeAguasResidualesInstitucionales");
            }

            if ((entity.getDdInfiltracionLshas() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdInfiltracionLshas(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddInfiltracionLshas");
            }

            if ((entity.getDdMunicipio() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getDdMunicipio(), 100) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddMunicipio");
            }

            if ((entity.getDdNumeroDeHabitantesPorVivienda() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdNumeroDeHabitantesPorVivienda(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddNumeroDeHabitantesPorVivienda");
            }

            if ((entity.getDdNumeroDeUsuarios() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdNumeroDeUsuarios(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddNumeroDeUsuarios");
            }

            if ((entity.getDdPeriodoDeDisenio() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdPeriodoDeDisenio(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddPeriodoDeDisenio");
            }

            if ((entity.getDdPlanta() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getDdPlanta(), 100) == false)) {
                throw new ZMessManager().new NotValidFormatException("ddPlanta");
            }

            if ((entity.getDdPoblacionActual() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdPoblacionActual(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddPoblacionActual");
            }

            if ((entity.getDdPoblacionEsperada() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdPoblacionEsperada(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddPoblacionEsperada");
            }

            if ((entity.getDdQmedioLs() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdQmedioLs(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddQmedioLs");
            }

            if ((entity.getDdTasaGeometrica() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdTasaGeometrica(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddTasaGeometrica");
            }

            if ((entity.getDdcCaudalDeCadaReactor() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdcCaudalDeCadaReactor(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddcCaudalDeCadaReactor");
            }

            if ((entity.getDdcCaudalDeDiseniols() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdcCaudalDeDiseniols(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddcCaudalDeDiseniols");
            }

            if ((entity.getDdcCaudalMaximols() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdcCaudalMaximols(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddcCaudalMaximols");
            }

            if ((entity.getDdcCaudalMediols() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdcCaudalMediols(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddcCaudalMediols");
            }

            if ((entity.getDdcDboMgl() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdcDboMgl(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddcDboMgl");
            }

            if ((entity.getDdcDqoMgl() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdcDqoMgl(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddcDqoMgl");
            }

            if ((entity.getDdcNumeroDeUnidades() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdcNumeroDeUnidades(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddcNumeroDeUnidades");
            }

            if ((entity.getDdcSstMgl() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdcSstMgl(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddcSstMgl");
            }

            if ((entity.getDistanciaLinderosParaarea() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDistanciaLinderosParaarea(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "distanciaLinderosParaarea");
            }

            if ((entity.getEstado() != null) &&
                    (Utilities.checkWordAndCheckWithlength(entity.getEstado(), 1) == false)) {
                throw new ZMessManager().new NotValidFormatException("estado");
            }

            if ((entity.getFmd() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFmd(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("fmd");
            }

            if ((entity.getFmdCalcu() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFmdCalcu(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("fmdCalcu");
            }

            if ((entity.getFmh() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFmh(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("fmh");
            }

            if ((entity.getFmhCalcu() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFmhCalcu(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("fmhCalcu");
            }

            if ((entity.getFmm() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFmm(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("fmm");
            }

            if ((entity.getFmmCalcu() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFmmCalcu(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("fmmCalcu");
            }

            if ((entity.getLcolectoresAlturaDeExcesoEntibado() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresAlturaDeExcesoEntibado(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresAlturaDeExcesoEntibado");
            }

            if ((entity.getLcolectoresAnchoDeLaExcavacion() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresAnchoDeLaExcavacion(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresAnchoDeLaExcavacion");
            }

            if ((entity.getLcolectoresCaidaEnCamara() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresCaidaEnCamara(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresCaidaEnCamara");
            }

            if ((entity.getLcolectoresCaidaPorPendiente() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresCaidaPorPendiente(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresCaidaPorPendiente");
            }

            if ((entity.getLcolectoresCaidaTotal() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresCaidaTotal(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresCaidaTotal");
            }

            if ((entity.getLcolectoresCaidasEnCamaras() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresCaidasEnCamaras(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresCaidasEnCamaras");
            }

            if ((entity.getLcolectoresCamaras1525() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresCamaras1525(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresCamaras1525");
            }

            if ((entity.getLcolectoresCamaras2535() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresCamaras2535(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresCamaras2535");
            }

            if ((entity.getLcolectoresCamarasDe3540() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresCamarasDe3540(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresCamarasDe3540");
            }

            if ((entity.getLcolectoresCamrasDeMayor45() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresCamrasDeMayor45(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresCamrasDeMayor45");
            }

            if ((entity.getLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar");
            }

            if ((entity.getLcolectoresDiametroCalculado() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresDiametroCalculado(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresDiametroCalculado");
            }

            if ((entity.getLcolectoresDiametroComercialSeleccionado() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresDiametroComercialSeleccionado(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresDiametroComercialSeleccionado");
            }

            if ((entity.getLcolectoresDiametroExterno() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresDiametroExterno(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresDiametroExterno");
            }

            if ((entity.getLcolectoresDiasDeBombeoDeAgua() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresDiasDeBombeoDeAgua(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresDiasDeBombeoDeAgua");
            }

            if ((entity.getLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresDistDelPfinalDeRecoleccionASitioDePlanta");
            }

            if ((entity.getLcolectoresEntibados() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresEntibados(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresEntibados");
            }

            if ((entity.getLcolectoresFranjaTuberia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresFranjaTuberia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresFranjaTuberia");
            }

            if ((entity.getLcolectoresLongitudDeEntibado() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresLongitudDeEntibado(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresLongitudDeEntibado");
            }

            if ((entity.getLcolectoresNAsumido() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresNAsumido(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresNAsumido");
            }

            if ((entity.getLcolectoresNumeroDeCamarasEstimado() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresNumeroDeCamarasEstimado(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresNumeroDeCamarasEstimado");
            }

            if ((entity.getLcolectoresPorcDeLongitudDeExcavacionAMaquina() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresPorcDeLongitudDeExcavacionAMaquina(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresPorcDeLongitudDeExcavacionAMaquina");
            }

            if ((entity.getLcolectoresPorcDeLongitudDeExcavacionBajoAgua() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresPorcDeLongitudDeExcavacionBajoAgua(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresPorcDeLongitudDeExcavacionBajoAgua");
            }

            if ((entity.getLcolectoresPorcDeLongitudDeExcavacionEnSeco() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresPorcDeLongitudDeExcavacionEnSeco(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresPorcDeLongitudDeExcavacionEnSeco");
            }

            if ((entity.getLcolectoresPorcDeLongitudDeExcavacionManual() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresPorcDeLongitudDeExcavacionManual(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresPorcDeLongitudDeExcavacionManual");
            }

            if ((entity.getLcolectoresProfundidadDeLlegada() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresProfundidadDeLlegada(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresProfundidadDeLlegada");
            }

            if ((entity.getLcolectoresProfundidadInicialColectorFinal() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresProfundidadInicialColectorFinal(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresProfundidadInicialColectorFinal");
            }

            if ((entity.getLcolectoresQTuboLleno() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresQTuboLleno(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresQTuboLleno");
            }

            if ((entity.getLcolectoresRelacionQQ() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresRelacionQQ(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresRelacionQQ");
            }

            if ((entity.getLcolectoresRelacionYDAdoptada() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresRelacionYDAdoptada(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresRelacionYDAdoptada");
            }

            if ((entity.getLcolectoresSAsumidaPendienteDeLaTuberia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresSAsumidaPendienteDeLaTuberia(), 8,
                        4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresSAsumidaPendienteDeLaTuberia");
            }

            if ((entity.getLcolectoresSeccionesDeCamaras() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresSeccionesDeCamaras(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresSeccionesDeCamaras");
            }

            if ((entity.getPorcenAdministracion() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPorcenAdministracion(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "porcenAdministracion");
            }

            if ((entity.getPorcenImprevistos() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPorcenImprevistos(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "porcenImprevistos");
            }

            if ((entity.getPorcenIvaSobreUtilidad() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPorcenIvaSobreUtilidad(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "porcenIvaSobreUtilidad");
            }

            if ((entity.getPorcenUtilidad() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPorcenUtilidad(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "porcenUtilidad");
            }

            if ((entity.getSubtotalCostoOcv() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSubtotalCostoOcv(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "subtotalCostoOcv");
            }

            if ((entity.getSubtotalCostoOcvAdministracion() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSubtotalCostoOcvAdministracion(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "subtotalCostoOcvAdministracion");
            }

            if ((entity.getSubtotalCostoOcvImprevistos() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSubtotalCostoOcvImprevistos(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "subtotalCostoOcvImprevistos");
            }

            if ((entity.getSubtotalCostoOcvIvaEquipos() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSubtotalCostoOcvIvaEquipos(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "subtotalCostoOcvIvaEquipos");
            }

            if ((entity.getSubtotalCostoOcvIvaSobreUtilidad() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSubtotalCostoOcvIvaSobreUtilidad(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "subtotalCostoOcvIvaSobreUtilidad");
            }

            if ((entity.getSubtotalCostoOcvUtilidad() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSubtotalCostoOcvUtilidad(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "subtotalCostoOcvUtilidad");
            }

            if ((entity.getSubtotalRecursos() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSubtotalRecursos(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "subtotalRecursos");
            }

            if ((entity.getTipoTecnologia() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getTipoTecnologia(), 100) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tipoTecnologia");
            }

            if ((entity.getTotalCostoOcvPrimerAnio() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTotalCostoOcvPrimerAnio(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "totalCostoOcvPrimerAnio");
            }

            if ((entity.getTotalCostoOcvPrimerProyectado() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTotalCostoOcvPrimerProyectado(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "totalCostoOcvPrimerProyectado");
            }

          
            tecnologiaTratamientoAguaColectoresDAO.save(entity);

            log.debug("save TecnologiaTratamientoAguaColectores successful");
        } catch (Exception e) {
            log.error("save TecnologiaTratamientoAguaColectores failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void deleteTecnologiaTratamientoAguaColectores(
        TecnologiaTratamientoAguaColectores entity) throws Exception {
        log.debug("deleting TecnologiaTratamientoAguaColectores instance");

        if (entity == null) {
            throw new ZMessManager().new NullEntityExcepcion(
                "TecnologiaTratamientoAguaColectores");
        }

        if (entity.getTecnologiaTratamientoAguaId() == null) {
            throw new ZMessManager().new EmptyFieldException(
                "tecnologiaTratamientoAguaId");
        }

        try {
            tecnologiaTratamientoAguaColectoresDAO.delete(entity);

            log.debug("delete TecnologiaTratamientoAguaColectores successful");
        } catch (Exception e) {
            log.error("delete TecnologiaTratamientoAguaColectores failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void updateTecnologiaTratamientoAguaColectores(
        TecnologiaTratamientoAguaColectores entity) throws Exception {
        log.debug("updating TecnologiaTratamientoAguaColectores instance");

        try {
            if (entity == null) {
                throw new ZMessManager().new NullEntityExcepcion(
                    "TecnologiaTratamientoAguaColectores");
            }

            if ((entity.getApdcColiformesFecalesPercapitaUfchabdia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getApdcColiformesFecalesPercapitaUfchabdia(), 8,
                        4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "apdcColiformesFecalesPercapitaUfchabdia");
            }

            if ((entity.getApdcDbo5PercapitaKghabdia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getApdcDbo5PercapitaKghabdia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "apdcDbo5PercapitaKghabdia");
            }

            if ((entity.getApdcDqoPercapitaKghabdia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getApdcDqoPercapitaKghabdia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "apdcDqoPercapitaKghabdia");
            }

            if ((entity.getApdcEcoliPercapitaUfchabdia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getApdcEcoliPercapitaUfchabdia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "apdcEcoliPercapitaUfchabdia");
            }

            if ((entity.getApdcHuevosHelmintosPercapitaHuevosl() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getApdcHuevosHelmintosPercapitaHuevosl(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "apdcHuevosHelmintosPercapitaHuevosl");
            }

            if ((entity.getApdcNitrogenoTotalPercapitaKghabdia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getApdcNitrogenoTotalPercapitaKghabdia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "apdcNitrogenoTotalPercapitaKghabdia");
            }

            if ((entity.getApdcSstPercapitaKghabdia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getApdcSstPercapitaKghabdia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "apdcSstPercapitaKghabdia");
            }

            if ((entity.getApdcSulfatosPercapitaKghabdia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getApdcSulfatosPercapitaKghabdia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "apdcSulfatosPercapitaKghabdia");
            }

            if ((entity.getCalculoAreaFinal() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCalculoAreaFinal(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "calculoAreaFinal");
            }

            if ((entity.getCaudalMaximoDiario() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCaudalMaximoDiario(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "caudalMaximoDiario");
            }

            if ((entity.getCaudalMaximoHorario() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCaudalMaximoHorario(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "caudalMaximoHorario");
            }

            if ((entity.getCaudalMaximoMensual() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCaudalMaximoMensual(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "caudalMaximoMensual");
            }

            if ((entity.getCcddDbo5AfluenteKgdia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcddDbo5AfluenteKgdia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccddDbo5AfluenteKgdia");
            }

            if ((entity.getCcddDqoAfluenteKgdia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcddDqoAfluenteKgdia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccddDqoAfluenteKgdia");
            }

            if ((entity.getCcddSstAfluenteKgdia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcddSstAfluenteKgdia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccddSstAfluenteKgdia");
            }

            if ((entity.getCcddTaTemperaturaAmbienteoc() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcddTaTemperaturaAmbienteoc(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccddTaTemperaturaAmbienteoc");
            }

            if ((entity.getCcddTitemperaturaAfluenteoc() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcddTitemperaturaAfluenteoc(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccddTitemperaturaAfluenteoc");
            }

            if ((entity.getCdaColiformesFecalesUfc100ml() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCdaColiformesFecalesUfc100ml(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cdaColiformesFecalesUfc100ml");
            }

            if ((entity.getCdaDbomgl() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCdaDbomgl(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cdaDbomgl");
            }

            if ((entity.getCdaDqomlg() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCdaDqomlg(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cdaDqomlg");
            }

            if ((entity.getCdaEcoliUfc100Ml() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCdaEcoliUfc100Ml(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cdaEcoliUfc100Ml");
            }

            if ((entity.getCdaHuevosDeHelmintosHuevoslitro() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCdaHuevosDeHelmintosHuevoslitro(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cdaHuevosDeHelmintosHuevoslitro");
            }

            if ((entity.getCdaNitrogenoTotalmgl() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCdaNitrogenoTotalmgl(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cdaNitrogenoTotalmgl");
            }

            if ((entity.getCdaPh() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCdaPh(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("cdaPh");
            }

            if ((entity.getCdaSstmgl() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCdaSstmgl(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cdaSstmgl");
            }

            if ((entity.getCdaSulfatosmgl() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCdaSulfatosmgl(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cdaSulfatosmgl");
            }

            if ((entity.getCdaTemperatura() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCdaTemperatura(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cdaTemperatura");
            }

            if ((entity.getDdAniocenso() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdAniocenso(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddAniocenso");
            }

            if ((entity.getDdAreaComercial() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdAreaComercial(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddAreaComercial");
            }

            if ((entity.getDdAreaIndustrial() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdAreaIndustrial(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddAreaIndustrial");
            }

            if ((entity.getDdAreaInfiltracionHas() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdAreaInfiltracionHas(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddAreaInfiltracionHas");
            }

            if ((entity.getDdAreaInstitucionales() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdAreaInstitucionales(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddAreaInstitucionales");
            }

            if ((entity.getDdCaudalDeAguasResidualesComerciales() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdCaudalDeAguasResidualesComerciales(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddCaudalDeAguasResidualesComerciales");
            }

            if ((entity.getDdCaudalDeAguasResidualesDomesticas() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdCaudalDeAguasResidualesDomesticas(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddCaudalDeAguasResidualesDomesticas");
            }

            if ((entity.getDdCaudalDeAguasResidualesIndustriales() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdCaudalDeAguasResidualesIndustriales(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddCaudalDeAguasResidualesIndustriales");
            }

            if ((entity.getDdCaudalDeAguasResidualesInstitucionales() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdCaudalDeAguasResidualesInstitucionales(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddCaudalDeAguasResidualesInstitucionales");
            }

            if ((entity.getDdCaudalDeInfiltracionLs() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdCaudalDeInfiltracionLs(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddCaudalDeInfiltracionLs");
            }

            if ((entity.getDdCaudalTotalDeAguasResiduales() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdCaudalTotalDeAguasResiduales(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddCaudalTotalDeAguasResiduales");
            }

            if ((entity.getDdCenso2018() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdCenso2018(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddCenso2018");
            }

            if ((entity.getDdCoberturaDeAlcantarillado() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdCoberturaDeAlcantarillado(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddCoberturaDeAlcantarillado");
            }

            if ((entity.getDdDotacionNeta() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdDotacionNeta(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddDotacionNeta");
            }

            if ((entity.getDdFactorDeRetorno() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdFactorDeRetorno(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddFactorDeRetorno");
            }

            if ((entity.getDdFactorProduccionDeAguasResidualesComerciales() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdFactorProduccionDeAguasResidualesComerciales(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddFactorProduccionDeAguasResidualesComerciales");
            }

            if ((entity.getDdFactorProduccionDeAguasResidualesIndustriales() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdFactorProduccionDeAguasResidualesIndustriales(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddFactorProduccionDeAguasResidualesIndustriales");
            }

            if ((entity.getDdFactorProduccionDeAguasResidualesInstitucionales() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdFactorProduccionDeAguasResidualesInstitucionales(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddFactorProduccionDeAguasResidualesInstitucionales");
            }

            if ((entity.getDdInfiltracionLshas() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdInfiltracionLshas(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddInfiltracionLshas");
            }

            if ((entity.getDdMunicipio() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getDdMunicipio(), 100) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddMunicipio");
            }

            if ((entity.getDdNumeroDeHabitantesPorVivienda() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdNumeroDeHabitantesPorVivienda(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddNumeroDeHabitantesPorVivienda");
            }

            if ((entity.getDdNumeroDeUsuarios() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdNumeroDeUsuarios(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddNumeroDeUsuarios");
            }

            if ((entity.getDdPeriodoDeDisenio() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdPeriodoDeDisenio(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddPeriodoDeDisenio");
            }

            if ((entity.getDdPlanta() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getDdPlanta(), 100) == false)) {
                throw new ZMessManager().new NotValidFormatException("ddPlanta");
            }

            if ((entity.getDdPoblacionActual() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdPoblacionActual(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddPoblacionActual");
            }

            if ((entity.getDdPoblacionEsperada() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdPoblacionEsperada(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddPoblacionEsperada");
            }

            if ((entity.getDdQmedioLs() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdQmedioLs(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddQmedioLs");
            }

            if ((entity.getDdTasaGeometrica() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdTasaGeometrica(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddTasaGeometrica");
            }

            if ((entity.getDdcCaudalDeCadaReactor() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdcCaudalDeCadaReactor(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddcCaudalDeCadaReactor");
            }

            if ((entity.getDdcCaudalDeDiseniols() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdcCaudalDeDiseniols(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddcCaudalDeDiseniols");
            }

            if ((entity.getDdcCaudalMaximols() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdcCaudalMaximols(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddcCaudalMaximols");
            }

            if ((entity.getDdcCaudalMediols() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdcCaudalMediols(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddcCaudalMediols");
            }

            if ((entity.getDdcDboMgl() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdcDboMgl(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddcDboMgl");
            }

            if ((entity.getDdcDqoMgl() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdcDqoMgl(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddcDqoMgl");
            }

            if ((entity.getDdcNumeroDeUnidades() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdcNumeroDeUnidades(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddcNumeroDeUnidades");
            }

            if ((entity.getDdcSstMgl() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDdcSstMgl(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ddcSstMgl");
            }

            if ((entity.getDistanciaLinderosParaarea() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDistanciaLinderosParaarea(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "distanciaLinderosParaarea");
            }

            if ((entity.getEstado() != null) &&
                    (Utilities.checkWordAndCheckWithlength(entity.getEstado(), 1) == false)) {
                throw new ZMessManager().new NotValidFormatException("estado");
            }

            if ((entity.getFmd() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFmd(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("fmd");
            }

            if ((entity.getFmdCalcu() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFmdCalcu(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("fmdCalcu");
            }

            if ((entity.getFmh() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFmh(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("fmh");
            }

            if ((entity.getFmhCalcu() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFmhCalcu(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("fmhCalcu");
            }

            if ((entity.getFmm() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFmm(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("fmm");
            }

            if ((entity.getFmmCalcu() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFmmCalcu(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("fmmCalcu");
            }

            if ((entity.getLcolectoresAlturaDeExcesoEntibado() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresAlturaDeExcesoEntibado(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresAlturaDeExcesoEntibado");
            }

            if ((entity.getLcolectoresAnchoDeLaExcavacion() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresAnchoDeLaExcavacion(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresAnchoDeLaExcavacion");
            }

            if ((entity.getLcolectoresCaidaEnCamara() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresCaidaEnCamara(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresCaidaEnCamara");
            }

            if ((entity.getLcolectoresCaidaPorPendiente() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresCaidaPorPendiente(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresCaidaPorPendiente");
            }

            if ((entity.getLcolectoresCaidaTotal() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresCaidaTotal(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresCaidaTotal");
            }

            if ((entity.getLcolectoresCaidasEnCamaras() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresCaidasEnCamaras(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresCaidasEnCamaras");
            }

            if ((entity.getLcolectoresCamaras1525() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresCamaras1525(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresCamaras1525");
            }

            if ((entity.getLcolectoresCamaras2535() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresCamaras2535(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresCamaras2535");
            }

            if ((entity.getLcolectoresCamarasDe3540() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresCamarasDe3540(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresCamarasDe3540");
            }

            if ((entity.getLcolectoresCamrasDeMayor45() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresCamrasDeMayor45(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresCamrasDeMayor45");
            }

            if ((entity.getLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar");
            }

            if ((entity.getLcolectoresDiametroCalculado() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresDiametroCalculado(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresDiametroCalculado");
            }

            if ((entity.getLcolectoresDiametroComercialSeleccionado() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresDiametroComercialSeleccionado(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresDiametroComercialSeleccionado");
            }

            if ((entity.getLcolectoresDiametroExterno() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresDiametroExterno(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresDiametroExterno");
            }

            if ((entity.getLcolectoresDiasDeBombeoDeAgua() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresDiasDeBombeoDeAgua(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresDiasDeBombeoDeAgua");
            }

            if ((entity.getLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresDistDelPfinalDeRecoleccionASitioDePlanta");
            }

            if ((entity.getLcolectoresEntibados() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresEntibados(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresEntibados");
            }

            if ((entity.getLcolectoresFranjaTuberia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresFranjaTuberia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresFranjaTuberia");
            }

            if ((entity.getLcolectoresLongitudDeEntibado() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresLongitudDeEntibado(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresLongitudDeEntibado");
            }

            if ((entity.getLcolectoresNAsumido() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresNAsumido(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresNAsumido");
            }

            if ((entity.getLcolectoresNumeroDeCamarasEstimado() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresNumeroDeCamarasEstimado(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresNumeroDeCamarasEstimado");
            }

            if ((entity.getLcolectoresPorcDeLongitudDeExcavacionAMaquina() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresPorcDeLongitudDeExcavacionAMaquina(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresPorcDeLongitudDeExcavacionAMaquina");
            }

            if ((entity.getLcolectoresPorcDeLongitudDeExcavacionBajoAgua() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresPorcDeLongitudDeExcavacionBajoAgua(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresPorcDeLongitudDeExcavacionBajoAgua");
            }

            if ((entity.getLcolectoresPorcDeLongitudDeExcavacionEnSeco() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresPorcDeLongitudDeExcavacionEnSeco(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresPorcDeLongitudDeExcavacionEnSeco");
            }

            if ((entity.getLcolectoresPorcDeLongitudDeExcavacionManual() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresPorcDeLongitudDeExcavacionManual(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresPorcDeLongitudDeExcavacionManual");
            }

            if ((entity.getLcolectoresProfundidadDeLlegada() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresProfundidadDeLlegada(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresProfundidadDeLlegada");
            }

            if ((entity.getLcolectoresProfundidadInicialColectorFinal() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresProfundidadInicialColectorFinal(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresProfundidadInicialColectorFinal");
            }

            if ((entity.getLcolectoresQTuboLleno() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresQTuboLleno(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresQTuboLleno");
            }

            if ((entity.getLcolectoresRelacionQQ() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresRelacionQQ(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresRelacionQQ");
            }

            if ((entity.getLcolectoresRelacionYDAdoptada() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresRelacionYDAdoptada(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresRelacionYDAdoptada");
            }

            if ((entity.getLcolectoresSAsumidaPendienteDeLaTuberia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresSAsumidaPendienteDeLaTuberia(), 8,
                        4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresSAsumidaPendienteDeLaTuberia");
            }

            if ((entity.getLcolectoresSeccionesDeCamaras() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLcolectoresSeccionesDeCamaras(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lcolectoresSeccionesDeCamaras");
            }

            if ((entity.getPorcenAdministracion() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPorcenAdministracion(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "porcenAdministracion");
            }

            if ((entity.getPorcenImprevistos() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPorcenImprevistos(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "porcenImprevistos");
            }

            if ((entity.getPorcenIvaSobreUtilidad() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPorcenIvaSobreUtilidad(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "porcenIvaSobreUtilidad");
            }

            if ((entity.getPorcenUtilidad() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPorcenUtilidad(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "porcenUtilidad");
            }

            if ((entity.getSubtotalCostoOcv() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSubtotalCostoOcv(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "subtotalCostoOcv");
            }

            if ((entity.getSubtotalCostoOcvAdministracion() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSubtotalCostoOcvAdministracion(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "subtotalCostoOcvAdministracion");
            }

            if ((entity.getSubtotalCostoOcvImprevistos() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSubtotalCostoOcvImprevistos(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "subtotalCostoOcvImprevistos");
            }

            if ((entity.getSubtotalCostoOcvIvaEquipos() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSubtotalCostoOcvIvaEquipos(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "subtotalCostoOcvIvaEquipos");
            }

            if ((entity.getSubtotalCostoOcvIvaSobreUtilidad() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSubtotalCostoOcvIvaSobreUtilidad(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "subtotalCostoOcvIvaSobreUtilidad");
            }

            if ((entity.getSubtotalCostoOcvUtilidad() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSubtotalCostoOcvUtilidad(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "subtotalCostoOcvUtilidad");
            }

            if ((entity.getSubtotalRecursos() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSubtotalRecursos(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "subtotalRecursos");
            }

            if ((entity.getTipoTecnologia() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getTipoTecnologia(), 100) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tipoTecnologia");
            }

            if ((entity.getTotalCostoOcvPrimerAnio() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTotalCostoOcvPrimerAnio(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "totalCostoOcvPrimerAnio");
            }

            if ((entity.getTotalCostoOcvPrimerProyectado() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTotalCostoOcvPrimerProyectado(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "totalCostoOcvPrimerProyectado");
            }

            tecnologiaTratamientoAguaColectoresDAO.update(entity);

            log.debug("update TecnologiaTratamientoAguaColectores successful");
        } catch (Exception e) {
            log.error("update TecnologiaTratamientoAguaColectores failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaColectoresDTO> getDataTecnologiaTratamientoAguaColectores()
        throws Exception {
        try {
            List<TecnologiaTratamientoAguaColectores> tecnologiaTratamientoAguaColectores =
                tecnologiaTratamientoAguaColectoresDAO.findAll();

            List<TecnologiaTratamientoAguaColectoresDTO> tecnologiaTratamientoAguaColectoresDTO =
                new ArrayList<TecnologiaTratamientoAguaColectoresDTO>();

            for (TecnologiaTratamientoAguaColectores tecnologiaTratamientoAguaColectoresTmp : tecnologiaTratamientoAguaColectores) {
                TecnologiaTratamientoAguaColectoresDTO tecnologiaTratamientoAguaColectoresDTO2 =
                    new TecnologiaTratamientoAguaColectoresDTO();

                tecnologiaTratamientoAguaColectoresDTO2.setTecnologiaTratamientoAguaId(tecnologiaTratamientoAguaColectoresTmp.getTecnologiaTratamientoAguaId());
                tecnologiaTratamientoAguaColectoresDTO2.setAlternativaStaId((tecnologiaTratamientoAguaColectoresTmp.getAlternativaStaId() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getAlternativaStaId()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setApdcColiformesFecalesPercapitaUfchabdia((tecnologiaTratamientoAguaColectoresTmp.getApdcColiformesFecalesPercapitaUfchabdia() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getApdcColiformesFecalesPercapitaUfchabdia()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setApdcDbo5PercapitaKghabdia((tecnologiaTratamientoAguaColectoresTmp.getApdcDbo5PercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getApdcDbo5PercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setApdcDqoPercapitaKghabdia((tecnologiaTratamientoAguaColectoresTmp.getApdcDqoPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getApdcDqoPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setApdcEcoliPercapitaUfchabdia((tecnologiaTratamientoAguaColectoresTmp.getApdcEcoliPercapitaUfchabdia() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getApdcEcoliPercapitaUfchabdia()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setApdcHuevosHelmintosPercapitaHuevosl((tecnologiaTratamientoAguaColectoresTmp.getApdcHuevosHelmintosPercapitaHuevosl() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getApdcHuevosHelmintosPercapitaHuevosl()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setApdcNitrogenoTotalPercapitaKghabdia((tecnologiaTratamientoAguaColectoresTmp.getApdcNitrogenoTotalPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getApdcNitrogenoTotalPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setApdcSstPercapitaKghabdia((tecnologiaTratamientoAguaColectoresTmp.getApdcSstPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getApdcSstPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setApdcSulfatosPercapitaKghabdia((tecnologiaTratamientoAguaColectoresTmp.getApdcSulfatosPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getApdcSulfatosPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setCalculoAreaFinal((tecnologiaTratamientoAguaColectoresTmp.getCalculoAreaFinal() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getCalculoAreaFinal()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setCaudalMaximoDiario((tecnologiaTratamientoAguaColectoresTmp.getCaudalMaximoDiario() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getCaudalMaximoDiario()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setCaudalMaximoHorario((tecnologiaTratamientoAguaColectoresTmp.getCaudalMaximoHorario() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getCaudalMaximoHorario()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setCaudalMaximoMensual((tecnologiaTratamientoAguaColectoresTmp.getCaudalMaximoMensual() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getCaudalMaximoMensual()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setCcddDbo5AfluenteKgdia((tecnologiaTratamientoAguaColectoresTmp.getCcddDbo5AfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getCcddDbo5AfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setCcddDqoAfluenteKgdia((tecnologiaTratamientoAguaColectoresTmp.getCcddDqoAfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getCcddDqoAfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setCcddSstAfluenteKgdia((tecnologiaTratamientoAguaColectoresTmp.getCcddSstAfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getCcddSstAfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setCcddTaTemperaturaAmbienteoc((tecnologiaTratamientoAguaColectoresTmp.getCcddTaTemperaturaAmbienteoc() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getCcddTaTemperaturaAmbienteoc()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setCcddTitemperaturaAfluenteoc((tecnologiaTratamientoAguaColectoresTmp.getCcddTitemperaturaAfluenteoc() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getCcddTitemperaturaAfluenteoc()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setCdaColiformesFecalesUfc100ml((tecnologiaTratamientoAguaColectoresTmp.getCdaColiformesFecalesUfc100ml() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getCdaColiformesFecalesUfc100ml()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setCdaDbomgl((tecnologiaTratamientoAguaColectoresTmp.getCdaDbomgl() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getCdaDbomgl() : null);
                tecnologiaTratamientoAguaColectoresDTO2.setCdaDqomlg((tecnologiaTratamientoAguaColectoresTmp.getCdaDqomlg() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getCdaDqomlg() : null);
                tecnologiaTratamientoAguaColectoresDTO2.setCdaEcoliUfc100Ml((tecnologiaTratamientoAguaColectoresTmp.getCdaEcoliUfc100Ml() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getCdaEcoliUfc100Ml()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setCdaHuevosDeHelmintosHuevoslitro((tecnologiaTratamientoAguaColectoresTmp.getCdaHuevosDeHelmintosHuevoslitro() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getCdaHuevosDeHelmintosHuevoslitro()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setCdaNitrogenoTotalmgl((tecnologiaTratamientoAguaColectoresTmp.getCdaNitrogenoTotalmgl() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getCdaNitrogenoTotalmgl()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setCdaPh((tecnologiaTratamientoAguaColectoresTmp.getCdaPh() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getCdaPh() : null);
                tecnologiaTratamientoAguaColectoresDTO2.setCdaSstmgl((tecnologiaTratamientoAguaColectoresTmp.getCdaSstmgl() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getCdaSstmgl() : null);
                tecnologiaTratamientoAguaColectoresDTO2.setCdaSulfatosmgl((tecnologiaTratamientoAguaColectoresTmp.getCdaSulfatosmgl() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getCdaSulfatosmgl()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setCdaTemperatura((tecnologiaTratamientoAguaColectoresTmp.getCdaTemperatura() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getCdaTemperatura()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setCompania((tecnologiaTratamientoAguaColectoresTmp.getCompania() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getCompania() : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdAniocenso((tecnologiaTratamientoAguaColectoresTmp.getDdAniocenso() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdAniocenso()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdAreaComercial((tecnologiaTratamientoAguaColectoresTmp.getDdAreaComercial() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdAreaComercial()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdAreaIndustrial((tecnologiaTratamientoAguaColectoresTmp.getDdAreaIndustrial() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdAreaIndustrial()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdAreaInfiltracionHas((tecnologiaTratamientoAguaColectoresTmp.getDdAreaInfiltracionHas() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdAreaInfiltracionHas()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdAreaInstitucionales((tecnologiaTratamientoAguaColectoresTmp.getDdAreaInstitucionales() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdAreaInstitucionales()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdCaudalDeAguasResidualesComerciales((tecnologiaTratamientoAguaColectoresTmp.getDdCaudalDeAguasResidualesComerciales() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdCaudalDeAguasResidualesComerciales()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdCaudalDeAguasResidualesDomesticas((tecnologiaTratamientoAguaColectoresTmp.getDdCaudalDeAguasResidualesDomesticas() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdCaudalDeAguasResidualesDomesticas()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdCaudalDeAguasResidualesIndustriales((tecnologiaTratamientoAguaColectoresTmp.getDdCaudalDeAguasResidualesIndustriales() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdCaudalDeAguasResidualesIndustriales()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdCaudalDeAguasResidualesInstitucionales((tecnologiaTratamientoAguaColectoresTmp.getDdCaudalDeAguasResidualesInstitucionales() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdCaudalDeAguasResidualesInstitucionales()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdCaudalDeInfiltracionLs((tecnologiaTratamientoAguaColectoresTmp.getDdCaudalDeInfiltracionLs() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdCaudalDeInfiltracionLs()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdCaudalTotalDeAguasResiduales((tecnologiaTratamientoAguaColectoresTmp.getDdCaudalTotalDeAguasResiduales() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdCaudalTotalDeAguasResiduales()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdCenso2018((tecnologiaTratamientoAguaColectoresTmp.getDdCenso2018() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdCenso2018()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdCoberturaDeAlcantarillado((tecnologiaTratamientoAguaColectoresTmp.getDdCoberturaDeAlcantarillado() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdCoberturaDeAlcantarillado()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdDotacionNeta((tecnologiaTratamientoAguaColectoresTmp.getDdDotacionNeta() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdDotacionNeta()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdFactorDeRetorno((tecnologiaTratamientoAguaColectoresTmp.getDdFactorDeRetorno() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdFactorDeRetorno()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdFactorProduccionDeAguasResidualesComerciales((tecnologiaTratamientoAguaColectoresTmp.getDdFactorProduccionDeAguasResidualesComerciales() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdFactorProduccionDeAguasResidualesComerciales()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdFactorProduccionDeAguasResidualesIndustriales((tecnologiaTratamientoAguaColectoresTmp.getDdFactorProduccionDeAguasResidualesIndustriales() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdFactorProduccionDeAguasResidualesIndustriales()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdFactorProduccionDeAguasResidualesInstitucionales((tecnologiaTratamientoAguaColectoresTmp.getDdFactorProduccionDeAguasResidualesInstitucionales() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdFactorProduccionDeAguasResidualesInstitucionales()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdInfiltracionLshas((tecnologiaTratamientoAguaColectoresTmp.getDdInfiltracionLshas() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdInfiltracionLshas()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdMunicipio((tecnologiaTratamientoAguaColectoresTmp.getDdMunicipio() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdMunicipio()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdNumeroDeHabitantesPorVivienda((tecnologiaTratamientoAguaColectoresTmp.getDdNumeroDeHabitantesPorVivienda() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdNumeroDeHabitantesPorVivienda()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdNumeroDeUsuarios((tecnologiaTratamientoAguaColectoresTmp.getDdNumeroDeUsuarios() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdNumeroDeUsuarios()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdPeriodoDeDisenio((tecnologiaTratamientoAguaColectoresTmp.getDdPeriodoDeDisenio() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdPeriodoDeDisenio()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdPlanta((tecnologiaTratamientoAguaColectoresTmp.getDdPlanta() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdPlanta() : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdPoblacionActual((tecnologiaTratamientoAguaColectoresTmp.getDdPoblacionActual() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdPoblacionActual()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdPoblacionEsperada((tecnologiaTratamientoAguaColectoresTmp.getDdPoblacionEsperada() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdPoblacionEsperada()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdQmedioLs((tecnologiaTratamientoAguaColectoresTmp.getDdQmedioLs() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdQmedioLs()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdTasaGeometrica((tecnologiaTratamientoAguaColectoresTmp.getDdTasaGeometrica() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdTasaGeometrica()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdcCaudalDeCadaReactor((tecnologiaTratamientoAguaColectoresTmp.getDdcCaudalDeCadaReactor() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdcCaudalDeCadaReactor()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdcCaudalDeDiseniols((tecnologiaTratamientoAguaColectoresTmp.getDdcCaudalDeDiseniols() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdcCaudalDeDiseniols()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdcCaudalMaximols((tecnologiaTratamientoAguaColectoresTmp.getDdcCaudalMaximols() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdcCaudalMaximols()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdcCaudalMediols((tecnologiaTratamientoAguaColectoresTmp.getDdcCaudalMediols() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdcCaudalMediols()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdcDboMgl((tecnologiaTratamientoAguaColectoresTmp.getDdcDboMgl() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdcDboMgl() : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdcDqoMgl((tecnologiaTratamientoAguaColectoresTmp.getDdcDqoMgl() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdcDqoMgl() : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdcNumeroDeUnidades((tecnologiaTratamientoAguaColectoresTmp.getDdcNumeroDeUnidades() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdcNumeroDeUnidades()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDdcSstMgl((tecnologiaTratamientoAguaColectoresTmp.getDdcSstMgl() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDdcSstMgl() : null);
                tecnologiaTratamientoAguaColectoresDTO2.setDistanciaLinderosParaarea((tecnologiaTratamientoAguaColectoresTmp.getDistanciaLinderosParaarea() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getDistanciaLinderosParaarea()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setEstado((tecnologiaTratamientoAguaColectoresTmp.getEstado() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getEstado() : null);
                tecnologiaTratamientoAguaColectoresDTO2.setFechaCreacion(tecnologiaTratamientoAguaColectoresTmp.getFechaCreacion());
                tecnologiaTratamientoAguaColectoresDTO2.setFechaModificacion(tecnologiaTratamientoAguaColectoresTmp.getFechaModificacion());
                tecnologiaTratamientoAguaColectoresDTO2.setFmd((tecnologiaTratamientoAguaColectoresTmp.getFmd() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getFmd() : null);
                tecnologiaTratamientoAguaColectoresDTO2.setFmdCalcu((tecnologiaTratamientoAguaColectoresTmp.getFmdCalcu() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getFmdCalcu() : null);
                tecnologiaTratamientoAguaColectoresDTO2.setFmh((tecnologiaTratamientoAguaColectoresTmp.getFmh() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getFmh() : null);
                tecnologiaTratamientoAguaColectoresDTO2.setFmhCalcu((tecnologiaTratamientoAguaColectoresTmp.getFmhCalcu() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getFmhCalcu() : null);
                tecnologiaTratamientoAguaColectoresDTO2.setFmm((tecnologiaTratamientoAguaColectoresTmp.getFmm() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getFmm() : null);
                tecnologiaTratamientoAguaColectoresDTO2.setFmmCalcu((tecnologiaTratamientoAguaColectoresTmp.getFmmCalcu() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getFmmCalcu() : null);
                tecnologiaTratamientoAguaColectoresDTO2.setLcolectoresAlturaDeExcesoEntibado((tecnologiaTratamientoAguaColectoresTmp.getLcolectoresAlturaDeExcesoEntibado() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getLcolectoresAlturaDeExcesoEntibado()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setLcolectoresAnchoDeLaExcavacion((tecnologiaTratamientoAguaColectoresTmp.getLcolectoresAnchoDeLaExcavacion() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getLcolectoresAnchoDeLaExcavacion()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setLcolectoresCaidaEnCamara((tecnologiaTratamientoAguaColectoresTmp.getLcolectoresCaidaEnCamara() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getLcolectoresCaidaEnCamara()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setLcolectoresCaidaPorPendiente((tecnologiaTratamientoAguaColectoresTmp.getLcolectoresCaidaPorPendiente() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getLcolectoresCaidaPorPendiente()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setLcolectoresCaidaTotal((tecnologiaTratamientoAguaColectoresTmp.getLcolectoresCaidaTotal() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getLcolectoresCaidaTotal()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setLcolectoresCaidasEnCamaras((tecnologiaTratamientoAguaColectoresTmp.getLcolectoresCaidasEnCamaras() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getLcolectoresCaidasEnCamaras()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setLcolectoresCamaras1525((tecnologiaTratamientoAguaColectoresTmp.getLcolectoresCamaras1525() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getLcolectoresCamaras1525()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setLcolectoresCamaras2535((tecnologiaTratamientoAguaColectoresTmp.getLcolectoresCamaras2535() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getLcolectoresCamaras2535()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setLcolectoresCamarasDe3540((tecnologiaTratamientoAguaColectoresTmp.getLcolectoresCamarasDe3540() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getLcolectoresCamarasDe3540()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setLcolectoresCamrasDeMayor45((tecnologiaTratamientoAguaColectoresTmp.getLcolectoresCamrasDeMayor45() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getLcolectoresCamrasDeMayor45()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar((tecnologiaTratamientoAguaColectoresTmp.getLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getLcolectoresCaudalDeTransporteCaudalMaximoHorarioPtar()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setLcolectoresDiametroCalculado((tecnologiaTratamientoAguaColectoresTmp.getLcolectoresDiametroCalculado() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getLcolectoresDiametroCalculado()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setLcolectoresDiametroComercialSeleccionado((tecnologiaTratamientoAguaColectoresTmp.getLcolectoresDiametroComercialSeleccionado() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getLcolectoresDiametroComercialSeleccionado()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setLcolectoresDiametroExterno((tecnologiaTratamientoAguaColectoresTmp.getLcolectoresDiametroExterno() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getLcolectoresDiametroExterno()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setLcolectoresDiasDeBombeoDeAgua((tecnologiaTratamientoAguaColectoresTmp.getLcolectoresDiasDeBombeoDeAgua() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getLcolectoresDiasDeBombeoDeAgua()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta((tecnologiaTratamientoAguaColectoresTmp.getLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getLcolectoresDistDelPfinalDeRecoleccionASitioDePlanta()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setLcolectoresEntibados((tecnologiaTratamientoAguaColectoresTmp.getLcolectoresEntibados() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getLcolectoresEntibados()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setLcolectoresFranjaTuberia((tecnologiaTratamientoAguaColectoresTmp.getLcolectoresFranjaTuberia() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getLcolectoresFranjaTuberia()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setLcolectoresLongitudDeEntibado((tecnologiaTratamientoAguaColectoresTmp.getLcolectoresLongitudDeEntibado() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getLcolectoresLongitudDeEntibado()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setLcolectoresNAsumido((tecnologiaTratamientoAguaColectoresTmp.getLcolectoresNAsumido() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getLcolectoresNAsumido()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setLcolectoresNumeroDeCamarasEstimado((tecnologiaTratamientoAguaColectoresTmp.getLcolectoresNumeroDeCamarasEstimado() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getLcolectoresNumeroDeCamarasEstimado()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setLcolectoresPorcDeLongitudDeExcavacionAMaquina((tecnologiaTratamientoAguaColectoresTmp.getLcolectoresPorcDeLongitudDeExcavacionAMaquina() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getLcolectoresPorcDeLongitudDeExcavacionAMaquina()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setLcolectoresPorcDeLongitudDeExcavacionBajoAgua((tecnologiaTratamientoAguaColectoresTmp.getLcolectoresPorcDeLongitudDeExcavacionBajoAgua() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getLcolectoresPorcDeLongitudDeExcavacionBajoAgua()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setLcolectoresPorcDeLongitudDeExcavacionEnSeco((tecnologiaTratamientoAguaColectoresTmp.getLcolectoresPorcDeLongitudDeExcavacionEnSeco() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getLcolectoresPorcDeLongitudDeExcavacionEnSeco()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setLcolectoresPorcDeLongitudDeExcavacionManual((tecnologiaTratamientoAguaColectoresTmp.getLcolectoresPorcDeLongitudDeExcavacionManual() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getLcolectoresPorcDeLongitudDeExcavacionManual()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setLcolectoresProfundidadDeLlegada((tecnologiaTratamientoAguaColectoresTmp.getLcolectoresProfundidadDeLlegada() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getLcolectoresProfundidadDeLlegada()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setLcolectoresProfundidadInicialColectorFinal((tecnologiaTratamientoAguaColectoresTmp.getLcolectoresProfundidadInicialColectorFinal() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getLcolectoresProfundidadInicialColectorFinal()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setLcolectoresQTuboLleno((tecnologiaTratamientoAguaColectoresTmp.getLcolectoresQTuboLleno() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getLcolectoresQTuboLleno()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setLcolectoresRelacionQQ((tecnologiaTratamientoAguaColectoresTmp.getLcolectoresRelacionQQ() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getLcolectoresRelacionQQ()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setLcolectoresRelacionYDAdoptada((tecnologiaTratamientoAguaColectoresTmp.getLcolectoresRelacionYDAdoptada() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getLcolectoresRelacionYDAdoptada()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setLcolectoresSAsumidaPendienteDeLaTuberia((tecnologiaTratamientoAguaColectoresTmp.getLcolectoresSAsumidaPendienteDeLaTuberia() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getLcolectoresSAsumidaPendienteDeLaTuberia()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setLcolectoresSeccionesDeCamaras((tecnologiaTratamientoAguaColectoresTmp.getLcolectoresSeccionesDeCamaras() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getLcolectoresSeccionesDeCamaras()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setPorcenAdministracion((tecnologiaTratamientoAguaColectoresTmp.getPorcenAdministracion() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getPorcenAdministracion()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setPorcenImprevistos((tecnologiaTratamientoAguaColectoresTmp.getPorcenImprevistos() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getPorcenImprevistos()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setPorcenIvaSobreUtilidad((tecnologiaTratamientoAguaColectoresTmp.getPorcenIvaSobreUtilidad() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getPorcenIvaSobreUtilidad()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setPorcenUtilidad((tecnologiaTratamientoAguaColectoresTmp.getPorcenUtilidad() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getPorcenUtilidad()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setSubtotalCostoOcv((tecnologiaTratamientoAguaColectoresTmp.getSubtotalCostoOcv() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getSubtotalCostoOcv()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setSubtotalCostoOcvAdministracion((tecnologiaTratamientoAguaColectoresTmp.getSubtotalCostoOcvAdministracion() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getSubtotalCostoOcvAdministracion()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setSubtotalCostoOcvImprevistos((tecnologiaTratamientoAguaColectoresTmp.getSubtotalCostoOcvImprevistos() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getSubtotalCostoOcvImprevistos()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setSubtotalCostoOcvIvaEquipos((tecnologiaTratamientoAguaColectoresTmp.getSubtotalCostoOcvIvaEquipos() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getSubtotalCostoOcvIvaEquipos()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setSubtotalCostoOcvIvaSobreUtilidad((tecnologiaTratamientoAguaColectoresTmp.getSubtotalCostoOcvIvaSobreUtilidad() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getSubtotalCostoOcvIvaSobreUtilidad()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setSubtotalCostoOcvUtilidad((tecnologiaTratamientoAguaColectoresTmp.getSubtotalCostoOcvUtilidad() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getSubtotalCostoOcvUtilidad()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setSubtotalRecursos((tecnologiaTratamientoAguaColectoresTmp.getSubtotalRecursos() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getSubtotalRecursos()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setTipoTecnologia((tecnologiaTratamientoAguaColectoresTmp.getTipoTecnologia() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getTipoTecnologia()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setTotalCostoOcvPrimerAnio((tecnologiaTratamientoAguaColectoresTmp.getTotalCostoOcvPrimerAnio() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getTotalCostoOcvPrimerAnio()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setTotalCostoOcvPrimerProyectado((tecnologiaTratamientoAguaColectoresTmp.getTotalCostoOcvPrimerProyectado() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getTotalCostoOcvPrimerProyectado()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO2.setUsuarioDigitacion((tecnologiaTratamientoAguaColectoresTmp.getUsuarioDigitacion() != null)
                    ? tecnologiaTratamientoAguaColectoresTmp.getUsuarioDigitacion()
                    : null);
                tecnologiaTratamientoAguaColectoresDTO.add(tecnologiaTratamientoAguaColectoresDTO2);
            }

            return tecnologiaTratamientoAguaColectoresDTO;
        } catch (Exception e) {
            throw e;
        }
    }

    @Transactional(readOnly = true)
    public TecnologiaTratamientoAguaColectores getTecnologiaTratamientoAguaColectores(
        Long tecnologiaTratamientoAguaId) throws Exception {
        log.debug("getting TecnologiaTratamientoAguaColectores instance");

        TecnologiaTratamientoAguaColectores entity = null;

        try {
            entity = tecnologiaTratamientoAguaColectoresDAO.findById(tecnologiaTratamientoAguaId);
        } catch (Exception e) {
            log.error("get TecnologiaTratamientoAguaColectores failed", e);
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAguaColectores");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaColectores> findPageTecnologiaTratamientoAguaColectores(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception {
        List<TecnologiaTratamientoAguaColectores> entity = null;

        try {
            entity = tecnologiaTratamientoAguaColectoresDAO.findPage(sortColumnName,
                    sortAscending, startRow, maxResults);
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAguaColectores Count");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public Long findTotalNumberTecnologiaTratamientoAguaColectores()
        throws Exception {
        Long entity = null;

        try {
            entity = tecnologiaTratamientoAguaColectoresDAO.count();
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAguaColectores Count");
        } finally {
        }

        return entity;
    }

    /**
    *
    * @param varibles
    *            este arreglo debera tener:
    *
    * [0] = String variable = (String) varibles[i]; representa como se llama la
    * variable en el pojo
    *
    * [1] = Boolean booVariable = (Boolean) varibles[i + 1]; representa si el
    * valor necesita o no ''(comillas simples)usado para campos de tipo string
    *
    * [2] = Object value = varibles[i + 2]; representa el valor que se va a
    * buscar en la BD
    *
    * [3] = String comparator = (String) varibles[i + 3]; representa que tipo
    * de busqueda voy a hacer.., ejemplo: where nombre=william o where nombre<>william,
        * en este campo iria el tipo de comparador que quiero si es = o <>
            *
            * Se itera de 4 en 4..., entonces 4 registros del arreglo representan 1
            * busqueda en un campo, si se ponen mas pues el continuara buscando en lo
            * que se le ingresen en los otros 4
            *
            *
            * @param variablesBetween
            *
            * la diferencia son estas dos posiciones
            *
            * [0] = String variable = (String) varibles[j]; la variable ne la BD que va
            * a ser buscada en un rango
            *
            * [1] = Object value = varibles[j + 1]; valor 1 para buscar en un rango
            *
            * [2] = Object value2 = varibles[j + 2]; valor 2 para buscar en un rango
            * ejempolo: a > 1 and a < 5 --> 1 seria value y 5 seria value2
                *
                * [3] = String comparator1 = (String) varibles[j + 3]; comparador 1
                * ejemplo: a comparator1 1 and a < 5
                    *
                    * [4] = String comparator2 = (String) varibles[j + 4]; comparador 2
                    * ejemplo: a comparador1>1  and a comparador2<5  (el original: a > 1 and a <
                            * 5) *
                            * @param variablesBetweenDates(en
                            *            este caso solo para mysql)
                            *  [0] = String variable = (String) varibles[k]; el nombre de la variable que hace referencia a
                            *            una fecha
                            *
                            * [1] = Object object1 = varibles[k + 2]; fecha 1 a comparar(deben ser
                            * dates)
                            *
                            * [2] = Object object2 = varibles[k + 3]; fecha 2 a comparar(deben ser
                            * dates)
                            *
                            * esto hace un between entre las dos fechas.
                            *
                            * @return lista con los objetos que se necesiten
                            * @throws Exception
                            */
    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaColectores> findByCriteria(
        Object[] variables, Object[] variablesBetween,
        Object[] variablesBetweenDates) throws Exception {
        List<TecnologiaTratamientoAguaColectores> list = new ArrayList<TecnologiaTratamientoAguaColectores>();
        String where = new String();
        String tempWhere = new String();

        if (variables != null) {
            for (int i = 0; i < variables.length; i++) {
                if ((variables[i] != null) && (variables[i + 1] != null) &&
                        (variables[i + 2] != null) &&
                        (variables[i + 3] != null)) {
                    String variable = (String) variables[i];
                    Boolean booVariable = (Boolean) variables[i + 1];
                    Object value = variables[i + 2];
                    String comparator = (String) variables[i + 3];

                    if (booVariable.booleanValue()) {
                        tempWhere = (tempWhere.length() == 0)
                            ? ("(model." + variable + " " + comparator + " \'" +
                            value + "\' )")
                            : (tempWhere + " AND (model." + variable + " " +
                            comparator + " \'" + value + "\' )");
                    } else {
                        tempWhere = (tempWhere.length() == 0)
                            ? ("(model." + variable + " " + comparator + " " +
                            value + " )")
                            : (tempWhere + " AND (model." + variable + " " +
                            comparator + " " + value + " )");
                    }
                }

                i = i + 3;
            }
        }

        if (variablesBetween != null) {
            for (int j = 0; j < variablesBetween.length; j++) {
                if ((variablesBetween[j] != null) &&
                        (variablesBetween[j + 1] != null) &&
                        (variablesBetween[j + 2] != null) &&
                        (variablesBetween[j + 3] != null) &&
                        (variablesBetween[j + 4] != null)) {
                    String variable = (String) variablesBetween[j];
                    Object value = variablesBetween[j + 1];
                    Object value2 = variablesBetween[j + 2];
                    String comparator1 = (String) variablesBetween[j + 3];
                    String comparator2 = (String) variablesBetween[j + 4];
                    tempWhere = (tempWhere.length() == 0)
                        ? ("(" + value + " " + comparator1 + " " + variable +
                        " and " + variable + " " + comparator2 + " " + value2 +
                        " )")
                        : (tempWhere + " AND (" + value + " " + comparator1 +
                        " " + variable + " and " + variable + " " +
                        comparator2 + " " + value2 + " )");
                }

                j = j + 4;
            }
        }

        if (variablesBetweenDates != null) {
            for (int k = 0; k < variablesBetweenDates.length; k++) {
                if ((variablesBetweenDates[k] != null) &&
                        (variablesBetweenDates[k + 1] != null) &&
                        (variablesBetweenDates[k + 2] != null)) {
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
                        ? ("(model." + variable + " between \'" + value +
                        "\' and \'" + value2 + "\')")
                        : (tempWhere + " AND (model." + variable +
                        " between \'" + value + "\' and \'" + value2 + "\')");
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
            list = tecnologiaTratamientoAguaColectoresDAO.findByCriteria(where);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        } finally {
        }

        return list;
    }
}
