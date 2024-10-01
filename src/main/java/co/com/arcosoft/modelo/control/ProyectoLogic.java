package co.com.arcosoft.modelo.control;
 
import co.com.arcosoft.dataaccess.dao.*;
import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.ProyectoAlternativaStaDTO;
import co.com.arcosoft.modelo.dto.ProyectoCriteriosSeleccionDTO;
import co.com.arcosoft.modelo.dto.ProyectoDTO;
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
@Service("ProyectoLogic")
public class ProyectoLogic implements IProyectoLogic {
    private static final Logger log = LoggerFactory.getLogger(ProyectoLogic.class);

    /**
     * DAO injected by Spring that manages Proyecto entities
     *
     */
    @Autowired
    private IProyectoDAO proyectoDAO;

    /**
    * DAO injected by Spring that manages DatAnalisisBeneficios entities
    *
    */
    @Autowired
    private IDatAnalisisBeneficiosDAO datAnalisisBeneficiosDAO;

    /**
    * DAO injected by Spring that manages DatAnalisisCostos entities
    *
    */
    @Autowired
    private IDatAnalisisCostosDAO datAnalisisCostosDAO;

    /**
    * DAO injected by Spring that manages DatAnalisisJerarquicoEvalCriterio entities
    *
    */
    @Autowired
    private IDatAnalisisJerarquicoEvalCriterioDAO datAnalisisJerarquicoEvalCriterioDAO;

    /**
    * DAO injected by Spring that manages DatAnalisisJerarquicoSubcriterio entities
    *
    */
    @Autowired
    private IDatAnalisisJerarquicoSubcriterioDAO datAnalisisJerarquicoSubcriterioDAO;

    /**
    * DAO injected by Spring that manages DatMatrizComparacionPares entities
    *
    */
    @Autowired
    private IDatMatrizComparacionParesDAO datMatrizComparacionParesDAO;

    /**
    * DAO injected by Spring that manages ProyectoAlternativaSta entities
    *
    */
    @Autowired
    private IProyectoAlternativaStaDAO proyectoAlternativaStaDAO;

    /**
    * DAO injected by Spring that manages ProyectoCriteriosSeleccion entities
    *
    */
    @Autowired
    private IProyectoCriteriosSeleccionDAO proyectoCriteriosSeleccionDAO;

    /**
    * Logic injected by Spring that manages Ciudad entities
    *
    */
    @Autowired
    ICiudadLogic logicCiudad1;

    @Transactional(readOnly = true)
    public List<Proyecto> getProyecto() throws Exception {
        log.debug("finding all Proyecto instances");

        List<Proyecto> list = new ArrayList<Proyecto>();

        try {
            list = proyectoDAO.findAll();
        } catch (Exception e) {
            log.error("finding all Proyecto failed", e);
            throw new ZMessManager().new GettingException(ZMessManager.ALL +
                "Proyecto");
        } finally {
        }

        return list;
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void saveProyecto(Proyecto entity, List<ProyectoAlternativaStaDTO> dataProyectoAlternativaSta,
			List<ProyectoCriteriosSeleccionDTO> dataProyectoCriteriosSeleccion) throws Exception {
        log.debug("saving Proyecto instance");

        try {
            

            if ((entity.getCodigo() != null) &&
                    (Utilities.checkWordAndCheckWithlength(entity.getCodigo(),
                        20) == false)) {
                throw new ZMessManager().new NotValidFormatException("codigo");
            }

            if ((entity.getDescripcion() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getDescripcion(), 3900) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "descripcion");
            }

            if ((entity.getEstado() != null) &&
                    (Utilities.checkWordAndCheckWithlength(entity.getEstado(), 1) == false)) {
                throw new ZMessManager().new NotValidFormatException("estado");
            }

            if ((entity.getInfoAdicional() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getInfoAdicional(), 100) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "infoAdicional");
            }

            if ((entity.getInfoAdicional2() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getInfoAdicional2(), 100) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "infoAdicional2");
            }

            if ((entity.getNombre() != null) &&
                    (Utilities.checkWordAndCheckWithlength(entity.getNombre(),
                        300) == false)) {
                throw new ZMessManager().new NotValidFormatException("nombre");
            }

