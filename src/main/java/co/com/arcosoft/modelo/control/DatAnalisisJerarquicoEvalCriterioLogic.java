package co.com.arcosoft.modelo.control;

import co.com.arcosoft.dataaccess.dao.*;
import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.DatAnalisisJerarquicoEvalCriterioDTO;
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
@Service("DatAnalisisJerarquicoEvalCriterioLogic")
public class DatAnalisisJerarquicoEvalCriterioLogic
    implements IDatAnalisisJerarquicoEvalCriterioLogic {
    private static final Logger log = LoggerFactory.getLogger(DatAnalisisJerarquicoEvalCriterioLogic.class);

    /**
     * DAO injected by Spring that manages DatAnalisisJerarquicoEvalCriterio entities
     *
     */
    @Autowired
    private IDatAnalisisJerarquicoEvalCriterioDAO datAnalisisJerarquicoEvalCriterioDAO;

    /**
    * Logic injected by Spring that manages CriterioSeleccion entities
    *
    */
    @Autowired
    ICriterioSeleccionLogic logicCriterioSeleccion1;

    /**
    * Logic injected by Spring that manages Proyecto entities
    *
    */
    @Autowired
    IProyectoLogic logicProyecto2;

    /**
    * Logic injected by Spring that manages SubCriterioSeleccion entities
    *
    */
    @Autowired
    ISubCriterioSeleccionLogic logicSubCriterioSeleccion3;

    @Transactional(readOnly = true)
    public List<DatAnalisisJerarquicoEvalCriterio> getDatAnalisisJerarquicoEvalCriterio()
        throws Exception {
        log.debug("finding all DatAnalisisJerarquicoEvalCriterio instances");

        List<DatAnalisisJerarquicoEvalCriterio> list = new ArrayList<DatAnalisisJerarquicoEvalCriterio>();

        try {
            list = datAnalisisJerarquicoEvalCriterioDAO.findAll();
        } catch (Exception e) {
            log.error("finding all DatAnalisisJerarquicoEvalCriterio failed", e);
            throw new ZMessManager().new GettingException(ZMessManager.ALL +
                "DatAnalisisJerarquicoEvalCriterio");
        } finally {
        }

        return list;
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void saveDatAnalisisJerarquicoEvalCriterio(
        DatAnalisisJerarquicoEvalCriterio entity) throws Exception {
        log.debug("saving DatAnalisisJerarquicoEvalCriterio instance");

        try {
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

         
            datAnalisisJerarquicoEvalCriterioDAO.save(entity);

            log.debug("save DatAnalisisJerarquicoEvalCriterio successful");
        } catch (Exception e) {
            log.error("save DatAnalisisJerarquicoEvalCriterio failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void deleteDatAnalisisJerarquicoEvalCriterio(
        DatAnalisisJerarquicoEvalCriterio entity) throws Exception {
        log.debug("deleting DatAnalisisJerarquicoEvalCriterio instance");

        if (entity == null) {
            throw new ZMessManager().new NullEntityExcepcion(
                "DatAnalisisJerarquicoEvalCriterio");
        }

        if (entity.getDatAnalisisJerarquicoEvalCriterioId() == null) {
            throw new ZMessManager().new EmptyFieldException(
                "datAnalisisJerarquicoEvalCriterioId");
        }

        try {
            datAnalisisJerarquicoEvalCriterioDAO.delete(entity);

            log.debug("delete DatAnalisisJerarquicoEvalCriterio successful");
        } catch (Exception e) {
            log.error("delete DatAnalisisJerarquicoEvalCriterio failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void updateDatAnalisisJerarquicoEvalCriterio(
        DatAnalisisJerarquicoEvalCriterio entity) throws Exception {
        log.debug("updating DatAnalisisJerarquicoEvalCriterio instance");

        try {
            if (entity == null) {
                throw new ZMessManager().new NullEntityExcepcion(
                    "DatAnalisisJerarquicoEvalCriterio");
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

            datAnalisisJerarquicoEvalCriterioDAO.update(entity);

            log.debug("update DatAnalisisJerarquicoEvalCriterio successful");
        } catch (Exception e) {
            log.error("update DatAnalisisJerarquicoEvalCriterio failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = true)
    public List<DatAnalisisJerarquicoEvalCriterioDTO> getDataDatAnalisisJerarquicoEvalCriterio()
        throws Exception {
        try {
            List<DatAnalisisJerarquicoEvalCriterio> datAnalisisJerarquicoEvalCriterio =
                datAnalisisJerarquicoEvalCriterioDAO.findAll();

            List<DatAnalisisJerarquicoEvalCriterioDTO> datAnalisisJerarquicoEvalCriterioDTO =
                new ArrayList<DatAnalisisJerarquicoEvalCriterioDTO>();

            for (DatAnalisisJerarquicoEvalCriterio datAnalisisJerarquicoEvalCriterioTmp : datAnalisisJerarquicoEvalCriterio) {
                DatAnalisisJerarquicoEvalCriterioDTO datAnalisisJerarquicoEvalCriterioDTO2 =
                    new DatAnalisisJerarquicoEvalCriterioDTO();

                datAnalisisJerarquicoEvalCriterioDTO2.setDatAnalisisJerarquicoEvalCriterioId(datAnalisisJerarquicoEvalCriterioTmp.getDatAnalisisJerarquicoEvalCriterioId());
                datAnalisisJerarquicoEvalCriterioDTO2.setCompania((datAnalisisJerarquicoEvalCriterioTmp.getCompania() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getCompania() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setEstado((datAnalisisJerarquicoEvalCriterioTmp.getEstado() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getEstado() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setFechaCreacion(datAnalisisJerarquicoEvalCriterioTmp.getFechaCreacion());
                datAnalisisJerarquicoEvalCriterioDTO2.setFechaModificacion(datAnalisisJerarquicoEvalCriterioTmp.getFechaModificacion());
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada1((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada1() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada1()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada10((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada10() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada10()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada11((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada11() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada11()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada12((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada12() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada12()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada13((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada13() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada13()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada14((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada14() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada14()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada15((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada15() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada15()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada16((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada16() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada16()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada17((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada17() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada17()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada18((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada18() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada18()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada19((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada19() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada19()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada2((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada2() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada2()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada20((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada20() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada20()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada3((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada3() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada3()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada4((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada4() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada4()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada5((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada5() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada5()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada6((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada6() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada6()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada7((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada7() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada7()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada8((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada8() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada8()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada9((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada9() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada9()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setRelacionConsistencia((datAnalisisJerarquicoEvalCriterioTmp.getRelacionConsistencia() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getRelacionConsistencia()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setSecuencia((datAnalisisJerarquicoEvalCriterioTmp.getSecuencia() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getSecuencia() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setTipoValor((datAnalisisJerarquicoEvalCriterioTmp.getTipoValor() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getTipoValor() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setUsuarioDigitacion((datAnalisisJerarquicoEvalCriterioTmp.getUsuarioDigitacion() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getUsuarioDigitacion()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable1((datAnalisisJerarquicoEvalCriterioTmp.getVariable1() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable1() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable10((datAnalisisJerarquicoEvalCriterioTmp.getVariable10() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable10() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable11((datAnalisisJerarquicoEvalCriterioTmp.getVariable11() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable11() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable12((datAnalisisJerarquicoEvalCriterioTmp.getVariable12() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable12() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable13((datAnalisisJerarquicoEvalCriterioTmp.getVariable13() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable13() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable14((datAnalisisJerarquicoEvalCriterioTmp.getVariable14() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable14() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable15((datAnalisisJerarquicoEvalCriterioTmp.getVariable15() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable15() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable16((datAnalisisJerarquicoEvalCriterioTmp.getVariable16() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable16() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable17((datAnalisisJerarquicoEvalCriterioTmp.getVariable17() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable17() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable18((datAnalisisJerarquicoEvalCriterioTmp.getVariable18() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable18() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable19((datAnalisisJerarquicoEvalCriterioTmp.getVariable19() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable19() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable2((datAnalisisJerarquicoEvalCriterioTmp.getVariable2() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable2() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable20((datAnalisisJerarquicoEvalCriterioTmp.getVariable20() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable20() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable3((datAnalisisJerarquicoEvalCriterioTmp.getVariable3() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable3() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable4((datAnalisisJerarquicoEvalCriterioTmp.getVariable4() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable4() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable5((datAnalisisJerarquicoEvalCriterioTmp.getVariable5() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable5() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable6((datAnalisisJerarquicoEvalCriterioTmp.getVariable6() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable6() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable7((datAnalisisJerarquicoEvalCriterioTmp.getVariable7() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable7() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable8((datAnalisisJerarquicoEvalCriterioTmp.getVariable8() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable8() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable9((datAnalisisJerarquicoEvalCriterioTmp.getVariable9() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable9() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVectorPromedio((datAnalisisJerarquicoEvalCriterioTmp.getVectorPromedio() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVectorPromedio()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setCriterioSeleccionId_CriterioSeleccion((datAnalisisJerarquicoEvalCriterioTmp.getCriterioSeleccion()
                                                                                                                                    .getCriterioSeleccionId() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getCriterioSeleccion()
                                                          .getCriterioSeleccionId()
                    : null);

                if (datAnalisisJerarquicoEvalCriterioTmp.getProyecto() != null) {
                    datAnalisisJerarquicoEvalCriterioDTO2.setProyectoId_Proyecto(datAnalisisJerarquicoEvalCriterioTmp.getProyecto()
                                                                                                                     .getProyectoId());
                } else {
                    datAnalisisJerarquicoEvalCriterioDTO2.setProyectoId_Proyecto(null);
                }

                datAnalisisJerarquicoEvalCriterioDTO2.setSubCriterioSeleccionId_SubCriterioSeleccion((datAnalisisJerarquicoEvalCriterioTmp.getSubCriterioSeleccion()
                                                                                                                                          .getSubCriterioSeleccionId() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getSubCriterioSeleccion()
                                                          .getSubCriterioSeleccionId()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO.add(datAnalisisJerarquicoEvalCriterioDTO2);
            }

            return datAnalisisJerarquicoEvalCriterioDTO;
        } catch (Exception e) {
            throw e;
        }
    }

    @Transactional(readOnly = true)
    public DatAnalisisJerarquicoEvalCriterio getDatAnalisisJerarquicoEvalCriterio(
        Long datAnalisisJerarquicoEvalCriterioId) throws Exception {
        log.debug("getting DatAnalisisJerarquicoEvalCriterio instance");

        DatAnalisisJerarquicoEvalCriterio entity = null;

        try {
            entity = datAnalisisJerarquicoEvalCriterioDAO.findById(datAnalisisJerarquicoEvalCriterioId);
        } catch (Exception e) {
            log.error("get DatAnalisisJerarquicoEvalCriterio failed", e);
            throw new ZMessManager().new FindingException(
                "DatAnalisisJerarquicoEvalCriterio");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public List<DatAnalisisJerarquicoEvalCriterio> findPageDatAnalisisJerarquicoEvalCriterio(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception {
        List<DatAnalisisJerarquicoEvalCriterio> entity = null;

        try {
            entity = datAnalisisJerarquicoEvalCriterioDAO.findPage(sortColumnName,
                    sortAscending, startRow, maxResults);
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "DatAnalisisJerarquicoEvalCriterio Count");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public Long findTotalNumberDatAnalisisJerarquicoEvalCriterio()
        throws Exception {
        Long entity = null;

        try {
            entity = datAnalisisJerarquicoEvalCriterioDAO.count();
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "DatAnalisisJerarquicoEvalCriterio Count");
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
    public List<DatAnalisisJerarquicoEvalCriterio> findByCriteria(
        Object[] variables, Object[] variablesBetween,
        Object[] variablesBetweenDates) throws Exception {
        List<DatAnalisisJerarquicoEvalCriterio> list = new ArrayList<DatAnalisisJerarquicoEvalCriterio>();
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
            list = datAnalisisJerarquicoEvalCriterioDAO.findByCriteria(where);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        } finally {
        }

        return list;
    }
    
    @Transactional(readOnly = true)
    public List<DatAnalisisJerarquicoEvalCriterioDTO> getDataDatAnalisisJerarquicoEvalCriterioByProyecto(Long proyectoId)
        throws Exception {
        try {
            List<DatAnalisisJerarquicoEvalCriterio> datAnalisisJerarquicoEvalCriterio =
                datAnalisisJerarquicoEvalCriterioDAO.findByCriteria("proyecto.proyectoId="+ proyectoId);

            List<DatAnalisisJerarquicoEvalCriterioDTO> datAnalisisJerarquicoEvalCriterioDTO =
                new ArrayList<DatAnalisisJerarquicoEvalCriterioDTO>();

            for (DatAnalisisJerarquicoEvalCriterio datAnalisisJerarquicoEvalCriterioTmp : datAnalisisJerarquicoEvalCriterio) {
                DatAnalisisJerarquicoEvalCriterioDTO datAnalisisJerarquicoEvalCriterioDTO2 =
                    new DatAnalisisJerarquicoEvalCriterioDTO();

                datAnalisisJerarquicoEvalCriterioDTO2.setDatAnalisisJerarquicoEvalCriterioId(datAnalisisJerarquicoEvalCriterioTmp.getDatAnalisisJerarquicoEvalCriterioId());
                datAnalisisJerarquicoEvalCriterioDTO2.setCompania((datAnalisisJerarquicoEvalCriterioTmp.getCompania() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getCompania() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setEstado((datAnalisisJerarquicoEvalCriterioTmp.getEstado() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getEstado() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setFechaCreacion(datAnalisisJerarquicoEvalCriterioTmp.getFechaCreacion());
                datAnalisisJerarquicoEvalCriterioDTO2.setFechaModificacion(datAnalisisJerarquicoEvalCriterioTmp.getFechaModificacion());
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada1((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada1() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada1()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada10((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada10() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada10()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada11((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada11() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada11()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada12((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada12() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada12()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada13((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada13() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada13()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada14((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada14() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada14()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada15((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada15() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada15()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada16((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada16() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada16()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada17((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada17() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada17()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada18((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada18() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada18()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada19((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada19() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada19()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada2((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada2() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada2()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada20((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada20() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada20()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada3((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada3() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada3()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada4((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada4() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada4()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada5((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada5() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada5()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada6((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada6() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada6()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada7((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada7() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada7()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada8((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada8() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada8()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setMatrizNormalizada9((datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada9() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getMatrizNormalizada9()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setRelacionConsistencia((datAnalisisJerarquicoEvalCriterioTmp.getRelacionConsistencia() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getRelacionConsistencia()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setSecuencia((datAnalisisJerarquicoEvalCriterioTmp.getSecuencia() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getSecuencia() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setTipoValor((datAnalisisJerarquicoEvalCriterioTmp.getTipoValor() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getTipoValor() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setUsuarioDigitacion((datAnalisisJerarquicoEvalCriterioTmp.getUsuarioDigitacion() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getUsuarioDigitacion()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable1((datAnalisisJerarquicoEvalCriterioTmp.getVariable1() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable1() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable10((datAnalisisJerarquicoEvalCriterioTmp.getVariable10() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable10() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable11((datAnalisisJerarquicoEvalCriterioTmp.getVariable11() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable11() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable12((datAnalisisJerarquicoEvalCriterioTmp.getVariable12() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable12() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable13((datAnalisisJerarquicoEvalCriterioTmp.getVariable13() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable13() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable14((datAnalisisJerarquicoEvalCriterioTmp.getVariable14() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable14() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable15((datAnalisisJerarquicoEvalCriterioTmp.getVariable15() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable15() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable16((datAnalisisJerarquicoEvalCriterioTmp.getVariable16() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable16() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable17((datAnalisisJerarquicoEvalCriterioTmp.getVariable17() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable17() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable18((datAnalisisJerarquicoEvalCriterioTmp.getVariable18() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable18() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable19((datAnalisisJerarquicoEvalCriterioTmp.getVariable19() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable19() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable2((datAnalisisJerarquicoEvalCriterioTmp.getVariable2() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable2() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable20((datAnalisisJerarquicoEvalCriterioTmp.getVariable20() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable20() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable3((datAnalisisJerarquicoEvalCriterioTmp.getVariable3() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable3() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable4((datAnalisisJerarquicoEvalCriterioTmp.getVariable4() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable4() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable5((datAnalisisJerarquicoEvalCriterioTmp.getVariable5() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable5() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable6((datAnalisisJerarquicoEvalCriterioTmp.getVariable6() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable6() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable7((datAnalisisJerarquicoEvalCriterioTmp.getVariable7() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable7() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable8((datAnalisisJerarquicoEvalCriterioTmp.getVariable8() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable8() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVariable9((datAnalisisJerarquicoEvalCriterioTmp.getVariable9() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVariable9() : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setVectorPromedio((datAnalisisJerarquicoEvalCriterioTmp.getVectorPromedio() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getVectorPromedio()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO2.setCriterioSeleccionId_CriterioSeleccion((datAnalisisJerarquicoEvalCriterioTmp.getCriterioSeleccion()
                                                                                                                                    .getCriterioSeleccionId() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getCriterioSeleccion()
                                                          .getCriterioSeleccionId()
                    : null);

                if (datAnalisisJerarquicoEvalCriterioTmp.getProyecto() != null) {
                    datAnalisisJerarquicoEvalCriterioDTO2.setProyectoId_Proyecto(datAnalisisJerarquicoEvalCriterioTmp.getProyecto()
                                                                                                                     .getProyectoId());
                } else {
                    datAnalisisJerarquicoEvalCriterioDTO2.setProyectoId_Proyecto(null);
                }

                datAnalisisJerarquicoEvalCriterioDTO2.setSubCriterioSeleccionId_SubCriterioSeleccion((datAnalisisJerarquicoEvalCriterioTmp.getSubCriterioSeleccion()
                                                                                                                                          .getSubCriterioSeleccionId() != null)
                    ? datAnalisisJerarquicoEvalCriterioTmp.getSubCriterioSeleccion()
                                                          .getSubCriterioSeleccionId()
                    : null);
                datAnalisisJerarquicoEvalCriterioDTO.add(datAnalisisJerarquicoEvalCriterioDTO2);
            }

            return datAnalisisJerarquicoEvalCriterioDTO;
        } catch (Exception e) {
            throw e;
        }
    }
    
}
