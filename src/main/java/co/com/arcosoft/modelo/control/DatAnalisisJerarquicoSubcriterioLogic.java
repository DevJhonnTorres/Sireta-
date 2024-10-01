package co.com.arcosoft.modelo.control;

import co.com.arcosoft.dataaccess.dao.*;
import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.DatAnalisisJerarquicoSubcriterioDTO;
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
@Service("DatAnalisisJerarquicoSubcriterioLogic")
public class DatAnalisisJerarquicoSubcriterioLogic
    implements IDatAnalisisJerarquicoSubcriterioLogic {
    private static final Logger log = LoggerFactory.getLogger(DatAnalisisJerarquicoSubcriterioLogic.class);

    /**
     * DAO injected by Spring that manages DatAnalisisJerarquicoSubcriterio entities
     *
     */
    @Autowired
    private IDatAnalisisJerarquicoSubcriterioDAO datAnalisisJerarquicoSubcriterioDAO;

    /**
    * Logic injected by Spring that manages AlternativaSta entities
    *
    */
    @Autowired
    IAlternativaStaLogic logicAlternativaSta1;

    /**
    * Logic injected by Spring that manages CriterioSeleccion entities
    *
    */
    @Autowired
    ICriterioSeleccionLogic logicCriterioSeleccion2;

    /**
    * Logic injected by Spring that manages Proyecto entities
    *
    */
    @Autowired
    IProyectoLogic logicProyecto3;

    /**
    * Logic injected by Spring that manages SubCriterioSeleccion entities
    *
    */
    @Autowired
    ISubCriterioSeleccionLogic logicSubCriterioSeleccion4;

    @Transactional(readOnly = true)
    public List<DatAnalisisJerarquicoSubcriterio> getDatAnalisisJerarquicoSubcriterio()
        throws Exception {
        log.debug("finding all DatAnalisisJerarquicoSubcriterio instances");

        List<DatAnalisisJerarquicoSubcriterio> list = new ArrayList<DatAnalisisJerarquicoSubcriterio>();

        try {
            list = datAnalisisJerarquicoSubcriterioDAO.findAll();
        } catch (Exception e) {
            log.error("finding all DatAnalisisJerarquicoSubcriterio failed", e);
            throw new ZMessManager().new GettingException(ZMessManager.ALL +
                "DatAnalisisJerarquicoSubcriterio");
        } finally {
        }

        return list;
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void saveDatAnalisisJerarquicoSubcriterio(
        DatAnalisisJerarquicoSubcriterio entity) throws Exception {
        log.debug("saving DatAnalisisJerarquicoSubcriterio instance");

        try {
            if (entity.getAlternativaSta() == null) {
                throw new ZMessManager().new ForeignException("alternativaSta");
            }

            if (entity.getCriterioSeleccion() == null) {
                throw new ZMessManager().new ForeignException(
                    "criterioSeleccion");
            }

            if (entity.getProyecto() == null) {
                throw new ZMessManager().new ForeignException("proyecto");
            }

            if (entity.getSubCriterioSeleccion() == null) {
                throw new ZMessManager().new ForeignException(
                    "subCriterioSeleccion");
            }

            if ((entity.getEstado() != null) &&
                    (Utilities.checkWordAndCheckWithlength(entity.getEstado(), 1) == false)) {
                throw new ZMessManager().new NotValidFormatException("estado");
            }

            if ((entity.getMatrizNormalizada1() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada1(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada1");
            }

            if ((entity.getMatrizNormalizada10() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada10(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada10");
            }

            if ((entity.getMatrizNormalizada11() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada11(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada11");
            }

            if ((entity.getMatrizNormalizada12() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada12(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada12");
            }

            if ((entity.getMatrizNormalizada13() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada13(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada13");
            }

            if ((entity.getMatrizNormalizada14() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada14(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada14");
            }

            if ((entity.getMatrizNormalizada15() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada15(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada15");
            }

            if ((entity.getMatrizNormalizada16() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada16(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada16");
            }

            if ((entity.getMatrizNormalizada17() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada17(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada17");
            }

            if ((entity.getMatrizNormalizada18() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada18(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada18");
            }

            if ((entity.getMatrizNormalizada19() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada19(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada19");
            }

            if ((entity.getMatrizNormalizada2() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada2(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada2");
            }

            if ((entity.getMatrizNormalizada20() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada20(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada20");
            }

            if ((entity.getMatrizNormalizada3() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada3(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada3");
            }

            if ((entity.getMatrizNormalizada4() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada4(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada4");
            }

            if ((entity.getMatrizNormalizada5() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada5(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada5");
            }

            if ((entity.getMatrizNormalizada6() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada6(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada6");
            }

            if ((entity.getMatrizNormalizada7() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada7(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada7");
            }

            if ((entity.getMatrizNormalizada8() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada8(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada8");
            }

            if ((entity.getMatrizNormalizada9() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada9(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada9");
            }

            if ((entity.getRelacionConsistencia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getRelacionConsistencia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "relacionConsistencia");
            }

            if ((entity.getTipoValor() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getTipoValor(), 20) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tipoValor");
            }

            if ((entity.getVariable1() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable1(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable1");
            }

            if ((entity.getVariable10() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable10(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable10");
            }

            if ((entity.getVariable11() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable11(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable11");
            }

            if ((entity.getVariable12() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable12(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable12");
            }

            if ((entity.getVariable13() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable13(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable13");
            }

            if ((entity.getVariable14() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable14(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable14");
            }

            if ((entity.getVariable15() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable15(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable15");
            }

            if ((entity.getVariable16() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable16(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable16");
            }

            if ((entity.getVariable17() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable17(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable17");
            }

            if ((entity.getVariable18() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable18(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable18");
            }

            if ((entity.getVariable19() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable19(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable19");
            }

            if ((entity.getVariable2() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable2(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable2");
            }

            if ((entity.getVariable20() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable20(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable20");
            }

            if ((entity.getVariable3() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable3(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable3");
            }

            if ((entity.getVariable4() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable4(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable4");
            }

            if ((entity.getVariable5() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable5(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable5");
            }

            if ((entity.getVariable6() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable6(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable6");
            }

            if ((entity.getVariable7() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable7(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable7");
            }

            if ((entity.getVariable8() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable8(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable8");
            }

            if ((entity.getVariable9() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable9(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable9");
            }

            if ((entity.getVectorPromedio() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVectorPromedio(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "vectorPromedio");
            }

            if (entity.getAlternativaSta().getAlternativaStaId() == null) {
                throw new ZMessManager().new EmptyFieldException(
                    "alternativaStaId_AlternativaSta");
            }

            if (entity.getCriterioSeleccion().getCriterioSeleccionId() == null) {
                throw new ZMessManager().new EmptyFieldException(
                    "criterioSeleccionId_CriterioSeleccion");
            }

            if (entity.getProyecto().getProyectoId() == null) {
                throw new ZMessManager().new EmptyFieldException(
                    "proyectoId_Proyecto");
            }

            if (entity.getSubCriterioSeleccion().getSubCriterioSeleccionId() == null) {
                throw new ZMessManager().new EmptyFieldException(
                    "subCriterioSeleccionId_SubCriterioSeleccion");
            }

         
            datAnalisisJerarquicoSubcriterioDAO.save(entity);

            log.debug("save DatAnalisisJerarquicoSubcriterio successful");
        } catch (Exception e) {
            log.error("save DatAnalisisJerarquicoSubcriterio failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void deleteDatAnalisisJerarquicoSubcriterio(
        DatAnalisisJerarquicoSubcriterio entity) throws Exception {
        log.debug("deleting DatAnalisisJerarquicoSubcriterio instance");

        if (entity == null) {
            throw new ZMessManager().new NullEntityExcepcion(
                "DatAnalisisJerarquicoSubcriterio");
        }

        if (entity.getDatAnalisisJerarquicoSubcriterioId() == null) {
            throw new ZMessManager().new EmptyFieldException(
                "datAnalisisJerarquicoSubcriterioId");
        }

        try {
            datAnalisisJerarquicoSubcriterioDAO.delete(entity);

            log.debug("delete DatAnalisisJerarquicoSubcriterio successful");
        } catch (Exception e) {
            log.error("delete DatAnalisisJerarquicoSubcriterio failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void updateDatAnalisisJerarquicoSubcriterio(
        DatAnalisisJerarquicoSubcriterio entity) throws Exception {
        log.debug("updating DatAnalisisJerarquicoSubcriterio instance");

        try {
            if (entity == null) {
                throw new ZMessManager().new NullEntityExcepcion(
                    "DatAnalisisJerarquicoSubcriterio");
            }

            if (entity.getAlternativaSta() == null) {
                throw new ZMessManager().new ForeignException("alternativaSta");
            }

            if (entity.getCriterioSeleccion() == null) {
                throw new ZMessManager().new ForeignException(
                    "criterioSeleccion");
            }

            if (entity.getProyecto() == null) {
                throw new ZMessManager().new ForeignException("proyecto");
            }

            if (entity.getSubCriterioSeleccion() == null) {
                throw new ZMessManager().new ForeignException(
                    "subCriterioSeleccion");
            }

            if ((entity.getEstado() != null) &&
                    (Utilities.checkWordAndCheckWithlength(entity.getEstado(), 1) == false)) {
                throw new ZMessManager().new NotValidFormatException("estado");
            }

            if ((entity.getMatrizNormalizada1() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada1(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada1");
            }

            if ((entity.getMatrizNormalizada10() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada10(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada10");
            }

            if ((entity.getMatrizNormalizada11() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada11(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada11");
            }

            if ((entity.getMatrizNormalizada12() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada12(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada12");
            }

            if ((entity.getMatrizNormalizada13() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada13(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada13");
            }

            if ((entity.getMatrizNormalizada14() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada14(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada14");
            }

            if ((entity.getMatrizNormalizada15() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada15(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada15");
            }

            if ((entity.getMatrizNormalizada16() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada16(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada16");
            }

            if ((entity.getMatrizNormalizada17() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada17(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada17");
            }

            if ((entity.getMatrizNormalizada18() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada18(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada18");
            }

            if ((entity.getMatrizNormalizada19() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada19(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada19");
            }

            if ((entity.getMatrizNormalizada2() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada2(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada2");
            }

            if ((entity.getMatrizNormalizada20() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada20(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada20");
            }

            if ((entity.getMatrizNormalizada3() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada3(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada3");
            }

            if ((entity.getMatrizNormalizada4() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada4(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada4");
            }

            if ((entity.getMatrizNormalizada5() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada5(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada5");
            }

            if ((entity.getMatrizNormalizada6() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada6(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada6");
            }

            if ((entity.getMatrizNormalizada7() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada7(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada7");
            }

            if ((entity.getMatrizNormalizada8() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada8(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada8");
            }

            if ((entity.getMatrizNormalizada9() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getMatrizNormalizada9(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "matrizNormalizada9");
            }

            if ((entity.getRelacionConsistencia() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getRelacionConsistencia(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "relacionConsistencia");
            }

            if ((entity.getTipoValor() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getTipoValor(), 20) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tipoValor");
            }

            if ((entity.getVariable1() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable1(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable1");
            }

            if ((entity.getVariable10() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable10(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable10");
            }

            if ((entity.getVariable11() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable11(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable11");
            }

            if ((entity.getVariable12() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable12(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable12");
            }

            if ((entity.getVariable13() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable13(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable13");
            }

            if ((entity.getVariable14() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable14(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable14");
            }

            if ((entity.getVariable15() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable15(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable15");
            }

            if ((entity.getVariable16() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable16(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable16");
            }

            if ((entity.getVariable17() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable17(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable17");
            }

            if ((entity.getVariable18() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable18(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable18");
            }

            if ((entity.getVariable19() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable19(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable19");
            }

            if ((entity.getVariable2() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable2(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable2");
            }

            if ((entity.getVariable20() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable20(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable20");
            }

            if ((entity.getVariable3() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable3(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable3");
            }

            if ((entity.getVariable4() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable4(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable4");
            }

            if ((entity.getVariable5() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable5(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable5");
            }

            if ((entity.getVariable6() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable6(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable6");
            }

            if ((entity.getVariable7() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable7(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable7");
            }

            if ((entity.getVariable8() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable8(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable8");
            }

            if ((entity.getVariable9() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable9(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable9");
            }

            if ((entity.getVectorPromedio() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVectorPromedio(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "vectorPromedio");
            }

            if (entity.getAlternativaSta().getAlternativaStaId() == null) {
                throw new ZMessManager().new EmptyFieldException(
                    "alternativaStaId_AlternativaSta");
            }

            if (entity.getCriterioSeleccion().getCriterioSeleccionId() == null) {
                throw new ZMessManager().new EmptyFieldException(
                    "criterioSeleccionId_CriterioSeleccion");
            }

            if (entity.getProyecto().getProyectoId() == null) {
                throw new ZMessManager().new EmptyFieldException(
                    "proyectoId_Proyecto");
            }

            if (entity.getSubCriterioSeleccion().getSubCriterioSeleccionId() == null) {
                throw new ZMessManager().new EmptyFieldException(
                    "subCriterioSeleccionId_SubCriterioSeleccion");
            }

            datAnalisisJerarquicoSubcriterioDAO.update(entity);

            log.debug("update DatAnalisisJerarquicoSubcriterio successful");
        } catch (Exception e) {
            log.error("update DatAnalisisJerarquicoSubcriterio failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = true)
    public List<DatAnalisisJerarquicoSubcriterioDTO> getDataDatAnalisisJerarquicoSubcriterio()
        throws Exception {
        try {
            List<DatAnalisisJerarquicoSubcriterio> datAnalisisJerarquicoSubcriterio =
                datAnalisisJerarquicoSubcriterioDAO.findAll();

            List<DatAnalisisJerarquicoSubcriterioDTO> datAnalisisJerarquicoSubcriterioDTO =
                new ArrayList<DatAnalisisJerarquicoSubcriterioDTO>();

            for (DatAnalisisJerarquicoSubcriterio datAnalisisJerarquicoSubcriterioTmp : datAnalisisJerarquicoSubcriterio) {
                DatAnalisisJerarquicoSubcriterioDTO datAnalisisJerarquicoSubcriterioDTO2 =
                    new DatAnalisisJerarquicoSubcriterioDTO();

                datAnalisisJerarquicoSubcriterioDTO2.setDatAnalisisJerarquicoSubcriterioId(datAnalisisJerarquicoSubcriterioTmp.getDatAnalisisJerarquicoSubcriterioId());
                datAnalisisJerarquicoSubcriterioDTO2.setCompania((datAnalisisJerarquicoSubcriterioTmp.getCompania() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getCompania() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setEstado((datAnalisisJerarquicoSubcriterioTmp.getEstado() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getEstado() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setFechaCreacion(datAnalisisJerarquicoSubcriterioTmp.getFechaCreacion());
                datAnalisisJerarquicoSubcriterioDTO2.setFechaModificacion(datAnalisisJerarquicoSubcriterioTmp.getFechaModificacion());
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada1((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada1() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada1()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada10((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada10() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada10()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada11((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada11() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada11()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada12((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada12() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada12()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada13((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada13() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada13()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada14((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada14() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada14()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada15((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada15() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada15()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada16((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada16() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada16()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada17((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada17() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada17()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada18((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada18() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada18()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada19((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada19() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada19()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada2((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada2() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada2()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada20((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada20() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada20()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada3((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada3() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada3()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada4((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada4() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada4()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada5((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada5() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada5()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada6((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada6() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada6()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada7((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada7() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada7()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada8((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada8() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada8()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada9((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada9() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada9()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setRelacionConsistencia((datAnalisisJerarquicoSubcriterioTmp.getRelacionConsistencia() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getRelacionConsistencia()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setSecuencia((datAnalisisJerarquicoSubcriterioTmp.getSecuencia() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getSecuencia() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setTipoValor((datAnalisisJerarquicoSubcriterioTmp.getTipoValor() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getTipoValor() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setUsuarioDigitacion((datAnalisisJerarquicoSubcriterioTmp.getUsuarioDigitacion() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getUsuarioDigitacion()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa1((datAnalisisJerarquicoSubcriterioTmp.getVariable1() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable1() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa10((datAnalisisJerarquicoSubcriterioTmp.getVariable10() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable10() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa11((datAnalisisJerarquicoSubcriterioTmp.getVariable11() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable11() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa12((datAnalisisJerarquicoSubcriterioTmp.getVariable12() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable12() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa13((datAnalisisJerarquicoSubcriterioTmp.getVariable13() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable13() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa14((datAnalisisJerarquicoSubcriterioTmp.getVariable14() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable14() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa15((datAnalisisJerarquicoSubcriterioTmp.getVariable15() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable15() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa16((datAnalisisJerarquicoSubcriterioTmp.getVariable16() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable16() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa17((datAnalisisJerarquicoSubcriterioTmp.getVariable17() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable17() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa18((datAnalisisJerarquicoSubcriterioTmp.getVariable18() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable18() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa19((datAnalisisJerarquicoSubcriterioTmp.getVariable19() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable19() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa2((datAnalisisJerarquicoSubcriterioTmp.getVariable2() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable2() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa20((datAnalisisJerarquicoSubcriterioTmp.getVariable20() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable20() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa3((datAnalisisJerarquicoSubcriterioTmp.getVariable3() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable3() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa4((datAnalisisJerarquicoSubcriterioTmp.getVariable4() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable4() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa5((datAnalisisJerarquicoSubcriterioTmp.getVariable5() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable5() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa6((datAnalisisJerarquicoSubcriterioTmp.getVariable6() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable6() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa7((datAnalisisJerarquicoSubcriterioTmp.getVariable7() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable7() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa8((datAnalisisJerarquicoSubcriterioTmp.getVariable8() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable8() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa9((datAnalisisJerarquicoSubcriterioTmp.getVariable9() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable9() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setVectorPromedio((datAnalisisJerarquicoSubcriterioTmp.getVectorPromedio() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVectorPromedio()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativaStaId_AlternativaSta((datAnalisisJerarquicoSubcriterioTmp.getAlternativaSta()
                                                                                                                            .getAlternativaStaId() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getAlternativaSta()
                                                         .getAlternativaStaId()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setCriterioSeleccionId_CriterioSeleccion((datAnalisisJerarquicoSubcriterioTmp.getCriterioSeleccion()
                                                                                                                                  .getCriterioSeleccionId() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getCriterioSeleccion()
                                                         .getCriterioSeleccionId()
                    : null);

                if (datAnalisisJerarquicoSubcriterioTmp.getProyecto() != null) {
                    datAnalisisJerarquicoSubcriterioDTO2.setProyectoId_Proyecto(datAnalisisJerarquicoSubcriterioTmp.getProyecto()
                                                                                                                   .getProyectoId());
                } else {
                    datAnalisisJerarquicoSubcriterioDTO2.setProyectoId_Proyecto(null);
                }

                datAnalisisJerarquicoSubcriterioDTO2.setSubCriterioSeleccionId_SubCriterioSeleccion((datAnalisisJerarquicoSubcriterioTmp.getSubCriterioSeleccion()
                                                                                                                                        .getSubCriterioSeleccionId() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getSubCriterioSeleccion()
                                                         .getSubCriterioSeleccionId()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO.add(datAnalisisJerarquicoSubcriterioDTO2);
            }

            return datAnalisisJerarquicoSubcriterioDTO;
        } catch (Exception e) {
            throw e;
        }
    }

    @Transactional(readOnly = true)
    public DatAnalisisJerarquicoSubcriterio getDatAnalisisJerarquicoSubcriterio(
        Long datAnalisisJerarquicoSubcriterioId) throws Exception {
        log.debug("getting DatAnalisisJerarquicoSubcriterio instance");

        DatAnalisisJerarquicoSubcriterio entity = null;

        try {
            entity = datAnalisisJerarquicoSubcriterioDAO.findById(datAnalisisJerarquicoSubcriterioId);
        } catch (Exception e) {
            log.error("get DatAnalisisJerarquicoSubcriterio failed", e);
            throw new ZMessManager().new FindingException(
                "DatAnalisisJerarquicoSubcriterio");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public List<DatAnalisisJerarquicoSubcriterio> findPageDatAnalisisJerarquicoSubcriterio(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception {
        List<DatAnalisisJerarquicoSubcriterio> entity = null;

        try {
            entity = datAnalisisJerarquicoSubcriterioDAO.findPage(sortColumnName,
                    sortAscending, startRow, maxResults);
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "DatAnalisisJerarquicoSubcriterio Count");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public Long findTotalNumberDatAnalisisJerarquicoSubcriterio()
        throws Exception {
        Long entity = null;

        try {
            entity = datAnalisisJerarquicoSubcriterioDAO.count();
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "DatAnalisisJerarquicoSubcriterio Count");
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
    public List<DatAnalisisJerarquicoSubcriterio> findByCriteria(
        Object[] variables, Object[] variablesBetween,
        Object[] variablesBetweenDates) throws Exception {
        List<DatAnalisisJerarquicoSubcriterio> list = new ArrayList<DatAnalisisJerarquicoSubcriterio>();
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
            list = datAnalisisJerarquicoSubcriterioDAO.findByCriteria(where);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        } finally {
        }

        return list;
    }
    @Transactional(readOnly = true)
    public List<DatAnalisisJerarquicoSubcriterioDTO> getDataDatAnalisisJerarquicoSubcriterioByProyecto(Long proyectoId,
			Long criterioSeleccionid)
        throws Exception {
        try {
            List<DatAnalisisJerarquicoSubcriterio> datAnalisisJerarquicoSubcriterio =
                datAnalisisJerarquicoSubcriterioDAO.findByCriteria("proyecto.proyectoId="+ proyectoId + " and "+ "criterioSeleccion.criterioSeleccionId="+ criterioSeleccionid );

            List<DatAnalisisJerarquicoSubcriterioDTO> datAnalisisJerarquicoSubcriterioDTO =
                new ArrayList<DatAnalisisJerarquicoSubcriterioDTO>();

            for (DatAnalisisJerarquicoSubcriterio datAnalisisJerarquicoSubcriterioTmp : datAnalisisJerarquicoSubcriterio) {
                DatAnalisisJerarquicoSubcriterioDTO datAnalisisJerarquicoSubcriterioDTO2 =
                    new DatAnalisisJerarquicoSubcriterioDTO();

                datAnalisisJerarquicoSubcriterioDTO2.setDatAnalisisJerarquicoSubcriterioId(datAnalisisJerarquicoSubcriterioTmp.getDatAnalisisJerarquicoSubcriterioId());
                datAnalisisJerarquicoSubcriterioDTO2.setCompania((datAnalisisJerarquicoSubcriterioTmp.getCompania() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getCompania() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setEstado((datAnalisisJerarquicoSubcriterioTmp.getEstado() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getEstado() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setFechaCreacion(datAnalisisJerarquicoSubcriterioTmp.getFechaCreacion());
                datAnalisisJerarquicoSubcriterioDTO2.setFechaModificacion(datAnalisisJerarquicoSubcriterioTmp.getFechaModificacion());
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada1((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada1() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada1()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada10((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada10() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada10()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada11((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada11() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada11()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada12((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada12() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada12()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada13((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada13() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada13()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada14((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada14() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada14()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada15((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada15() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada15()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada16((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada16() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada16()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada17((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada17() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada17()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada18((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada18() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada18()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada19((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada19() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada19()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada2((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada2() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada2()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada20((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada20() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada20()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada3((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada3() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada3()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada4((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada4() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada4()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada5((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada5() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada5()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada6((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada6() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada6()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada7((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada7() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada7()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada8((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada8() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada8()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setMtzNormalizada9((datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada9() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getMatrizNormalizada9()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setRelacionConsistencia((datAnalisisJerarquicoSubcriterioTmp.getRelacionConsistencia() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getRelacionConsistencia()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setSecuencia((datAnalisisJerarquicoSubcriterioTmp.getSecuencia() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getSecuencia() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setTipoValor((datAnalisisJerarquicoSubcriterioTmp.getTipoValor() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getTipoValor() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setUsuarioDigitacion((datAnalisisJerarquicoSubcriterioTmp.getUsuarioDigitacion() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getUsuarioDigitacion()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa1((datAnalisisJerarquicoSubcriterioTmp.getVariable1() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable1() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa10((datAnalisisJerarquicoSubcriterioTmp.getVariable10() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable10() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa11((datAnalisisJerarquicoSubcriterioTmp.getVariable11() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable11() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa12((datAnalisisJerarquicoSubcriterioTmp.getVariable12() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable12() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa13((datAnalisisJerarquicoSubcriterioTmp.getVariable13() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable13() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa14((datAnalisisJerarquicoSubcriterioTmp.getVariable14() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable14() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa15((datAnalisisJerarquicoSubcriterioTmp.getVariable15() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable15() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa16((datAnalisisJerarquicoSubcriterioTmp.getVariable16() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable16() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa17((datAnalisisJerarquicoSubcriterioTmp.getVariable17() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable17() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa18((datAnalisisJerarquicoSubcriterioTmp.getVariable18() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable18() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa19((datAnalisisJerarquicoSubcriterioTmp.getVariable19() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable19() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa2((datAnalisisJerarquicoSubcriterioTmp.getVariable2() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable2() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa20((datAnalisisJerarquicoSubcriterioTmp.getVariable20() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable20() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa3((datAnalisisJerarquicoSubcriterioTmp.getVariable3() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable3() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa4((datAnalisisJerarquicoSubcriterioTmp.getVariable4() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable4() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa5((datAnalisisJerarquicoSubcriterioTmp.getVariable5() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable5() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa6((datAnalisisJerarquicoSubcriterioTmp.getVariable6() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable6() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa7((datAnalisisJerarquicoSubcriterioTmp.getVariable7() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable7() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa8((datAnalisisJerarquicoSubcriterioTmp.getVariable8() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable8() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativa9((datAnalisisJerarquicoSubcriterioTmp.getVariable9() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVariable9() : null);
                datAnalisisJerarquicoSubcriterioDTO2.setVectorPromedio((datAnalisisJerarquicoSubcriterioTmp.getVectorPromedio() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getVectorPromedio()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setAlternativaStaId_AlternativaSta((datAnalisisJerarquicoSubcriterioTmp.getAlternativaSta()
                                                                                                                            .getAlternativaStaId() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getAlternativaSta()
                                                         .getAlternativaStaId()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO2.setCriterioSeleccionId_CriterioSeleccion((datAnalisisJerarquicoSubcriterioTmp.getCriterioSeleccion()
                                                                                                                                  .getCriterioSeleccionId() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getCriterioSeleccion()
                                                         .getCriterioSeleccionId()
                    : null);

                if (datAnalisisJerarquicoSubcriterioTmp.getProyecto() != null) {
                    datAnalisisJerarquicoSubcriterioDTO2.setProyectoId_Proyecto(datAnalisisJerarquicoSubcriterioTmp.getProyecto()
                                                                                                                   .getProyectoId());
                } else {
                    datAnalisisJerarquicoSubcriterioDTO2.setProyectoId_Proyecto(null);
                }

                datAnalisisJerarquicoSubcriterioDTO2.setSubCriterioSeleccionId_SubCriterioSeleccion((datAnalisisJerarquicoSubcriterioTmp.getSubCriterioSeleccion()
                                                                                                                                        .getSubCriterioSeleccionId() != null)
                    ? datAnalisisJerarquicoSubcriterioTmp.getSubCriterioSeleccion()
                                                         .getSubCriterioSeleccionId()
                    : null);
                datAnalisisJerarquicoSubcriterioDTO.add(datAnalisisJerarquicoSubcriterioDTO2);
            }

            return datAnalisisJerarquicoSubcriterioDTO;
        } catch (Exception e) {
            throw e;
        }
    }


}
