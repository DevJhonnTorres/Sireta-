package co.com.arcosoft.modelo.control;

import co.com.arcosoft.dataaccess.dao.*;
import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.DatMatrizComparacionParesDTO;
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
@Service("DatMatrizComparacionParesLogic")
public class DatMatrizComparacionParesLogic
    implements IDatMatrizComparacionParesLogic {
    private static final Logger log = LoggerFactory.getLogger(DatMatrizComparacionParesLogic.class);

    /**
     * DAO injected by Spring that manages DatMatrizComparacionPares entities
     *
     */
    @Autowired
    private IDatMatrizComparacionParesDAO datMatrizComparacionParesDAO;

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
    public List<DatMatrizComparacionPares> getDatMatrizComparacionPares()
        throws Exception {
        log.debug("finding all DatMatrizComparacionPares instances");

        List<DatMatrizComparacionPares> list = new ArrayList<DatMatrizComparacionPares>();

        try {
            list = datMatrizComparacionParesDAO.findAll();
        } catch (Exception e) {
            log.error("finding all DatMatrizComparacionPares failed", e);
            throw new ZMessManager().new GettingException(ZMessManager.ALL +
                "DatMatrizComparacionPares");
        } finally {
        }

        return list;
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void saveDatMatrizComparacionPares(DatMatrizComparacionPares entity)
        throws Exception {
        log.debug("saving DatMatrizComparacionPares instance");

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

         
            datMatrizComparacionParesDAO.save(entity);

            log.debug("save DatMatrizComparacionPares successful");
        } catch (Exception e) {
            log.error("save DatMatrizComparacionPares failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void deleteDatMatrizComparacionPares(
        DatMatrizComparacionPares entity) throws Exception {
        log.debug("deleting DatMatrizComparacionPares instance");

        if (entity == null) {
            throw new ZMessManager().new NullEntityExcepcion(
                "DatMatrizComparacionPares");
        }

        if (entity.getDatMatrizComparacionParesId() == null) {
            throw new ZMessManager().new EmptyFieldException(
                "datMatrizComparacionParesId");
        }

        try {
            datMatrizComparacionParesDAO.delete(entity);

            log.debug("delete DatMatrizComparacionPares successful");
        } catch (Exception e) {
            log.error("delete DatMatrizComparacionPares failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void updateDatMatrizComparacionPares(
        DatMatrizComparacionPares entity) throws Exception {
        log.debug("updating DatMatrizComparacionPares instance");

        try {
            if (entity == null) {
                throw new ZMessManager().new NullEntityExcepcion(
                    "DatMatrizComparacionPares");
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

            datMatrizComparacionParesDAO.update(entity);

            log.debug("update DatMatrizComparacionPares successful");
        } catch (Exception e) {
            log.error("update DatMatrizComparacionPares failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = true)
    public List<DatMatrizComparacionParesDTO> getDataDatMatrizComparacionPares()
        throws Exception {
        try {
            List<DatMatrizComparacionPares> datMatrizComparacionPares = datMatrizComparacionParesDAO.findAll();

            List<DatMatrizComparacionParesDTO> datMatrizComparacionParesDTO = new ArrayList<DatMatrizComparacionParesDTO>();

            for (DatMatrizComparacionPares datMatrizComparacionParesTmp : datMatrizComparacionPares) {
                DatMatrizComparacionParesDTO datMatrizComparacionParesDTO2 = new DatMatrizComparacionParesDTO();

                datMatrizComparacionParesDTO2.setDatMatrizComparacionParesId(datMatrizComparacionParesTmp.getDatMatrizComparacionParesId());
                datMatrizComparacionParesDTO2.setCompania((datMatrizComparacionParesTmp.getCompania() != null)
                    ? datMatrizComparacionParesTmp.getCompania() : null);
                datMatrizComparacionParesDTO2.setEstado((datMatrizComparacionParesTmp.getEstado() != null)
                    ? datMatrizComparacionParesTmp.getEstado() : null);
                datMatrizComparacionParesDTO2.setFechaCreacion(datMatrizComparacionParesTmp.getFechaCreacion());
                datMatrizComparacionParesDTO2.setFechaModificacion(datMatrizComparacionParesTmp.getFechaModificacion());
                datMatrizComparacionParesDTO2.setMatrizNormalizada1((datMatrizComparacionParesTmp.getMatrizNormalizada1() != null)
                    ? datMatrizComparacionParesTmp.getMatrizNormalizada1() : null);
                datMatrizComparacionParesDTO2.setMatrizNormalizada10((datMatrizComparacionParesTmp.getMatrizNormalizada10() != null)
                    ? datMatrizComparacionParesTmp.getMatrizNormalizada10() : null);
                datMatrizComparacionParesDTO2.setMatrizNormalizada11((datMatrizComparacionParesTmp.getMatrizNormalizada11() != null)
                    ? datMatrizComparacionParesTmp.getMatrizNormalizada11() : null);
                datMatrizComparacionParesDTO2.setMatrizNormalizada12((datMatrizComparacionParesTmp.getMatrizNormalizada12() != null)
                    ? datMatrizComparacionParesTmp.getMatrizNormalizada12() : null);
                datMatrizComparacionParesDTO2.setMatrizNormalizada13((datMatrizComparacionParesTmp.getMatrizNormalizada13() != null)
                    ? datMatrizComparacionParesTmp.getMatrizNormalizada13() : null);
                datMatrizComparacionParesDTO2.setMatrizNormalizada14((datMatrizComparacionParesTmp.getMatrizNormalizada14() != null)
                    ? datMatrizComparacionParesTmp.getMatrizNormalizada14() : null);
                datMatrizComparacionParesDTO2.setMatrizNormalizada15((datMatrizComparacionParesTmp.getMatrizNormalizada15() != null)
                    ? datMatrizComparacionParesTmp.getMatrizNormalizada15() : null);
                datMatrizComparacionParesDTO2.setMatrizNormalizada16((datMatrizComparacionParesTmp.getMatrizNormalizada16() != null)
                    ? datMatrizComparacionParesTmp.getMatrizNormalizada16() : null);
                datMatrizComparacionParesDTO2.setMatrizNormalizada17((datMatrizComparacionParesTmp.getMatrizNormalizada17() != null)
                    ? datMatrizComparacionParesTmp.getMatrizNormalizada17() : null);
                datMatrizComparacionParesDTO2.setMatrizNormalizada18((datMatrizComparacionParesTmp.getMatrizNormalizada18() != null)
                    ? datMatrizComparacionParesTmp.getMatrizNormalizada18() : null);
                datMatrizComparacionParesDTO2.setMatrizNormalizada19((datMatrizComparacionParesTmp.getMatrizNormalizada19() != null)
                    ? datMatrizComparacionParesTmp.getMatrizNormalizada19() : null);
                datMatrizComparacionParesDTO2.setMatrizNormalizada2((datMatrizComparacionParesTmp.getMatrizNormalizada2() != null)
                    ? datMatrizComparacionParesTmp.getMatrizNormalizada2() : null);
                datMatrizComparacionParesDTO2.setMatrizNormalizada20((datMatrizComparacionParesTmp.getMatrizNormalizada20() != null)
                    ? datMatrizComparacionParesTmp.getMatrizNormalizada20() : null);
                datMatrizComparacionParesDTO2.setMatrizNormalizada3((datMatrizComparacionParesTmp.getMatrizNormalizada3() != null)
                    ? datMatrizComparacionParesTmp.getMatrizNormalizada3() : null);
                datMatrizComparacionParesDTO2.setMatrizNormalizada4((datMatrizComparacionParesTmp.getMatrizNormalizada4() != null)
                    ? datMatrizComparacionParesTmp.getMatrizNormalizada4() : null);
                datMatrizComparacionParesDTO2.setMatrizNormalizada5((datMatrizComparacionParesTmp.getMatrizNormalizada5() != null)
                    ? datMatrizComparacionParesTmp.getMatrizNormalizada5() : null);
                datMatrizComparacionParesDTO2.setMatrizNormalizada6((datMatrizComparacionParesTmp.getMatrizNormalizada6() != null)
                    ? datMatrizComparacionParesTmp.getMatrizNormalizada6() : null);
                datMatrizComparacionParesDTO2.setMatrizNormalizada7((datMatrizComparacionParesTmp.getMatrizNormalizada7() != null)
                    ? datMatrizComparacionParesTmp.getMatrizNormalizada7() : null);
                datMatrizComparacionParesDTO2.setMatrizNormalizada8((datMatrizComparacionParesTmp.getMatrizNormalizada8() != null)
                    ? datMatrizComparacionParesTmp.getMatrizNormalizada8() : null);
                datMatrizComparacionParesDTO2.setMatrizNormalizada9((datMatrizComparacionParesTmp.getMatrizNormalizada9() != null)
                    ? datMatrizComparacionParesTmp.getMatrizNormalizada9() : null);
                datMatrizComparacionParesDTO2.setRelacionConsistencia((datMatrizComparacionParesTmp.getRelacionConsistencia() != null)
                    ? datMatrizComparacionParesTmp.getRelacionConsistencia()
                    : null);
                datMatrizComparacionParesDTO2.setUsuarioDigitacion((datMatrizComparacionParesTmp.getUsuarioDigitacion() != null)
                    ? datMatrizComparacionParesTmp.getUsuarioDigitacion() : null);
                datMatrizComparacionParesDTO2.setVariable1((datMatrizComparacionParesTmp.getVariable1() != null)
                    ? datMatrizComparacionParesTmp.getVariable1() : null);
                datMatrizComparacionParesDTO2.setVariable10((datMatrizComparacionParesTmp.getVariable10() != null)
                    ? datMatrizComparacionParesTmp.getVariable10() : null);
                datMatrizComparacionParesDTO2.setVariable11((datMatrizComparacionParesTmp.getVariable11() != null)
                    ? datMatrizComparacionParesTmp.getVariable11() : null);
                datMatrizComparacionParesDTO2.setVariable12((datMatrizComparacionParesTmp.getVariable12() != null)
                    ? datMatrizComparacionParesTmp.getVariable12() : null);
                datMatrizComparacionParesDTO2.setVariable13((datMatrizComparacionParesTmp.getVariable13() != null)
                    ? datMatrizComparacionParesTmp.getVariable13() : null);
                datMatrizComparacionParesDTO2.setVariable14((datMatrizComparacionParesTmp.getVariable14() != null)
                    ? datMatrizComparacionParesTmp.getVariable14() : null);
                datMatrizComparacionParesDTO2.setVariable15((datMatrizComparacionParesTmp.getVariable15() != null)
                    ? datMatrizComparacionParesTmp.getVariable15() : null);
                datMatrizComparacionParesDTO2.setVariable16((datMatrizComparacionParesTmp.getVariable16() != null)
                    ? datMatrizComparacionParesTmp.getVariable16() : null);
                datMatrizComparacionParesDTO2.setVariable17((datMatrizComparacionParesTmp.getVariable17() != null)
                    ? datMatrizComparacionParesTmp.getVariable17() : null);
                datMatrizComparacionParesDTO2.setVariable18((datMatrizComparacionParesTmp.getVariable18() != null)
                    ? datMatrizComparacionParesTmp.getVariable18() : null);
                datMatrizComparacionParesDTO2.setVariable19((datMatrizComparacionParesTmp.getVariable19() != null)
                    ? datMatrizComparacionParesTmp.getVariable19() : null);
                datMatrizComparacionParesDTO2.setVariable2((datMatrizComparacionParesTmp.getVariable2() != null)
                    ? datMatrizComparacionParesTmp.getVariable2() : null);
                datMatrizComparacionParesDTO2.setVariable20((datMatrizComparacionParesTmp.getVariable20() != null)
                    ? datMatrizComparacionParesTmp.getVariable20() : null);
                datMatrizComparacionParesDTO2.setVariable3((datMatrizComparacionParesTmp.getVariable3() != null)
                    ? datMatrizComparacionParesTmp.getVariable3() : null);
                datMatrizComparacionParesDTO2.setVariable4((datMatrizComparacionParesTmp.getVariable4() != null)
                    ? datMatrizComparacionParesTmp.getVariable4() : null);
                datMatrizComparacionParesDTO2.setVariable5((datMatrizComparacionParesTmp.getVariable5() != null)
                    ? datMatrizComparacionParesTmp.getVariable5() : null);
                datMatrizComparacionParesDTO2.setVariable6((datMatrizComparacionParesTmp.getVariable6() != null)
                    ? datMatrizComparacionParesTmp.getVariable6() : null);
                datMatrizComparacionParesDTO2.setVariable7((datMatrizComparacionParesTmp.getVariable7() != null)
                    ? datMatrizComparacionParesTmp.getVariable7() : null);
                datMatrizComparacionParesDTO2.setVariable8((datMatrizComparacionParesTmp.getVariable8() != null)
                    ? datMatrizComparacionParesTmp.getVariable8() : null);
                datMatrizComparacionParesDTO2.setVariable9((datMatrizComparacionParesTmp.getVariable9() != null)
                    ? datMatrizComparacionParesTmp.getVariable9() : null);
                datMatrizComparacionParesDTO2.setVectorPromedio((datMatrizComparacionParesTmp.getVectorPromedio() != null)
                    ? datMatrizComparacionParesTmp.getVectorPromedio() : null);
                datMatrizComparacionParesDTO2.setAlternativaStaId_AlternativaSta((datMatrizComparacionParesTmp.getAlternativaSta()
                                                                                                              .getAlternativaStaId() != null)
                    ? datMatrizComparacionParesTmp.getAlternativaSta()
                                                  .getAlternativaStaId() : null);
                datMatrizComparacionParesDTO2.setCriterioSeleccionId_CriterioSeleccion((datMatrizComparacionParesTmp.getCriterioSeleccion()
                                                                                                                    .getCriterioSeleccionId() != null)
                    ? datMatrizComparacionParesTmp.getCriterioSeleccion()
                                                  .getCriterioSeleccionId() : null);

                if (datMatrizComparacionParesTmp.getProyecto() != null) {
                    datMatrizComparacionParesDTO2.setProyectoId_Proyecto(datMatrizComparacionParesTmp.getProyecto()
                                                                                                     .getProyectoId());
                } else {
                    datMatrizComparacionParesDTO2.setProyectoId_Proyecto(null);
                }

                datMatrizComparacionParesDTO2.setSubCriterioSeleccionId_SubCriterioSeleccion((datMatrizComparacionParesTmp.getSubCriterioSeleccion()
                                                                                                                          .getSubCriterioSeleccionId() != null)
                    ? datMatrizComparacionParesTmp.getSubCriterioSeleccion()
                                                  .getSubCriterioSeleccionId()
                    : null);
                datMatrizComparacionParesDTO.add(datMatrizComparacionParesDTO2);
            }

            return datMatrizComparacionParesDTO;
        } catch (Exception e) {
            throw e;
        }
    }

    @Transactional(readOnly = true)
    public DatMatrizComparacionPares getDatMatrizComparacionPares(
        Long datMatrizComparacionParesId) throws Exception {
        log.debug("getting DatMatrizComparacionPares instance");

        DatMatrizComparacionPares entity = null;

        try {
            entity = datMatrizComparacionParesDAO.findById(datMatrizComparacionParesId);
        } catch (Exception e) {
            log.error("get DatMatrizComparacionPares failed", e);
            throw new ZMessManager().new FindingException(
                "DatMatrizComparacionPares");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public List<DatMatrizComparacionPares> findPageDatMatrizComparacionPares(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception {
        List<DatMatrizComparacionPares> entity = null;

        try {
            entity = datMatrizComparacionParesDAO.findPage(sortColumnName,
                    sortAscending, startRow, maxResults);
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "DatMatrizComparacionPares Count");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public Long findTotalNumberDatMatrizComparacionPares()
        throws Exception {
        Long entity = null;

        try {
            entity = datMatrizComparacionParesDAO.count();
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "DatMatrizComparacionPares Count");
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
    public List<DatMatrizComparacionPares> findByCriteria(Object[] variables,
        Object[] variablesBetween, Object[] variablesBetweenDates)
        throws Exception {
        List<DatMatrizComparacionPares> list = new ArrayList<DatMatrizComparacionPares>();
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
            list = datMatrizComparacionParesDAO.findByCriteria(where);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        } finally {
        }

        return list;
    }
}
