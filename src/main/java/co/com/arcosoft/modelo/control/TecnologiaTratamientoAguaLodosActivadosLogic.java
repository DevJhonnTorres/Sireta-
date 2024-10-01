package co.com.arcosoft.modelo.control;

import co.com.arcosoft.dataaccess.dao.*;
import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaLodosActivadosDTO;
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
@Service("TecnologiaTratamientoAguaLodosActivadosLogic")
public class TecnologiaTratamientoAguaLodosActivadosLogic
    implements ITecnologiaTratamientoAguaLodosActivadosLogic {
    private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaLodosActivadosLogic.class);

    /**
     * DAO injected by Spring that manages TecnologiaTratamientoAguaLodosActivados entities
     *
     */
    @Autowired
    private ITecnologiaTratamientoAguaLodosActivadosDAO tecnologiaTratamientoAguaLodosActivadosDAO;

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaLodosActivados> getTecnologiaTratamientoAguaLodosActivados()
        throws Exception {
        log.debug(
            "finding all TecnologiaTratamientoAguaLodosActivados instances");

        List<TecnologiaTratamientoAguaLodosActivados> list = new ArrayList<TecnologiaTratamientoAguaLodosActivados>();

        try {
            list = tecnologiaTratamientoAguaLodosActivadosDAO.findAll();
        } catch (Exception e) {
            log.error("finding all TecnologiaTratamientoAguaLodosActivados failed",
                e);
            throw new ZMessManager().new GettingException(ZMessManager.ALL +
                "TecnologiaTratamientoAguaLodosActivados");
        } finally {
        }

        return list;
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void saveTecnologiaTratamientoAguaLodosActivados(
        TecnologiaTratamientoAguaLodosActivados entity)
        throws Exception {
        log.debug("saving TecnologiaTratamientoAguaLodosActivados instance");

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

            if ((entity.getLactivadosAlturaDeExcavacionM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosAlturaDeExcavacionM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosAlturaDeExcavacionM");
            }

            if ((entity.getLactivadosAlturaTotalM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosAlturaTotalM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosAlturaTotalM");
            }

            if ((entity.getLactivadosAnchoM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosAnchoM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosAnchoM");
            }

            if ((entity.getLactivadosAnchoMUnidad() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosAnchoMUnidad(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosAnchoMUnidad");
            }

            if ((entity.getLactivadosAreaM2() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosAreaM2(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosAreaM2");
            }

            if ((entity.getLactivadosCalculoDeArea() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosCalculoDeArea(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosCalculoDeArea");
            }

            if ((entity.getLactivadosColiformesFecalesUfc100Ml() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosColiformesFecalesUfc100Ml(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosColiformesFecalesUfc100Ml");
            }

            if ((entity.getLactivadosDboMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosDboMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosDboMgL");
            }

            if ((entity.getLactivadosDistanciaALinderos() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosDistanciaALinderos(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosDistanciaALinderos");
            }

            if ((entity.getLactivadosDqoMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosDqoMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosDqoMgL");
            }

            if ((entity.getLactivadosEColiUfc100Ml() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosEColiUfc100Ml(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosEColiUfc100Ml");
            }

            if ((entity.getLactivadosEspesorDeMurosM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosEspesorDeMurosM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosEspesorDeMurosM");
            }

            if ((entity.getLactivadosEspesorLosaM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosEspesorLosaM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosEspesorLosaM");
            }

            if ((entity.getLactivadosHuevosDeHelmintosHuevosLitro() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosHuevosDeHelmintosHuevosLitro(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosHuevosDeHelmintosHuevosLitro");
            }

            if ((entity.getLactivadosLongitudM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosLongitudM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosLongitudM");
            }

            if ((entity.getLactivadosLongitudMUnidad() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosLongitudMUnidad(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosLongitudMUnidad");
            }

            if ((entity.getLactivadosNitogenoTotalMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosNitogenoTotalMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosNitogenoTotalMgL");
            }

            if ((entity.getLactivadosNumeroDeUnidades() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosNumeroDeUnidades(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosNumeroDeUnidades");
            }

            if ((entity.getLactivadosProduccionDeLodosKgDia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosProduccionDeLodosKgDia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosProduccionDeLodosKgDia");
            }

            if ((entity.getLactivadosProfundidadUtilMUnidad() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosProfundidadUtilMUnidad(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosProfundidadUtilMUnidad");
            }

            if ((entity.getLactivadosQLS() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosQLS(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosQLS");
            }

            if ((entity.getLactivadosRelacAMReco0204() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosRelacAMReco0204(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosRelacAMReco0204");
            }

            if ((entity.getLactivadosSstMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosSstMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosSstMgL");
            }

            if ((entity.getLactivadosSulfatosMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosSulfatosMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosSulfatosMgL");
            }

            if ((entity.getLactivadosTemperaturaC() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosTemperaturaC(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosTemperaturaC");
            }

            if ((entity.getLactivadosTrh() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosTrh(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosTrh");
            }

            if ((entity.getLactivadosVolumenDelTanqueDeAeracion() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosVolumenDelTanqueDeAeracion(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosVolumenDelTanqueDeAeracion");
            }

            if ((entity.getLactivadosXvMgLSsvlmRecom15003000() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosXvMgLSsvlmRecom15003000(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosXvMgLSsvlmRecom15003000");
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
 

            tecnologiaTratamientoAguaLodosActivadosDAO.save(entity);

            log.debug("save TecnologiaTratamientoAguaLodosActivados successful");
        } catch (Exception e) {
            log.error("save TecnologiaTratamientoAguaLodosActivados failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void deleteTecnologiaTratamientoAguaLodosActivados(
        TecnologiaTratamientoAguaLodosActivados entity)
        throws Exception {
        log.debug("deleting TecnologiaTratamientoAguaLodosActivados instance");

        if (entity == null) {
            throw new ZMessManager().new NullEntityExcepcion(
                "TecnologiaTratamientoAguaLodosActivados");
        }

        if (entity.getTecnologiaTratamientoAguaId() == null) {
            throw new ZMessManager().new EmptyFieldException(
                "tecnologiaTratamientoAguaId");
        }

        try {
            tecnologiaTratamientoAguaLodosActivadosDAO.delete(entity);

            log.debug(
                "delete TecnologiaTratamientoAguaLodosActivados successful");
        } catch (Exception e) {
            log.error("delete TecnologiaTratamientoAguaLodosActivados failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void updateTecnologiaTratamientoAguaLodosActivados(
        TecnologiaTratamientoAguaLodosActivados entity)
        throws Exception {
        log.debug("updating TecnologiaTratamientoAguaLodosActivados instance");

        try {
            if (entity == null) {
                throw new ZMessManager().new NullEntityExcepcion(
                    "TecnologiaTratamientoAguaLodosActivados");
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

            if ((entity.getLactivadosAlturaDeExcavacionM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosAlturaDeExcavacionM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosAlturaDeExcavacionM");
            }

            if ((entity.getLactivadosAlturaTotalM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosAlturaTotalM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosAlturaTotalM");
            }

            if ((entity.getLactivadosAnchoM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosAnchoM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosAnchoM");
            }

            if ((entity.getLactivadosAnchoMUnidad() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosAnchoMUnidad(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosAnchoMUnidad");
            }

            if ((entity.getLactivadosAreaM2() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosAreaM2(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosAreaM2");
            }

            if ((entity.getLactivadosCalculoDeArea() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosCalculoDeArea(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosCalculoDeArea");
            }

            if ((entity.getLactivadosColiformesFecalesUfc100Ml() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosColiformesFecalesUfc100Ml(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosColiformesFecalesUfc100Ml");
            }

            if ((entity.getLactivadosDboMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosDboMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosDboMgL");
            }

            if ((entity.getLactivadosDistanciaALinderos() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosDistanciaALinderos(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosDistanciaALinderos");
            }

            if ((entity.getLactivadosDqoMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosDqoMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosDqoMgL");
            }

            if ((entity.getLactivadosEColiUfc100Ml() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosEColiUfc100Ml(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosEColiUfc100Ml");
            }

            if ((entity.getLactivadosEspesorDeMurosM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosEspesorDeMurosM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosEspesorDeMurosM");
            }

            if ((entity.getLactivadosEspesorLosaM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosEspesorLosaM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosEspesorLosaM");
            }

            if ((entity.getLactivadosHuevosDeHelmintosHuevosLitro() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosHuevosDeHelmintosHuevosLitro(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosHuevosDeHelmintosHuevosLitro");
            }

            if ((entity.getLactivadosLongitudM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosLongitudM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosLongitudM");
            }

            if ((entity.getLactivadosLongitudMUnidad() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosLongitudMUnidad(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosLongitudMUnidad");
            }

            if ((entity.getLactivadosNitogenoTotalMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosNitogenoTotalMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosNitogenoTotalMgL");
            }

            if ((entity.getLactivadosNumeroDeUnidades() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosNumeroDeUnidades(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosNumeroDeUnidades");
            }

            if ((entity.getLactivadosProduccionDeLodosKgDia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosProduccionDeLodosKgDia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosProduccionDeLodosKgDia");
            }

            if ((entity.getLactivadosProfundidadUtilMUnidad() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosProfundidadUtilMUnidad(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosProfundidadUtilMUnidad");
            }

            if ((entity.getLactivadosQLS() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosQLS(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosQLS");
            }

            if ((entity.getLactivadosRelacAMReco0204() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosRelacAMReco0204(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosRelacAMReco0204");
            }

            if ((entity.getLactivadosSstMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosSstMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosSstMgL");
            }

            if ((entity.getLactivadosSulfatosMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosSulfatosMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosSulfatosMgL");
            }

            if ((entity.getLactivadosTemperaturaC() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosTemperaturaC(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosTemperaturaC");
            }

            if ((entity.getLactivadosTrh() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosTrh(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosTrh");
            }

            if ((entity.getLactivadosVolumenDelTanqueDeAeracion() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosVolumenDelTanqueDeAeracion(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosVolumenDelTanqueDeAeracion");
            }

            if ((entity.getLactivadosXvMgLSsvlmRecom15003000() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getLactivadosXvMgLSsvlmRecom15003000(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "lactivadosXvMgLSsvlmRecom15003000");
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

            tecnologiaTratamientoAguaLodosActivadosDAO.update(entity);

            log.debug(
                "update TecnologiaTratamientoAguaLodosActivados successful");
        } catch (Exception e) {
            log.error("update TecnologiaTratamientoAguaLodosActivados failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaLodosActivadosDTO> getDataTecnologiaTratamientoAguaLodosActivados()
        throws Exception {
        try {
            List<TecnologiaTratamientoAguaLodosActivados> tecnologiaTratamientoAguaLodosActivados =
                tecnologiaTratamientoAguaLodosActivadosDAO.findAll();

            List<TecnologiaTratamientoAguaLodosActivadosDTO> tecnologiaTratamientoAguaLodosActivadosDTO =
                new ArrayList<TecnologiaTratamientoAguaLodosActivadosDTO>();

            for (TecnologiaTratamientoAguaLodosActivados tecnologiaTratamientoAguaLodosActivadosTmp : tecnologiaTratamientoAguaLodosActivados) {
                TecnologiaTratamientoAguaLodosActivadosDTO tecnologiaTratamientoAguaLodosActivadosDTO2 =
                    new TecnologiaTratamientoAguaLodosActivadosDTO();

                tecnologiaTratamientoAguaLodosActivadosDTO2.setTecnologiaTratamientoAguaId(tecnologiaTratamientoAguaLodosActivadosTmp.getTecnologiaTratamientoAguaId());
                tecnologiaTratamientoAguaLodosActivadosDTO2.setAlternativaStaId((tecnologiaTratamientoAguaLodosActivadosTmp.getAlternativaStaId() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getAlternativaStaId()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setApdcColiformesFecalesPercapitaUfchabdia((tecnologiaTratamientoAguaLodosActivadosTmp.getApdcColiformesFecalesPercapitaUfchabdia() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getApdcColiformesFecalesPercapitaUfchabdia()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setApdcDbo5PercapitaKghabdia((tecnologiaTratamientoAguaLodosActivadosTmp.getApdcDbo5PercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getApdcDbo5PercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setApdcDqoPercapitaKghabdia((tecnologiaTratamientoAguaLodosActivadosTmp.getApdcDqoPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getApdcDqoPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setApdcEcoliPercapitaUfchabdia((tecnologiaTratamientoAguaLodosActivadosTmp.getApdcEcoliPercapitaUfchabdia() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getApdcEcoliPercapitaUfchabdia()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setApdcHuevosHelmintosPercapitaHuevosl((tecnologiaTratamientoAguaLodosActivadosTmp.getApdcHuevosHelmintosPercapitaHuevosl() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getApdcHuevosHelmintosPercapitaHuevosl()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setApdcNitrogenoTotalPercapitaKghabdia((tecnologiaTratamientoAguaLodosActivadosTmp.getApdcNitrogenoTotalPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getApdcNitrogenoTotalPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setApdcSstPercapitaKghabdia((tecnologiaTratamientoAguaLodosActivadosTmp.getApdcSstPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getApdcSstPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setApdcSulfatosPercapitaKghabdia((tecnologiaTratamientoAguaLodosActivadosTmp.getApdcSulfatosPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getApdcSulfatosPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setCalculoAreaFinal((tecnologiaTratamientoAguaLodosActivadosTmp.getCalculoAreaFinal() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getCalculoAreaFinal()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setCaudalMaximoDiario((tecnologiaTratamientoAguaLodosActivadosTmp.getCaudalMaximoDiario() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getCaudalMaximoDiario()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setCaudalMaximoHorario((tecnologiaTratamientoAguaLodosActivadosTmp.getCaudalMaximoHorario() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getCaudalMaximoHorario()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setCaudalMaximoMensual((tecnologiaTratamientoAguaLodosActivadosTmp.getCaudalMaximoMensual() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getCaudalMaximoMensual()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setCcddDbo5AfluenteKgdia((tecnologiaTratamientoAguaLodosActivadosTmp.getCcddDbo5AfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getCcddDbo5AfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setCcddDqoAfluenteKgdia((tecnologiaTratamientoAguaLodosActivadosTmp.getCcddDqoAfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getCcddDqoAfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setCcddSstAfluenteKgdia((tecnologiaTratamientoAguaLodosActivadosTmp.getCcddSstAfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getCcddSstAfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setCcddTaTemperaturaAmbienteoc((tecnologiaTratamientoAguaLodosActivadosTmp.getCcddTaTemperaturaAmbienteoc() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getCcddTaTemperaturaAmbienteoc()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setCcddTitemperaturaAfluenteoc((tecnologiaTratamientoAguaLodosActivadosTmp.getCcddTitemperaturaAfluenteoc() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getCcddTitemperaturaAfluenteoc()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setCdaColiformesFecalesUfc100ml((tecnologiaTratamientoAguaLodosActivadosTmp.getCdaColiformesFecalesUfc100ml() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getCdaColiformesFecalesUfc100ml()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setCdaDbomgl((tecnologiaTratamientoAguaLodosActivadosTmp.getCdaDbomgl() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getCdaDbomgl()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setCdaDqomlg((tecnologiaTratamientoAguaLodosActivadosTmp.getCdaDqomlg() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getCdaDqomlg()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setCdaEcoliUfc100Ml((tecnologiaTratamientoAguaLodosActivadosTmp.getCdaEcoliUfc100Ml() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getCdaEcoliUfc100Ml()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setCdaHuevosDeHelmintosHuevoslitro((tecnologiaTratamientoAguaLodosActivadosTmp.getCdaHuevosDeHelmintosHuevoslitro() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getCdaHuevosDeHelmintosHuevoslitro()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setCdaNitrogenoTotalmgl((tecnologiaTratamientoAguaLodosActivadosTmp.getCdaNitrogenoTotalmgl() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getCdaNitrogenoTotalmgl()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setCdaPh((tecnologiaTratamientoAguaLodosActivadosTmp.getCdaPh() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getCdaPh() : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setCdaSstmgl((tecnologiaTratamientoAguaLodosActivadosTmp.getCdaSstmgl() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getCdaSstmgl()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setCdaSulfatosmgl((tecnologiaTratamientoAguaLodosActivadosTmp.getCdaSulfatosmgl() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getCdaSulfatosmgl()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setCdaTemperatura((tecnologiaTratamientoAguaLodosActivadosTmp.getCdaTemperatura() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getCdaTemperatura()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setCompania((tecnologiaTratamientoAguaLodosActivadosTmp.getCompania() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getCompania()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdAniocenso((tecnologiaTratamientoAguaLodosActivadosTmp.getDdAniocenso() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdAniocenso()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdAreaComercial((tecnologiaTratamientoAguaLodosActivadosTmp.getDdAreaComercial() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdAreaComercial()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdAreaIndustrial((tecnologiaTratamientoAguaLodosActivadosTmp.getDdAreaIndustrial() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdAreaIndustrial()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdAreaInfiltracionHas((tecnologiaTratamientoAguaLodosActivadosTmp.getDdAreaInfiltracionHas() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdAreaInfiltracionHas()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdAreaInstitucionales((tecnologiaTratamientoAguaLodosActivadosTmp.getDdAreaInstitucionales() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdAreaInstitucionales()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdCaudalDeAguasResidualesComerciales((tecnologiaTratamientoAguaLodosActivadosTmp.getDdCaudalDeAguasResidualesComerciales() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdCaudalDeAguasResidualesComerciales()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdCaudalDeAguasResidualesDomesticas((tecnologiaTratamientoAguaLodosActivadosTmp.getDdCaudalDeAguasResidualesDomesticas() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdCaudalDeAguasResidualesDomesticas()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdCaudalDeAguasResidualesIndustriales((tecnologiaTratamientoAguaLodosActivadosTmp.getDdCaudalDeAguasResidualesIndustriales() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdCaudalDeAguasResidualesIndustriales()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdCaudalDeAguasResidualesInstitucionales((tecnologiaTratamientoAguaLodosActivadosTmp.getDdCaudalDeAguasResidualesInstitucionales() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdCaudalDeAguasResidualesInstitucionales()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdCaudalDeInfiltracionLs((tecnologiaTratamientoAguaLodosActivadosTmp.getDdCaudalDeInfiltracionLs() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdCaudalDeInfiltracionLs()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdCaudalTotalDeAguasResiduales((tecnologiaTratamientoAguaLodosActivadosTmp.getDdCaudalTotalDeAguasResiduales() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdCaudalTotalDeAguasResiduales()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdCenso2018((tecnologiaTratamientoAguaLodosActivadosTmp.getDdCenso2018() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdCenso2018()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdCoberturaDeAlcantarillado((tecnologiaTratamientoAguaLodosActivadosTmp.getDdCoberturaDeAlcantarillado() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdCoberturaDeAlcantarillado()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdDotacionNeta((tecnologiaTratamientoAguaLodosActivadosTmp.getDdDotacionNeta() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdDotacionNeta()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdFactorDeRetorno((tecnologiaTratamientoAguaLodosActivadosTmp.getDdFactorDeRetorno() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdFactorDeRetorno()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdFactorProduccionDeAguasResidualesComerciales((tecnologiaTratamientoAguaLodosActivadosTmp.getDdFactorProduccionDeAguasResidualesComerciales() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdFactorProduccionDeAguasResidualesComerciales()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdFactorProduccionDeAguasResidualesIndustriales((tecnologiaTratamientoAguaLodosActivadosTmp.getDdFactorProduccionDeAguasResidualesIndustriales() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdFactorProduccionDeAguasResidualesIndustriales()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdFactorProduccionDeAguasResidualesInstitucionales((tecnologiaTratamientoAguaLodosActivadosTmp.getDdFactorProduccionDeAguasResidualesInstitucionales() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdFactorProduccionDeAguasResidualesInstitucionales()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdInfiltracionLshas((tecnologiaTratamientoAguaLodosActivadosTmp.getDdInfiltracionLshas() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdInfiltracionLshas()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdMunicipio((tecnologiaTratamientoAguaLodosActivadosTmp.getDdMunicipio() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdMunicipio()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdNumeroDeHabitantesPorVivienda((tecnologiaTratamientoAguaLodosActivadosTmp.getDdNumeroDeHabitantesPorVivienda() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdNumeroDeHabitantesPorVivienda()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdNumeroDeUsuarios((tecnologiaTratamientoAguaLodosActivadosTmp.getDdNumeroDeUsuarios() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdNumeroDeUsuarios()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdPeriodoDeDisenio((tecnologiaTratamientoAguaLodosActivadosTmp.getDdPeriodoDeDisenio() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdPeriodoDeDisenio()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdPlanta((tecnologiaTratamientoAguaLodosActivadosTmp.getDdPlanta() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdPlanta()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdPoblacionActual((tecnologiaTratamientoAguaLodosActivadosTmp.getDdPoblacionActual() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdPoblacionActual()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdPoblacionEsperada((tecnologiaTratamientoAguaLodosActivadosTmp.getDdPoblacionEsperada() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdPoblacionEsperada()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdQmedioLs((tecnologiaTratamientoAguaLodosActivadosTmp.getDdQmedioLs() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdQmedioLs()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdTasaGeometrica((tecnologiaTratamientoAguaLodosActivadosTmp.getDdTasaGeometrica() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdTasaGeometrica()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdcCaudalDeCadaReactor((tecnologiaTratamientoAguaLodosActivadosTmp.getDdcCaudalDeCadaReactor() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdcCaudalDeCadaReactor()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdcCaudalDeDiseniols((tecnologiaTratamientoAguaLodosActivadosTmp.getDdcCaudalDeDiseniols() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdcCaudalDeDiseniols()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdcCaudalMaximols((tecnologiaTratamientoAguaLodosActivadosTmp.getDdcCaudalMaximols() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdcCaudalMaximols()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdcCaudalMediols((tecnologiaTratamientoAguaLodosActivadosTmp.getDdcCaudalMediols() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdcCaudalMediols()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdcDboMgl((tecnologiaTratamientoAguaLodosActivadosTmp.getDdcDboMgl() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdcDboMgl()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdcDqoMgl((tecnologiaTratamientoAguaLodosActivadosTmp.getDdcDqoMgl() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdcDqoMgl()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdcNumeroDeUnidades((tecnologiaTratamientoAguaLodosActivadosTmp.getDdcNumeroDeUnidades() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdcNumeroDeUnidades()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDdcSstMgl((tecnologiaTratamientoAguaLodosActivadosTmp.getDdcSstMgl() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDdcSstMgl()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setDistanciaLinderosParaarea((tecnologiaTratamientoAguaLodosActivadosTmp.getDistanciaLinderosParaarea() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getDistanciaLinderosParaarea()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setEstado((tecnologiaTratamientoAguaLodosActivadosTmp.getEstado() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getEstado()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setFechaCreacion(tecnologiaTratamientoAguaLodosActivadosTmp.getFechaCreacion());
                tecnologiaTratamientoAguaLodosActivadosDTO2.setFechaModificacion(tecnologiaTratamientoAguaLodosActivadosTmp.getFechaModificacion());
                tecnologiaTratamientoAguaLodosActivadosDTO2.setFmd((tecnologiaTratamientoAguaLodosActivadosTmp.getFmd() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getFmd() : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setFmdCalcu((tecnologiaTratamientoAguaLodosActivadosTmp.getFmdCalcu() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getFmdCalcu()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setFmh((tecnologiaTratamientoAguaLodosActivadosTmp.getFmh() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getFmh() : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setFmhCalcu((tecnologiaTratamientoAguaLodosActivadosTmp.getFmhCalcu() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getFmhCalcu()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setFmm((tecnologiaTratamientoAguaLodosActivadosTmp.getFmm() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getFmm() : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setFmmCalcu((tecnologiaTratamientoAguaLodosActivadosTmp.getFmmCalcu() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getFmmCalcu()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setLactivadosAlturaDeExcavacionM((tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosAlturaDeExcavacionM() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosAlturaDeExcavacionM()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setLactivadosAlturaTotalM((tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosAlturaTotalM() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosAlturaTotalM()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setLactivadosAnchoM((tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosAnchoM() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosAnchoM()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setLactivadosAnchoMUnidad((tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosAnchoMUnidad() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosAnchoMUnidad()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setLactivadosAreaM2((tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosAreaM2() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosAreaM2()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setLactivadosCalculoDeArea((tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosCalculoDeArea() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosCalculoDeArea()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setLactivadosColiformesFecalesUfc100Ml((tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosColiformesFecalesUfc100Ml() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosColiformesFecalesUfc100Ml()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setLactivadosDboMgL((tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosDboMgL() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosDboMgL()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setLactivadosDistanciaALinderos((tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosDistanciaALinderos() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosDistanciaALinderos()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setLactivadosDqoMgL((tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosDqoMgL() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosDqoMgL()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setLactivadosEColiUfc100Ml((tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosEColiUfc100Ml() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosEColiUfc100Ml()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setLactivadosEspesorDeMurosM((tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosEspesorDeMurosM() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosEspesorDeMurosM()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setLactivadosEspesorLosaM((tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosEspesorLosaM() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosEspesorLosaM()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setLactivadosHuevosDeHelmintosHuevosLitro((tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosHuevosDeHelmintosHuevosLitro() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosHuevosDeHelmintosHuevosLitro()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setLactivadosLongitudM((tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosLongitudM() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosLongitudM()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setLactivadosLongitudMUnidad((tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosLongitudMUnidad() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosLongitudMUnidad()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setLactivadosNitogenoTotalMgL((tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosNitogenoTotalMgL() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosNitogenoTotalMgL()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setLactivadosNumeroDeUnidades((tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosNumeroDeUnidades() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosNumeroDeUnidades()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setLactivadosProduccionDeLodosKgDia((tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosProduccionDeLodosKgDia() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosProduccionDeLodosKgDia()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setLactivadosProfundidadUtilMUnidad((tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosProfundidadUtilMUnidad() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosProfundidadUtilMUnidad()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setLactivadosQLS((tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosQLS() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosQLS()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setLactivadosRelacAMReco0204((tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosRelacAMReco0204() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosRelacAMReco0204()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setLactivadosSstMgL((tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosSstMgL() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosSstMgL()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setLactivadosSulfatosMgL((tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosSulfatosMgL() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosSulfatosMgL()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setLactivadosTemperaturaC((tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosTemperaturaC() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosTemperaturaC()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setLactivadosTrh((tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosTrh() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosTrh()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setLactivadosVolumenDelTanqueDeAeracion((tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosVolumenDelTanqueDeAeracion() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosVolumenDelTanqueDeAeracion()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setLactivadosXvMgLSsvlmRecom15003000((tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosXvMgLSsvlmRecom15003000() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getLactivadosXvMgLSsvlmRecom15003000()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setPorcenAdministracion((tecnologiaTratamientoAguaLodosActivadosTmp.getPorcenAdministracion() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getPorcenAdministracion()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setPorcenImprevistos((tecnologiaTratamientoAguaLodosActivadosTmp.getPorcenImprevistos() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getPorcenImprevistos()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setPorcenIvaSobreUtilidad((tecnologiaTratamientoAguaLodosActivadosTmp.getPorcenIvaSobreUtilidad() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getPorcenIvaSobreUtilidad()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setPorcenUtilidad((tecnologiaTratamientoAguaLodosActivadosTmp.getPorcenUtilidad() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getPorcenUtilidad()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setSubtotalCostoOcv((tecnologiaTratamientoAguaLodosActivadosTmp.getSubtotalCostoOcv() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getSubtotalCostoOcv()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setSubtotalCostoOcvAdministracion((tecnologiaTratamientoAguaLodosActivadosTmp.getSubtotalCostoOcvAdministracion() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getSubtotalCostoOcvAdministracion()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setSubtotalCostoOcvImprevistos((tecnologiaTratamientoAguaLodosActivadosTmp.getSubtotalCostoOcvImprevistos() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getSubtotalCostoOcvImprevistos()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setSubtotalCostoOcvIvaEquipos((tecnologiaTratamientoAguaLodosActivadosTmp.getSubtotalCostoOcvIvaEquipos() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getSubtotalCostoOcvIvaEquipos()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setSubtotalCostoOcvIvaSobreUtilidad((tecnologiaTratamientoAguaLodosActivadosTmp.getSubtotalCostoOcvIvaSobreUtilidad() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getSubtotalCostoOcvIvaSobreUtilidad()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setSubtotalCostoOcvUtilidad((tecnologiaTratamientoAguaLodosActivadosTmp.getSubtotalCostoOcvUtilidad() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getSubtotalCostoOcvUtilidad()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setSubtotalRecursos((tecnologiaTratamientoAguaLodosActivadosTmp.getSubtotalRecursos() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getSubtotalRecursos()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setTipoTecnologia((tecnologiaTratamientoAguaLodosActivadosTmp.getTipoTecnologia() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getTipoTecnologia()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setTotalCostoOcvPrimerAnio((tecnologiaTratamientoAguaLodosActivadosTmp.getTotalCostoOcvPrimerAnio() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getTotalCostoOcvPrimerAnio()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setTotalCostoOcvPrimerProyectado((tecnologiaTratamientoAguaLodosActivadosTmp.getTotalCostoOcvPrimerProyectado() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getTotalCostoOcvPrimerProyectado()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO2.setUsuarioDigitacion((tecnologiaTratamientoAguaLodosActivadosTmp.getUsuarioDigitacion() != null)
                    ? tecnologiaTratamientoAguaLodosActivadosTmp.getUsuarioDigitacion()
                    : null);
                tecnologiaTratamientoAguaLodosActivadosDTO.add(tecnologiaTratamientoAguaLodosActivadosDTO2);
            }

            return tecnologiaTratamientoAguaLodosActivadosDTO;
        } catch (Exception e) {
            throw e;
        }
    }

    @Transactional(readOnly = true)
    public TecnologiaTratamientoAguaLodosActivados getTecnologiaTratamientoAguaLodosActivados(
        Long tecnologiaTratamientoAguaId) throws Exception {
        log.debug("getting TecnologiaTratamientoAguaLodosActivados instance");

        TecnologiaTratamientoAguaLodosActivados entity = null;

        try {
            entity = tecnologiaTratamientoAguaLodosActivadosDAO.findById(tecnologiaTratamientoAguaId);
        } catch (Exception e) {
            log.error("get TecnologiaTratamientoAguaLodosActivados failed", e);
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAguaLodosActivados");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaLodosActivados> findPageTecnologiaTratamientoAguaLodosActivados(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception {
        List<TecnologiaTratamientoAguaLodosActivados> entity = null;

        try {
            entity = tecnologiaTratamientoAguaLodosActivadosDAO.findPage(sortColumnName,
                    sortAscending, startRow, maxResults);
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAguaLodosActivados Count");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public Long findTotalNumberTecnologiaTratamientoAguaLodosActivados()
        throws Exception {
        Long entity = null;

        try {
            entity = tecnologiaTratamientoAguaLodosActivadosDAO.count();
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAguaLodosActivados Count");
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
    public List<TecnologiaTratamientoAguaLodosActivados> findByCriteria(
        Object[] variables, Object[] variablesBetween,
        Object[] variablesBetweenDates) throws Exception {
        List<TecnologiaTratamientoAguaLodosActivados> list = new ArrayList<TecnologiaTratamientoAguaLodosActivados>();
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
            list = tecnologiaTratamientoAguaLodosActivadosDAO.findByCriteria(where);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        } finally {
        }

        return list;
    }
}
