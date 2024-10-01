package co.com.arcosoft.modelo.control;

import co.com.arcosoft.dataaccess.dao.*;
import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaFiltroPercoladorDTO;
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
@Service("TecnologiaTratamientoAguaFiltroPercoladorLogic")
public class TecnologiaTratamientoAguaFiltroPercoladorLogic
    implements ITecnologiaTratamientoAguaFiltroPercoladorLogic {
    private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaFiltroPercoladorLogic.class);

    /**
     * DAO injected by Spring that manages TecnologiaTratamientoAguaFiltroPercolador entities
     *
     */
    @Autowired
    private ITecnologiaTratamientoAguaFiltroPercoladorDAO tecnologiaTratamientoAguaFiltroPercoladorDAO;

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaFiltroPercolador> getTecnologiaTratamientoAguaFiltroPercolador()
        throws Exception {
        log.debug(
            "finding all TecnologiaTratamientoAguaFiltroPercolador instances");

        List<TecnologiaTratamientoAguaFiltroPercolador> list = new ArrayList<TecnologiaTratamientoAguaFiltroPercolador>();

        try {
            list = tecnologiaTratamientoAguaFiltroPercoladorDAO.findAll();
        } catch (Exception e) {
            log.error("finding all TecnologiaTratamientoAguaFiltroPercolador failed",
                e);
            throw new ZMessManager().new GettingException(ZMessManager.ALL +
                "TecnologiaTratamientoAguaFiltroPercolador");
        } finally {
        }

        return list;
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void saveTecnologiaTratamientoAguaFiltroPercolador(
        TecnologiaTratamientoAguaFiltroPercolador entity)
        throws Exception {
        log.debug("saving TecnologiaTratamientoAguaFiltroPercolador instance");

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

            if ((entity.getFpercoladorAlturaFalsoFondo() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorAlturaFalsoFondo(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorAlturaFalsoFondo");
            }

            if ((entity.getFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro");
            }

            if ((entity.getFpercoladorCargaHidraulicaAplicadaLM2Min() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorCargaHidraulicaAplicadaLM2Min(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorCargaHidraulicaAplicadaLM2Min");
            }

            if ((entity.getFpercoladorCargaOrganicaAplicadaKgdbo5M3() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorCargaOrganicaAplicadaKgdbo5M3(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorCargaOrganicaAplicadaKgdbo5M3");
            }

            if ((entity.getFpercoladorCargaOrganicaUnidadKgdbo5M3Dia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorCargaOrganicaUnidadKgdbo5M3Dia(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorCargaOrganicaUnidadKgdbo5M3Dia");
            }

            if ((entity.getFpercoladorCaudalPorUnidadDeTratamiento() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorCaudalPorUnidadDeTratamiento(), 8,
                        4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorCaudalPorUnidadDeTratamiento");
            }

            if ((entity.getFpercoladorColiformesFecalesUfc100Ml() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorColiformesFecalesUfc100Ml(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorColiformesFecalesUfc100Ml");
            }

            if ((entity.getFpercoladorDbo5AfluenteKgDia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorDbo5AfluenteKgDia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorDbo5AfluenteKgDia");
            }

            if ((entity.getFpercoladorDbo5EfluenteMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorDbo5EfluenteMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorDbo5EfluenteMgL");
            }

            if ((entity.getFpercoladorDboMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorDboMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorDboMgL");
            }

            if ((entity.getFpercoladorDiametroM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorDiametroM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorDiametroM");
            }

            if ((entity.getFpercoladorDimensionAlturaUtilM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorDimensionAlturaUtilM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorDimensionAlturaUtilM");
            }

            if ((entity.getFpercoladorDqoAfluenteKgDia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorDqoAfluenteKgDia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorDqoAfluenteKgDia");
            }

            if ((entity.getFpercoladorDqoMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorDqoMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorDqoMgL");
            }

            if ((entity.getFpercoladorEColiUfc100Ml() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorEColiUfc100Ml(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorEColiUfc100Ml");
            }

            if ((entity.getFpercoladorEspesorDeLosaIntermediaM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorEspesorDeLosaIntermediaM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorEspesorDeLosaIntermediaM");
            }

            if ((entity.getFpercoladorEspesorDeLosaM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorEspesorDeLosaM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorEspesorDeLosaM");
            }

            if ((entity.getFpercoladorEspesorDeMurosM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorEspesorDeMurosM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorEspesorDeMurosM");
            }

            if ((entity.getFpercoladorFactorDeRecirculacion() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorFactorDeRecirculacion(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorFactorDeRecirculacion");
            }

            if ((entity.getFpercoladorFiltroAlturaDeExcavacionM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorFiltroAlturaDeExcavacionM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorFiltroAlturaDeExcavacionM");
            }

            if ((entity.getFpercoladorFiltroAlturaDeLechoM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorFiltroAlturaDeLechoM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorFiltroAlturaDeLechoM");
            }

            if ((entity.getFpercoladorFiltroAlturaTotalM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorFiltroAlturaTotalM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorFiltroAlturaTotalM");
            }

            if ((entity.getFpercoladorFiltroDiametroM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorFiltroDiametroM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorFiltroDiametroM");
            }

            if ((entity.getFpercoladorHuevosDeHelmintosHuevosLitro() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorHuevosDeHelmintosHuevosLitro(), 8,
                        4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorHuevosDeHelmintosHuevosLitro");
            }

            if ((entity.getFpercoladorKA20EnFuncionDeLaAlturaAdoptada() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorKA20EnFuncionDeLaAlturaAdoptada(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorKA20EnFuncionDeLaAlturaAdoptada");
            }

            if ((entity.getFpercoladorKATemperaturaDeDiseno() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorKATemperaturaDeDiseno(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorKATemperaturaDeDiseno");
            }

            if ((entity.getFpercoladorNitogenoTotalMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorNitogenoTotalMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorNitogenoTotalMgL");
            }

            if ((entity.getFpercoladorNumeroDeUnidades() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorNumeroDeUnidades(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorNumeroDeUnidades");
            }

            if ((entity.getFpercoladorPorcRemocionReqFiltroPercolador() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorPorcRemocionReqFiltroPercolador(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorPorcRemocionReqFiltroPercolador");
            }

            if ((entity.getFpercoladorProduccionDeLodosKgDia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorProduccionDeLodosKgDia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorProduccionDeLodosKgDia");
            }

            if ((entity.getFpercoladorProfundidad() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorProfundidad(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorProfundidad");
            }

            if ((entity.getFpercoladorQLS() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorQLS(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorQLS");
            }

            if ((entity.getFpercoladorSstAfluenteKgDia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorSstAfluenteKgDia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorSstAfluenteKgDia");
            }

            if ((entity.getFpercoladorSstMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorSstMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorSstMgL");
            }

            if ((entity.getFpercoladorSulfatosMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorSulfatosMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorSulfatosMgL");
            }

            if ((entity.getFpercoladorTemperaturaC() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorTemperaturaC(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorTemperaturaC");
            }

            if ((entity.getFpercoladorVolumenRequeridoDeMedioFiltranteM3() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorVolumenRequeridoDeMedioFiltranteM3(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorVolumenRequeridoDeMedioFiltranteM3");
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

           

            tecnologiaTratamientoAguaFiltroPercoladorDAO.save(entity);

            log.debug(
                "save TecnologiaTratamientoAguaFiltroPercolador successful");
        } catch (Exception e) {
            log.error("save TecnologiaTratamientoAguaFiltroPercolador failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void deleteTecnologiaTratamientoAguaFiltroPercolador(
        TecnologiaTratamientoAguaFiltroPercolador entity)
        throws Exception {
        log.debug("deleting TecnologiaTratamientoAguaFiltroPercolador instance");

        if (entity == null) {
            throw new ZMessManager().new NullEntityExcepcion(
                "TecnologiaTratamientoAguaFiltroPercolador");
        }

        if (entity.getTecnologiaTratamientoAguaId() == null) {
            throw new ZMessManager().new EmptyFieldException(
                "tecnologiaTratamientoAguaId");
        }

        try {
            tecnologiaTratamientoAguaFiltroPercoladorDAO.delete(entity);

            log.debug(
                "delete TecnologiaTratamientoAguaFiltroPercolador successful");
        } catch (Exception e) {
            log.error("delete TecnologiaTratamientoAguaFiltroPercolador failed",
                e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void updateTecnologiaTratamientoAguaFiltroPercolador(
        TecnologiaTratamientoAguaFiltroPercolador entity)
        throws Exception {
        log.debug("updating TecnologiaTratamientoAguaFiltroPercolador instance");

        try {
            if (entity == null) {
                throw new ZMessManager().new NullEntityExcepcion(
                    "TecnologiaTratamientoAguaFiltroPercolador");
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

            if ((entity.getFpercoladorAlturaFalsoFondo() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorAlturaFalsoFondo(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorAlturaFalsoFondo");
            }

            if ((entity.getFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro");
            }

            if ((entity.getFpercoladorCargaHidraulicaAplicadaLM2Min() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorCargaHidraulicaAplicadaLM2Min(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorCargaHidraulicaAplicadaLM2Min");
            }

            if ((entity.getFpercoladorCargaOrganicaAplicadaKgdbo5M3() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorCargaOrganicaAplicadaKgdbo5M3(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorCargaOrganicaAplicadaKgdbo5M3");
            }

            if ((entity.getFpercoladorCargaOrganicaUnidadKgdbo5M3Dia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorCargaOrganicaUnidadKgdbo5M3Dia(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorCargaOrganicaUnidadKgdbo5M3Dia");
            }

            if ((entity.getFpercoladorCaudalPorUnidadDeTratamiento() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorCaudalPorUnidadDeTratamiento(), 8,
                        4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorCaudalPorUnidadDeTratamiento");
            }

            if ((entity.getFpercoladorColiformesFecalesUfc100Ml() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorColiformesFecalesUfc100Ml(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorColiformesFecalesUfc100Ml");
            }

            if ((entity.getFpercoladorDbo5AfluenteKgDia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorDbo5AfluenteKgDia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorDbo5AfluenteKgDia");
            }

            if ((entity.getFpercoladorDbo5EfluenteMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorDbo5EfluenteMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorDbo5EfluenteMgL");
            }

            if ((entity.getFpercoladorDboMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorDboMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorDboMgL");
            }

            if ((entity.getFpercoladorDiametroM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorDiametroM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorDiametroM");
            }

            if ((entity.getFpercoladorDimensionAlturaUtilM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorDimensionAlturaUtilM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorDimensionAlturaUtilM");
            }

            if ((entity.getFpercoladorDqoAfluenteKgDia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorDqoAfluenteKgDia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorDqoAfluenteKgDia");
            }

            if ((entity.getFpercoladorDqoMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorDqoMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorDqoMgL");
            }

            if ((entity.getFpercoladorEColiUfc100Ml() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorEColiUfc100Ml(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorEColiUfc100Ml");
            }

            if ((entity.getFpercoladorEspesorDeLosaIntermediaM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorEspesorDeLosaIntermediaM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorEspesorDeLosaIntermediaM");
            }

            if ((entity.getFpercoladorEspesorDeLosaM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorEspesorDeLosaM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorEspesorDeLosaM");
            }

            if ((entity.getFpercoladorEspesorDeMurosM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorEspesorDeMurosM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorEspesorDeMurosM");
            }

            if ((entity.getFpercoladorFactorDeRecirculacion() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorFactorDeRecirculacion(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorFactorDeRecirculacion");
            }

            if ((entity.getFpercoladorFiltroAlturaDeExcavacionM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorFiltroAlturaDeExcavacionM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorFiltroAlturaDeExcavacionM");
            }

            if ((entity.getFpercoladorFiltroAlturaDeLechoM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorFiltroAlturaDeLechoM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorFiltroAlturaDeLechoM");
            }

            if ((entity.getFpercoladorFiltroAlturaTotalM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorFiltroAlturaTotalM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorFiltroAlturaTotalM");
            }

            if ((entity.getFpercoladorFiltroDiametroM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorFiltroDiametroM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorFiltroDiametroM");
            }

            if ((entity.getFpercoladorHuevosDeHelmintosHuevosLitro() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorHuevosDeHelmintosHuevosLitro(), 8,
                        4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorHuevosDeHelmintosHuevosLitro");
            }

            if ((entity.getFpercoladorKA20EnFuncionDeLaAlturaAdoptada() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorKA20EnFuncionDeLaAlturaAdoptada(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorKA20EnFuncionDeLaAlturaAdoptada");
            }

            if ((entity.getFpercoladorKATemperaturaDeDiseno() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorKATemperaturaDeDiseno(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorKATemperaturaDeDiseno");
            }

            if ((entity.getFpercoladorNitogenoTotalMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorNitogenoTotalMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorNitogenoTotalMgL");
            }

            if ((entity.getFpercoladorNumeroDeUnidades() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorNumeroDeUnidades(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorNumeroDeUnidades");
            }

            if ((entity.getFpercoladorPorcRemocionReqFiltroPercolador() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorPorcRemocionReqFiltroPercolador(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorPorcRemocionReqFiltroPercolador");
            }

            if ((entity.getFpercoladorProduccionDeLodosKgDia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorProduccionDeLodosKgDia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorProduccionDeLodosKgDia");
            }

            if ((entity.getFpercoladorProfundidad() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorProfundidad(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorProfundidad");
            }

            if ((entity.getFpercoladorQLS() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorQLS(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorQLS");
            }

            if ((entity.getFpercoladorSstAfluenteKgDia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorSstAfluenteKgDia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorSstAfluenteKgDia");
            }

            if ((entity.getFpercoladorSstMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorSstMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorSstMgL");
            }

            if ((entity.getFpercoladorSulfatosMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorSulfatosMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorSulfatosMgL");
            }

            if ((entity.getFpercoladorTemperaturaC() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorTemperaturaC(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorTemperaturaC");
            }

            if ((entity.getFpercoladorVolumenRequeridoDeMedioFiltranteM3() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getFpercoladorVolumenRequeridoDeMedioFiltranteM3(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "fpercoladorVolumenRequeridoDeMedioFiltranteM3");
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

            tecnologiaTratamientoAguaFiltroPercoladorDAO.update(entity);

            log.debug(
                "update TecnologiaTratamientoAguaFiltroPercolador successful");
        } catch (Exception e) {
            log.error("update TecnologiaTratamientoAguaFiltroPercolador failed",
                e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaFiltroPercoladorDTO> getDataTecnologiaTratamientoAguaFiltroPercolador()
        throws Exception {
        try {
            List<TecnologiaTratamientoAguaFiltroPercolador> tecnologiaTratamientoAguaFiltroPercolador =
                tecnologiaTratamientoAguaFiltroPercoladorDAO.findAll();

            List<TecnologiaTratamientoAguaFiltroPercoladorDTO> tecnologiaTratamientoAguaFiltroPercoladorDTO =
                new ArrayList<TecnologiaTratamientoAguaFiltroPercoladorDTO>();

            for (TecnologiaTratamientoAguaFiltroPercolador tecnologiaTratamientoAguaFiltroPercoladorTmp : tecnologiaTratamientoAguaFiltroPercolador) {
                TecnologiaTratamientoAguaFiltroPercoladorDTO tecnologiaTratamientoAguaFiltroPercoladorDTO2 =
                    new TecnologiaTratamientoAguaFiltroPercoladorDTO();

                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setTecnologiaTratamientoAguaId(tecnologiaTratamientoAguaFiltroPercoladorTmp.getTecnologiaTratamientoAguaId());
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setAlternativaStaId((tecnologiaTratamientoAguaFiltroPercoladorTmp.getAlternativaStaId() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getAlternativaStaId()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setApdcColiformesFecalesPercapitaUfchabdia((tecnologiaTratamientoAguaFiltroPercoladorTmp.getApdcColiformesFecalesPercapitaUfchabdia() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getApdcColiformesFecalesPercapitaUfchabdia()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setApdcDbo5PercapitaKghabdia((tecnologiaTratamientoAguaFiltroPercoladorTmp.getApdcDbo5PercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getApdcDbo5PercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setApdcDqoPercapitaKghabdia((tecnologiaTratamientoAguaFiltroPercoladorTmp.getApdcDqoPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getApdcDqoPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setApdcEcoliPercapitaUfchabdia((tecnologiaTratamientoAguaFiltroPercoladorTmp.getApdcEcoliPercapitaUfchabdia() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getApdcEcoliPercapitaUfchabdia()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setApdcHuevosHelmintosPercapitaHuevosl((tecnologiaTratamientoAguaFiltroPercoladorTmp.getApdcHuevosHelmintosPercapitaHuevosl() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getApdcHuevosHelmintosPercapitaHuevosl()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setApdcNitrogenoTotalPercapitaKghabdia((tecnologiaTratamientoAguaFiltroPercoladorTmp.getApdcNitrogenoTotalPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getApdcNitrogenoTotalPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setApdcSstPercapitaKghabdia((tecnologiaTratamientoAguaFiltroPercoladorTmp.getApdcSstPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getApdcSstPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setApdcSulfatosPercapitaKghabdia((tecnologiaTratamientoAguaFiltroPercoladorTmp.getApdcSulfatosPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getApdcSulfatosPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setCalculoAreaFinal((tecnologiaTratamientoAguaFiltroPercoladorTmp.getCalculoAreaFinal() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getCalculoAreaFinal()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setCaudalMaximoDiario((tecnologiaTratamientoAguaFiltroPercoladorTmp.getCaudalMaximoDiario() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getCaudalMaximoDiario()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setCaudalMaximoHorario((tecnologiaTratamientoAguaFiltroPercoladorTmp.getCaudalMaximoHorario() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getCaudalMaximoHorario()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setCaudalMaximoMensual((tecnologiaTratamientoAguaFiltroPercoladorTmp.getCaudalMaximoMensual() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getCaudalMaximoMensual()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setCcddDbo5AfluenteKgdia((tecnologiaTratamientoAguaFiltroPercoladorTmp.getCcddDbo5AfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getCcddDbo5AfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setCcddDqoAfluenteKgdia((tecnologiaTratamientoAguaFiltroPercoladorTmp.getCcddDqoAfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getCcddDqoAfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setCcddSstAfluenteKgdia((tecnologiaTratamientoAguaFiltroPercoladorTmp.getCcddSstAfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getCcddSstAfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setCcddTaTemperaturaAmbienteoc((tecnologiaTratamientoAguaFiltroPercoladorTmp.getCcddTaTemperaturaAmbienteoc() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getCcddTaTemperaturaAmbienteoc()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setCcddTitemperaturaAfluenteoc((tecnologiaTratamientoAguaFiltroPercoladorTmp.getCcddTitemperaturaAfluenteoc() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getCcddTitemperaturaAfluenteoc()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setCdaColiformesFecalesUfc100ml((tecnologiaTratamientoAguaFiltroPercoladorTmp.getCdaColiformesFecalesUfc100ml() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getCdaColiformesFecalesUfc100ml()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setCdaDbomgl((tecnologiaTratamientoAguaFiltroPercoladorTmp.getCdaDbomgl() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getCdaDbomgl()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setCdaDqomlg((tecnologiaTratamientoAguaFiltroPercoladorTmp.getCdaDqomlg() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getCdaDqomlg()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setCdaEcoliUfc100Ml((tecnologiaTratamientoAguaFiltroPercoladorTmp.getCdaEcoliUfc100Ml() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getCdaEcoliUfc100Ml()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setCdaHuevosDeHelmintosHuevoslitro((tecnologiaTratamientoAguaFiltroPercoladorTmp.getCdaHuevosDeHelmintosHuevoslitro() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getCdaHuevosDeHelmintosHuevoslitro()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setCdaNitrogenoTotalmgl((tecnologiaTratamientoAguaFiltroPercoladorTmp.getCdaNitrogenoTotalmgl() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getCdaNitrogenoTotalmgl()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setCdaPh((tecnologiaTratamientoAguaFiltroPercoladorTmp.getCdaPh() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getCdaPh()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setCdaSstmgl((tecnologiaTratamientoAguaFiltroPercoladorTmp.getCdaSstmgl() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getCdaSstmgl()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setCdaSulfatosmgl((tecnologiaTratamientoAguaFiltroPercoladorTmp.getCdaSulfatosmgl() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getCdaSulfatosmgl()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setCdaTemperatura((tecnologiaTratamientoAguaFiltroPercoladorTmp.getCdaTemperatura() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getCdaTemperatura()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setCompania((tecnologiaTratamientoAguaFiltroPercoladorTmp.getCompania() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getCompania()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdAniocenso((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdAniocenso() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdAniocenso()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdAreaComercial((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdAreaComercial() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdAreaComercial()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdAreaIndustrial((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdAreaIndustrial() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdAreaIndustrial()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdAreaInfiltracionHas((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdAreaInfiltracionHas() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdAreaInfiltracionHas()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdAreaInstitucionales((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdAreaInstitucionales() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdAreaInstitucionales()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdCaudalDeAguasResidualesComerciales((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdCaudalDeAguasResidualesComerciales() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdCaudalDeAguasResidualesComerciales()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdCaudalDeAguasResidualesDomesticas((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdCaudalDeAguasResidualesDomesticas() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdCaudalDeAguasResidualesDomesticas()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdCaudalDeAguasResidualesIndustriales((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdCaudalDeAguasResidualesIndustriales() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdCaudalDeAguasResidualesIndustriales()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdCaudalDeAguasResidualesInstitucionales((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdCaudalDeAguasResidualesInstitucionales() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdCaudalDeAguasResidualesInstitucionales()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdCaudalDeInfiltracionLs((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdCaudalDeInfiltracionLs() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdCaudalDeInfiltracionLs()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdCaudalTotalDeAguasResiduales((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdCaudalTotalDeAguasResiduales() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdCaudalTotalDeAguasResiduales()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdCenso2018((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdCenso2018() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdCenso2018()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdCoberturaDeAlcantarillado((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdCoberturaDeAlcantarillado() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdCoberturaDeAlcantarillado()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdDotacionNeta((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdDotacionNeta() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdDotacionNeta()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdFactorDeRetorno((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdFactorDeRetorno() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdFactorDeRetorno()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdFactorProduccionDeAguasResidualesComerciales((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdFactorProduccionDeAguasResidualesComerciales() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdFactorProduccionDeAguasResidualesComerciales()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdFactorProduccionDeAguasResidualesIndustriales((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdFactorProduccionDeAguasResidualesIndustriales() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdFactorProduccionDeAguasResidualesIndustriales()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdFactorProduccionDeAguasResidualesInstitucionales((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdFactorProduccionDeAguasResidualesInstitucionales() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdFactorProduccionDeAguasResidualesInstitucionales()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdInfiltracionLshas((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdInfiltracionLshas() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdInfiltracionLshas()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdMunicipio((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdMunicipio() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdMunicipio()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdNumeroDeHabitantesPorVivienda((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdNumeroDeHabitantesPorVivienda() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdNumeroDeHabitantesPorVivienda()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdNumeroDeUsuarios((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdNumeroDeUsuarios() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdNumeroDeUsuarios()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdPeriodoDeDisenio((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdPeriodoDeDisenio() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdPeriodoDeDisenio()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdPlanta((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdPlanta() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdPlanta()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdPoblacionActual((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdPoblacionActual() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdPoblacionActual()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdPoblacionEsperada((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdPoblacionEsperada() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdPoblacionEsperada()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdQmedioLs((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdQmedioLs() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdQmedioLs()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdTasaGeometrica((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdTasaGeometrica() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdTasaGeometrica()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdcCaudalDeCadaReactor((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdcCaudalDeCadaReactor() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdcCaudalDeCadaReactor()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdcCaudalDeDiseniols((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdcCaudalDeDiseniols() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdcCaudalDeDiseniols()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdcCaudalMaximols((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdcCaudalMaximols() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdcCaudalMaximols()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdcCaudalMediols((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdcCaudalMediols() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdcCaudalMediols()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdcDboMgl((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdcDboMgl() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdcDboMgl()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdcDqoMgl((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdcDqoMgl() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdcDqoMgl()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdcNumeroDeUnidades((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdcNumeroDeUnidades() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdcNumeroDeUnidades()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDdcSstMgl((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdcSstMgl() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDdcSstMgl()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setDistanciaLinderosParaarea((tecnologiaTratamientoAguaFiltroPercoladorTmp.getDistanciaLinderosParaarea() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getDistanciaLinderosParaarea()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setEstado((tecnologiaTratamientoAguaFiltroPercoladorTmp.getEstado() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getEstado()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFechaCreacion(tecnologiaTratamientoAguaFiltroPercoladorTmp.getFechaCreacion());
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFechaModificacion(tecnologiaTratamientoAguaFiltroPercoladorTmp.getFechaModificacion());
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFmd((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFmd() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFmd() : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFmdCalcu((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFmdCalcu() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFmdCalcu()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFmh((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFmh() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFmh() : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFmhCalcu((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFmhCalcu() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFmhCalcu()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFmm((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFmm() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFmm() : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFmmCalcu((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFmmCalcu() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFmmCalcu()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorAlturaFalsoFondo((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorAlturaFalsoFondo() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorAlturaFalsoFondo()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorAreaRequeridaParaRemocionDeseadaEnElFiltro()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorCargaHidraulicaAplicadaLM2Min((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorCargaHidraulicaAplicadaLM2Min() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorCargaHidraulicaAplicadaLM2Min()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorCargaOrganicaAplicadaKgdbo5M3((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorCargaOrganicaAplicadaKgdbo5M3() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorCargaOrganicaAplicadaKgdbo5M3()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorCargaOrganicaUnidadKgdbo5M3Dia((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorCargaOrganicaUnidadKgdbo5M3Dia() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorCargaOrganicaUnidadKgdbo5M3Dia()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorCaudalPorUnidadDeTratamiento((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorCaudalPorUnidadDeTratamiento() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorCaudalPorUnidadDeTratamiento()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorColiformesFecalesUfc100Ml((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorColiformesFecalesUfc100Ml() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorColiformesFecalesUfc100Ml()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorDbo5AfluenteKgDia((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorDbo5AfluenteKgDia() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorDbo5AfluenteKgDia()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorDbo5EfluenteMgL((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorDbo5EfluenteMgL() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorDbo5EfluenteMgL()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorDboMgL((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorDboMgL() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorDboMgL()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorDiametroM((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorDiametroM() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorDiametroM()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorDimensionAlturaUtilM((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorDimensionAlturaUtilM() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorDimensionAlturaUtilM()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorDqoAfluenteKgDia((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorDqoAfluenteKgDia() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorDqoAfluenteKgDia()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorDqoMgL((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorDqoMgL() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorDqoMgL()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorEColiUfc100Ml((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorEColiUfc100Ml() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorEColiUfc100Ml()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorEspesorDeLosaIntermediaM((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorEspesorDeLosaIntermediaM() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorEspesorDeLosaIntermediaM()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorEspesorDeLosaM((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorEspesorDeLosaM() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorEspesorDeLosaM()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorEspesorDeMurosM((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorEspesorDeMurosM() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorEspesorDeMurosM()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorFactorDeRecirculacion((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorFactorDeRecirculacion() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorFactorDeRecirculacion()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorFiltroAlturaDeExcavacionM((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorFiltroAlturaDeExcavacionM() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorFiltroAlturaDeExcavacionM()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorFiltroAlturaDeLechoM((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorFiltroAlturaDeLechoM() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorFiltroAlturaDeLechoM()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorFiltroAlturaTotalM((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorFiltroAlturaTotalM() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorFiltroAlturaTotalM()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorFiltroDiametroM((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorFiltroDiametroM() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorFiltroDiametroM()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorHuevosDeHelmintosHuevosLitro((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorHuevosDeHelmintosHuevosLitro() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorHuevosDeHelmintosHuevosLitro()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorKA20EnFuncionDeLaAlturaAdoptada((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorKA20EnFuncionDeLaAlturaAdoptada() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorKA20EnFuncionDeLaAlturaAdoptada()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorKATemperaturaDeDiseno((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorKATemperaturaDeDiseno() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorKATemperaturaDeDiseno()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorNitogenoTotalMgL((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorNitogenoTotalMgL() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorNitogenoTotalMgL()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorNumeroDeUnidades((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorNumeroDeUnidades() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorNumeroDeUnidades()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorPorcRemocionReqFiltroPercolador((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorPorcRemocionReqFiltroPercolador() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorPorcRemocionReqFiltroPercolador()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorProduccionDeLodosKgDia((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorProduccionDeLodosKgDia() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorProduccionDeLodosKgDia()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorProfundidad((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorProfundidad() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorProfundidad()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorQLS((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorQLS() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorQLS()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorSstAfluenteKgDia((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorSstAfluenteKgDia() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorSstAfluenteKgDia()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorSstMgL((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorSstMgL() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorSstMgL()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorSulfatosMgL((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorSulfatosMgL() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorSulfatosMgL()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorTemperaturaC((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorTemperaturaC() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorTemperaturaC()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setFpercoladorVolumenRequeridoDeMedioFiltranteM3((tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorVolumenRequeridoDeMedioFiltranteM3() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getFpercoladorVolumenRequeridoDeMedioFiltranteM3()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setPorcenAdministracion((tecnologiaTratamientoAguaFiltroPercoladorTmp.getPorcenAdministracion() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getPorcenAdministracion()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setPorcenImprevistos((tecnologiaTratamientoAguaFiltroPercoladorTmp.getPorcenImprevistos() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getPorcenImprevistos()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setPorcenIvaSobreUtilidad((tecnologiaTratamientoAguaFiltroPercoladorTmp.getPorcenIvaSobreUtilidad() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getPorcenIvaSobreUtilidad()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setPorcenUtilidad((tecnologiaTratamientoAguaFiltroPercoladorTmp.getPorcenUtilidad() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getPorcenUtilidad()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setSubtotalCostoOcv((tecnologiaTratamientoAguaFiltroPercoladorTmp.getSubtotalCostoOcv() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getSubtotalCostoOcv()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setSubtotalCostoOcvAdministracion((tecnologiaTratamientoAguaFiltroPercoladorTmp.getSubtotalCostoOcvAdministracion() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getSubtotalCostoOcvAdministracion()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setSubtotalCostoOcvImprevistos((tecnologiaTratamientoAguaFiltroPercoladorTmp.getSubtotalCostoOcvImprevistos() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getSubtotalCostoOcvImprevistos()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setSubtotalCostoOcvIvaEquipos((tecnologiaTratamientoAguaFiltroPercoladorTmp.getSubtotalCostoOcvIvaEquipos() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getSubtotalCostoOcvIvaEquipos()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setSubtotalCostoOcvIvaSobreUtilidad((tecnologiaTratamientoAguaFiltroPercoladorTmp.getSubtotalCostoOcvIvaSobreUtilidad() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getSubtotalCostoOcvIvaSobreUtilidad()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setSubtotalCostoOcvUtilidad((tecnologiaTratamientoAguaFiltroPercoladorTmp.getSubtotalCostoOcvUtilidad() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getSubtotalCostoOcvUtilidad()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setSubtotalRecursos((tecnologiaTratamientoAguaFiltroPercoladorTmp.getSubtotalRecursos() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getSubtotalRecursos()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setTipoTecnologia((tecnologiaTratamientoAguaFiltroPercoladorTmp.getTipoTecnologia() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getTipoTecnologia()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setTotalCostoOcvPrimerAnio((tecnologiaTratamientoAguaFiltroPercoladorTmp.getTotalCostoOcvPrimerAnio() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getTotalCostoOcvPrimerAnio()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setTotalCostoOcvPrimerProyectado((tecnologiaTratamientoAguaFiltroPercoladorTmp.getTotalCostoOcvPrimerProyectado() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getTotalCostoOcvPrimerProyectado()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO2.setUsuarioDigitacion((tecnologiaTratamientoAguaFiltroPercoladorTmp.getUsuarioDigitacion() != null)
                    ? tecnologiaTratamientoAguaFiltroPercoladorTmp.getUsuarioDigitacion()
                    : null);
                tecnologiaTratamientoAguaFiltroPercoladorDTO.add(tecnologiaTratamientoAguaFiltroPercoladorDTO2);
            }

            return tecnologiaTratamientoAguaFiltroPercoladorDTO;
        } catch (Exception e) {
            throw e;
        }
    }

    @Transactional(readOnly = true)
    public TecnologiaTratamientoAguaFiltroPercolador getTecnologiaTratamientoAguaFiltroPercolador(
        Long tecnologiaTratamientoAguaId) throws Exception {
        log.debug("getting TecnologiaTratamientoAguaFiltroPercolador instance");

        TecnologiaTratamientoAguaFiltroPercolador entity = null;

        try {
            entity = tecnologiaTratamientoAguaFiltroPercoladorDAO.findById(tecnologiaTratamientoAguaId);
        } catch (Exception e) {
            log.error("get TecnologiaTratamientoAguaFiltroPercolador failed", e);
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAguaFiltroPercolador");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaFiltroPercolador> findPageTecnologiaTratamientoAguaFiltroPercolador(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception {
        List<TecnologiaTratamientoAguaFiltroPercolador> entity = null;

        try {
            entity = tecnologiaTratamientoAguaFiltroPercoladorDAO.findPage(sortColumnName,
                    sortAscending, startRow, maxResults);
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAguaFiltroPercolador Count");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public Long findTotalNumberTecnologiaTratamientoAguaFiltroPercolador()
        throws Exception {
        Long entity = null;

        try {
            entity = tecnologiaTratamientoAguaFiltroPercoladorDAO.count();
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAguaFiltroPercolador Count");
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
    public List<TecnologiaTratamientoAguaFiltroPercolador> findByCriteria(
        Object[] variables, Object[] variablesBetween,
        Object[] variablesBetweenDates) throws Exception {
        List<TecnologiaTratamientoAguaFiltroPercolador> list = new ArrayList<TecnologiaTratamientoAguaFiltroPercolador>();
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
            list = tecnologiaTratamientoAguaFiltroPercoladorDAO.findByCriteria(where);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        } finally {
        }

        return list;
    }
}
