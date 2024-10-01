package co.com.arcosoft.modelo.control;

import co.com.arcosoft.dataaccess.dao.*;
import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaTbiodigestorDTO;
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
@Service("TecnologiaTratamientoAguaTbiodigestorLogic")
public class TecnologiaTratamientoAguaTbiodigestorLogic
    implements ITecnologiaTratamientoAguaTbiodigestorLogic {
    private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaTbiodigestorLogic.class);

    /**
     * DAO injected by Spring that manages TecnologiaTratamientoAguaTbiodigestor entities
     *
     */
    @Autowired
    private ITecnologiaTratamientoAguaTbiodigestorDAO tecnologiaTratamientoAguaTbiodigestorDAO;

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaTbiodigestor> getTecnologiaTratamientoAguaTbiodigestor()
        throws Exception {
        log.debug("finding all TecnologiaTratamientoAguaTbiodigestor instances");

        List<TecnologiaTratamientoAguaTbiodigestor> list = new ArrayList<TecnologiaTratamientoAguaTbiodigestor>();

        try {
            list = tecnologiaTratamientoAguaTbiodigestorDAO.findAll();
        } catch (Exception e) {
            log.error("finding all TecnologiaTratamientoAguaTbiodigestor failed",
                e);
            throw new ZMessManager().new GettingException(ZMessManager.ALL +
                "TecnologiaTratamientoAguaTbiodigestor");
        } finally {
        }

        return list;
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void saveTecnologiaTratamientoAguaTbiodigestor(
        TecnologiaTratamientoAguaTbiodigestor entity) throws Exception {
        log.debug("saving TecnologiaTratamientoAguaTbiodigestor instance");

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

            if ((entity.getTbiodigestorAlturaDeExcavacionM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorAlturaDeExcavacionM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorAlturaDeExcavacionM");
            }

            if ((entity.getTbiodigestorAlturaTotalM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorAlturaTotalM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorAlturaTotalM");
            }

            if ((entity.getTbiodigestorAnchoM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorAnchoM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorAnchoM");
            }

            if ((entity.getTbiodigestorAnchoMUnidad() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorAnchoMUnidad(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorAnchoMUnidad");
            }

            if ((entity.getTbiodigestorCalculoDeArea() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorCalculoDeArea(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorCalculoDeArea");
            }

            if ((entity.getTbiodigestorColiformesFecalesUfc100Ml() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorColiformesFecalesUfc100Ml(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorColiformesFecalesUfc100Ml");
            }

            if ((entity.getTbiodigestorDboMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorDboMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorDboMgL");
            }

            if ((entity.getTbiodigestorDistanciaALinderos() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorDistanciaALinderos(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorDistanciaALinderos");
            }

            if ((entity.getTbiodigestorDqoMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorDqoMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorDqoMgL");
            }

            if ((entity.getTbiodigestorEColiUfc100Ml() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorEColiUfc100Ml(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorEColiUfc100Ml");
            }

            if ((entity.getTbiodigestorEficienciaSedimentadorPrimario() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorEficienciaSedimentadorPrimario(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorEficienciaSedimentadorPrimario");
            }

            if ((entity.getTbiodigestorEficienciaSedimentadorSecundario() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorEficienciaSedimentadorSecundario(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorEficienciaSedimentadorSecundario");
            }

            if ((entity.getTbiodigestorEspesorDeMurosM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorEspesorDeMurosM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorEspesorDeMurosM");
            }

            if ((entity.getTbiodigestorEspesorLosaM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorEspesorLosaM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorEspesorLosaM");
            }

            if ((entity.getTbiodigestorHuevosDeHelmintosHuevosLitro() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorHuevosDeHelmintosHuevosLitro(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorHuevosDeHelmintosHuevosLitro");
            }

            if ((entity.getTbiodigestorLongitudM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorLongitudM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorLongitudM");
            }

            if ((entity.getTbiodigestorLongitudMUnidad() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorLongitudMUnidad(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorLongitudMUnidad");
            }

            if ((entity.getTbiodigestorNitogenoTotalMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorNitogenoTotalMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorNitogenoTotalMgL");
            }

            if ((entity.getTbiodigestorNumeroDeUnidades() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorNumeroDeUnidades(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorNumeroDeUnidades");
            }

            if ((entity.getTbiodigestorProfundidadUtilMUnidad() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorProfundidadUtilMUnidad(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorProfundidadUtilMUnidad");
            }

            if ((entity.getTbiodigestorQLS() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorQLS(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorQLS");
            }

            if ((entity.getTbiodigestorSprimarioConcentracionPorc() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorSprimarioConcentracionPorc(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorSprimarioConcentracionPorc");
            }

            if ((entity.getTbiodigestorSprimarioProduccionDeLodosKgDia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorSprimarioProduccionDeLodosKgDia(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorSprimarioProduccionDeLodosKgDia");
            }

            if ((entity.getTbiodigestorSprimarioProduccionDeLodosM3Dia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorSprimarioProduccionDeLodosM3Dia(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorSprimarioProduccionDeLodosM3Dia");
            }

            if ((entity.getTbiodigestorSsecundarioConcentracionPorc() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorSsecundarioConcentracionPorc(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorSsecundarioConcentracionPorc");
            }

            if ((entity.getTbiodigestorSsecundarioProduccionDeLodosKgDia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorSsecundarioProduccionDeLodosKgDia(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorSsecundarioProduccionDeLodosKgDia");
            }

            if ((entity.getTbiodigestorSsecundarioProduccionDeLodosM3Dia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorSsecundarioProduccionDeLodosM3Dia(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorSsecundarioProduccionDeLodosM3Dia");
            }

            if ((entity.getTbiodigestorSstMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorSstMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorSstMgL");
            }

            if ((entity.getTbiodigestorSulfatosMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorSulfatosMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorSulfatosMgL");
            }

            if ((entity.getTbiodigestorTemperaturaC() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorTemperaturaC(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorTemperaturaC");
            }

            if ((entity.getTbiodigestorTiempoDeDigestionAnaerobia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorTiempoDeDigestionAnaerobia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorTiempoDeDigestionAnaerobia");
            }

            if ((entity.getTbiodigestorTrh() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorTrh(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorTrh");
            }

            if ((entity.getTbiodigestorVolumenDelTanqueDeBiodigestor() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorVolumenDelTanqueDeBiodigestor(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorVolumenDelTanqueDeBiodigestor");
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

             

            tecnologiaTratamientoAguaTbiodigestorDAO.save(entity);

            log.debug("save TecnologiaTratamientoAguaTbiodigestor successful");
        } catch (Exception e) {
            log.error("save TecnologiaTratamientoAguaTbiodigestor failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void deleteTecnologiaTratamientoAguaTbiodigestor(
        TecnologiaTratamientoAguaTbiodigestor entity) throws Exception {
        log.debug("deleting TecnologiaTratamientoAguaTbiodigestor instance");

        if (entity == null) {
            throw new ZMessManager().new NullEntityExcepcion(
                "TecnologiaTratamientoAguaTbiodigestor");
        }

        if (entity.getTecnologiaTratamientoAguaId() == null) {
            throw new ZMessManager().new EmptyFieldException(
                "tecnologiaTratamientoAguaId");
        }

        try {
            tecnologiaTratamientoAguaTbiodigestorDAO.delete(entity);

            log.debug("delete TecnologiaTratamientoAguaTbiodigestor successful");
        } catch (Exception e) {
            log.error("delete TecnologiaTratamientoAguaTbiodigestor failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void updateTecnologiaTratamientoAguaTbiodigestor(
        TecnologiaTratamientoAguaTbiodigestor entity) throws Exception {
        log.debug("updating TecnologiaTratamientoAguaTbiodigestor instance");

        try {
            if (entity == null) {
                throw new ZMessManager().new NullEntityExcepcion(
                    "TecnologiaTratamientoAguaTbiodigestor");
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

            if ((entity.getTbiodigestorAlturaDeExcavacionM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorAlturaDeExcavacionM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorAlturaDeExcavacionM");
            }

            if ((entity.getTbiodigestorAlturaTotalM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorAlturaTotalM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorAlturaTotalM");
            }

            if ((entity.getTbiodigestorAnchoM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorAnchoM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorAnchoM");
            }

            if ((entity.getTbiodigestorAnchoMUnidad() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorAnchoMUnidad(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorAnchoMUnidad");
            }

            if ((entity.getTbiodigestorCalculoDeArea() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorCalculoDeArea(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorCalculoDeArea");
            }

            if ((entity.getTbiodigestorColiformesFecalesUfc100Ml() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorColiformesFecalesUfc100Ml(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorColiformesFecalesUfc100Ml");
            }

            if ((entity.getTbiodigestorDboMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorDboMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorDboMgL");
            }

            if ((entity.getTbiodigestorDistanciaALinderos() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorDistanciaALinderos(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorDistanciaALinderos");
            }

            if ((entity.getTbiodigestorDqoMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorDqoMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorDqoMgL");
            }

            if ((entity.getTbiodigestorEColiUfc100Ml() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorEColiUfc100Ml(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorEColiUfc100Ml");
            }

            if ((entity.getTbiodigestorEficienciaSedimentadorPrimario() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorEficienciaSedimentadorPrimario(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorEficienciaSedimentadorPrimario");
            }

            if ((entity.getTbiodigestorEficienciaSedimentadorSecundario() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorEficienciaSedimentadorSecundario(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorEficienciaSedimentadorSecundario");
            }

            if ((entity.getTbiodigestorEspesorDeMurosM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorEspesorDeMurosM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorEspesorDeMurosM");
            }

            if ((entity.getTbiodigestorEspesorLosaM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorEspesorLosaM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorEspesorLosaM");
            }

            if ((entity.getTbiodigestorHuevosDeHelmintosHuevosLitro() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorHuevosDeHelmintosHuevosLitro(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorHuevosDeHelmintosHuevosLitro");
            }

            if ((entity.getTbiodigestorLongitudM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorLongitudM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorLongitudM");
            }

            if ((entity.getTbiodigestorLongitudMUnidad() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorLongitudMUnidad(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorLongitudMUnidad");
            }

            if ((entity.getTbiodigestorNitogenoTotalMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorNitogenoTotalMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorNitogenoTotalMgL");
            }

            if ((entity.getTbiodigestorNumeroDeUnidades() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorNumeroDeUnidades(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorNumeroDeUnidades");
            }

            if ((entity.getTbiodigestorProfundidadUtilMUnidad() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorProfundidadUtilMUnidad(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorProfundidadUtilMUnidad");
            }

            if ((entity.getTbiodigestorQLS() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorQLS(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorQLS");
            }

            if ((entity.getTbiodigestorSprimarioConcentracionPorc() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorSprimarioConcentracionPorc(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorSprimarioConcentracionPorc");
            }

            if ((entity.getTbiodigestorSprimarioProduccionDeLodosKgDia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorSprimarioProduccionDeLodosKgDia(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorSprimarioProduccionDeLodosKgDia");
            }

            if ((entity.getTbiodigestorSprimarioProduccionDeLodosM3Dia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorSprimarioProduccionDeLodosM3Dia(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorSprimarioProduccionDeLodosM3Dia");
            }

            if ((entity.getTbiodigestorSsecundarioConcentracionPorc() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorSsecundarioConcentracionPorc(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorSsecundarioConcentracionPorc");
            }

            if ((entity.getTbiodigestorSsecundarioProduccionDeLodosKgDia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorSsecundarioProduccionDeLodosKgDia(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorSsecundarioProduccionDeLodosKgDia");
            }

            if ((entity.getTbiodigestorSsecundarioProduccionDeLodosM3Dia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorSsecundarioProduccionDeLodosM3Dia(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorSsecundarioProduccionDeLodosM3Dia");
            }

            if ((entity.getTbiodigestorSstMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorSstMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorSstMgL");
            }

            if ((entity.getTbiodigestorSulfatosMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorSulfatosMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorSulfatosMgL");
            }

            if ((entity.getTbiodigestorTemperaturaC() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorTemperaturaC(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorTemperaturaC");
            }

            if ((entity.getTbiodigestorTiempoDeDigestionAnaerobia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorTiempoDeDigestionAnaerobia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorTiempoDeDigestionAnaerobia");
            }

            if ((entity.getTbiodigestorTrh() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorTrh(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorTrh");
            }

            if ((entity.getTbiodigestorVolumenDelTanqueDeBiodigestor() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTbiodigestorVolumenDelTanqueDeBiodigestor(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tbiodigestorVolumenDelTanqueDeBiodigestor");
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

            tecnologiaTratamientoAguaTbiodigestorDAO.update(entity);

            log.debug("update TecnologiaTratamientoAguaTbiodigestor successful");
        } catch (Exception e) {
            log.error("update TecnologiaTratamientoAguaTbiodigestor failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaTbiodigestorDTO> getDataTecnologiaTratamientoAguaTbiodigestor()
        throws Exception {
        try {
            List<TecnologiaTratamientoAguaTbiodigestor> tecnologiaTratamientoAguaTbiodigestor =
                tecnologiaTratamientoAguaTbiodigestorDAO.findAll();

            List<TecnologiaTratamientoAguaTbiodigestorDTO> tecnologiaTratamientoAguaTbiodigestorDTO =
                new ArrayList<TecnologiaTratamientoAguaTbiodigestorDTO>();

            for (TecnologiaTratamientoAguaTbiodigestor tecnologiaTratamientoAguaTbiodigestorTmp : tecnologiaTratamientoAguaTbiodigestor) {
                TecnologiaTratamientoAguaTbiodigestorDTO tecnologiaTratamientoAguaTbiodigestorDTO2 =
                    new TecnologiaTratamientoAguaTbiodigestorDTO();

                tecnologiaTratamientoAguaTbiodigestorDTO2.setTecnologiaTratamientoAguaId(tecnologiaTratamientoAguaTbiodigestorTmp.getTecnologiaTratamientoAguaId());
                tecnologiaTratamientoAguaTbiodigestorDTO2.setAlternativaStaId((tecnologiaTratamientoAguaTbiodigestorTmp.getAlternativaStaId() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getAlternativaStaId()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setApdcColiformesFecalesPercapitaUfchabdia((tecnologiaTratamientoAguaTbiodigestorTmp.getApdcColiformesFecalesPercapitaUfchabdia() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getApdcColiformesFecalesPercapitaUfchabdia()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setApdcDbo5PercapitaKghabdia((tecnologiaTratamientoAguaTbiodigestorTmp.getApdcDbo5PercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getApdcDbo5PercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setApdcDqoPercapitaKghabdia((tecnologiaTratamientoAguaTbiodigestorTmp.getApdcDqoPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getApdcDqoPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setApdcEcoliPercapitaUfchabdia((tecnologiaTratamientoAguaTbiodigestorTmp.getApdcEcoliPercapitaUfchabdia() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getApdcEcoliPercapitaUfchabdia()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setApdcHuevosHelmintosPercapitaHuevosl((tecnologiaTratamientoAguaTbiodigestorTmp.getApdcHuevosHelmintosPercapitaHuevosl() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getApdcHuevosHelmintosPercapitaHuevosl()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setApdcNitrogenoTotalPercapitaKghabdia((tecnologiaTratamientoAguaTbiodigestorTmp.getApdcNitrogenoTotalPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getApdcNitrogenoTotalPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setApdcSstPercapitaKghabdia((tecnologiaTratamientoAguaTbiodigestorTmp.getApdcSstPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getApdcSstPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setApdcSulfatosPercapitaKghabdia((tecnologiaTratamientoAguaTbiodigestorTmp.getApdcSulfatosPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getApdcSulfatosPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setCalculoAreaFinal((tecnologiaTratamientoAguaTbiodigestorTmp.getCalculoAreaFinal() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getCalculoAreaFinal()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setCaudalMaximoDiario((tecnologiaTratamientoAguaTbiodigestorTmp.getCaudalMaximoDiario() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getCaudalMaximoDiario()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setCaudalMaximoHorario((tecnologiaTratamientoAguaTbiodigestorTmp.getCaudalMaximoHorario() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getCaudalMaximoHorario()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setCaudalMaximoMensual((tecnologiaTratamientoAguaTbiodigestorTmp.getCaudalMaximoMensual() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getCaudalMaximoMensual()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setCcddDbo5AfluenteKgdia((tecnologiaTratamientoAguaTbiodigestorTmp.getCcddDbo5AfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getCcddDbo5AfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setCcddDqoAfluenteKgdia((tecnologiaTratamientoAguaTbiodigestorTmp.getCcddDqoAfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getCcddDqoAfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setCcddSstAfluenteKgdia((tecnologiaTratamientoAguaTbiodigestorTmp.getCcddSstAfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getCcddSstAfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setCcddTaTemperaturaAmbienteoc((tecnologiaTratamientoAguaTbiodigestorTmp.getCcddTaTemperaturaAmbienteoc() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getCcddTaTemperaturaAmbienteoc()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setCcddTitemperaturaAfluenteoc((tecnologiaTratamientoAguaTbiodigestorTmp.getCcddTitemperaturaAfluenteoc() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getCcddTitemperaturaAfluenteoc()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setCdaColiformesFecalesUfc100ml((tecnologiaTratamientoAguaTbiodigestorTmp.getCdaColiformesFecalesUfc100ml() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getCdaColiformesFecalesUfc100ml()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setCdaDbomgl((tecnologiaTratamientoAguaTbiodigestorTmp.getCdaDbomgl() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getCdaDbomgl()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setCdaDqomlg((tecnologiaTratamientoAguaTbiodigestorTmp.getCdaDqomlg() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getCdaDqomlg()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setCdaEcoliUfc100Ml((tecnologiaTratamientoAguaTbiodigestorTmp.getCdaEcoliUfc100Ml() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getCdaEcoliUfc100Ml()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setCdaHuevosDeHelmintosHuevoslitro((tecnologiaTratamientoAguaTbiodigestorTmp.getCdaHuevosDeHelmintosHuevoslitro() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getCdaHuevosDeHelmintosHuevoslitro()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setCdaNitrogenoTotalmgl((tecnologiaTratamientoAguaTbiodigestorTmp.getCdaNitrogenoTotalmgl() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getCdaNitrogenoTotalmgl()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setCdaPh((tecnologiaTratamientoAguaTbiodigestorTmp.getCdaPh() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getCdaPh() : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setCdaSstmgl((tecnologiaTratamientoAguaTbiodigestorTmp.getCdaSstmgl() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getCdaSstmgl()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setCdaSulfatosmgl((tecnologiaTratamientoAguaTbiodigestorTmp.getCdaSulfatosmgl() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getCdaSulfatosmgl()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setCdaTemperatura((tecnologiaTratamientoAguaTbiodigestorTmp.getCdaTemperatura() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getCdaTemperatura()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setCompania((tecnologiaTratamientoAguaTbiodigestorTmp.getCompania() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getCompania()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdAniocenso((tecnologiaTratamientoAguaTbiodigestorTmp.getDdAniocenso() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdAniocenso()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdAreaComercial((tecnologiaTratamientoAguaTbiodigestorTmp.getDdAreaComercial() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdAreaComercial()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdAreaIndustrial((tecnologiaTratamientoAguaTbiodigestorTmp.getDdAreaIndustrial() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdAreaIndustrial()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdAreaInfiltracionHas((tecnologiaTratamientoAguaTbiodigestorTmp.getDdAreaInfiltracionHas() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdAreaInfiltracionHas()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdAreaInstitucionales((tecnologiaTratamientoAguaTbiodigestorTmp.getDdAreaInstitucionales() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdAreaInstitucionales()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdCaudalDeAguasResidualesComerciales((tecnologiaTratamientoAguaTbiodigestorTmp.getDdCaudalDeAguasResidualesComerciales() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdCaudalDeAguasResidualesComerciales()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdCaudalDeAguasResidualesDomesticas((tecnologiaTratamientoAguaTbiodigestorTmp.getDdCaudalDeAguasResidualesDomesticas() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdCaudalDeAguasResidualesDomesticas()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdCaudalDeAguasResidualesIndustriales((tecnologiaTratamientoAguaTbiodigestorTmp.getDdCaudalDeAguasResidualesIndustriales() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdCaudalDeAguasResidualesIndustriales()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdCaudalDeAguasResidualesInstitucionales((tecnologiaTratamientoAguaTbiodigestorTmp.getDdCaudalDeAguasResidualesInstitucionales() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdCaudalDeAguasResidualesInstitucionales()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdCaudalDeInfiltracionLs((tecnologiaTratamientoAguaTbiodigestorTmp.getDdCaudalDeInfiltracionLs() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdCaudalDeInfiltracionLs()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdCaudalTotalDeAguasResiduales((tecnologiaTratamientoAguaTbiodigestorTmp.getDdCaudalTotalDeAguasResiduales() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdCaudalTotalDeAguasResiduales()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdCenso2018((tecnologiaTratamientoAguaTbiodigestorTmp.getDdCenso2018() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdCenso2018()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdCoberturaDeAlcantarillado((tecnologiaTratamientoAguaTbiodigestorTmp.getDdCoberturaDeAlcantarillado() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdCoberturaDeAlcantarillado()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdDotacionNeta((tecnologiaTratamientoAguaTbiodigestorTmp.getDdDotacionNeta() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdDotacionNeta()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdFactorDeRetorno((tecnologiaTratamientoAguaTbiodigestorTmp.getDdFactorDeRetorno() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdFactorDeRetorno()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdFactorProduccionDeAguasResidualesComerciales((tecnologiaTratamientoAguaTbiodigestorTmp.getDdFactorProduccionDeAguasResidualesComerciales() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdFactorProduccionDeAguasResidualesComerciales()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdFactorProduccionDeAguasResidualesIndustriales((tecnologiaTratamientoAguaTbiodigestorTmp.getDdFactorProduccionDeAguasResidualesIndustriales() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdFactorProduccionDeAguasResidualesIndustriales()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdFactorProduccionDeAguasResidualesInstitucionales((tecnologiaTratamientoAguaTbiodigestorTmp.getDdFactorProduccionDeAguasResidualesInstitucionales() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdFactorProduccionDeAguasResidualesInstitucionales()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdInfiltracionLshas((tecnologiaTratamientoAguaTbiodigestorTmp.getDdInfiltracionLshas() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdInfiltracionLshas()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdMunicipio((tecnologiaTratamientoAguaTbiodigestorTmp.getDdMunicipio() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdMunicipio()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdNumeroDeHabitantesPorVivienda((tecnologiaTratamientoAguaTbiodigestorTmp.getDdNumeroDeHabitantesPorVivienda() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdNumeroDeHabitantesPorVivienda()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdNumeroDeUsuarios((tecnologiaTratamientoAguaTbiodigestorTmp.getDdNumeroDeUsuarios() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdNumeroDeUsuarios()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdPeriodoDeDisenio((tecnologiaTratamientoAguaTbiodigestorTmp.getDdPeriodoDeDisenio() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdPeriodoDeDisenio()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdPlanta((tecnologiaTratamientoAguaTbiodigestorTmp.getDdPlanta() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdPlanta()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdPoblacionActual((tecnologiaTratamientoAguaTbiodigestorTmp.getDdPoblacionActual() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdPoblacionActual()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdPoblacionEsperada((tecnologiaTratamientoAguaTbiodigestorTmp.getDdPoblacionEsperada() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdPoblacionEsperada()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdQmedioLs((tecnologiaTratamientoAguaTbiodigestorTmp.getDdQmedioLs() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdQmedioLs()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdTasaGeometrica((tecnologiaTratamientoAguaTbiodigestorTmp.getDdTasaGeometrica() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdTasaGeometrica()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdcCaudalDeCadaReactor((tecnologiaTratamientoAguaTbiodigestorTmp.getDdcCaudalDeCadaReactor() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdcCaudalDeCadaReactor()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdcCaudalDeDiseniols((tecnologiaTratamientoAguaTbiodigestorTmp.getDdcCaudalDeDiseniols() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdcCaudalDeDiseniols()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdcCaudalMaximols((tecnologiaTratamientoAguaTbiodigestorTmp.getDdcCaudalMaximols() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdcCaudalMaximols()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdcCaudalMediols((tecnologiaTratamientoAguaTbiodigestorTmp.getDdcCaudalMediols() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdcCaudalMediols()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdcDboMgl((tecnologiaTratamientoAguaTbiodigestorTmp.getDdcDboMgl() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdcDboMgl()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdcDqoMgl((tecnologiaTratamientoAguaTbiodigestorTmp.getDdcDqoMgl() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdcDqoMgl()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdcNumeroDeUnidades((tecnologiaTratamientoAguaTbiodigestorTmp.getDdcNumeroDeUnidades() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdcNumeroDeUnidades()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDdcSstMgl((tecnologiaTratamientoAguaTbiodigestorTmp.getDdcSstMgl() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDdcSstMgl()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setDistanciaLinderosParaarea((tecnologiaTratamientoAguaTbiodigestorTmp.getDistanciaLinderosParaarea() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getDistanciaLinderosParaarea()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setEstado((tecnologiaTratamientoAguaTbiodigestorTmp.getEstado() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getEstado() : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setFechaCreacion(tecnologiaTratamientoAguaTbiodigestorTmp.getFechaCreacion());
                tecnologiaTratamientoAguaTbiodigestorDTO2.setFechaModificacion(tecnologiaTratamientoAguaTbiodigestorTmp.getFechaModificacion());
                tecnologiaTratamientoAguaTbiodigestorDTO2.setFmd((tecnologiaTratamientoAguaTbiodigestorTmp.getFmd() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getFmd() : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setFmdCalcu((tecnologiaTratamientoAguaTbiodigestorTmp.getFmdCalcu() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getFmdCalcu()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setFmh((tecnologiaTratamientoAguaTbiodigestorTmp.getFmh() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getFmh() : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setFmhCalcu((tecnologiaTratamientoAguaTbiodigestorTmp.getFmhCalcu() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getFmhCalcu()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setFmm((tecnologiaTratamientoAguaTbiodigestorTmp.getFmm() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getFmm() : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setFmmCalcu((tecnologiaTratamientoAguaTbiodigestorTmp.getFmmCalcu() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getFmmCalcu()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setPorcenAdministracion((tecnologiaTratamientoAguaTbiodigestorTmp.getPorcenAdministracion() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getPorcenAdministracion()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setPorcenImprevistos((tecnologiaTratamientoAguaTbiodigestorTmp.getPorcenImprevistos() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getPorcenImprevistos()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setPorcenIvaSobreUtilidad((tecnologiaTratamientoAguaTbiodigestorTmp.getPorcenIvaSobreUtilidad() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getPorcenIvaSobreUtilidad()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setPorcenUtilidad((tecnologiaTratamientoAguaTbiodigestorTmp.getPorcenUtilidad() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getPorcenUtilidad()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setSubtotalCostoOcv((tecnologiaTratamientoAguaTbiodigestorTmp.getSubtotalCostoOcv() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getSubtotalCostoOcv()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setSubtotalCostoOcvAdministracion((tecnologiaTratamientoAguaTbiodigestorTmp.getSubtotalCostoOcvAdministracion() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getSubtotalCostoOcvAdministracion()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setSubtotalCostoOcvImprevistos((tecnologiaTratamientoAguaTbiodigestorTmp.getSubtotalCostoOcvImprevistos() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getSubtotalCostoOcvImprevistos()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setSubtotalCostoOcvIvaEquipos((tecnologiaTratamientoAguaTbiodigestorTmp.getSubtotalCostoOcvIvaEquipos() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getSubtotalCostoOcvIvaEquipos()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setSubtotalCostoOcvIvaSobreUtilidad((tecnologiaTratamientoAguaTbiodigestorTmp.getSubtotalCostoOcvIvaSobreUtilidad() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getSubtotalCostoOcvIvaSobreUtilidad()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setSubtotalCostoOcvUtilidad((tecnologiaTratamientoAguaTbiodigestorTmp.getSubtotalCostoOcvUtilidad() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getSubtotalCostoOcvUtilidad()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setSubtotalRecursos((tecnologiaTratamientoAguaTbiodigestorTmp.getSubtotalRecursos() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getSubtotalRecursos()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorAlturaDeExcavacionM((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorAlturaDeExcavacionM() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorAlturaDeExcavacionM()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorAlturaTotalM((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorAlturaTotalM() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorAlturaTotalM()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorAnchoM((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorAnchoM() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorAnchoM()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorAnchoMUnidad((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorAnchoMUnidad() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorAnchoMUnidad()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorCalculoDeArea((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorCalculoDeArea() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorCalculoDeArea()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorColiformesFecalesUfc100Ml((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorColiformesFecalesUfc100Ml() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorColiformesFecalesUfc100Ml()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorDboMgL((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorDboMgL() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorDboMgL()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorDistanciaALinderos((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorDistanciaALinderos() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorDistanciaALinderos()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorDqoMgL((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorDqoMgL() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorDqoMgL()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorEColiUfc100Ml((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorEColiUfc100Ml() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorEColiUfc100Ml()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorEficienciaSedimentadorPrimario((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorEficienciaSedimentadorPrimario() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorEficienciaSedimentadorPrimario()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorEficienciaSedimentadorSecundario((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorEficienciaSedimentadorSecundario() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorEficienciaSedimentadorSecundario()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorEspesorDeMurosM((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorEspesorDeMurosM() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorEspesorDeMurosM()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorEspesorLosaM((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorEspesorLosaM() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorEspesorLosaM()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorHuevosDeHelmintosHuevosLitro((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorHuevosDeHelmintosHuevosLitro() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorHuevosDeHelmintosHuevosLitro()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorLongitudM((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorLongitudM() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorLongitudM()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorLongitudMUnidad((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorLongitudMUnidad() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorLongitudMUnidad()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorNitogenoTotalMgL((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorNitogenoTotalMgL() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorNitogenoTotalMgL()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorNumeroDeUnidades((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorNumeroDeUnidades() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorNumeroDeUnidades()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorProfundidadUtilMUnidad((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorProfundidadUtilMUnidad() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorProfundidadUtilMUnidad()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorQLS((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorQLS() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorQLS()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorSprimarioConcentracionPorc((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorSprimarioConcentracionPorc() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorSprimarioConcentracionPorc()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorSprimarioProduccionDeLodosKgDia((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorSprimarioProduccionDeLodosKgDia() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorSprimarioProduccionDeLodosKgDia()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorSprimarioProduccionDeLodosM3Dia((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorSprimarioProduccionDeLodosM3Dia() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorSprimarioProduccionDeLodosM3Dia()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorSsecundarioConcentracionPorc((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorSsecundarioConcentracionPorc() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorSsecundarioConcentracionPorc()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorSsecundarioProduccionDeLodosKgDia((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorSsecundarioProduccionDeLodosKgDia() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorSsecundarioProduccionDeLodosKgDia()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorSsecundarioProduccionDeLodosM3Dia((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorSsecundarioProduccionDeLodosM3Dia() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorSsecundarioProduccionDeLodosM3Dia()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorSstMgL((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorSstMgL() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorSstMgL()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorSulfatosMgL((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorSulfatosMgL() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorSulfatosMgL()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorTemperaturaC((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorTemperaturaC() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorTemperaturaC()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorTiempoDeDigestionAnaerobia((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorTiempoDeDigestionAnaerobia() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorTiempoDeDigestionAnaerobia()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorTrh((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorTrh() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorTrh()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTbiodigestorVolumenDelTanqueDeBiodigestor((tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorVolumenDelTanqueDeBiodigestor() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTbiodigestorVolumenDelTanqueDeBiodigestor()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTipoTecnologia((tecnologiaTratamientoAguaTbiodigestorTmp.getTipoTecnologia() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTipoTecnologia()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTotalCostoOcvPrimerAnio((tecnologiaTratamientoAguaTbiodigestorTmp.getTotalCostoOcvPrimerAnio() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTotalCostoOcvPrimerAnio()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setTotalCostoOcvPrimerProyectado((tecnologiaTratamientoAguaTbiodigestorTmp.getTotalCostoOcvPrimerProyectado() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getTotalCostoOcvPrimerProyectado()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO2.setUsuarioDigitacion((tecnologiaTratamientoAguaTbiodigestorTmp.getUsuarioDigitacion() != null)
                    ? tecnologiaTratamientoAguaTbiodigestorTmp.getUsuarioDigitacion()
                    : null);
                tecnologiaTratamientoAguaTbiodigestorDTO.add(tecnologiaTratamientoAguaTbiodigestorDTO2);
            }

            return tecnologiaTratamientoAguaTbiodigestorDTO;
        } catch (Exception e) {
            throw e;
        }
    }

    @Transactional(readOnly = true)
    public TecnologiaTratamientoAguaTbiodigestor getTecnologiaTratamientoAguaTbiodigestor(
        Long tecnologiaTratamientoAguaId) throws Exception {
        log.debug("getting TecnologiaTratamientoAguaTbiodigestor instance");

        TecnologiaTratamientoAguaTbiodigestor entity = null;

        try {
            entity = tecnologiaTratamientoAguaTbiodigestorDAO.findById(tecnologiaTratamientoAguaId);
        } catch (Exception e) {
            log.error("get TecnologiaTratamientoAguaTbiodigestor failed", e);
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAguaTbiodigestor");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaTbiodigestor> findPageTecnologiaTratamientoAguaTbiodigestor(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception {
        List<TecnologiaTratamientoAguaTbiodigestor> entity = null;

        try {
            entity = tecnologiaTratamientoAguaTbiodigestorDAO.findPage(sortColumnName,
                    sortAscending, startRow, maxResults);
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAguaTbiodigestor Count");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public Long findTotalNumberTecnologiaTratamientoAguaTbiodigestor()
        throws Exception {
        Long entity = null;

        try {
            entity = tecnologiaTratamientoAguaTbiodigestorDAO.count();
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAguaTbiodigestor Count");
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
    public List<TecnologiaTratamientoAguaTbiodigestor> findByCriteria(
        Object[] variables, Object[] variablesBetween,
        Object[] variablesBetweenDates) throws Exception {
        List<TecnologiaTratamientoAguaTbiodigestor> list = new ArrayList<TecnologiaTratamientoAguaTbiodigestor>();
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
            list = tecnologiaTratamientoAguaTbiodigestorDAO.findByCriteria(where);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        } finally {
        }

        return list;
    }
}