            if ((entity.getPoblacion() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPoblacion(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "poblacion");
            }

            
            
            //nuevos
            if ((entity.getCcAporteComercial() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcAporteComercial(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccAporteComercial");
            }

            if ((entity.getCcAporteIndustrial() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcAporteIndustrial(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccAporteIndustrial");
            }

            if ((entity.getCcAporteInstitucional() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcAporteInstitucional(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccAporteInstitucional");
            }

            if ((entity.getCcAporteMaximoCxErrada() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcAporteMaximoCxErrada(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccAporteMaximoCxErrada");
            }

            if ((entity.getCcAportePorInfiltracion() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcAportePorInfiltracion(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccAportePorInfiltracion");
            }

            if ((entity.getCcAreaAlcantarilladoInfluenciaPorInfiltracion() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcAreaAlcantarilladoInfluenciaPorInfiltracion(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccAreaAlcantarilladoInfluenciaPorInfiltracion");
            }

            if ((entity.getCcAreaComercial() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcAreaComercial(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccAreaComercial");
            }

            if ((entity.getCcAreaIndustrial() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcAreaIndustrial(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccAreaIndustrial");
            }

            if ((entity.getCcAreaInstitucional() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcAreaInstitucional(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccAreaInstitucional");
            }

            if ((entity.getCcAreaServidaCxErrada() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcAreaServidaCxErrada(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccAreaServidaCxErrada");
            }

            if ((entity.getCcCaudalAguaMedioDisenoLtdia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcCaudalAguaMedioDisenoLtdia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccCaudalAguaMedioDisenoLtdia");
            }

            if ((entity.getCcCaudalAguaMedioDisenoM3dia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcCaudalAguaMedioDisenoM3dia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccCaudalAguaMedioDisenoM3dia");
            }

            if ((entity.getCcCaudalAguaNoDomesticadasAporteComercial() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getCcCaudalAguaNoDomesticadasAporteComercial(),
                        100) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccCaudalAguaNoDomesticadasAporteComercial");
            }

            if ((entity.getCcCaudalAguaNoDomesticadasAporteIndustrial() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getCcCaudalAguaNoDomesticadasAporteIndustrial(),
                        100) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccCaudalAguaNoDomesticadasAporteIndustrial");
            }

            if ((entity.getCcCaudalAguaNoDomesticadasAporteInstitucional() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getCcCaudalAguaNoDomesticadasAporteInstitucional(),
                        100) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccCaudalAguaNoDomesticadasAporteInstitucional");
            }

            if ((entity.getCcCaudalAguaNoDomesticadasCaudalInfiltracion() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getCcCaudalAguaNoDomesticadasCaudalInfiltracion(),
                        100) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccCaudalAguaNoDomesticadasCaudalInfiltracion");
            }

            if ((entity.getCcCaudalAguaNoDomesticadasConexionesErradas() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getCcCaudalAguaNoDomesticadasConexionesErradas(),
                        100) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccCaudalAguaNoDomesticadasConexionesErradas");
            }

            if ((entity.getCcCaudalAguasResidualesDomesticasLts() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcCaudalAguasResidualesDomesticasLts(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccCaudalAguasResidualesDomesticasLts");
            }

            if ((entity.getCcCaudalAguasResidualesDomesticasM3dia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcCaudalAguasResidualesDomesticasM3dia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccCaudalAguasResidualesDomesticasM3dia");
            }

            if ((entity.getCcCaudalAguasResidualesGenOcuPermanentesLtdia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcCaudalAguasResidualesGenOcuPermanentesLtdia(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccCaudalAguasResidualesGenOcuPermanentesLtdia");
            }

            if ((entity.getCcCaudalAguasResidualesGenOcuPermanentesM3dia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcCaudalAguasResidualesGenOcuPermanentesM3dia(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccCaudalAguasResidualesGenOcuPermanentesM3dia");
            }

            if ((entity.getCcCaudalAguasResidualesGenOcuTemporalesLtdia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcCaudalAguasResidualesGenOcuTemporalesLtdia(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccCaudalAguasResidualesGenOcuTemporalesLtdia");
            }

            if ((entity.getCcCaudalAguasResidualesGenOcuTemporalesM3dia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcCaudalAguasResidualesGenOcuTemporalesM3dia(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccCaudalAguasResidualesGenOcuTemporalesM3dia");
            }

            if ((entity.getCcCaudalComercialLts() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcCaudalComercialLts(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccCaudalComercialLts");
            }

            if ((entity.getCcCaudalComercialM3dia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcCaudalComercialM3dia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccCaudalComercialM3dia");
            }

            if ((entity.getCcCaudalIndustrialLts() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcCaudalIndustrialLts(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccCaudalIndustrialLts");
            }

            if ((entity.getCcCaudalIndustrialM3dia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcCaudalIndustrialM3dia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccCaudalIndustrialM3dia");
            }

            if ((entity.getCcCaudalInfiltracionPorAreaAlcantarilladoLts() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcCaudalInfiltracionPorAreaAlcantarilladoLts(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccCaudalInfiltracionPorAreaAlcantarilladoLts");
            }

            if ((entity.getCcCaudalInfiltracionPorAreaAlcantarilladoM3dia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcCaudalInfiltracionPorAreaAlcantarilladoM3dia(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccCaudalInfiltracionPorAreaAlcantarilladoM3dia");
            }

            if ((entity.getCcCaudalInfiltracionPorExtensionRedLts() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcCaudalInfiltracionPorExtensionRedLts(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccCaudalInfiltracionPorExtensionRedLts");
            }

            if ((entity.getCcCaudalInfiltracionPorExtensionRedM3dia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcCaudalInfiltracionPorExtensionRedM3dia(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccCaudalInfiltracionPorExtensionRedM3dia");
            }

            if ((entity.getCcCaudalInstitucionalLts() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcCaudalInstitucionalLts(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccCaudalInstitucionalLts");
            }

            if ((entity.getCcCaudalInstitucionalM3dia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcCaudalInstitucionalM3dia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccCaudalInstitucionalM3dia");
            }

            if ((entity.getCcCaudalMedioIndustrialLts() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcCaudalMedioIndustrialLts(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccCaudalMedioIndustrialLts");
            }

            if ((entity.getCcCaudalMedioIndustrialM3dia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcCaudalMedioIndustrialM3dia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccCaudalMedioIndustrialM3dia");
            }

            if ((entity.getCcCaudalPorConexionErradaLts() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcCaudalPorConexionErradaLts(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccCaudalPorConexionErradaLts");
            }

            if ((entity.getCcCaudalPorConexionErradaM3dia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcCaudalPorConexionErradaM3dia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccCaudalPorConexionErradaM3dia");
            }

            if ((entity.getCcLongitudAlcantarillado() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcLongitudAlcantarillado(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccLongitudAlcantarillado");
            }

            if ((entity.getCcMetodoCalculoCaudalInfiltracion() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getCcMetodoCalculoCaudalInfiltracion(), 100) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccMetodoCalculoCaudalInfiltracion");
            }

            if ((entity.getCcTasaInfiltracion() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCcTasaInfiltracion(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccTasaInfiltracion");
            }

            if ((entity.getCcTieneRegistrosMedicionCaudalesOrigenIndustrial() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getCcTieneRegistrosMedicionCaudalesOrigenIndustrial(),
                        100) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ccTieneRegistrosMedicionCaudalesOrigenIndustrial");
            }

            if ((entity.getCmdCaudalMaximoDiarioLts() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCmdCaudalMaximoDiarioLts(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cmdCaudalMaximoDiarioLts");
            }

            if ((entity.getCmdCaudalMaximoDiarioM3dia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCmdCaudalMaximoDiarioM3dia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cmdCaudalMaximoDiarioM3dia");
            }

            if ((entity.getCmdCaudalMaximoDiarioM3s() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCmdCaudalMaximoDiarioM3s(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cmdCaudalMaximoDiarioM3s");
            }

            if ((entity.getCmdCaudalMedioDiarioLts() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCmdCaudalMedioDiarioLts(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cmdCaudalMedioDiarioLts");
            }

            if ((entity.getCmdCaudalMedioDiarioM3dia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCmdCaudalMedioDiarioM3dia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cmdCaudalMedioDiarioM3dia");
            }

            if ((entity.getCmdCaudalMedioDiarioM3s() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCmdCaudalMedioDiarioM3s(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cmdCaudalMedioDiarioM3s");
            }

            if ((entity.getCmdCaudalMinimoDiarioLts() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCmdCaudalMinimoDiarioLts(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cmdCaudalMinimoDiarioLts");
            }

            if ((entity.getCmdCaudalMinimoDiarioM3dia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCmdCaudalMinimoDiarioM3dia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cmdCaudalMinimoDiarioM3dia");
            }

            if ((entity.getCmdCaudalMinimoDiarioM3s() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCmdCaudalMinimoDiarioM3s(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cmdCaudalMinimoDiarioM3s");
            }

            if ((entity.getCmdCoeficienteHorarioMenorConsumo() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCmdCoeficienteHorarioMenorConsumo(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cmdCoeficienteHorarioMenorConsumo");
            }

            if ((entity.getCmdCoeficienteMayoracionVrh() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getCmdCoeficienteMayoracionVrh(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "cmdCoeficienteMayoracionVrh");
            }

//            if ((entity.getCodigo() != null) &&
//                    (Utilities.checkWordAndCheckWithlength(entity.getCodigo(),
//                        20) == false)) {
//                throw new ZMessManager().new NotValidFormatException("codigo");
//            }

            if ((entity.getDeAnioCensoMasAntiguo() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDeAnioCensoMasAntiguo(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "deAnioCensoMasAntiguo");
            }

            if ((entity.getDeAnioCensoMasReciente() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDeAnioCensoMasReciente(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "deAnioCensoMasReciente");
            }

            if ((entity.getDeCaudalMaximoDiarioLts() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDeCaudalMaximoDiarioLts(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "deCaudalMaximoDiarioLts");
            }

            if ((entity.getDeCaudalMaximoDiarioM3d() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDeCaudalMaximoDiarioM3d(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "deCaudalMaximoDiarioM3d");
            }

            if ((entity.getDeCaudalMaximoDiarioM3s() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDeCaudalMaximoDiarioM3s(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "deCaudalMaximoDiarioM3s");
            }

            if ((entity.getDeCaudalMedioDiarioLts() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDeCaudalMedioDiarioLts(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "deCaudalMedioDiarioLts");
            }

            if ((entity.getDeCaudalMedioDiarioM3d() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDeCaudalMedioDiarioM3d(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "deCaudalMedioDiarioM3d");
            }

            if ((entity.getDeCaudalMedioDiarioM3s() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDeCaudalMedioDiarioM3s(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "deCaudalMedioDiarioM3s");
            }

            if ((entity.getDeCaudalMinimoDiarioLts() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDeCaudalMinimoDiarioLts(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "deCaudalMinimoDiarioLts");
            }

            if ((entity.getDeCaudalMinimoDiarioM3d() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDeCaudalMinimoDiarioM3d(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "deCaudalMinimoDiarioM3d");
            }

            if ((entity.getDeCaudalMinimoDiarioM3s() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDeCaudalMinimoDiarioM3s(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "deCaudalMinimoDiarioM3s");
            }

            if ((entity.getDeCoeficienteRetorno() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDeCoeficienteRetorno(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "deCoeficienteRetorno");
            }

            if ((entity.getDeContribuccionAguaResidualOcuPermanentes() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDeContribuccionAguaResidualOcuPermanentes(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "deContribuccionAguaResidualOcuPermanentes");
            }

            if ((entity.getDeContribuccionAguaResidualOcuTemporales() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDeContribuccionAguaResidualOcuTemporales(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "deContribuccionAguaResidualOcuTemporales");
            }

            if ((entity.getDeDotacionNetaAguaPotable() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDeDotacionNetaAguaPotable(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "deDotacionNetaAguaPotable");
            }

            if ((entity.getDeNumeroOcupantesPermanentes() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDeNumeroOcupantesPermanentes(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "deNumeroOcupantesPermanentes");
            }

            if ((entity.getDeNumeroOcupantesTemporales() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDeNumeroOcupantesTemporales(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "deNumeroOcupantesTemporales");
            }

            if ((entity.getDePeriodoDisenoAnios() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDePeriodoDisenoAnios(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "dePeriodoDisenoAnios");
            }

            if ((entity.getDePoblacionCensoMasAntiguo() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDePoblacionCensoMasAntiguo(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "dePoblacionCensoMasAntiguo");
            }

            if ((entity.getDePoblacionCensoMasReciente() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDePoblacionCensoMasReciente(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "dePoblacionCensoMasReciente");
            }

            if ((entity.getDeTemperaturaMediaLocalidad() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getDeTemperaturaMediaLocalidad(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "deTemperaturaMediaLocalidad");
            }

            if ((entity.getDeTieneDatosCaudalesDiseno() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getDeTieneDatosCaudalesDiseno(), 20) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "deTieneDatosCaudalesDiseno");
            }

            if ((entity.getDeTipoProyecto() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getDeTipoProyecto(), 60) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "deTipoProyecto");
            }

			/*
			 * if ((entity.getDescripcion() != null) &&
			 * (Utilities.checkWordAndCheckWithlength( entity.getDescripcion(), 3900) ==
			 * false)) { throw new ZMessManager().new NotValidFormatException(
			 * "descripcion"); }
			 * 
			 * if ((entity.getEstado() != null) &&
			 * (Utilities.checkWordAndCheckWithlength(entity.getEstado(), 1) == false)) {
			 * throw new ZMessManager().new NotValidFormatException("estado"); }
			 * 
			 * if ((entity.getInfoAdicional() != null) &&
			 * (Utilities.checkWordAndCheckWithlength( entity.getInfoAdicional(), 100) ==
			 * false)) { throw new ZMessManager().new NotValidFormatException(
			 * "infoAdicional"); }
			 * 
			 * if ((entity.getInfoAdicional2() != null) &&
			 * (Utilities.checkWordAndCheckWithlength( entity.getInfoAdicional2(), 100) ==
			 * false)) { throw new ZMessManager().new NotValidFormatException(
			 * "infoAdicional2"); }
			 */

			/*
			 * if ((entity.getNombre() != null) &&
			 * (Utilities.checkWordAndCheckWithlength(entity.getNombre(), 300) == false)) {
			 * throw new ZMessManager().new NotValidFormatException("nombre"); }
			 * 
			 * if ((entity.getPoblacion() != null) &&
			 * (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
			 * entity.getPoblacion(), 12, 4) == false)) { throw new ZMessManager().new
			 * NotValidFormatException( "poblacion"); }
			 */
            if ((entity.getPpAnioCensoAdicional1() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPpAnioCensoAdicional1(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppAnioCensoAdicional1");
            }

            if ((entity.getPpAnioCensoAdicional10() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPpAnioCensoAdicional10(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppAnioCensoAdicional10");
            }

            if ((entity.getPpAnioCensoAdicional2() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPpAnioCensoAdicional2(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppAnioCensoAdicional2");
            }

            if ((entity.getPpAnioCensoAdicional3() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPpAnioCensoAdicional3(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppAnioCensoAdicional3");
            }

            if ((entity.getPpAnioCensoAdicional4() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPpAnioCensoAdicional4(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppAnioCensoAdicional4");
            }

            if ((entity.getPpAnioCensoAdicional5() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPpAnioCensoAdicional5(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppAnioCensoAdicional5");
            }

            if ((entity.getPpAnioCensoAdicional6() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPpAnioCensoAdicional6(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppAnioCensoAdicional6");
            }

            if ((entity.getPpAnioCensoAdicional7() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPpAnioCensoAdicional7(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppAnioCensoAdicional7");
            }

            if ((entity.getPpAnioCensoAdicional8() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPpAnioCensoAdicional8(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppAnioCensoAdicional8");
            }

            if ((entity.getPpAnioCensoAdicional9() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPpAnioCensoAdicional9(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppAnioCensoAdicional9");
            }

            if ((entity.getPpPoblacionCensoAdicional1() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPpPoblacionCensoAdicional1(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppPoblacionCensoAdicional1");
            }

            if ((entity.getPpPoblacionCensoAdicional10() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPpPoblacionCensoAdicional10(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppPoblacionCensoAdicional10");
            }

            if ((entity.getPpPoblacionCensoAdicional2() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPpPoblacionCensoAdicional2(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppPoblacionCensoAdicional2");
            }

            if ((entity.getPpPoblacionCensoAdicional3() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPpPoblacionCensoAdicional3(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppPoblacionCensoAdicional3");
            }

            if ((entity.getPpPoblacionCensoAdicional4() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPpPoblacionCensoAdicional4(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppPoblacionCensoAdicional4");
            }

            if ((entity.getPpPoblacionCensoAdicional5() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPpPoblacionCensoAdicional5(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppPoblacionCensoAdicional5");
            }

            if ((entity.getPpPoblacionCensoAdicional6() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPpPoblacionCensoAdicional6(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppPoblacionCensoAdicional6");
            }

            if ((entity.getPpPoblacionCensoAdicional7() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPpPoblacionCensoAdicional7(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppPoblacionCensoAdicional7");
            }

            if ((entity.getPpPoblacionCensoAdicional8() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPpPoblacionCensoAdicional8(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppPoblacionCensoAdicional8");
            }

            if ((entity.getPpPoblacionCensoAdicional9() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPpPoblacionCensoAdicional9(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppPoblacionCensoAdicional9");
            }

            if ((entity.getPpPoblacionProyectadaFuturaMetodoAritmetico() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPpPoblacionProyectadaFuturaMetodoAritmetico(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppPoblacionProyectadaFuturaMetodoAritmetico");
            }

            if ((entity.getPpPoblacionProyectadaFuturaMetodoGeometrico() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPpPoblacionProyectadaFuturaMetodoGeometrico(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppPoblacionProyectadaFuturaMetodoGeometrico");
            }

            if ((entity.getPpPoblacionProyectadaFuturaMetodoLogaritmico() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPpPoblacionProyectadaFuturaMetodoLogaritmico(),
                        8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppPoblacionProyectadaFuturaMetodoLogaritmico");
            }

            if ((entity.getPpPoblacionProyectadaFuturaPf() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPpPoblacionProyectadaFuturaPf(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppPoblacionProyectadaFuturaPf");
            }

            if ((entity.getPpRegistrarCuartoCenso() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getPpRegistrarCuartoCenso(), 100) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppRegistrarCuartoCenso");
            }

            if ((entity.getPpRegistrarNovenoCenso() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getPpRegistrarNovenoCenso(), 100) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppRegistrarNovenoCenso");
            }

            if ((entity.getPpRegistrarOctavoCenso() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getPpRegistrarOctavoCenso(), 100) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppRegistrarOctavoCenso");
            }

            if ((entity.getPpRegistrarQuintoCenso() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getPpRegistrarQuintoCenso(), 100) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppRegistrarQuintoCenso");
            }

            if ((entity.getPpRegistrarSegundoCenso() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getPpRegistrarSegundoCenso(), 100) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppRegistrarSegundoCenso");
            }

            if ((entity.getPpRegistrarSeptimoCenso() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getPpRegistrarSeptimoCenso(), 100) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppRegistrarSeptimoCenso");
            }

            if ((entity.getPpRegistrarSextoCenso() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getPpRegistrarSextoCenso(), 100) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppRegistrarSextoCenso");
            }

            if ((entity.getPpRegistrarTdecimoCenso10() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getPpRegistrarTdecimoCenso10(), 100) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppRegistrarTdecimoCenso10");
            }

            if ((entity.getPpRegistrarTercerCenso() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getPpRegistrarTercerCenso(), 100) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppRegistrarTercerCenso");
            }

            if ((entity.getPpTasaCrecimientoPoblacionalK() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPpTasaCrecimientoPoblacionalK(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppTasaCrecimientoPoblacionalK");
            }

            if ((entity.getPpTasaCrecimientoPoblacionalK1() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPpTasaCrecimientoPoblacionalK1(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppTasaCrecimientoPoblacionalK1");
            }

            if ((entity.getPpTasaCrecimientoPoblacionalK2() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPpTasaCrecimientoPoblacionalK2(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppTasaCrecimientoPoblacionalK2");
            }

            if ((entity.getPpTasaCrecimientoPoblacionalK3() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPpTasaCrecimientoPoblacionalK3(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppTasaCrecimientoPoblacionalK3");
            }

            if ((entity.getPpTasaCrecimientoPoblacionalR() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPpTasaCrecimientoPoblacionalR(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppTasaCrecimientoPoblacionalR");
            }

            if ((entity.getPpTipoMetodoCalculoPoblacionFutura() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getPpTipoMetodoCalculoPoblacionFutura(), 100) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "ppTipoMetodoCalculoPoblacionFutura");
            }
            //termina
 
            proyectoDAO.save(entity);
            if (dataProyectoAlternativaSta != null) {

				for (ProyectoAlternativaStaDTO valorDto : dataProyectoAlternativaSta) {

					if (valorDto.getProyectoAlternativaStaId() == null) {

						ProyectoAlternativaSta valor = new ProyectoAlternativaSta();

						valor.setFechaCreacion(valorDto.getFechaCreacion());
						valor.setFechaModificacion(valorDto.getFechaModificacion());
						valor.setUsuarioCreacion(valorDto.getUsuarioCreacion());
						valor.setUsuarioModificacion(valorDto.getUsuarioModificacion());
						valor.setProyectoAlternativaStaId(valorDto.getProyectoAlternativaStaId());
						valor.setAlternativaSta(valorDto.getAlternativaStaId_AlternativaSta());
						valor.setSecuencia(valorDto.getSecuencia());
						valor.setProyecto(entity);
						proyectoAlternativaStaDAO.save(valor);
					}

				}
			}

            if (dataProyectoCriteriosSeleccion != null) {

				for (ProyectoCriteriosSeleccionDTO valorDto : dataProyectoCriteriosSeleccion) {

					if (valorDto.getProyectoCriteriosId() == null) {

						ProyectoCriteriosSeleccion valor = new ProyectoCriteriosSeleccion();

						valor.setFechaCreacion(valorDto.getFechaCreacion());
						valor.setFechaModificacion(valorDto.getFechaModificacion());
						valor.setUsuarioCreacion(valorDto.getUsuarioCreacion());
						valor.setUsuarioModificacion(valorDto.getUsuarioModificacion());
						valor.setProyectoCriteriosId(valorDto.getProyectoCriteriosId());
						valor.setCriterioSeleccion(valorDto.getCriterioSeleccionId_CriterioSeleccion());
						valor.setSecuencia(valorDto.getSecuencia());
						valor.setProyecto(entity);
						proyectoCriteriosSeleccionDAO.save(valor);
					}

				}
			}
            log.debug("save Proyecto successful");
        } catch (Exception e) {
            log.error("save Proyecto failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void deleteProyecto(Proyecto entity) throws Exception {
        log.debug("deleting Proyecto instance");

        if (entity == null) {
            throw new ZMessManager().new NullEntityExcepcion("Proyecto");
        }

        if (entity.getProyectoId() == null) {
            throw new ZMessManager().new EmptyFieldException("proyectoId");
        }

        List<DatAnalisisBeneficios> datAnalisisBeneficioses = null;
        List<DatAnalisisCostos> datAnalisisCostoses = null;
        List<DatAnalisisJerarquicoEvalCriterio> datAnalisisJerarquicoEvalCriterios =
            null;
        List<DatAnalisisJerarquicoSubcriterio> datAnalisisJerarquicoSubcriterios =
            null;
        List<DatMatrizComparacionPares> datMatrizComparacionPareses = null;
        List<ProyectoAlternativaSta> proyectoAlternativaStas = null;
        List<ProyectoCriteriosSeleccion> proyectoCriteriosSeleccions = null;

        try {
            datAnalisisBeneficioses = datAnalisisBeneficiosDAO.findByProperty("proyecto.proyectoId",
                    entity.getProyectoId());

            if (Utilities.validationsList(datAnalisisBeneficioses) == true) {
                throw new ZMessManager().new DeletingException(
                    "datAnalisisBeneficioses");
            }

            datAnalisisCostoses = datAnalisisCostosDAO.findByProperty("proyecto.proyectoId",
                    entity.getProyectoId());

            if (Utilities.validationsList(datAnalisisCostoses) == true) {
                throw new ZMessManager().new DeletingException(
                    "datAnalisisCostoses");
            }

            datAnalisisJerarquicoEvalCriterios = datAnalisisJerarquicoEvalCriterioDAO.findByProperty("proyecto.proyectoId",
                    entity.getProyectoId());

            if (Utilities.validationsList(datAnalisisJerarquicoEvalCriterios) == true) {
                throw new ZMessManager().new DeletingException(
                    "datAnalisisJerarquicoEvalCriterios");
            }

            datAnalisisJerarquicoSubcriterios = datAnalisisJerarquicoSubcriterioDAO.findByProperty("proyecto.proyectoId",
                    entity.getProyectoId());

            if (Utilities.validationsList(datAnalisisJerarquicoSubcriterios) == true) {
                throw new ZMessManager().new DeletingException(
                    "datAnalisisJerarquicoSubcriterios");
            }

            datMatrizComparacionPareses = datMatrizComparacionParesDAO.findByProperty("proyecto.proyectoId",
                    entity.getProyectoId());

            if (Utilities.validationsList(datMatrizComparacionPareses) == true) {
                throw new ZMessManager().new DeletingException(
                    "datMatrizComparacionPareses");
            }

            proyectoAlternativaStas = proyectoAlternativaStaDAO.findByProperty("proyecto.proyectoId",
                    entity.getProyectoId());

            if (Utilities.validationsList(proyectoAlternativaStas) == true) {
                throw new ZMessManager().new DeletingException(
                    "proyectoAlternativaStas");
            }

            proyectoCriteriosSeleccions = proyectoCriteriosSeleccionDAO.findByProperty("proyecto.proyectoId",
                    entity.getProyectoId());

            if (Utilities.validationsList(proyectoCriteriosSeleccions) == true) {
                throw new ZMessManager().new DeletingException(
                    "proyectoCriteriosSeleccions");
            }

            proyectoDAO.delete(entity);

            log.debug("delete Proyecto successful");
        } catch (Exception e) {
            log.error("delete Proyecto failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void updateProyecto(Proyecto entity, List<ProyectoAlternativaStaDTO> dataProyectoAlternativaSta,
			List<ProyectoCriteriosSeleccionDTO> dataProyectoCriteriosSeleccion) throws Exception {
        log.debug("updating Proyecto instance");

        try {
            if (entity == null) {
                throw new ZMessManager().new NullEntityExcepcion("Proyecto");
            }

            if (entity.getCiudad() == null) {
                throw new ZMessManager().new ForeignException("ciudad");
            }

            if ((entity.getCodigo() != null) &&
                    (Utilities.checkWordAndCheckWithlength(entity.getCodigo(),
                        20) == false)) {
                throw new ZMessManager().new NotValidFormatException("codigo");
            }

            if ((entity.getDescripcion() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getDescripcion(), 3900) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "descripcion");
            }

            if ((entity.getEstado() != null) &&
                    (Utilities.checkWordAndCheckWithlength(entity.getEstado(), 1) == false)) {
                throw new ZMessManager().new NotValidFormatException("estado");
            }

            if ((entity.getInfoAdicional() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getInfoAdicional(), 100) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "infoAdicional");
            }

            if ((entity.getInfoAdicional2() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getInfoAdicional2(), 100) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "infoAdicional2");
            }

            if ((entity.getNombre() != null) &&
                    (Utilities.checkWordAndCheckWithlength(entity.getNombre(),
                        300) == false)) {
                throw new ZMessManager().new NotValidFormatException("nombre");
            }

            if ((entity.getPoblacion() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPoblacion(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "poblacion");
            }

            if (entity.getCiudad().getCiudadId() == null) {
                throw new ZMessManager().new EmptyFieldException(
                    "ciudadId_Ciudad");
            }

            proyectoDAO.update(entity);
            if (dataProyectoAlternativaSta != null) {

				for (ProyectoAlternativaStaDTO valorDto : dataProyectoAlternativaSta) {

					if (valorDto.getProyectoAlternativaStaId() == null) {

						ProyectoAlternativaSta valor = new ProyectoAlternativaSta();

						valor.setFechaCreacion(valorDto.getFechaCreacion());
						valor.setFechaModificacion(valorDto.getFechaModificacion());
						valor.setUsuarioCreacion(valorDto.getUsuarioCreacion());
						valor.setUsuarioModificacion(valorDto.getUsuarioModificacion());
						valor.setProyectoAlternativaStaId(valorDto.getProyectoAlternativaStaId());
						valor.setAlternativaSta(valorDto.getAlternativaStaId_AlternativaSta());
						valor.setSecuencia(valorDto.getSecuencia());
						valor.setProyecto(entity);
						proyectoAlternativaStaDAO.save(valor);
					}

				}
			}

            if (dataProyectoCriteriosSeleccion != null) {

				for (ProyectoCriteriosSeleccionDTO valorDto : dataProyectoCriteriosSeleccion) {

					if (valorDto.getProyectoCriteriosId() == null) {

						ProyectoCriteriosSeleccion valor = new ProyectoCriteriosSeleccion();

						valor.setFechaCreacion(valorDto.getFechaCreacion());
						valor.setFechaModificacion(valorDto.getFechaModificacion());
						valor.setUsuarioCreacion(valorDto.getUsuarioCreacion());
						valor.setUsuarioModificacion(valorDto.getUsuarioModificacion());
						valor.setProyectoCriteriosId(valorDto.getProyectoCriteriosId());
						valor.setCriterioSeleccion(valorDto.getCriterioSeleccionId_CriterioSeleccion());
						valor.setSecuencia(valorDto.getSecuencia());
						valor.setProyecto(entity);
						proyectoCriteriosSeleccionDAO.save(valor);
					}

				}
			}
            log.debug("update Proyecto successful");
        } catch (Exception e) {
            log.error("update Proyecto failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = true)
    public List<ProyectoDTO> getDataProyecto() throws Exception {
        try {
            List<Proyecto> proyecto = proyectoDAO.findAll();

            List<ProyectoDTO> proyectoDTO = new ArrayList<ProyectoDTO>();

            for (Proyecto proyectoTmp : proyecto) {
                ProyectoDTO proyectoDTO2 = new ProyectoDTO();

                proyectoDTO2.setProyectoId(proyectoTmp.getProyectoId());
                proyectoDTO2.setCodigo((proyectoTmp.getCodigo() != null)
                    ? proyectoTmp.getCodigo() : null);
                proyectoDTO2.setCompania((proyectoTmp.getCompania() != null)
                    ? proyectoTmp.getCompania() : null);
                proyectoDTO2.setDescripcion((proyectoTmp.getDescripcion() != null)
                    ? proyectoTmp.getDescripcion() : null);
                proyectoDTO2.setEstado((proyectoTmp.getEstado() != null)
                    ? proyectoTmp.getEstado() : null);
                proyectoDTO2.setFechaCreacion(proyectoTmp.getFechaCreacion());
                proyectoDTO2.setFechaModificacion(proyectoTmp.getFechaModificacion());
                proyectoDTO2.setInfoAdicional((proyectoTmp.getInfoAdicional() != null)
                    ? proyectoTmp.getInfoAdicional() : null);
                proyectoDTO2.setInfoAdicional2((proyectoTmp.getInfoAdicional2() != null)
                    ? proyectoTmp.getInfoAdicional2() : null);
                proyectoDTO2.setNombre((proyectoTmp.getNombre() != null)
                    ? proyectoTmp.getNombre() : null);
                proyectoDTO2.setPoblacion((proyectoTmp.getPoblacion() != null)
                    ? proyectoTmp.getPoblacion() : null);
                proyectoDTO2.setUsuarioCreacion((proyectoTmp.getUsuarioCreacion() != null)
                    ? proyectoTmp.getUsuarioCreacion() : null);
                proyectoDTO2.setUsuarioModificacion((proyectoTmp.getUsuarioModificacion() != null)
                    ? proyectoTmp.getUsuarioModificacion() : null);
                proyectoDTO2.setCcAporteComercial((proyectoTmp.getCcAporteComercial() != null)
                        ? proyectoTmp.getCcAporteComercial() : null);
                    proyectoDTO2.setCcAporteIndustrial((proyectoTmp.getCcAporteIndustrial() != null)
                        ? proyectoTmp.getCcAporteIndustrial() : null);
                    proyectoDTO2.setCcAporteInstitucional((proyectoTmp.getCcAporteInstitucional() != null)
                        ? proyectoTmp.getCcAporteInstitucional() : null);
                    proyectoDTO2.setCcAporteMaximoCxErrada((proyectoTmp.getCcAporteMaximoCxErrada() != null)
                        ? proyectoTmp.getCcAporteMaximoCxErrada() : null);
                    proyectoDTO2.setCcAportePorInfiltracion((proyectoTmp.getCcAportePorInfiltracion() != null)
                        ? proyectoTmp.getCcAportePorInfiltracion() : null);
                    proyectoDTO2.setCcAreaAlcantarilladoInfluenciaPorInfiltracion((proyectoTmp.getCcAreaAlcantarilladoInfluenciaPorInfiltracion() != null)
                        ? proyectoTmp.getCcAreaAlcantarilladoInfluenciaPorInfiltracion()
                        : null);
                    proyectoDTO2.setCcAreaComercial((proyectoTmp.getCcAreaComercial() != null)
                        ? proyectoTmp.getCcAreaComercial() : null);
                    proyectoDTO2.setCcAreaIndustrial((proyectoTmp.getCcAreaIndustrial() != null)
                        ? proyectoTmp.getCcAreaIndustrial() : null);
                    proyectoDTO2.setCcAreaInstitucional((proyectoTmp.getCcAreaInstitucional() != null)
                        ? proyectoTmp.getCcAreaInstitucional() : null);
                    proyectoDTO2.setCcAreaServidaCxErrada((proyectoTmp.getCcAreaServidaCxErrada() != null)
                        ? proyectoTmp.getCcAreaServidaCxErrada() : null);
                    proyectoDTO2.setCcCaudalAguaMedioDisenoLtdia((proyectoTmp.getCcCaudalAguaMedioDisenoLtdia() != null)
                        ? proyectoTmp.getCcCaudalAguaMedioDisenoLtdia() : null);
                    proyectoDTO2.setCcCaudalAguaMedioDisenoM3dia((proyectoTmp.getCcCaudalAguaMedioDisenoM3dia() != null)
                        ? proyectoTmp.getCcCaudalAguaMedioDisenoM3dia() : null);
                    proyectoDTO2.setCcCaudalAguaNoDomesticadasAporteComercial((proyectoTmp.getCcCaudalAguaNoDomesticadasAporteComercial() != null)
                        ? proyectoTmp.getCcCaudalAguaNoDomesticadasAporteComercial()
                        : null);
                    proyectoDTO2.setCcCaudalAguaNoDomesticadasAporteIndustrial((proyectoTmp.getCcCaudalAguaNoDomesticadasAporteIndustrial() != null)
                        ? proyectoTmp.getCcCaudalAguaNoDomesticadasAporteIndustrial()
                        : null);
                    proyectoDTO2.setCcCaudalAguaNoDomesticadasAporteInstitucional((proyectoTmp.getCcCaudalAguaNoDomesticadasAporteInstitucional() != null)
                        ? proyectoTmp.getCcCaudalAguaNoDomesticadasAporteInstitucional()
                        : null);
                    proyectoDTO2.setCcCaudalAguaNoDomesticadasCaudalInfiltracion((proyectoTmp.getCcCaudalAguaNoDomesticadasCaudalInfiltracion() != null)
                        ? proyectoTmp.getCcCaudalAguaNoDomesticadasCaudalInfiltracion()
                        : null);
                    proyectoDTO2.setCcCaudalAguaNoDomesticadasConexionesErradas((proyectoTmp.getCcCaudalAguaNoDomesticadasConexionesErradas() != null)
                        ? proyectoTmp.getCcCaudalAguaNoDomesticadasConexionesErradas()
                        : null);
                    proyectoDTO2.setCcCaudalAguasResidualesDomesticasLts((proyectoTmp.getCcCaudalAguasResidualesDomesticasLts() != null)
                        ? proyectoTmp.getCcCaudalAguasResidualesDomesticasLts() : null);
                    proyectoDTO2.setCcCaudalAguasResidualesDomesticasM3dia((proyectoTmp.getCcCaudalAguasResidualesDomesticasM3dia() != null)
                        ? proyectoTmp.getCcCaudalAguasResidualesDomesticasM3dia()
                        : null);
                    proyectoDTO2.setCcCaudalAguasResidualesGenOcuPermanentesLtdia((proyectoTmp.getCcCaudalAguasResidualesGenOcuPermanentesLtdia() != null)
                        ? proyectoTmp.getCcCaudalAguasResidualesGenOcuPermanentesLtdia()
                        : null);
                    proyectoDTO2.setCcCaudalAguasResidualesGenOcuPermanentesM3dia((proyectoTmp.getCcCaudalAguasResidualesGenOcuPermanentesM3dia() != null)
                        ? proyectoTmp.getCcCaudalAguasResidualesGenOcuPermanentesM3dia()
                        : null);
                    proyectoDTO2.setCcCaudalAguasResidualesGenOcuTemporalesLtdia((proyectoTmp.getCcCaudalAguasResidualesGenOcuTemporalesLtdia() != null)
                        ? proyectoTmp.getCcCaudalAguasResidualesGenOcuTemporalesLtdia()
                        : null);
                    proyectoDTO2.setCcCaudalAguasResidualesGenOcuTemporalesM3dia((proyectoTmp.getCcCaudalAguasResidualesGenOcuTemporalesM3dia() != null)
                        ? proyectoTmp.getCcCaudalAguasResidualesGenOcuTemporalesM3dia()
                        : null);
                    proyectoDTO2.setCcCaudalComercialLts((proyectoTmp.getCcCaudalComercialLts() != null)
                        ? proyectoTmp.getCcCaudalComercialLts() : null);
                    proyectoDTO2.setCcCaudalComercialM3dia((proyectoTmp.getCcCaudalComercialM3dia() != null)
                        ? proyectoTmp.getCcCaudalComercialM3dia() : null);
                    proyectoDTO2.setCcCaudalIndustrialLts((proyectoTmp.getCcCaudalIndustrialLts() != null)
                        ? proyectoTmp.getCcCaudalIndustrialLts() : null);
                    proyectoDTO2.setCcCaudalIndustrialM3dia((proyectoTmp.getCcCaudalIndustrialM3dia() != null)
                        ? proyectoTmp.getCcCaudalIndustrialM3dia() : null);
                    proyectoDTO2.setCcCaudalInfiltracionPorAreaAlcantarilladoLts((proyectoTmp.getCcCaudalInfiltracionPorAreaAlcantarilladoLts() != null)
                        ? proyectoTmp.getCcCaudalInfiltracionPorAreaAlcantarilladoLts()
                        : null);
                    proyectoDTO2.setCcCaudalInfiltracionPorAreaAlcantarilladoM3dia((proyectoTmp.getCcCaudalInfiltracionPorAreaAlcantarilladoM3dia() != null)
                        ? proyectoTmp.getCcCaudalInfiltracionPorAreaAlcantarilladoM3dia()
                        : null);
                    proyectoDTO2.setCcCaudalInfiltracionPorExtensionRedLts((proyectoTmp.getCcCaudalInfiltracionPorExtensionRedLts() != null)
                        ? proyectoTmp.getCcCaudalInfiltracionPorExtensionRedLts()
                        : null);
                    proyectoDTO2.setCcCaudalInfiltracionPorExtensionRedM3dia((proyectoTmp.getCcCaudalInfiltracionPorExtensionRedM3dia() != null)
                        ? proyectoTmp.getCcCaudalInfiltracionPorExtensionRedM3dia()
                        : null);
                    proyectoDTO2.setCcCaudalInstitucionalLts((proyectoTmp.getCcCaudalInstitucionalLts() != null)
                        ? proyectoTmp.getCcCaudalInstitucionalLts() : null);
                    proyectoDTO2.setCcCaudalInstitucionalM3dia((proyectoTmp.getCcCaudalInstitucionalM3dia() != null)
                        ? proyectoTmp.getCcCaudalInstitucionalM3dia() : null);
                    proyectoDTO2.setCcCaudalMedioIndustrialLts((proyectoTmp.getCcCaudalMedioIndustrialLts() != null)
                        ? proyectoTmp.getCcCaudalMedioIndustrialLts() : null);
                    proyectoDTO2.setCcCaudalMedioIndustrialM3dia((proyectoTmp.getCcCaudalMedioIndustrialM3dia() != null)
                        ? proyectoTmp.getCcCaudalMedioIndustrialM3dia() : null);
                    proyectoDTO2.setCcCaudalPorConexionErradaLts((proyectoTmp.getCcCaudalPorConexionErradaLts() != null)
                        ? proyectoTmp.getCcCaudalPorConexionErradaLts() : null);
                    proyectoDTO2.setCcCaudalPorConexionErradaM3dia((proyectoTmp.getCcCaudalPorConexionErradaM3dia() != null)
                        ? proyectoTmp.getCcCaudalPorConexionErradaM3dia() : null);
                    proyectoDTO2.setCcLongitudAlcantarillado((proyectoTmp.getCcLongitudAlcantarillado() != null)
                        ? proyectoTmp.getCcLongitudAlcantarillado() : null);
                    proyectoDTO2.setCcMetodoCalculoCaudalInfiltracion((proyectoTmp.getCcMetodoCalculoCaudalInfiltracion() != null)
                        ? proyectoTmp.getCcMetodoCalculoCaudalInfiltracion() : null);
                    proyectoDTO2.setCcTasaInfiltracion((proyectoTmp.getCcTasaInfiltracion() != null)
                        ? proyectoTmp.getCcTasaInfiltracion() : null);
                    proyectoDTO2.setCcTieneRegistrosMedicionCaudalesOrigenIndustrial((proyectoTmp.getCcTieneRegistrosMedicionCaudalesOrigenIndustrial() != null)
                        ? proyectoTmp.getCcTieneRegistrosMedicionCaudalesOrigenIndustrial()
                        : null);
    				/*
    				 * proyectoDTO2.setCiudadId((proyectoTmp.getCiudadId() != null) ?
    				 * proyectoTmp.getCiudadId() : null);
    				 */
                    proyectoDTO2.setCmdCaudalMaximoDiarioLts((proyectoTmp.getCmdCaudalMaximoDiarioLts() != null)
                        ? proyectoTmp.getCmdCaudalMaximoDiarioLts() : null);
                    proyectoDTO2.setCmdCaudalMaximoDiarioM3dia((proyectoTmp.getCmdCaudalMaximoDiarioM3dia() != null)
                        ? proyectoTmp.getCmdCaudalMaximoDiarioM3dia() : null);
                    proyectoDTO2.setCmdCaudalMaximoDiarioM3s((proyectoTmp.getCmdCaudalMaximoDiarioM3s() != null)
                        ? proyectoTmp.getCmdCaudalMaximoDiarioM3s() : null);
                    proyectoDTO2.setCmdCaudalMedioDiarioLts((proyectoTmp.getCmdCaudalMedioDiarioLts() != null)
                        ? proyectoTmp.getCmdCaudalMedioDiarioLts() : null);
                    proyectoDTO2.setCmdCaudalMedioDiarioM3dia((proyectoTmp.getCmdCaudalMedioDiarioM3dia() != null)
                        ? proyectoTmp.getCmdCaudalMedioDiarioM3dia() : null);
                    proyectoDTO2.setCmdCaudalMedioDiarioM3s((proyectoTmp.getCmdCaudalMedioDiarioM3s() != null)
                        ? proyectoTmp.getCmdCaudalMedioDiarioM3s() : null);
                    proyectoDTO2.setCmdCaudalMinimoDiarioLts((proyectoTmp.getCmdCaudalMinimoDiarioLts() != null)
                        ? proyectoTmp.getCmdCaudalMinimoDiarioLts() : null);
                    proyectoDTO2.setCmdCaudalMinimoDiarioM3dia((proyectoTmp.getCmdCaudalMinimoDiarioM3dia() != null)
                        ? proyectoTmp.getCmdCaudalMinimoDiarioM3dia() : null);
                    proyectoDTO2.setCmdCaudalMinimoDiarioM3s((proyectoTmp.getCmdCaudalMinimoDiarioM3s() != null)
                        ? proyectoTmp.getCmdCaudalMinimoDiarioM3s() : null);
                    proyectoDTO2.setCmdCoeficienteHorarioMenorConsumo((proyectoTmp.getCmdCoeficienteHorarioMenorConsumo() != null)
                        ? proyectoTmp.getCmdCoeficienteHorarioMenorConsumo() : null);
                    proyectoDTO2.setCmdCoeficienteMayoracionVrh((proyectoTmp.getCmdCoeficienteMayoracionVrh() != null)
                        ? proyectoTmp.getCmdCoeficienteMayoracionVrh() : null);
    				/*
    				 * proyectoDTO2.setCodigo((proyectoTmp.getCodigo() != null) ?
    				 * proyectoTmp.getCodigo() : null);
    				 * proyectoDTO2.setCompania((proyectoTmp.getCompania() != null) ?
    				 * proyectoTmp.getCompania() : null);
    				 */
                    proyectoDTO2.setDeAnioCensoMasAntiguo((proyectoTmp.getDeAnioCensoMasAntiguo() != null)
                        ? proyectoTmp.getDeAnioCensoMasAntiguo() : null);
                    proyectoDTO2.setDeAnioCensoMasReciente((proyectoTmp.getDeAnioCensoMasReciente() != null)
                        ? proyectoTmp.getDeAnioCensoMasReciente() : null);
                    proyectoDTO2.setDeAnioProyecto((proyectoTmp.getDeAnioProyecto() != null)
                        ? proyectoTmp.getDeAnioProyecto() : null);
                    proyectoDTO2.setDeCaudalMaximoDiarioLts((proyectoTmp.getDeCaudalMaximoDiarioLts() != null)
                        ? proyectoTmp.getDeCaudalMaximoDiarioLts() : null);
                    proyectoDTO2.setDeCaudalMaximoDiarioM3d((proyectoTmp.getDeCaudalMaximoDiarioM3d() != null)
                        ? proyectoTmp.getDeCaudalMaximoDiarioM3d() : null);
                    proyectoDTO2.setDeCaudalMaximoDiarioM3s((proyectoTmp.getDeCaudalMaximoDiarioM3s() != null)
                        ? proyectoTmp.getDeCaudalMaximoDiarioM3s() : null);
                    proyectoDTO2.setDeCaudalMedioDiarioLts((proyectoTmp.getDeCaudalMedioDiarioLts() != null)
                        ? proyectoTmp.getDeCaudalMedioDiarioLts() : null);
                    proyectoDTO2.setDeCaudalMedioDiarioM3d((proyectoTmp.getDeCaudalMedioDiarioM3d() != null)
                        ? proyectoTmp.getDeCaudalMedioDiarioM3d() : null);
                    proyectoDTO2.setDeCaudalMedioDiarioM3s((proyectoTmp.getDeCaudalMedioDiarioM3s() != null)
                        ? proyectoTmp.getDeCaudalMedioDiarioM3s() : null);
                    proyectoDTO2.setDeCaudalMinimoDiarioLts((proyectoTmp.getDeCaudalMinimoDiarioLts() != null)
                        ? proyectoTmp.getDeCaudalMinimoDiarioLts() : null);
                    proyectoDTO2.setDeCaudalMinimoDiarioM3d((proyectoTmp.getDeCaudalMinimoDiarioM3d() != null)
                        ? proyectoTmp.getDeCaudalMinimoDiarioM3d() : null);
                    proyectoDTO2.setDeCaudalMinimoDiarioM3s((proyectoTmp.getDeCaudalMinimoDiarioM3s() != null)
                        ? proyectoTmp.getDeCaudalMinimoDiarioM3s() : null);
                    proyectoDTO2.setDeCoeficienteRetorno((proyectoTmp.getDeCoeficienteRetorno() != null)
                        ? proyectoTmp.getDeCoeficienteRetorno() : null);
                    proyectoDTO2.setDeContribuccionAguaResidualOcuPermanentes((proyectoTmp.getDeContribuccionAguaResidualOcuPermanentes() != null)
                        ? proyectoTmp.getDeContribuccionAguaResidualOcuPermanentes()
                        : null);
                    proyectoDTO2.setDeContribuccionAguaResidualOcuTemporales((proyectoTmp.getDeContribuccionAguaResidualOcuTemporales() != null)
                        ? proyectoTmp.getDeContribuccionAguaResidualOcuTemporales()
                        : null);
                    proyectoDTO2.setDeDotacionNetaAguaPotable((proyectoTmp.getDeDotacionNetaAguaPotable() != null)
                        ? proyectoTmp.getDeDotacionNetaAguaPotable() : null);
                    proyectoDTO2.setDeFechaProyecto(proyectoTmp.getDeFechaProyecto());
                    proyectoDTO2.setDeNumeroOcupantesPermanentes((proyectoTmp.getDeNumeroOcupantesPermanentes() != null)
                        ? proyectoTmp.getDeNumeroOcupantesPermanentes() : null);
                    proyectoDTO2.setDeNumeroOcupantesTemporales((proyectoTmp.getDeNumeroOcupantesTemporales() != null)
                        ? proyectoTmp.getDeNumeroOcupantesTemporales() : null);
                    proyectoDTO2.setDePeriodoDisenoAnios((proyectoTmp.getDePeriodoDisenoAnios() != null)
                        ? proyectoTmp.getDePeriodoDisenoAnios() : null);
                    proyectoDTO2.setDePoblacionCensoMasAntiguo((proyectoTmp.getDePoblacionCensoMasAntiguo() != null)
                        ? proyectoTmp.getDePoblacionCensoMasAntiguo() : null);
                    proyectoDTO2.setDePoblacionCensoMasReciente((proyectoTmp.getDePoblacionCensoMasReciente() != null)
                        ? proyectoTmp.getDePoblacionCensoMasReciente() : null);
                    proyectoDTO2.setDeTemperaturaMediaLocalidad((proyectoTmp.getDeTemperaturaMediaLocalidad() != null)
                        ? proyectoTmp.getDeTemperaturaMediaLocalidad() : null);
                    proyectoDTO2.setDeTieneDatosCaudalesDiseno((proyectoTmp.getDeTieneDatosCaudalesDiseno() != null)
                        ? proyectoTmp.getDeTieneDatosCaudalesDiseno() : null);
                    proyectoDTO2.setDeTipoProyecto((proyectoTmp.getDeTipoProyecto() != null)
                        ? proyectoTmp.getDeTipoProyecto() : null);
    				/*
    				 * proyectoDTO2.setDescripcion((proyectoTmp.getDescripcion() != null) ?
    				 * proyectoTmp.getDescripcion() : null);
    				 */
    				/*
    				 * proyectoDTO2.setEstado((proyectoTmp.getEstado() != null) ?
    				 * proyectoTmp.getEstado() : null);
    				 */
                    proyectoDTO2.setFechaCreacion(proyectoTmp.getFechaCreacion());
                    proyectoDTO2.setFechaModificacion(proyectoTmp.getFechaModificacion());
    				/*
    				 * proyectoDTO2.setInfoAdicional((proyectoTmp.getInfoAdicional() != null) ?
    				 * proyectoTmp.getInfoAdicional() : null);
    				 * proyectoDTO2.setInfoAdicional2((proyectoTmp.getInfoAdicional2() != null) ?
    				 * proyectoTmp.getInfoAdicional2() : null);
    				 * proyectoDTO2.setNombre((proyectoTmp.getNombre() != null) ?
    				 * proyectoTmp.getNombre() : null);
    				 * proyectoDTO2.setPoblacion((proyectoTmp.getPoblacion() != null) ?
    				 * proyectoTmp.getPoblacion() : null);
    				 */
                    proyectoDTO2.setPpAnioCensoAdicional1((proyectoTmp.getPpAnioCensoAdicional1() != null)
                        ? proyectoTmp.getPpAnioCensoAdicional1() : null);
                    proyectoDTO2.setPpAnioCensoAdicional10((proyectoTmp.getPpAnioCensoAdicional10() != null)
                        ? proyectoTmp.getPpAnioCensoAdicional10() : null);
                    proyectoDTO2.setPpAnioCensoAdicional2((proyectoTmp.getPpAnioCensoAdicional2() != null)
                        ? proyectoTmp.getPpAnioCensoAdicional2() : null);
                    proyectoDTO2.setPpAnioCensoAdicional3((proyectoTmp.getPpAnioCensoAdicional3() != null)
                        ? proyectoTmp.getPpAnioCensoAdicional3() : null);
                    proyectoDTO2.setPpAnioCensoAdicional4((proyectoTmp.getPpAnioCensoAdicional4() != null)
                        ? proyectoTmp.getPpAnioCensoAdicional4() : null);
                    proyectoDTO2.setPpAnioCensoAdicional5((proyectoTmp.getPpAnioCensoAdicional5() != null)
                        ? proyectoTmp.getPpAnioCensoAdicional5() : null);
                    proyectoDTO2.setPpAnioCensoAdicional6((proyectoTmp.getPpAnioCensoAdicional6() != null)
                        ? proyectoTmp.getPpAnioCensoAdicional6() : null);
                    proyectoDTO2.setPpAnioCensoAdicional7((proyectoTmp.getPpAnioCensoAdicional7() != null)
                        ? proyectoTmp.getPpAnioCensoAdicional7() : null);
                    proyectoDTO2.setPpAnioCensoAdicional8((proyectoTmp.getPpAnioCensoAdicional8() != null)
                        ? proyectoTmp.getPpAnioCensoAdicional8() : null);
                    proyectoDTO2.setPpAnioCensoAdicional9((proyectoTmp.getPpAnioCensoAdicional9() != null)
                        ? proyectoTmp.getPpAnioCensoAdicional9() : null);
                    proyectoDTO2.setPpPoblacionCensoAdicional1((proyectoTmp.getPpPoblacionCensoAdicional1() != null)
                        ? proyectoTmp.getPpPoblacionCensoAdicional1() : null);
                    proyectoDTO2.setPpPoblacionCensoAdicional10((proyectoTmp.getPpPoblacionCensoAdicional10() != null)
                        ? proyectoTmp.getPpPoblacionCensoAdicional10() : null);
                    proyectoDTO2.setPpPoblacionCensoAdicional2((proyectoTmp.getPpPoblacionCensoAdicional2() != null)
                        ? proyectoTmp.getPpPoblacionCensoAdicional2() : null);
                    proyectoDTO2.setPpPoblacionCensoAdicional3((proyectoTmp.getPpPoblacionCensoAdicional3() != null)
                        ? proyectoTmp.getPpPoblacionCensoAdicional3() : null);
                    proyectoDTO2.setPpPoblacionCensoAdicional4((proyectoTmp.getPpPoblacionCensoAdicional4() != null)
                        ? proyectoTmp.getPpPoblacionCensoAdicional4() : null);
                    proyectoDTO2.setPpPoblacionCensoAdicional5((proyectoTmp.getPpPoblacionCensoAdicional5() != null)
                        ? proyectoTmp.getPpPoblacionCensoAdicional5() : null);
                    proyectoDTO2.setPpPoblacionCensoAdicional6((proyectoTmp.getPpPoblacionCensoAdicional6() != null)
                        ? proyectoTmp.getPpPoblacionCensoAdicional6() : null);
                    proyectoDTO2.setPpPoblacionCensoAdicional7((proyectoTmp.getPpPoblacionCensoAdicional7() != null)
                        ? proyectoTmp.getPpPoblacionCensoAdicional7() : null);
                    proyectoDTO2.setPpPoblacionCensoAdicional8((proyectoTmp.getPpPoblacionCensoAdicional8() != null)
                        ? proyectoTmp.getPpPoblacionCensoAdicional8() : null);
                    proyectoDTO2.setPpPoblacionCensoAdicional9((proyectoTmp.getPpPoblacionCensoAdicional9() != null)
                        ? proyectoTmp.getPpPoblacionCensoAdicional9() : null);
                    proyectoDTO2.setPpPoblacionProyectadaFuturaMetodoAritmetico((proyectoTmp.getPpPoblacionProyectadaFuturaMetodoAritmetico() != null)
                        ? proyectoTmp.getPpPoblacionProyectadaFuturaMetodoAritmetico()
                        : null);
                    proyectoDTO2.setPpPoblacionProyectadaFuturaMetodoGeometrico((proyectoTmp.getPpPoblacionProyectadaFuturaMetodoGeometrico() != null)
                        ? proyectoTmp.getPpPoblacionProyectadaFuturaMetodoGeometrico()
                        : null);
                    proyectoDTO2.setPpPoblacionProyectadaFuturaMetodoLogaritmico((proyectoTmp.getPpPoblacionProyectadaFuturaMetodoLogaritmico() != null)
                        ? proyectoTmp.getPpPoblacionProyectadaFuturaMetodoLogaritmico()
                        : null);
                    proyectoDTO2.setPpPoblacionProyectadaFuturaPf((proyectoTmp.getPpPoblacionProyectadaFuturaPf() != null)
                        ? proyectoTmp.getPpPoblacionProyectadaFuturaPf() : null);
                    proyectoDTO2.setPpRegistrarCuartoCenso((proyectoTmp.getPpRegistrarCuartoCenso() != null)
                        ? proyectoTmp.getPpRegistrarCuartoCenso() : null);
                    proyectoDTO2.setPpRegistrarNovenoCenso((proyectoTmp.getPpRegistrarNovenoCenso() != null)
                        ? proyectoTmp.getPpRegistrarNovenoCenso() : null);
                    proyectoDTO2.setPpRegistrarOctavoCenso((proyectoTmp.getPpRegistrarOctavoCenso() != null)
                        ? proyectoTmp.getPpRegistrarOctavoCenso() : null);
                    proyectoDTO2.setPpRegistrarQuintoCenso((proyectoTmp.getPpRegistrarQuintoCenso() != null)
                        ? proyectoTmp.getPpRegistrarQuintoCenso() : null);
                    proyectoDTO2.setPpRegistrarSegundoCenso((proyectoTmp.getPpRegistrarSegundoCenso() != null)
                        ? proyectoTmp.getPpRegistrarSegundoCenso() : null);
                    proyectoDTO2.setPpRegistrarSeptimoCenso((proyectoTmp.getPpRegistrarSeptimoCenso() != null)
                        ? proyectoTmp.getPpRegistrarSeptimoCenso() : null);
                    proyectoDTO2.setPpRegistrarSextoCenso((proyectoTmp.getPpRegistrarSextoCenso() != null)
                        ? proyectoTmp.getPpRegistrarSextoCenso() : null);
                    proyectoDTO2.setPpRegistrarTdecimoCenso10((proyectoTmp.getPpRegistrarTdecimoCenso10() != null)
                        ? proyectoTmp.getPpRegistrarTdecimoCenso10() : null);
                    proyectoDTO2.setPpRegistrarTercerCenso((proyectoTmp.getPpRegistrarTercerCenso() != null)
                        ? proyectoTmp.getPpRegistrarTercerCenso() : null);
                    proyectoDTO2.setPpTasaCrecimientoPoblacionalK((proyectoTmp.getPpTasaCrecimientoPoblacionalK() != null)
                        ? proyectoTmp.getPpTasaCrecimientoPoblacionalK() : null);
                    proyectoDTO2.setPpTasaCrecimientoPoblacionalK1((proyectoTmp.getPpTasaCrecimientoPoblacionalK1() != null)
                        ? proyectoTmp.getPpTasaCrecimientoPoblacionalK1() : null);
                    proyectoDTO2.setPpTasaCrecimientoPoblacionalK2((proyectoTmp.getPpTasaCrecimientoPoblacionalK2() != null)
                        ? proyectoTmp.getPpTasaCrecimientoPoblacionalK2() : null);
                    proyectoDTO2.setPpTasaCrecimientoPoblacionalK3((proyectoTmp.getPpTasaCrecimientoPoblacionalK3() != null)
                        ? proyectoTmp.getPpTasaCrecimientoPoblacionalK3() : null);
                    proyectoDTO2.setPpTasaCrecimientoPoblacionalR((proyectoTmp.getPpTasaCrecimientoPoblacionalR() != null)
                        ? proyectoTmp.getPpTasaCrecimientoPoblacionalR() : null);
                    proyectoDTO2.setPpTipoMetodoCalculoPoblacionFutura((proyectoTmp.getPpTipoMetodoCalculoPoblacionFutura() != null)
                        ? proyectoTmp.getPpTipoMetodoCalculoPoblacionFutura() : null);
                    proyectoDTO2.setAnioFiscal((proyectoTmp.getAnioFiscal() != null)
                            ? proyectoTmp.getAnioFiscal() : null);
                    proyectoDTO2.setSecuencia((proyectoTmp.getSecuencia() != null)
                            ? proyectoTmp.getSecuencia() : null);
                    proyectoDTO2.setCensoAdicionales((proyectoTmp.getCensoAdicionales() != null)
                            ? proyectoTmp.getCensoAdicionales() : null);  
    				/*
    				 * proyectoDTO2.setUsuarioCreacion((proyectoTmp.getUsuarioCreacion() != null) ?
    				 * proyectoTmp.getUsuarioCreacion() : null);
    				 * proyectoDTO2.setUsuarioModificacion((proyectoTmp.getUsuarioModificacion() !=
    				 * null) ? proyectoTmp.getUsuarioModificacion() : null);
    				 */
                if (proyectoTmp.getCiudad() != null) {
                    proyectoDTO2.setCiudadId(proyectoTmp.getCiudad()
                                                               .getCiudadId());
                } else {
                    proyectoDTO2.setCiudadId(null);
                }

                proyectoDTO.add(proyectoDTO2);
            }

            return proyectoDTO;
        } catch (Exception e) {
            throw e;
        }
    }

    @Transactional(readOnly = true)
    public Proyecto getProyecto(Long proyectoId) throws Exception {
        log.debug("getting Proyecto instance");

        Proyecto entity = null;

        try {
            entity = proyectoDAO.findById(proyectoId);
        } catch (Exception e) {
            log.error("get Proyecto failed", e);
            throw new ZMessManager().new FindingException("Proyecto");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public List<Proyecto> findPageProyecto(String sortColumnName,
        boolean sortAscending, int startRow, int maxResults)
        throws Exception {
        List<Proyecto> entity = null;

        try {
            entity = proyectoDAO.findPage(sortColumnName, sortAscending,
                    startRow, maxResults);
        } catch (Exception e) {
            throw new ZMessManager().new FindingException("Proyecto Count");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public Long findTotalNumberProyecto() throws Exception {
        Long entity = null;

        try {
            entity = proyectoDAO.count();
        } catch (Exception e) {
            throw new ZMessManager().new FindingException("Proyecto Count");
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
    public List<Proyecto> findByCriteria(Object[] variables,
        Object[] variablesBetween, Object[] variablesBetweenDates)
        throws Exception {
        List<Proyecto> list = new ArrayList<Proyecto>();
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
            list = proyectoDAO.findByCriteria(where);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        } finally {
        }

        return list;
    }
    
    @Transactional(readOnly = true)
    public List<ProyectoDTO> getDataProyectoByCompania(Long compania)  throws Exception {
        try {
            List<Proyecto> proyecto = proyectoDAO.findByCriteria("compania= "+compania);

            List<ProyectoDTO> proyectoDTO = new ArrayList<ProyectoDTO>();

            for (Proyecto proyectoTmp : proyecto) {
                ProyectoDTO proyectoDTO2 = new ProyectoDTO();

                proyectoDTO2.setProyectoId(proyectoTmp.getProyectoId());
                proyectoDTO2.setCodigo((proyectoTmp.getCodigo() != null)
                    ? proyectoTmp.getCodigo() : null);
                proyectoDTO2.setCompania((proyectoTmp.getCompania() != null)
                    ? proyectoTmp.getCompania() : null);
                proyectoDTO2.setDescripcion((proyectoTmp.getDescripcion() != null)
                    ? proyectoTmp.getDescripcion() : null);
                proyectoDTO2.setEstado((proyectoTmp.getEstado() != null)
                    ? proyectoTmp.getEstado() : null);
                proyectoDTO2.setFechaCreacion(proyectoTmp.getFechaCreacion());
                proyectoDTO2.setFechaModificacion(proyectoTmp.getFechaModificacion());
                proyectoDTO2.setInfoAdicional((proyectoTmp.getInfoAdicional() != null)
                    ? proyectoTmp.getInfoAdicional() : null);
                proyectoDTO2.setInfoAdicional2((proyectoTmp.getInfoAdicional2() != null)
                    ? proyectoTmp.getInfoAdicional2() : null);
                proyectoDTO2.setNombre((proyectoTmp.getNombre() != null)
                    ? proyectoTmp.getNombre() : null);
                proyectoDTO2.setPoblacion((proyectoTmp.getPoblacion() != null)
                    ? proyectoTmp.getPoblacion() : null);
                proyectoDTO2.setUsuarioCreacion((proyectoTmp.getUsuarioCreacion() != null)
                    ? proyectoTmp.getUsuarioCreacion() : null);
                proyectoDTO2.setUsuarioModificacion((proyectoTmp.getUsuarioModificacion() != null)
                    ? proyectoTmp.getUsuarioModificacion() : null);
                proyectoDTO2.setCcAporteComercial((proyectoTmp.getCcAporteComercial() != null)
                        ? proyectoTmp.getCcAporteComercial() : null);
                    proyectoDTO2.setCcAporteIndustrial((proyectoTmp.getCcAporteIndustrial() != null)
                        ? proyectoTmp.getCcAporteIndustrial() : null);
                    proyectoDTO2.setCcAporteInstitucional((proyectoTmp.getCcAporteInstitucional() != null)
                        ? proyectoTmp.getCcAporteInstitucional() : null);
                    proyectoDTO2.setCcAporteMaximoCxErrada((proyectoTmp.getCcAporteMaximoCxErrada() != null)
                        ? proyectoTmp.getCcAporteMaximoCxErrada() : null);
                    proyectoDTO2.setCcAportePorInfiltracion((proyectoTmp.getCcAportePorInfiltracion() != null)
                        ? proyectoTmp.getCcAportePorInfiltracion() : null);
                    proyectoDTO2.setCcAreaAlcantarilladoInfluenciaPorInfiltracion((proyectoTmp.getCcAreaAlcantarilladoInfluenciaPorInfiltracion() != null)
                        ? proyectoTmp.getCcAreaAlcantarilladoInfluenciaPorInfiltracion()
                        : null);
                    proyectoDTO2.setCcAreaComercial((proyectoTmp.getCcAreaComercial() != null)
                        ? proyectoTmp.getCcAreaComercial() : null);
                    proyectoDTO2.setCcAreaIndustrial((proyectoTmp.getCcAreaIndustrial() != null)
                        ? proyectoTmp.getCcAreaIndustrial() : null);
                    proyectoDTO2.setCcAreaInstitucional((proyectoTmp.getCcAreaInstitucional() != null)
                        ? proyectoTmp.getCcAreaInstitucional() : null);
                    proyectoDTO2.setCcAreaServidaCxErrada((proyectoTmp.getCcAreaServidaCxErrada() != null)
                        ? proyectoTmp.getCcAreaServidaCxErrada() : null);
                    proyectoDTO2.setCcCaudalAguaMedioDisenoLtdia((proyectoTmp.getCcCaudalAguaMedioDisenoLtdia() != null)
                        ? proyectoTmp.getCcCaudalAguaMedioDisenoLtdia() : null);
                    proyectoDTO2.setCcCaudalAguaMedioDisenoM3dia((proyectoTmp.getCcCaudalAguaMedioDisenoM3dia() != null)
                        ? proyectoTmp.getCcCaudalAguaMedioDisenoM3dia() : null);
                    proyectoDTO2.setCcCaudalAguaNoDomesticadasAporteComercial((proyectoTmp.getCcCaudalAguaNoDomesticadasAporteComercial() != null)
                        ? proyectoTmp.getCcCaudalAguaNoDomesticadasAporteComercial()
                        : null);
                    proyectoDTO2.setCcCaudalAguaNoDomesticadasAporteIndustrial((proyectoTmp.getCcCaudalAguaNoDomesticadasAporteIndustrial() != null)
                        ? proyectoTmp.getCcCaudalAguaNoDomesticadasAporteIndustrial()
                        : null);
                    proyectoDTO2.setCcCaudalAguaNoDomesticadasAporteInstitucional((proyectoTmp.getCcCaudalAguaNoDomesticadasAporteInstitucional() != null)
                        ? proyectoTmp.getCcCaudalAguaNoDomesticadasAporteInstitucional()
                        : null);
                    proyectoDTO2.setCcCaudalAguaNoDomesticadasCaudalInfiltracion((proyectoTmp.getCcCaudalAguaNoDomesticadasCaudalInfiltracion() != null)
                        ? proyectoTmp.getCcCaudalAguaNoDomesticadasCaudalInfiltracion()
                        : null);
                    proyectoDTO2.setCcCaudalAguaNoDomesticadasConexionesErradas((proyectoTmp.getCcCaudalAguaNoDomesticadasConexionesErradas() != null)
                        ? proyectoTmp.getCcCaudalAguaNoDomesticadasConexionesErradas()
                        : null);
                    proyectoDTO2.setCcCaudalAguasResidualesDomesticasLts((proyectoTmp.getCcCaudalAguasResidualesDomesticasLts() != null)
                        ? proyectoTmp.getCcCaudalAguasResidualesDomesticasLts() : null);
                    proyectoDTO2.setCcCaudalAguasResidualesDomesticasM3dia((proyectoTmp.getCcCaudalAguasResidualesDomesticasM3dia() != null)
                        ? proyectoTmp.getCcCaudalAguasResidualesDomesticasM3dia()
                        : null);
                    proyectoDTO2.setCcCaudalAguasResidualesGenOcuPermanentesLtdia((proyectoTmp.getCcCaudalAguasResidualesGenOcuPermanentesLtdia() != null)
                        ? proyectoTmp.getCcCaudalAguasResidualesGenOcuPermanentesLtdia()
                        : null);
                    proyectoDTO2.setCcCaudalAguasResidualesGenOcuPermanentesM3dia((proyectoTmp.getCcCaudalAguasResidualesGenOcuPermanentesM3dia() != null)
                        ? proyectoTmp.getCcCaudalAguasResidualesGenOcuPermanentesM3dia()
                        : null);
                    proyectoDTO2.setCcCaudalAguasResidualesGenOcuTemporalesLtdia((proyectoTmp.getCcCaudalAguasResidualesGenOcuTemporalesLtdia() != null)
                        ? proyectoTmp.getCcCaudalAguasResidualesGenOcuTemporalesLtdia()
                        : null);
                    proyectoDTO2.setCcCaudalAguasResidualesGenOcuTemporalesM3dia((proyectoTmp.getCcCaudalAguasResidualesGenOcuTemporalesM3dia() != null)
                        ? proyectoTmp.getCcCaudalAguasResidualesGenOcuTemporalesM3dia()
                        : null);
                    proyectoDTO2.setCcCaudalComercialLts((proyectoTmp.getCcCaudalComercialLts() != null)
                        ? proyectoTmp.getCcCaudalComercialLts() : null);
                    proyectoDTO2.setCcCaudalComercialM3dia((proyectoTmp.getCcCaudalComercialM3dia() != null)
                        ? proyectoTmp.getCcCaudalComercialM3dia() : null);
                    proyectoDTO2.setCcCaudalIndustrialLts((proyectoTmp.getCcCaudalIndustrialLts() != null)
                        ? proyectoTmp.getCcCaudalIndustrialLts() : null);
                    proyectoDTO2.setCcCaudalIndustrialM3dia((proyectoTmp.getCcCaudalIndustrialM3dia() != null)
                        ? proyectoTmp.getCcCaudalIndustrialM3dia() : null);
                    proyectoDTO2.setCcCaudalInfiltracionPorAreaAlcantarilladoLts((proyectoTmp.getCcCaudalInfiltracionPorAreaAlcantarilladoLts() != null)
                        ? proyectoTmp.getCcCaudalInfiltracionPorAreaAlcantarilladoLts()
                        : null);
                    proyectoDTO2.setCcCaudalInfiltracionPorAreaAlcantarilladoM3dia((proyectoTmp.getCcCaudalInfiltracionPorAreaAlcantarilladoM3dia() != null)
                        ? proyectoTmp.getCcCaudalInfiltracionPorAreaAlcantarilladoM3dia()
                        : null);
                    proyectoDTO2.setCcCaudalInfiltracionPorExtensionRedLts((proyectoTmp.getCcCaudalInfiltracionPorExtensionRedLts() != null)
                        ? proyectoTmp.getCcCaudalInfiltracionPorExtensionRedLts()
                        : null);
                    proyectoDTO2.setCcCaudalInfiltracionPorExtensionRedM3dia((proyectoTmp.getCcCaudalInfiltracionPorExtensionRedM3dia() != null)
                        ? proyectoTmp.getCcCaudalInfiltracionPorExtensionRedM3dia()
                        : null);
                    proyectoDTO2.setCcCaudalInstitucionalLts((proyectoTmp.getCcCaudalInstitucionalLts() != null)
                        ? proyectoTmp.getCcCaudalInstitucionalLts() : null);
                    proyectoDTO2.setCcCaudalInstitucionalM3dia((proyectoTmp.getCcCaudalInstitucionalM3dia() != null)
                        ? proyectoTmp.getCcCaudalInstitucionalM3dia() : null);
                    proyectoDTO2.setCcCaudalMedioIndustrialLts((proyectoTmp.getCcCaudalMedioIndustrialLts() != null)
                        ? proyectoTmp.getCcCaudalMedioIndustrialLts() : null);
                    proyectoDTO2.setCcCaudalMedioIndustrialM3dia((proyectoTmp.getCcCaudalMedioIndustrialM3dia() != null)
                        ? proyectoTmp.getCcCaudalMedioIndustrialM3dia() : null);
                    proyectoDTO2.setCcCaudalPorConexionErradaLts((proyectoTmp.getCcCaudalPorConexionErradaLts() != null)
                        ? proyectoTmp.getCcCaudalPorConexionErradaLts() : null);
                    proyectoDTO2.setCcCaudalPorConexionErradaM3dia((proyectoTmp.getCcCaudalPorConexionErradaM3dia() != null)
                        ? proyectoTmp.getCcCaudalPorConexionErradaM3dia() : null);
                    proyectoDTO2.setCcLongitudAlcantarillado((proyectoTmp.getCcLongitudAlcantarillado() != null)
                        ? proyectoTmp.getCcLongitudAlcantarillado() : null);
                    proyectoDTO2.setCcMetodoCalculoCaudalInfiltracion((proyectoTmp.getCcMetodoCalculoCaudalInfiltracion() != null)
                        ? proyectoTmp.getCcMetodoCalculoCaudalInfiltracion() : null);
                    proyectoDTO2.setCcTasaInfiltracion((proyectoTmp.getCcTasaInfiltracion() != null)
                        ? proyectoTmp.getCcTasaInfiltracion() : null);
                    proyectoDTO2.setCcTieneRegistrosMedicionCaudalesOrigenIndustrial((proyectoTmp.getCcTieneRegistrosMedicionCaudalesOrigenIndustrial() != null)
                        ? proyectoTmp.getCcTieneRegistrosMedicionCaudalesOrigenIndustrial()
                        : null);
    				/*
    				 * proyectoDTO2.setCiudadId((proyectoTmp.getCiudadId() != null) ?
    				 * proyectoTmp.getCiudadId() : null);
    				 */
                    proyectoDTO2.setCmdCaudalMaximoDiarioLts((proyectoTmp.getCmdCaudalMaximoDiarioLts() != null)
                        ? proyectoTmp.getCmdCaudalMaximoDiarioLts() : null);
                    proyectoDTO2.setCmdCaudalMaximoDiarioM3dia((proyectoTmp.getCmdCaudalMaximoDiarioM3dia() != null)
                        ? proyectoTmp.getCmdCaudalMaximoDiarioM3dia() : null);
                    proyectoDTO2.setCmdCaudalMaximoDiarioM3s((proyectoTmp.getCmdCaudalMaximoDiarioM3s() != null)
                        ? proyectoTmp.getCmdCaudalMaximoDiarioM3s() : null);
                    proyectoDTO2.setCmdCaudalMedioDiarioLts((proyectoTmp.getCmdCaudalMedioDiarioLts() != null)
                        ? proyectoTmp.getCmdCaudalMedioDiarioLts() : null);
                    proyectoDTO2.setCmdCaudalMedioDiarioM3dia((proyectoTmp.getCmdCaudalMedioDiarioM3dia() != null)
                        ? proyectoTmp.getCmdCaudalMedioDiarioM3dia() : null);
                    proyectoDTO2.setCmdCaudalMedioDiarioM3s((proyectoTmp.getCmdCaudalMedioDiarioM3s() != null)
                        ? proyectoTmp.getCmdCaudalMedioDiarioM3s() : null);
                    proyectoDTO2.setCmdCaudalMinimoDiarioLts((proyectoTmp.getCmdCaudalMinimoDiarioLts() != null)
                        ? proyectoTmp.getCmdCaudalMinimoDiarioLts() : null);
                    proyectoDTO2.setCmdCaudalMinimoDiarioM3dia((proyectoTmp.getCmdCaudalMinimoDiarioM3dia() != null)
                        ? proyectoTmp.getCmdCaudalMinimoDiarioM3dia() : null);
                    proyectoDTO2.setCmdCaudalMinimoDiarioM3s((proyectoTmp.getCmdCaudalMinimoDiarioM3s() != null)
                        ? proyectoTmp.getCmdCaudalMinimoDiarioM3s() : null);
                    proyectoDTO2.setCmdCoeficienteHorarioMenorConsumo((proyectoTmp.getCmdCoeficienteHorarioMenorConsumo() != null)
                        ? proyectoTmp.getCmdCoeficienteHorarioMenorConsumo() : null);
                    proyectoDTO2.setCmdCoeficienteMayoracionVrh((proyectoTmp.getCmdCoeficienteMayoracionVrh() != null)
                        ? proyectoTmp.getCmdCoeficienteMayoracionVrh() : null);
    				/*
    				 * proyectoDTO2.setCodigo((proyectoTmp.getCodigo() != null) ?
    				 * proyectoTmp.getCodigo() : null);
    				 * proyectoDTO2.setCompania((proyectoTmp.getCompania() != null) ?
    				 * proyectoTmp.getCompania() : null);
    				 */
                    proyectoDTO2.setDeAnioCensoMasAntiguo((proyectoTmp.getDeAnioCensoMasAntiguo() != null)
                        ? proyectoTmp.getDeAnioCensoMasAntiguo() : null);
                    proyectoDTO2.setDeAnioCensoMasReciente((proyectoTmp.getDeAnioCensoMasReciente() != null)
                        ? proyectoTmp.getDeAnioCensoMasReciente() : null);
                    proyectoDTO2.setDeAnioProyecto((proyectoTmp.getDeAnioProyecto() != null)
                        ? proyectoTmp.getDeAnioProyecto() : null);
                    proyectoDTO2.setDeCaudalMaximoDiarioLts((proyectoTmp.getDeCaudalMaximoDiarioLts() != null)
                        ? proyectoTmp.getDeCaudalMaximoDiarioLts() : null);
                    proyectoDTO2.setDeCaudalMaximoDiarioM3d((proyectoTmp.getDeCaudalMaximoDiarioM3d() != null)
                        ? proyectoTmp.getDeCaudalMaximoDiarioM3d() : null);
                    proyectoDTO2.setDeCaudalMaximoDiarioM3s((proyectoTmp.getDeCaudalMaximoDiarioM3s() != null)
                        ? proyectoTmp.getDeCaudalMaximoDiarioM3s() : null);
                    proyectoDTO2.setDeCaudalMedioDiarioLts((proyectoTmp.getDeCaudalMedioDiarioLts() != null)
                        ? proyectoTmp.getDeCaudalMedioDiarioLts() : null);
                    proyectoDTO2.setDeCaudalMedioDiarioM3d((proyectoTmp.getDeCaudalMedioDiarioM3d() != null)
                        ? proyectoTmp.getDeCaudalMedioDiarioM3d() : null);
                    proyectoDTO2.setDeCaudalMedioDiarioM3s((proyectoTmp.getDeCaudalMedioDiarioM3s() != null)
                        ? proyectoTmp.getDeCaudalMedioDiarioM3s() : null);
                    proyectoDTO2.setDeCaudalMinimoDiarioLts((proyectoTmp.getDeCaudalMinimoDiarioLts() != null)
                        ? proyectoTmp.getDeCaudalMinimoDiarioLts() : null);
                    proyectoDTO2.setDeCaudalMinimoDiarioM3d((proyectoTmp.getDeCaudalMinimoDiarioM3d() != null)
                        ? proyectoTmp.getDeCaudalMinimoDiarioM3d() : null);
                    proyectoDTO2.setDeCaudalMinimoDiarioM3s((proyectoTmp.getDeCaudalMinimoDiarioM3s() != null)
                        ? proyectoTmp.getDeCaudalMinimoDiarioM3s() : null);
                    proyectoDTO2.setDeCoeficienteRetorno((proyectoTmp.getDeCoeficienteRetorno() != null)
                        ? proyectoTmp.getDeCoeficienteRetorno() : null);
                    proyectoDTO2.setDeContribuccionAguaResidualOcuPermanentes((proyectoTmp.getDeContribuccionAguaResidualOcuPermanentes() != null)
                        ? proyectoTmp.getDeContribuccionAguaResidualOcuPermanentes()
                        : null);
                    proyectoDTO2.setDeContribuccionAguaResidualOcuTemporales((proyectoTmp.getDeContribuccionAguaResidualOcuTemporales() != null)
                        ? proyectoTmp.getDeContribuccionAguaResidualOcuTemporales()
                        : null);
                    proyectoDTO2.setDeDotacionNetaAguaPotable((proyectoTmp.getDeDotacionNetaAguaPotable() != null)
                        ? proyectoTmp.getDeDotacionNetaAguaPotable() : null);
                    proyectoDTO2.setDeFechaProyecto(proyectoTmp.getDeFechaProyecto());
                    proyectoDTO2.setDeNumeroOcupantesPermanentes((proyectoTmp.getDeNumeroOcupantesPermanentes() != null)
                        ? proyectoTmp.getDeNumeroOcupantesPermanentes() : null);
                    proyectoDTO2.setDeNumeroOcupantesTemporales((proyectoTmp.getDeNumeroOcupantesTemporales() != null)
                        ? proyectoTmp.getDeNumeroOcupantesTemporales() : null);
                    proyectoDTO2.setDePeriodoDisenoAnios((proyectoTmp.getDePeriodoDisenoAnios() != null)
                        ? proyectoTmp.getDePeriodoDisenoAnios() : null);
                    proyectoDTO2.setDePoblacionCensoMasAntiguo((proyectoTmp.getDePoblacionCensoMasAntiguo() != null)
                        ? proyectoTmp.getDePoblacionCensoMasAntiguo() : null);
                    proyectoDTO2.setDePoblacionCensoMasReciente((proyectoTmp.getDePoblacionCensoMasReciente() != null)
                        ? proyectoTmp.getDePoblacionCensoMasReciente() : null);
                    proyectoDTO2.setDeTemperaturaMediaLocalidad((proyectoTmp.getDeTemperaturaMediaLocalidad() != null)
                        ? proyectoTmp.getDeTemperaturaMediaLocalidad() : null);
                    proyectoDTO2.setDeTieneDatosCaudalesDiseno((proyectoTmp.getDeTieneDatosCaudalesDiseno() != null)
                        ? proyectoTmp.getDeTieneDatosCaudalesDiseno() : null);
                    proyectoDTO2.setDeTipoProyecto((proyectoTmp.getDeTipoProyecto() != null)
                        ? proyectoTmp.getDeTipoProyecto() : null);
    				/*
    				 * proyectoDTO2.setDescripcion((proyectoTmp.getDescripcion() != null) ?
    				 * proyectoTmp.getDescripcion() : null);
    				 */
    				/*
    				 * proyectoDTO2.setEstado((proyectoTmp.getEstado() != null) ?
    				 * proyectoTmp.getEstado() : null);
    				 */
                    proyectoDTO2.setFechaCreacion(proyectoTmp.getFechaCreacion());
                    proyectoDTO2.setFechaModificacion(proyectoTmp.getFechaModificacion());
    				/*
    				 * proyectoDTO2.setInfoAdicional((proyectoTmp.getInfoAdicional() != null) ?
    				 * proyectoTmp.getInfoAdicional() : null);
    				 * proyectoDTO2.setInfoAdicional2((proyectoTmp.getInfoAdicional2() != null) ?
    				 * proyectoTmp.getInfoAdicional2() : null);
    				 * proyectoDTO2.setNombre((proyectoTmp.getNombre() != null) ?
    				 * proyectoTmp.getNombre() : null);
    				 * proyectoDTO2.setPoblacion((proyectoTmp.getPoblacion() != null) ?
    				 * proyectoTmp.getPoblacion() : null);
    				 */
                    proyectoDTO2.setPpAnioCensoAdicional1((proyectoTmp.getPpAnioCensoAdicional1() != null)
                        ? proyectoTmp.getPpAnioCensoAdicional1() : null);
                    proyectoDTO2.setPpAnioCensoAdicional10((proyectoTmp.getPpAnioCensoAdicional10() != null)
                        ? proyectoTmp.getPpAnioCensoAdicional10() : null);
                    proyectoDTO2.setPpAnioCensoAdicional2((proyectoTmp.getPpAnioCensoAdicional2() != null)
                        ? proyectoTmp.getPpAnioCensoAdicional2() : null);
                    proyectoDTO2.setPpAnioCensoAdicional3((proyectoTmp.getPpAnioCensoAdicional3() != null)
                        ? proyectoTmp.getPpAnioCensoAdicional3() : null);
                    proyectoDTO2.setPpAnioCensoAdicional4((proyectoTmp.getPpAnioCensoAdicional4() != null)
                        ? proyectoTmp.getPpAnioCensoAdicional4() : null);
                    proyectoDTO2.setPpAnioCensoAdicional5((proyectoTmp.getPpAnioCensoAdicional5() != null)
                        ? proyectoTmp.getPpAnioCensoAdicional5() : null);
                    proyectoDTO2.setPpAnioCensoAdicional6((proyectoTmp.getPpAnioCensoAdicional6() != null)
                        ? proyectoTmp.getPpAnioCensoAdicional6() : null);
                    proyectoDTO2.setPpAnioCensoAdicional7((proyectoTmp.getPpAnioCensoAdicional7() != null)
                        ? proyectoTmp.getPpAnioCensoAdicional7() : null);
                    proyectoDTO2.setPpAnioCensoAdicional8((proyectoTmp.getPpAnioCensoAdicional8() != null)
                        ? proyectoTmp.getPpAnioCensoAdicional8() : null);
                    proyectoDTO2.setPpAnioCensoAdicional9((proyectoTmp.getPpAnioCensoAdicional9() != null)
                        ? proyectoTmp.getPpAnioCensoAdicional9() : null);
                    proyectoDTO2.setPpPoblacionCensoAdicional1((proyectoTmp.getPpPoblacionCensoAdicional1() != null)
                        ? proyectoTmp.getPpPoblacionCensoAdicional1() : null);
                    proyectoDTO2.setPpPoblacionCensoAdicional10((proyectoTmp.getPpPoblacionCensoAdicional10() != null)
                        ? proyectoTmp.getPpPoblacionCensoAdicional10() : null);
                    proyectoDTO2.setPpPoblacionCensoAdicional2((proyectoTmp.getPpPoblacionCensoAdicional2() != null)
                        ? proyectoTmp.getPpPoblacionCensoAdicional2() : null);
                    proyectoDTO2.setPpPoblacionCensoAdicional3((proyectoTmp.getPpPoblacionCensoAdicional3() != null)
                        ? proyectoTmp.getPpPoblacionCensoAdicional3() : null);
                    proyectoDTO2.setPpPoblacionCensoAdicional4((proyectoTmp.getPpPoblacionCensoAdicional4() != null)
                        ? proyectoTmp.getPpPoblacionCensoAdicional4() : null);
                    proyectoDTO2.setPpPoblacionCensoAdicional5((proyectoTmp.getPpPoblacionCensoAdicional5() != null)
                        ? proyectoTmp.getPpPoblacionCensoAdicional5() : null);
                    proyectoDTO2.setPpPoblacionCensoAdicional6((proyectoTmp.getPpPoblacionCensoAdicional6() != null)
                        ? proyectoTmp.getPpPoblacionCensoAdicional6() : null);
                    proyectoDTO2.setPpPoblacionCensoAdicional7((proyectoTmp.getPpPoblacionCensoAdicional7() != null)
                        ? proyectoTmp.getPpPoblacionCensoAdicional7() : null);
                    proyectoDTO2.setPpPoblacionCensoAdicional8((proyectoTmp.getPpPoblacionCensoAdicional8() != null)
                        ? proyectoTmp.getPpPoblacionCensoAdicional8() : null);
                    proyectoDTO2.setPpPoblacionCensoAdicional9((proyectoTmp.getPpPoblacionCensoAdicional9() != null)
                        ? proyectoTmp.getPpPoblacionCensoAdicional9() : null);
                    proyectoDTO2.setPpPoblacionProyectadaFuturaMetodoAritmetico((proyectoTmp.getPpPoblacionProyectadaFuturaMetodoAritmetico() != null)
                        ? proyectoTmp.getPpPoblacionProyectadaFuturaMetodoAritmetico()
                        : null);
                    proyectoDTO2.setPpPoblacionProyectadaFuturaMetodoGeometrico((proyectoTmp.getPpPoblacionProyectadaFuturaMetodoGeometrico() != null)
                        ? proyectoTmp.getPpPoblacionProyectadaFuturaMetodoGeometrico()
                        : null);
                    proyectoDTO2.setPpPoblacionProyectadaFuturaMetodoLogaritmico((proyectoTmp.getPpPoblacionProyectadaFuturaMetodoLogaritmico() != null)
                        ? proyectoTmp.getPpPoblacionProyectadaFuturaMetodoLogaritmico()
                        : null);
                    proyectoDTO2.setPpPoblacionProyectadaFuturaPf((proyectoTmp.getPpPoblacionProyectadaFuturaPf() != null)
                        ? proyectoTmp.getPpPoblacionProyectadaFuturaPf() : null);
                    proyectoDTO2.setPpRegistrarCuartoCenso((proyectoTmp.getPpRegistrarCuartoCenso() != null)
                        ? proyectoTmp.getPpRegistrarCuartoCenso() : null);
                    proyectoDTO2.setPpRegistrarNovenoCenso((proyectoTmp.getPpRegistrarNovenoCenso() != null)
                        ? proyectoTmp.getPpRegistrarNovenoCenso() : null);
                    proyectoDTO2.setPpRegistrarOctavoCenso((proyectoTmp.getPpRegistrarOctavoCenso() != null)
                        ? proyectoTmp.getPpRegistrarOctavoCenso() : null);
                    proyectoDTO2.setPpRegistrarQuintoCenso((proyectoTmp.getPpRegistrarQuintoCenso() != null)
                        ? proyectoTmp.getPpRegistrarQuintoCenso() : null);
                    proyectoDTO2.setPpRegistrarSegundoCenso((proyectoTmp.getPpRegistrarSegundoCenso() != null)
                        ? proyectoTmp.getPpRegistrarSegundoCenso() : null);
                    proyectoDTO2.setPpRegistrarSeptimoCenso((proyectoTmp.getPpRegistrarSeptimoCenso() != null)
                        ? proyectoTmp.getPpRegistrarSeptimoCenso() : null);
                    proyectoDTO2.setPpRegistrarSextoCenso((proyectoTmp.getPpRegistrarSextoCenso() != null)
                        ? proyectoTmp.getPpRegistrarSextoCenso() : null);
                    proyectoDTO2.setPpRegistrarTdecimoCenso10((proyectoTmp.getPpRegistrarTdecimoCenso10() != null)
                        ? proyectoTmp.getPpRegistrarTdecimoCenso10() : null);
                    proyectoDTO2.setPpRegistrarTercerCenso((proyectoTmp.getPpRegistrarTercerCenso() != null)
                        ? proyectoTmp.getPpRegistrarTercerCenso() : null);
                    proyectoDTO2.setPpTasaCrecimientoPoblacionalK((proyectoTmp.getPpTasaCrecimientoPoblacionalK() != null)
                        ? proyectoTmp.getPpTasaCrecimientoPoblacionalK() : null);
                    proyectoDTO2.setPpTasaCrecimientoPoblacionalK1((proyectoTmp.getPpTasaCrecimientoPoblacionalK1() != null)
                        ? proyectoTmp.getPpTasaCrecimientoPoblacionalK1() : null);
                    proyectoDTO2.setPpTasaCrecimientoPoblacionalK2((proyectoTmp.getPpTasaCrecimientoPoblacionalK2() != null)
                        ? proyectoTmp.getPpTasaCrecimientoPoblacionalK2() : null);
                    proyectoDTO2.setPpTasaCrecimientoPoblacionalK3((proyectoTmp.getPpTasaCrecimientoPoblacionalK3() != null)
                        ? proyectoTmp.getPpTasaCrecimientoPoblacionalK3() : null);
                    proyectoDTO2.setPpTasaCrecimientoPoblacionalR((proyectoTmp.getPpTasaCrecimientoPoblacionalR() != null)
                        ? proyectoTmp.getPpTasaCrecimientoPoblacionalR() : null);
                    proyectoDTO2.setPpTipoMetodoCalculoPoblacionFutura((proyectoTmp.getPpTipoMetodoCalculoPoblacionFutura() != null)
                        ? proyectoTmp.getPpTipoMetodoCalculoPoblacionFutura() : null);
                    proyectoDTO2.setAnioFiscal((proyectoTmp.getAnioFiscal() != null)
                            ? proyectoTmp.getAnioFiscal() : null);
                    proyectoDTO2.setSecuencia((proyectoTmp.getSecuencia() != null)
                            ? proyectoTmp.getSecuencia() : null);
                    proyectoDTO2.setCensoAdicionales((proyectoTmp.getCensoAdicionales() != null)
                            ? proyectoTmp.getCensoAdicionales() : null);
    				/*
    				 * proyectoDTO2.setUsuarioCreacion((proyectoTmp.getUsuarioCreacion() != null) ?
    				 * proyectoTmp.getUsuarioCreacion() : null);
    				 * proyectoDTO2.setUsuarioModificacion((proyectoTmp.getUsuarioModificacion() !=
    				 * null) ? proyectoTmp.getUsuarioModificacion() : null);
    				 */
                if (proyectoTmp.getCiudad() != null) {
                    proyectoDTO2.setCiudadId(proyectoTmp.getCiudad()
                                                               .getCiudadId());
                } else {
                    proyectoDTO2.setCiudadId(null);
                }

                proyectoDTO.add(proyectoDTO2);
            }

            return proyectoDTO;
        } catch (Exception e) {
            throw e;
        }
    }
}
