package co.com.arcosoft.modelo.control;

import co.com.arcosoft.dataaccess.dao.*;
import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaSediSecundarioDTO;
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
@Service("TecnologiaTratamientoAguaSediSecundarioLogic")
public class TecnologiaTratamientoAguaSediSecundarioLogic
    implements ITecnologiaTratamientoAguaSediSecundarioLogic {
    private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaSediSecundarioLogic.class);

    /**
     * DAO injected by Spring that manages TecnologiaTratamientoAguaSediSecundario entities
     *
     */
    @Autowired
    private ITecnologiaTratamientoAguaSediSecundarioDAO tecnologiaTratamientoAguaSediSecundarioDAO;

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaSediSecundario> getTecnologiaTratamientoAguaSediSecundario()
        throws Exception {
        log.debug(
            "finding all TecnologiaTratamientoAguaSediSecundario instances");

        List<TecnologiaTratamientoAguaSediSecundario> list = new ArrayList<TecnologiaTratamientoAguaSediSecundario>();

        try {
            list = tecnologiaTratamientoAguaSediSecundarioDAO.findAll();
        } catch (Exception e) {
            log.error("finding all TecnologiaTratamientoAguaSediSecundario failed",
                e);
            throw new ZMessManager().new GettingException(ZMessManager.ALL +
                "TecnologiaTratamientoAguaSediSecundario");
        } finally {
        }

        return list;
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void saveTecnologiaTratamientoAguaSediSecundario(
        TecnologiaTratamientoAguaSediSecundario entity)
        throws Exception {
        log.debug("saving TecnologiaTratamientoAguaSediSecundario instance");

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

            if ((entity.getSsecundarioAlturaDeExcavacionM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioAlturaDeExcavacionM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioAlturaDeExcavacionM");
            }

            if ((entity.getSsecundarioAlturaM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioAlturaM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioAlturaM");
            }

            if ((entity.getSsecundarioAlturaTotalM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioAlturaTotalM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioAlturaTotalM");
            }

            if ((entity.getSsecundarioAlturaUtil() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioAlturaUtil(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioAlturaUtil");
            }

            if ((entity.getSsecundarioAreaUnidad() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioAreaUnidad(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioAreaUnidad");
            }

            if ((entity.getSsecundarioCargaAplicadaParaCaudalMaximo() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioCargaAplicadaParaCaudalMaximo(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioCargaAplicadaParaCaudalMaximo");
            }

            if ((entity.getSsecundarioCargaSobreElVertederoM3MDia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioCargaSobreElVertederoM3MDia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioCargaSobreElVertederoM3MDia");
            }

            if ((entity.getSsecundarioCargaSobreVerteCaudalMaximo() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioCargaSobreVerteCaudalMaximo(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioCargaSobreVerteCaudalMaximo");
            }

            if ((entity.getSsecundarioCargaSuperficialAplicadaM3M2D() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioCargaSuperficialAplicadaM3M2D(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioCargaSuperficialAplicadaM3M2D");
            }

            if ((entity.getSsecundarioCaudalPorUnidad() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioCaudalPorUnidad(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioCaudalPorUnidad");
            }

            if ((entity.getSsecundarioColiformesFecalesUfc100Ml() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioColiformesFecalesUfc100Ml(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioColiformesFecalesUfc100Ml");
            }

            if ((entity.getSsecundarioDbo5EfluenteMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioDbo5EfluenteMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioDbo5EfluenteMgL");
            }

            if ((entity.getSsecundarioDiametroM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioDiametroM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioDiametroM");
            }

            if ((entity.getSsecundarioDimensionamientoAlturaUtil() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioDimensionamientoAlturaUtil(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioDimensionamientoAlturaUtil");
            }

            if ((entity.getSsecundarioDqoEfluenteMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioDqoEfluenteMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioDqoEfluenteMgL");
            }

            if ((entity.getSsecundarioEColiUfc100Ml() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioEColiUfc100Ml(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioEColiUfc100Ml");
            }

            if ((entity.getSsecundarioEspesorDeMurosM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioEspesorDeMurosM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioEspesorDeMurosM");
            }

            if ((entity.getSsecundarioEspesorLosaM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioEspesorLosaM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioEspesorLosaM");
            }

            if ((entity.getSsecundarioHuevosDeHelmintosHuevosL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioHuevosDeHelmintosHuevosL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioHuevosDeHelmintosHuevosL");
            }

            if ((entity.getSsecundarioL1M() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioL1M(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioL1M");
            }

            if ((entity.getSsecundarioNitrogenoTotalMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioNitrogenoTotalMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioNitrogenoTotalMgL");
            }

            if ((entity.getSsecundarioNumeroDeUnidades() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioNumeroDeUnidades(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioNumeroDeUnidades");
            }

            if ((entity.getSsecundarioRemdbo5() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioRemdbo5(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioRemdbo5");
            }

            if ((entity.getSsecundarioRemdqo() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioRemdqo(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioRemdqo");
            }

            if ((entity.getSsecundarioRemocioncoliformesFecales() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioRemocioncoliformesFecales(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioRemocioncoliformesFecales");
            }

            if ((entity.getSsecundarioRemocionecoli() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioRemocionecoli(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioRemocionecoli");
            }

            if ((entity.getSsecundarioRemocionhuevosDeHelmintos() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioRemocionhuevosDeHelmintos(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioRemocionhuevosDeHelmintos");
            }

            if ((entity.getSsecundarioRemocionnitrogenoTotal() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioRemocionnitrogenoTotal(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioRemocionnitrogenoTotal");
            }

            if ((entity.getSsecundarioRemsst() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioRemsst(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioRemsst");
            }

            if ((entity.getSsecundarioRemsulfatos() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioRemsulfatos(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioRemsulfatos");
            }

            if ((entity.getSsecundarioSeccion() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioSeccion(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioSeccion");
            }

            if ((entity.getSsecundarioSstEfluenteMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioSstEfluenteMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioSstEfluenteMgL");
            }

            if ((entity.getSsecundarioSulfatosEfluenteMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioSulfatosEfluenteMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioSulfatosEfluenteMgL");
            }

            if ((entity.getSsecundarioTiempoDeReteHidraCaudalMaximo() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioTiempoDeReteHidraCaudalMaximo(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioTiempoDeReteHidraCaudalMaximo");
            }

            if ((entity.getSsecundarioTiempoDeRetencion() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioTiempoDeRetencion(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioTiempoDeRetencion");
            }

            if ((entity.getSsecundarioTiempoDeRetencionMinimoHoras() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioTiempoDeRetencionMinimoHoras(), 8,
                        4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioTiempoDeRetencionMinimoHoras");
            }

            if ((entity.getSsecundarioVolumen() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioVolumen(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioVolumen");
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

       

            tecnologiaTratamientoAguaSediSecundarioDAO.save(entity);

            log.debug("save TecnologiaTratamientoAguaSediSecundario successful");
        } catch (Exception e) {
            log.error("save TecnologiaTratamientoAguaSediSecundario failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void deleteTecnologiaTratamientoAguaSediSecundario(
        TecnologiaTratamientoAguaSediSecundario entity)
        throws Exception {
        log.debug("deleting TecnologiaTratamientoAguaSediSecundario instance");

        if (entity == null) {
            throw new ZMessManager().new NullEntityExcepcion(
                "TecnologiaTratamientoAguaSediSecundario");
        }

        if (entity.getTecnologiaTratamientoAguaId() == null) {
            throw new ZMessManager().new EmptyFieldException(
                "tecnologiaTratamientoAguaId");
        }

        try {
            tecnologiaTratamientoAguaSediSecundarioDAO.delete(entity);

            log.debug(
                "delete TecnologiaTratamientoAguaSediSecundario successful");
        } catch (Exception e) {
            log.error("delete TecnologiaTratamientoAguaSediSecundario failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void updateTecnologiaTratamientoAguaSediSecundario(
        TecnologiaTratamientoAguaSediSecundario entity)
        throws Exception {
        log.debug("updating TecnologiaTratamientoAguaSediSecundario instance");

        try {
            if (entity == null) {
                throw new ZMessManager().new NullEntityExcepcion(
                    "TecnologiaTratamientoAguaSediSecundario");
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

            if ((entity.getSsecundarioAlturaDeExcavacionM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioAlturaDeExcavacionM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioAlturaDeExcavacionM");
            }

            if ((entity.getSsecundarioAlturaM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioAlturaM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioAlturaM");
            }

            if ((entity.getSsecundarioAlturaTotalM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioAlturaTotalM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioAlturaTotalM");
            }

            if ((entity.getSsecundarioAlturaUtil() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioAlturaUtil(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioAlturaUtil");
            }

            if ((entity.getSsecundarioAreaUnidad() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioAreaUnidad(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioAreaUnidad");
            }

            if ((entity.getSsecundarioCargaAplicadaParaCaudalMaximo() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioCargaAplicadaParaCaudalMaximo(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioCargaAplicadaParaCaudalMaximo");
            }

            if ((entity.getSsecundarioCargaSobreElVertederoM3MDia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioCargaSobreElVertederoM3MDia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioCargaSobreElVertederoM3MDia");
            }

            if ((entity.getSsecundarioCargaSobreVerteCaudalMaximo() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioCargaSobreVerteCaudalMaximo(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioCargaSobreVerteCaudalMaximo");
            }

            if ((entity.getSsecundarioCargaSuperficialAplicadaM3M2D() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioCargaSuperficialAplicadaM3M2D(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioCargaSuperficialAplicadaM3M2D");
            }

            if ((entity.getSsecundarioCaudalPorUnidad() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioCaudalPorUnidad(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioCaudalPorUnidad");
            }

            if ((entity.getSsecundarioColiformesFecalesUfc100Ml() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioColiformesFecalesUfc100Ml(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioColiformesFecalesUfc100Ml");
            }

            if ((entity.getSsecundarioDbo5EfluenteMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioDbo5EfluenteMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioDbo5EfluenteMgL");
            }

            if ((entity.getSsecundarioDiametroM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioDiametroM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioDiametroM");
            }

            if ((entity.getSsecundarioDimensionamientoAlturaUtil() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioDimensionamientoAlturaUtil(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioDimensionamientoAlturaUtil");
            }

            if ((entity.getSsecundarioDqoEfluenteMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioDqoEfluenteMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioDqoEfluenteMgL");
            }

            if ((entity.getSsecundarioEColiUfc100Ml() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioEColiUfc100Ml(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioEColiUfc100Ml");
            }

            if ((entity.getSsecundarioEspesorDeMurosM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioEspesorDeMurosM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioEspesorDeMurosM");
            }

            if ((entity.getSsecundarioEspesorLosaM() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioEspesorLosaM(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioEspesorLosaM");
            }

            if ((entity.getSsecundarioHuevosDeHelmintosHuevosL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioHuevosDeHelmintosHuevosL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioHuevosDeHelmintosHuevosL");
            }

            if ((entity.getSsecundarioL1M() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioL1M(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioL1M");
            }

            if ((entity.getSsecundarioNitrogenoTotalMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioNitrogenoTotalMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioNitrogenoTotalMgL");
            }

            if ((entity.getSsecundarioNumeroDeUnidades() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioNumeroDeUnidades(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioNumeroDeUnidades");
            }

            if ((entity.getSsecundarioRemdbo5() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioRemdbo5(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioRemdbo5");
            }

            if ((entity.getSsecundarioRemdqo() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioRemdqo(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioRemdqo");
            }

            if ((entity.getSsecundarioRemocioncoliformesFecales() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioRemocioncoliformesFecales(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioRemocioncoliformesFecales");
            }

            if ((entity.getSsecundarioRemocionecoli() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioRemocionecoli(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioRemocionecoli");
            }

            if ((entity.getSsecundarioRemocionhuevosDeHelmintos() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioRemocionhuevosDeHelmintos(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioRemocionhuevosDeHelmintos");
            }

            if ((entity.getSsecundarioRemocionnitrogenoTotal() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioRemocionnitrogenoTotal(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioRemocionnitrogenoTotal");
            }

            if ((entity.getSsecundarioRemsst() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioRemsst(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioRemsst");
            }

            if ((entity.getSsecundarioRemsulfatos() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioRemsulfatos(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioRemsulfatos");
            }

            if ((entity.getSsecundarioSeccion() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioSeccion(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioSeccion");
            }

            if ((entity.getSsecundarioSstEfluenteMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioSstEfluenteMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioSstEfluenteMgL");
            }

            if ((entity.getSsecundarioSulfatosEfluenteMgL() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioSulfatosEfluenteMgL(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioSulfatosEfluenteMgL");
            }

            if ((entity.getSsecundarioTiempoDeReteHidraCaudalMaximo() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioTiempoDeReteHidraCaudalMaximo(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioTiempoDeReteHidraCaudalMaximo");
            }

            if ((entity.getSsecundarioTiempoDeRetencion() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioTiempoDeRetencion(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioTiempoDeRetencion");
            }

            if ((entity.getSsecundarioTiempoDeRetencionMinimoHoras() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioTiempoDeRetencionMinimoHoras(), 8,
                        4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioTiempoDeRetencionMinimoHoras");
            }

            if ((entity.getSsecundarioVolumen() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getSsecundarioVolumen(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ssecundarioVolumen");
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

            tecnologiaTratamientoAguaSediSecundarioDAO.update(entity);

            log.debug(
                "update TecnologiaTratamientoAguaSediSecundario successful");
        } catch (Exception e) {
            log.error("update TecnologiaTratamientoAguaSediSecundario failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaSediSecundarioDTO> getDataTecnologiaTratamientoAguaSediSecundario()
        throws Exception {
        try {
            List<TecnologiaTratamientoAguaSediSecundario> tecnologiaTratamientoAguaSediSecundario =
                tecnologiaTratamientoAguaSediSecundarioDAO.findAll();

            List<TecnologiaTratamientoAguaSediSecundarioDTO> tecnologiaTratamientoAguaSediSecundarioDTO =
                new ArrayList<TecnologiaTratamientoAguaSediSecundarioDTO>();

            for (TecnologiaTratamientoAguaSediSecundario tecnologiaTratamientoAguaSediSecundarioTmp : tecnologiaTratamientoAguaSediSecundario) {
                TecnologiaTratamientoAguaSediSecundarioDTO tecnologiaTratamientoAguaSediSecundarioDTO2 =
                    new TecnologiaTratamientoAguaSediSecundarioDTO();

                tecnologiaTratamientoAguaSediSecundarioDTO2.setTecnologiaTratamientoAguaId(tecnologiaTratamientoAguaSediSecundarioTmp.getTecnologiaTratamientoAguaId());
                tecnologiaTratamientoAguaSediSecundarioDTO2.setAlternativaStaId((tecnologiaTratamientoAguaSediSecundarioTmp.getAlternativaStaId() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getAlternativaStaId()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setApdcColiformesFecalesPercapitaUfchabdia((tecnologiaTratamientoAguaSediSecundarioTmp.getApdcColiformesFecalesPercapitaUfchabdia() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getApdcColiformesFecalesPercapitaUfchabdia()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setApdcDbo5PercapitaKghabdia((tecnologiaTratamientoAguaSediSecundarioTmp.getApdcDbo5PercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getApdcDbo5PercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setApdcDqoPercapitaKghabdia((tecnologiaTratamientoAguaSediSecundarioTmp.getApdcDqoPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getApdcDqoPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setApdcEcoliPercapitaUfchabdia((tecnologiaTratamientoAguaSediSecundarioTmp.getApdcEcoliPercapitaUfchabdia() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getApdcEcoliPercapitaUfchabdia()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setApdcHuevosHelmintosPercapitaHuevosl((tecnologiaTratamientoAguaSediSecundarioTmp.getApdcHuevosHelmintosPercapitaHuevosl() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getApdcHuevosHelmintosPercapitaHuevosl()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setApdcNitrogenoTotalPercapitaKghabdia((tecnologiaTratamientoAguaSediSecundarioTmp.getApdcNitrogenoTotalPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getApdcNitrogenoTotalPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setApdcSstPercapitaKghabdia((tecnologiaTratamientoAguaSediSecundarioTmp.getApdcSstPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getApdcSstPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setApdcSulfatosPercapitaKghabdia((tecnologiaTratamientoAguaSediSecundarioTmp.getApdcSulfatosPercapitaKghabdia() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getApdcSulfatosPercapitaKghabdia()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setCalculoAreaFinal((tecnologiaTratamientoAguaSediSecundarioTmp.getCalculoAreaFinal() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getCalculoAreaFinal()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setCaudalMaximoDiario((tecnologiaTratamientoAguaSediSecundarioTmp.getCaudalMaximoDiario() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getCaudalMaximoDiario()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setCaudalMaximoHorario((tecnologiaTratamientoAguaSediSecundarioTmp.getCaudalMaximoHorario() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getCaudalMaximoHorario()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setCaudalMaximoMensual((tecnologiaTratamientoAguaSediSecundarioTmp.getCaudalMaximoMensual() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getCaudalMaximoMensual()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setCcddDbo5AfluenteKgdia((tecnologiaTratamientoAguaSediSecundarioTmp.getCcddDbo5AfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getCcddDbo5AfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setCcddDqoAfluenteKgdia((tecnologiaTratamientoAguaSediSecundarioTmp.getCcddDqoAfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getCcddDqoAfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setCcddSstAfluenteKgdia((tecnologiaTratamientoAguaSediSecundarioTmp.getCcddSstAfluenteKgdia() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getCcddSstAfluenteKgdia()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setCcddTaTemperaturaAmbienteoc((tecnologiaTratamientoAguaSediSecundarioTmp.getCcddTaTemperaturaAmbienteoc() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getCcddTaTemperaturaAmbienteoc()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setCcddTitemperaturaAfluenteoc((tecnologiaTratamientoAguaSediSecundarioTmp.getCcddTitemperaturaAfluenteoc() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getCcddTitemperaturaAfluenteoc()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setCdaColiformesFecalesUfc100ml((tecnologiaTratamientoAguaSediSecundarioTmp.getCdaColiformesFecalesUfc100ml() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getCdaColiformesFecalesUfc100ml()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setCdaDbomgl((tecnologiaTratamientoAguaSediSecundarioTmp.getCdaDbomgl() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getCdaDbomgl()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setCdaDqomlg((tecnologiaTratamientoAguaSediSecundarioTmp.getCdaDqomlg() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getCdaDqomlg()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setCdaEcoliUfc100Ml((tecnologiaTratamientoAguaSediSecundarioTmp.getCdaEcoliUfc100Ml() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getCdaEcoliUfc100Ml()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setCdaHuevosDeHelmintosHuevoslitro((tecnologiaTratamientoAguaSediSecundarioTmp.getCdaHuevosDeHelmintosHuevoslitro() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getCdaHuevosDeHelmintosHuevoslitro()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setCdaNitrogenoTotalmgl((tecnologiaTratamientoAguaSediSecundarioTmp.getCdaNitrogenoTotalmgl() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getCdaNitrogenoTotalmgl()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setCdaPh((tecnologiaTratamientoAguaSediSecundarioTmp.getCdaPh() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getCdaPh() : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setCdaSstmgl((tecnologiaTratamientoAguaSediSecundarioTmp.getCdaSstmgl() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getCdaSstmgl()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setCdaSulfatosmgl((tecnologiaTratamientoAguaSediSecundarioTmp.getCdaSulfatosmgl() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getCdaSulfatosmgl()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setCdaTemperatura((tecnologiaTratamientoAguaSediSecundarioTmp.getCdaTemperatura() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getCdaTemperatura()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setCompania((tecnologiaTratamientoAguaSediSecundarioTmp.getCompania() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getCompania()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdAniocenso((tecnologiaTratamientoAguaSediSecundarioTmp.getDdAniocenso() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdAniocenso()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdAreaComercial((tecnologiaTratamientoAguaSediSecundarioTmp.getDdAreaComercial() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdAreaComercial()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdAreaIndustrial((tecnologiaTratamientoAguaSediSecundarioTmp.getDdAreaIndustrial() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdAreaIndustrial()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdAreaInfiltracionHas((tecnologiaTratamientoAguaSediSecundarioTmp.getDdAreaInfiltracionHas() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdAreaInfiltracionHas()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdAreaInstitucionales((tecnologiaTratamientoAguaSediSecundarioTmp.getDdAreaInstitucionales() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdAreaInstitucionales()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdCaudalDeAguasResidualesComerciales((tecnologiaTratamientoAguaSediSecundarioTmp.getDdCaudalDeAguasResidualesComerciales() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdCaudalDeAguasResidualesComerciales()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdCaudalDeAguasResidualesDomesticas((tecnologiaTratamientoAguaSediSecundarioTmp.getDdCaudalDeAguasResidualesDomesticas() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdCaudalDeAguasResidualesDomesticas()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdCaudalDeAguasResidualesIndustriales((tecnologiaTratamientoAguaSediSecundarioTmp.getDdCaudalDeAguasResidualesIndustriales() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdCaudalDeAguasResidualesIndustriales()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdCaudalDeAguasResidualesInstitucionales((tecnologiaTratamientoAguaSediSecundarioTmp.getDdCaudalDeAguasResidualesInstitucionales() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdCaudalDeAguasResidualesInstitucionales()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdCaudalDeInfiltracionLs((tecnologiaTratamientoAguaSediSecundarioTmp.getDdCaudalDeInfiltracionLs() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdCaudalDeInfiltracionLs()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdCaudalTotalDeAguasResiduales((tecnologiaTratamientoAguaSediSecundarioTmp.getDdCaudalTotalDeAguasResiduales() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdCaudalTotalDeAguasResiduales()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdCenso2018((tecnologiaTratamientoAguaSediSecundarioTmp.getDdCenso2018() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdCenso2018()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdCoberturaDeAlcantarillado((tecnologiaTratamientoAguaSediSecundarioTmp.getDdCoberturaDeAlcantarillado() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdCoberturaDeAlcantarillado()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdDotacionNeta((tecnologiaTratamientoAguaSediSecundarioTmp.getDdDotacionNeta() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdDotacionNeta()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdFactorDeRetorno((tecnologiaTratamientoAguaSediSecundarioTmp.getDdFactorDeRetorno() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdFactorDeRetorno()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdFactorProduccionDeAguasResidualesComerciales((tecnologiaTratamientoAguaSediSecundarioTmp.getDdFactorProduccionDeAguasResidualesComerciales() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdFactorProduccionDeAguasResidualesComerciales()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdFactorProduccionDeAguasResidualesIndustriales((tecnologiaTratamientoAguaSediSecundarioTmp.getDdFactorProduccionDeAguasResidualesIndustriales() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdFactorProduccionDeAguasResidualesIndustriales()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdFactorProduccionDeAguasResidualesInstitucionales((tecnologiaTratamientoAguaSediSecundarioTmp.getDdFactorProduccionDeAguasResidualesInstitucionales() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdFactorProduccionDeAguasResidualesInstitucionales()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdInfiltracionLshas((tecnologiaTratamientoAguaSediSecundarioTmp.getDdInfiltracionLshas() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdInfiltracionLshas()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdMunicipio((tecnologiaTratamientoAguaSediSecundarioTmp.getDdMunicipio() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdMunicipio()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdNumeroDeHabitantesPorVivienda((tecnologiaTratamientoAguaSediSecundarioTmp.getDdNumeroDeHabitantesPorVivienda() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdNumeroDeHabitantesPorVivienda()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdNumeroDeUsuarios((tecnologiaTratamientoAguaSediSecundarioTmp.getDdNumeroDeUsuarios() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdNumeroDeUsuarios()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdPeriodoDeDisenio((tecnologiaTratamientoAguaSediSecundarioTmp.getDdPeriodoDeDisenio() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdPeriodoDeDisenio()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdPlanta((tecnologiaTratamientoAguaSediSecundarioTmp.getDdPlanta() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdPlanta()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdPoblacionActual((tecnologiaTratamientoAguaSediSecundarioTmp.getDdPoblacionActual() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdPoblacionActual()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdPoblacionEsperada((tecnologiaTratamientoAguaSediSecundarioTmp.getDdPoblacionEsperada() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdPoblacionEsperada()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdQmedioLs((tecnologiaTratamientoAguaSediSecundarioTmp.getDdQmedioLs() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdQmedioLs()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdTasaGeometrica((tecnologiaTratamientoAguaSediSecundarioTmp.getDdTasaGeometrica() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdTasaGeometrica()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdcCaudalDeCadaReactor((tecnologiaTratamientoAguaSediSecundarioTmp.getDdcCaudalDeCadaReactor() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdcCaudalDeCadaReactor()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdcCaudalDeDiseniols((tecnologiaTratamientoAguaSediSecundarioTmp.getDdcCaudalDeDiseniols() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdcCaudalDeDiseniols()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdcCaudalMaximols((tecnologiaTratamientoAguaSediSecundarioTmp.getDdcCaudalMaximols() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdcCaudalMaximols()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdcCaudalMediols((tecnologiaTratamientoAguaSediSecundarioTmp.getDdcCaudalMediols() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdcCaudalMediols()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdcDboMgl((tecnologiaTratamientoAguaSediSecundarioTmp.getDdcDboMgl() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdcDboMgl()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdcDqoMgl((tecnologiaTratamientoAguaSediSecundarioTmp.getDdcDqoMgl() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdcDqoMgl()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdcNumeroDeUnidades((tecnologiaTratamientoAguaSediSecundarioTmp.getDdcNumeroDeUnidades() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdcNumeroDeUnidades()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDdcSstMgl((tecnologiaTratamientoAguaSediSecundarioTmp.getDdcSstMgl() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDdcSstMgl()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setDistanciaLinderosParaarea((tecnologiaTratamientoAguaSediSecundarioTmp.getDistanciaLinderosParaarea() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getDistanciaLinderosParaarea()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setEstado((tecnologiaTratamientoAguaSediSecundarioTmp.getEstado() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getEstado()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setFechaCreacion(tecnologiaTratamientoAguaSediSecundarioTmp.getFechaCreacion());
                tecnologiaTratamientoAguaSediSecundarioDTO2.setFechaModificacion(tecnologiaTratamientoAguaSediSecundarioTmp.getFechaModificacion());
                tecnologiaTratamientoAguaSediSecundarioDTO2.setFmd((tecnologiaTratamientoAguaSediSecundarioTmp.getFmd() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getFmd() : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setFmdCalcu((tecnologiaTratamientoAguaSediSecundarioTmp.getFmdCalcu() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getFmdCalcu()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setFmh((tecnologiaTratamientoAguaSediSecundarioTmp.getFmh() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getFmh() : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setFmhCalcu((tecnologiaTratamientoAguaSediSecundarioTmp.getFmhCalcu() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getFmhCalcu()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setFmm((tecnologiaTratamientoAguaSediSecundarioTmp.getFmm() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getFmm() : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setFmmCalcu((tecnologiaTratamientoAguaSediSecundarioTmp.getFmmCalcu() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getFmmCalcu()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setPorcenAdministracion((tecnologiaTratamientoAguaSediSecundarioTmp.getPorcenAdministracion() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getPorcenAdministracion()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setPorcenImprevistos((tecnologiaTratamientoAguaSediSecundarioTmp.getPorcenImprevistos() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getPorcenImprevistos()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setPorcenIvaSobreUtilidad((tecnologiaTratamientoAguaSediSecundarioTmp.getPorcenIvaSobreUtilidad() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getPorcenIvaSobreUtilidad()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setPorcenUtilidad((tecnologiaTratamientoAguaSediSecundarioTmp.getPorcenUtilidad() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getPorcenUtilidad()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioAlturaDeExcavacionM((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioAlturaDeExcavacionM() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioAlturaDeExcavacionM()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioAlturaM((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioAlturaM() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioAlturaM()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioAlturaTotalM((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioAlturaTotalM() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioAlturaTotalM()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioAlturaUtil((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioAlturaUtil() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioAlturaUtil()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioAreaUnidad((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioAreaUnidad() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioAreaUnidad()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioCargaAplicadaParaCaudalMaximo((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioCargaAplicadaParaCaudalMaximo() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioCargaAplicadaParaCaudalMaximo()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioCargaSobreElVertederoM3MDia((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioCargaSobreElVertederoM3MDia() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioCargaSobreElVertederoM3MDia()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioCargaSobreVerteCaudalMaximo((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioCargaSobreVerteCaudalMaximo() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioCargaSobreVerteCaudalMaximo()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioCargaSuperficialAplicadaM3M2D((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioCargaSuperficialAplicadaM3M2D() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioCargaSuperficialAplicadaM3M2D()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioCaudalPorUnidad((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioCaudalPorUnidad() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioCaudalPorUnidad()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioColiformesFecalesUfc100Ml((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioColiformesFecalesUfc100Ml() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioColiformesFecalesUfc100Ml()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioDbo5EfluenteMgL((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioDbo5EfluenteMgL() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioDbo5EfluenteMgL()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioDiametroM((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioDiametroM() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioDiametroM()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioDimensionamientoAlturaUtil((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioDimensionamientoAlturaUtil() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioDimensionamientoAlturaUtil()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioDqoEfluenteMgL((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioDqoEfluenteMgL() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioDqoEfluenteMgL()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioEColiUfc100Ml((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioEColiUfc100Ml() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioEColiUfc100Ml()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioEspesorDeMurosM((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioEspesorDeMurosM() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioEspesorDeMurosM()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioEspesorLosaM((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioEspesorLosaM() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioEspesorLosaM()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioHuevosDeHelmintosHuevosL((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioHuevosDeHelmintosHuevosL() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioHuevosDeHelmintosHuevosL()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioL1M((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioL1M() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioL1M()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioNitrogenoTotalMgL((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioNitrogenoTotalMgL() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioNitrogenoTotalMgL()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioNumeroDeUnidades((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioNumeroDeUnidades() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioNumeroDeUnidades()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioRemdbo5((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioRemdbo5() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioRemdbo5()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioRemdqo((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioRemdqo() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioRemdqo()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioRemocioncoliformesFecales((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioRemocioncoliformesFecales() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioRemocioncoliformesFecales()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioRemocionecoli((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioRemocionecoli() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioRemocionecoli()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioRemocionhuevosDeHelmintos((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioRemocionhuevosDeHelmintos() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioRemocionhuevosDeHelmintos()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioRemocionnitrogenoTotal((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioRemocionnitrogenoTotal() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioRemocionnitrogenoTotal()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioRemsst((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioRemsst() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioRemsst()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioRemsulfatos((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioRemsulfatos() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioRemsulfatos()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioSeccion((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioSeccion() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioSeccion()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioSstEfluenteMgL((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioSstEfluenteMgL() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioSstEfluenteMgL()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioSulfatosEfluenteMgL((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioSulfatosEfluenteMgL() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioSulfatosEfluenteMgL()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioTiempoDeReteHidraCaudalMaximo((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioTiempoDeReteHidraCaudalMaximo() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioTiempoDeReteHidraCaudalMaximo()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioTiempoDeRetencion((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioTiempoDeRetencion() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioTiempoDeRetencion()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioTiempoDeRetencionMinimoHoras((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioTiempoDeRetencionMinimoHoras() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioTiempoDeRetencionMinimoHoras()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSsecundarioVolumen((tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioVolumen() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSsecundarioVolumen()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSubtotalCostoOcv((tecnologiaTratamientoAguaSediSecundarioTmp.getSubtotalCostoOcv() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSubtotalCostoOcv()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSubtotalCostoOcvAdministracion((tecnologiaTratamientoAguaSediSecundarioTmp.getSubtotalCostoOcvAdministracion() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSubtotalCostoOcvAdministracion()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSubtotalCostoOcvImprevistos((tecnologiaTratamientoAguaSediSecundarioTmp.getSubtotalCostoOcvImprevistos() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSubtotalCostoOcvImprevistos()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSubtotalCostoOcvIvaEquipos((tecnologiaTratamientoAguaSediSecundarioTmp.getSubtotalCostoOcvIvaEquipos() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSubtotalCostoOcvIvaEquipos()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSubtotalCostoOcvIvaSobreUtilidad((tecnologiaTratamientoAguaSediSecundarioTmp.getSubtotalCostoOcvIvaSobreUtilidad() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSubtotalCostoOcvIvaSobreUtilidad()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSubtotalCostoOcvUtilidad((tecnologiaTratamientoAguaSediSecundarioTmp.getSubtotalCostoOcvUtilidad() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSubtotalCostoOcvUtilidad()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setSubtotalRecursos((tecnologiaTratamientoAguaSediSecundarioTmp.getSubtotalRecursos() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getSubtotalRecursos()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setTipoTecnologia((tecnologiaTratamientoAguaSediSecundarioTmp.getTipoTecnologia() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getTipoTecnologia()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setTotalCostoOcvPrimerAnio((tecnologiaTratamientoAguaSediSecundarioTmp.getTotalCostoOcvPrimerAnio() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getTotalCostoOcvPrimerAnio()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setTotalCostoOcvPrimerProyectado((tecnologiaTratamientoAguaSediSecundarioTmp.getTotalCostoOcvPrimerProyectado() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getTotalCostoOcvPrimerProyectado()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO2.setUsuarioDigitacion((tecnologiaTratamientoAguaSediSecundarioTmp.getUsuarioDigitacion() != null)
                    ? tecnologiaTratamientoAguaSediSecundarioTmp.getUsuarioDigitacion()
                    : null);
                tecnologiaTratamientoAguaSediSecundarioDTO.add(tecnologiaTratamientoAguaSediSecundarioDTO2);
            }

            return tecnologiaTratamientoAguaSediSecundarioDTO;
        } catch (Exception e) {
            throw e;
        }
    }

    @Transactional(readOnly = true)
    public TecnologiaTratamientoAguaSediSecundario getTecnologiaTratamientoAguaSediSecundario(
        Long tecnologiaTratamientoAguaId) throws Exception {
        log.debug("getting TecnologiaTratamientoAguaSediSecundario instance");

        TecnologiaTratamientoAguaSediSecundario entity = null;

        try {
            entity = tecnologiaTratamientoAguaSediSecundarioDAO.findById(tecnologiaTratamientoAguaId);
        } catch (Exception e) {
            log.error("get TecnologiaTratamientoAguaSediSecundario failed", e);
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAguaSediSecundario");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public List<TecnologiaTratamientoAguaSediSecundario> findPageTecnologiaTratamientoAguaSediSecundario(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception {
        List<TecnologiaTratamientoAguaSediSecundario> entity = null;

        try {
            entity = tecnologiaTratamientoAguaSediSecundarioDAO.findPage(sortColumnName,
                    sortAscending, startRow, maxResults);
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAguaSediSecundario Count");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public Long findTotalNumberTecnologiaTratamientoAguaSediSecundario()
        throws Exception {
        Long entity = null;

        try {
            entity = tecnologiaTratamientoAguaSediSecundarioDAO.count();
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "TecnologiaTratamientoAguaSediSecundario Count");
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
    public List<TecnologiaTratamientoAguaSediSecundario> findByCriteria(
        Object[] variables, Object[] variablesBetween,
        Object[] variablesBetweenDates) throws Exception {
        List<TecnologiaTratamientoAguaSediSecundario> list = new ArrayList<TecnologiaTratamientoAguaSediSecundario>();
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
            list = tecnologiaTratamientoAguaSediSecundarioDAO.findByCriteria(where);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        } finally {
        }

        return list;
    }
}
