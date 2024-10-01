package co.com.arcosoft.modelo.control;

import co.com.arcosoft.dataaccess.dao.*;
import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.DatAnalisisCostosDTO;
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
@Service("DatAnalisisCostosLogic")
public class DatAnalisisCostosLogic implements IDatAnalisisCostosLogic {
    private static final Logger log = LoggerFactory.getLogger(DatAnalisisCostosLogic.class);

    /**
     * DAO injected by Spring that manages DatAnalisisCostos entities
     *
     */
    @Autowired
    private IDatAnalisisCostosDAO datAnalisisCostosDAO;

    /**
    * Logic injected by Spring that manages AlternativaSta entities
    *
    */
    @Autowired
    IAlternativaStaLogic logicAlternativaSta1;

    /**
    * Logic injected by Spring that manages ListaCostos entities
    *
    */
    @Autowired
    IListaCostosLogic logicListaCostos2;

    /**
    * Logic injected by Spring that manages Proyecto entities
    *
    */
    @Autowired
    IProyectoLogic logicProyecto3;

    @Transactional(readOnly = true)
    public List<DatAnalisisCostos> getDatAnalisisCostos()
        throws Exception {
        log.debug("finding all DatAnalisisCostos instances");

        List<DatAnalisisCostos> list = new ArrayList<DatAnalisisCostos>();

        try {
            list = datAnalisisCostosDAO.findAll();
        } catch (Exception e) {
            log.error("finding all DatAnalisisCostos failed", e);
            throw new ZMessManager().new GettingException(ZMessManager.ALL +
                "DatAnalisisCostos");
        } finally {
        }

        return list;
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void saveDatAnalisisCostos(DatAnalisisCostos entity)
        throws Exception {
        log.debug("saving DatAnalisisCostos instance");

        try {
            if (entity.getAlternativaSta() == null) {
                throw new ZMessManager().new ForeignException("alternativaSta");
            }

            if (entity.getListaCostos() == null) {
                throw new ZMessManager().new ForeignException("listaCostos");
            }

            if (entity.getProyecto() == null) {
                throw new ZMessManager().new ForeignException("proyecto");
            }

            if ((entity.getEstado() != null) &&
                    (Utilities.checkWordAndCheckWithlength(entity.getEstado(), 1) == false)) {
                throw new ZMessManager().new NotValidFormatException("estado");
            }

            if ((entity.getTotalCostos() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTotalCostos(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "totalCostos");
            }

            if ((entity.getVariable1() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable1(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable1");
            }

            if ((entity.getVariable10() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable10(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable10");
            }

            if ((entity.getVariable11() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable11(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable11");
            }

            if ((entity.getVariable12() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable12(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable12");
            }

            if ((entity.getVariable13() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable13(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable13");
            }

            if ((entity.getVariable14() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable14(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable14");
            }

            if ((entity.getVariable15() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable15(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable15");
            }

            if ((entity.getVariable16() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable16(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable16");
            }

            if ((entity.getVariable17() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable17(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable17");
            }

            if ((entity.getVariable18() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable18(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable18");
            }

            if ((entity.getVariable19() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable19(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable19");
            }

            if ((entity.getVariable2() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable2(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable2");
            }

            if ((entity.getVariable20() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable20(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable20");
            }

            if ((entity.getVariable21() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable21(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable21");
            }

            if ((entity.getVariable22() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable22(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable22");
            }

            if ((entity.getVariable23() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable23(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable23");
            }

            if ((entity.getVariable24() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable24(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable24");
            }

            if ((entity.getVariable25() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable25(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable25");
            }

            if ((entity.getVariable26() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable26(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable26");
            }

            if ((entity.getVariable27() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable27(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable27");
            }

            if ((entity.getVariable28() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable28(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable28");
            }

            if ((entity.getVariable29() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable29(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable29");
            }

            if ((entity.getVariable3() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable3(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable3");
            }

            if ((entity.getVariable30() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable30(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable30");
            }

            if ((entity.getVariable4() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable4(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable4");
            }

            if ((entity.getVariable5() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable5(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable5");
            }

            if ((entity.getVariable6() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable6(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable6");
            }

            if ((entity.getVariable7() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable7(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable7");
            }

            if ((entity.getVariable8() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable8(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable8");
            }

            if ((entity.getVariable9() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable9(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable9");
            }

            if (entity.getAlternativaSta().getAlternativaStaId() == null) {
                throw new ZMessManager().new EmptyFieldException(
                    "alternativaStaId_AlternativaSta");
            }

            if (entity.getListaCostos().getListaCostosId() == null) {
                throw new ZMessManager().new EmptyFieldException(
                    "listaCostosId_ListaCostos");
            }

            if (entity.getProyecto().getProyectoId() == null) {
                throw new ZMessManager().new EmptyFieldException(
                    "proyectoId_Proyecto");
            }

         
            datAnalisisCostosDAO.save(entity);

            log.debug("save DatAnalisisCostos successful");
        } catch (Exception e) {
            log.error("save DatAnalisisCostos failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void deleteDatAnalisisCostos(DatAnalisisCostos entity)
        throws Exception {
        log.debug("deleting DatAnalisisCostos instance");

        if (entity == null) {
            throw new ZMessManager().new NullEntityExcepcion(
                "DatAnalisisCostos");
        }

        if (entity.getDatAnalisisCostosId() == null) {
            throw new ZMessManager().new EmptyFieldException(
                "datAnalisisCostosId");
        }

        try {
            datAnalisisCostosDAO.delete(entity);

            log.debug("delete DatAnalisisCostos successful");
        } catch (Exception e) {
            log.error("delete DatAnalisisCostos failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void updateDatAnalisisCostos(DatAnalisisCostos entity)
        throws Exception {
        log.debug("updating DatAnalisisCostos instance");

        try {
            if (entity == null) {
                throw new ZMessManager().new NullEntityExcepcion(
                    "DatAnalisisCostos");
            }

            if (entity.getAlternativaSta() == null) {
                throw new ZMessManager().new ForeignException("alternativaSta");
            }

            if (entity.getListaCostos() == null) {
                throw new ZMessManager().new ForeignException("listaCostos");
            }

            if (entity.getProyecto() == null) {
                throw new ZMessManager().new ForeignException("proyecto");
            }

            if ((entity.getEstado() != null) &&
                    (Utilities.checkWordAndCheckWithlength(entity.getEstado(), 1) == false)) {
                throw new ZMessManager().new NotValidFormatException("estado");
            }

            if ((entity.getTotalCostos() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTotalCostos(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "totalCostos");
            }

            if ((entity.getVariable1() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable1(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable1");
            }

            if ((entity.getVariable10() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable10(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable10");
            }

            if ((entity.getVariable11() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable11(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable11");
            }

            if ((entity.getVariable12() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable12(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable12");
            }

            if ((entity.getVariable13() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable13(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable13");
            }

            if ((entity.getVariable14() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable14(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable14");
            }

            if ((entity.getVariable15() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable15(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable15");
            }

            if ((entity.getVariable16() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable16(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable16");
            }

            if ((entity.getVariable17() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable17(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable17");
            }

            if ((entity.getVariable18() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable18(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable18");
            }

            if ((entity.getVariable19() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable19(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable19");
            }

            if ((entity.getVariable2() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable2(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable2");
            }

            if ((entity.getVariable20() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable20(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable20");
            }

            if ((entity.getVariable21() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable21(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable21");
            }

            if ((entity.getVariable22() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable22(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable22");
            }

            if ((entity.getVariable23() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable23(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable23");
            }

            if ((entity.getVariable24() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable24(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable24");
            }

            if ((entity.getVariable25() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable25(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable25");
            }

            if ((entity.getVariable26() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable26(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable26");
            }

            if ((entity.getVariable27() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable27(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable27");
            }

            if ((entity.getVariable28() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable28(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable28");
            }

            if ((entity.getVariable29() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable29(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable29");
            }

            if ((entity.getVariable3() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable3(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable3");
            }

            if ((entity.getVariable30() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable30(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable30");
            }

            if ((entity.getVariable4() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable4(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable4");
            }

            if ((entity.getVariable5() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable5(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable5");
            }

            if ((entity.getVariable6() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable6(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable6");
            }

            if ((entity.getVariable7() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable7(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable7");
            }

            if ((entity.getVariable8() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable8(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable8");
            }

            if ((entity.getVariable9() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getVariable9(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "variable9");
            }

            if (entity.getAlternativaSta().getAlternativaStaId() == null) {
                throw new ZMessManager().new EmptyFieldException(
                    "alternativaStaId_AlternativaSta");
            }

            if (entity.getListaCostos().getListaCostosId() == null) {
                throw new ZMessManager().new EmptyFieldException(
                    "listaCostosId_ListaCostos");
            }

            if (entity.getProyecto().getProyectoId() == null) {
                throw new ZMessManager().new EmptyFieldException(
                    "proyectoId_Proyecto");
            }

            datAnalisisCostosDAO.update(entity);

            log.debug("update DatAnalisisCostos successful");
        } catch (Exception e) {
            log.error("update DatAnalisisCostos failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = true)
    public List<DatAnalisisCostosDTO> getDataDatAnalisisCostos()
        throws Exception {
        try {
            List<DatAnalisisCostos> datAnalisisCostos = datAnalisisCostosDAO.findAll();

            List<DatAnalisisCostosDTO> datAnalisisCostosDTO = new ArrayList<DatAnalisisCostosDTO>();

            for (DatAnalisisCostos datAnalisisCostosTmp : datAnalisisCostos) {
                DatAnalisisCostosDTO datAnalisisCostosDTO2 = new DatAnalisisCostosDTO();

                datAnalisisCostosDTO2.setDatAnalisisCostosId(datAnalisisCostosTmp.getDatAnalisisCostosId());
                datAnalisisCostosDTO2.setCompania((datAnalisisCostosTmp.getCompania() != null)
                    ? datAnalisisCostosTmp.getCompania() : null);
                datAnalisisCostosDTO2.setEstado((datAnalisisCostosTmp.getEstado() != null)
                    ? datAnalisisCostosTmp.getEstado() : null);
                datAnalisisCostosDTO2.setFechaCreacion(datAnalisisCostosTmp.getFechaCreacion());
                datAnalisisCostosDTO2.setFechaModificacion(datAnalisisCostosTmp.getFechaModificacion());
                datAnalisisCostosDTO2.setTotalCostos((datAnalisisCostosTmp.getTotalCostos() != null)
                    ? datAnalisisCostosTmp.getTotalCostos() : null);
                datAnalisisCostosDTO2.setUsuarioDigitacion((datAnalisisCostosTmp.getUsuarioDigitacion() != null)
                    ? datAnalisisCostosTmp.getUsuarioDigitacion() : null);
                datAnalisisCostosDTO2.setVariable1((datAnalisisCostosTmp.getVariable1() != null)
                    ? datAnalisisCostosTmp.getVariable1() : null);
                datAnalisisCostosDTO2.setVariable10((datAnalisisCostosTmp.getVariable10() != null)
                    ? datAnalisisCostosTmp.getVariable10() : null);
                datAnalisisCostosDTO2.setVariable11((datAnalisisCostosTmp.getVariable11() != null)
                    ? datAnalisisCostosTmp.getVariable11() : null);
                datAnalisisCostosDTO2.setVariable12((datAnalisisCostosTmp.getVariable12() != null)
                    ? datAnalisisCostosTmp.getVariable12() : null);
                datAnalisisCostosDTO2.setVariable13((datAnalisisCostosTmp.getVariable13() != null)
                    ? datAnalisisCostosTmp.getVariable13() : null);
                datAnalisisCostosDTO2.setVariable14((datAnalisisCostosTmp.getVariable14() != null)
                    ? datAnalisisCostosTmp.getVariable14() : null);
                datAnalisisCostosDTO2.setVariable15((datAnalisisCostosTmp.getVariable15() != null)
                    ? datAnalisisCostosTmp.getVariable15() : null);
                datAnalisisCostosDTO2.setVariable16((datAnalisisCostosTmp.getVariable16() != null)
                    ? datAnalisisCostosTmp.getVariable16() : null);
                datAnalisisCostosDTO2.setVariable17((datAnalisisCostosTmp.getVariable17() != null)
                    ? datAnalisisCostosTmp.getVariable17() : null);
                datAnalisisCostosDTO2.setVariable18((datAnalisisCostosTmp.getVariable18() != null)
                    ? datAnalisisCostosTmp.getVariable18() : null);
                datAnalisisCostosDTO2.setVariable19((datAnalisisCostosTmp.getVariable19() != null)
                    ? datAnalisisCostosTmp.getVariable19() : null);
                datAnalisisCostosDTO2.setVariable2((datAnalisisCostosTmp.getVariable2() != null)
                    ? datAnalisisCostosTmp.getVariable2() : null);
                datAnalisisCostosDTO2.setVariable20((datAnalisisCostosTmp.getVariable20() != null)
                    ? datAnalisisCostosTmp.getVariable20() : null);
                datAnalisisCostosDTO2.setVariable21((datAnalisisCostosTmp.getVariable21() != null)
                    ? datAnalisisCostosTmp.getVariable21() : null);
                datAnalisisCostosDTO2.setVariable22((datAnalisisCostosTmp.getVariable22() != null)
                    ? datAnalisisCostosTmp.getVariable22() : null);
                datAnalisisCostosDTO2.setVariable23((datAnalisisCostosTmp.getVariable23() != null)
                    ? datAnalisisCostosTmp.getVariable23() : null);
                datAnalisisCostosDTO2.setVariable24((datAnalisisCostosTmp.getVariable24() != null)
                    ? datAnalisisCostosTmp.getVariable24() : null);
                datAnalisisCostosDTO2.setVariable25((datAnalisisCostosTmp.getVariable25() != null)
                    ? datAnalisisCostosTmp.getVariable25() : null);
                datAnalisisCostosDTO2.setVariable26((datAnalisisCostosTmp.getVariable26() != null)
                    ? datAnalisisCostosTmp.getVariable26() : null);
                datAnalisisCostosDTO2.setVariable27((datAnalisisCostosTmp.getVariable27() != null)
                    ? datAnalisisCostosTmp.getVariable27() : null);
                datAnalisisCostosDTO2.setVariable28((datAnalisisCostosTmp.getVariable28() != null)
                    ? datAnalisisCostosTmp.getVariable28() : null);
                datAnalisisCostosDTO2.setVariable29((datAnalisisCostosTmp.getVariable29() != null)
                    ? datAnalisisCostosTmp.getVariable29() : null);
                datAnalisisCostosDTO2.setVariable3((datAnalisisCostosTmp.getVariable3() != null)
                    ? datAnalisisCostosTmp.getVariable3() : null);
                datAnalisisCostosDTO2.setVariable30((datAnalisisCostosTmp.getVariable30() != null)
                    ? datAnalisisCostosTmp.getVariable30() : null);
                datAnalisisCostosDTO2.setVariable4((datAnalisisCostosTmp.getVariable4() != null)
                    ? datAnalisisCostosTmp.getVariable4() : null);
                datAnalisisCostosDTO2.setVariable5((datAnalisisCostosTmp.getVariable5() != null)
                    ? datAnalisisCostosTmp.getVariable5() : null);
                datAnalisisCostosDTO2.setVariable6((datAnalisisCostosTmp.getVariable6() != null)
                    ? datAnalisisCostosTmp.getVariable6() : null);
                datAnalisisCostosDTO2.setVariable7((datAnalisisCostosTmp.getVariable7() != null)
                    ? datAnalisisCostosTmp.getVariable7() : null);
                datAnalisisCostosDTO2.setVariable8((datAnalisisCostosTmp.getVariable8() != null)
                    ? datAnalisisCostosTmp.getVariable8() : null);
                datAnalisisCostosDTO2.setVariable9((datAnalisisCostosTmp.getVariable9() != null)
                    ? datAnalisisCostosTmp.getVariable9() : null);
                datAnalisisCostosDTO2.setAlternativaStaId_AlternativaSta((datAnalisisCostosTmp.getAlternativaSta()
                                                                                              .getAlternativaStaId() != null)
                    ? datAnalisisCostosTmp.getAlternativaSta()
                                          .getAlternativaStaId() : null);
                datAnalisisCostosDTO2.setListaCostosId_ListaCostos((datAnalisisCostosTmp.getListaCostos()
                                                                                        .getListaCostosId() != null)
                    ? datAnalisisCostosTmp.getListaCostos().getListaCostosId()
                    : null);

                if (datAnalisisCostosTmp.getProyecto() != null) {
                    datAnalisisCostosDTO2.setProyectoId_Proyecto(datAnalisisCostosTmp.getProyecto()
                                                                                     .getProyectoId());
                } else {
                    datAnalisisCostosDTO2.setProyectoId_Proyecto(null);
                }

                datAnalisisCostosDTO.add(datAnalisisCostosDTO2);
            }

            return datAnalisisCostosDTO;
        } catch (Exception e) {
            throw e;
        }
    }

    @Transactional(readOnly = true)
    public DatAnalisisCostos getDatAnalisisCostos(Long datAnalisisCostosId)
        throws Exception {
        log.debug("getting DatAnalisisCostos instance");

        DatAnalisisCostos entity = null;

        try {
            entity = datAnalisisCostosDAO.findById(datAnalisisCostosId);
        } catch (Exception e) {
            log.error("get DatAnalisisCostos failed", e);
            throw new ZMessManager().new FindingException("DatAnalisisCostos");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public List<DatAnalisisCostos> findPageDatAnalisisCostos(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception {
        List<DatAnalisisCostos> entity = null;

        try {
            entity = datAnalisisCostosDAO.findPage(sortColumnName,
                    sortAscending, startRow, maxResults);
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "DatAnalisisCostos Count");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public Long findTotalNumberDatAnalisisCostos() throws Exception {
        Long entity = null;

        try {
            entity = datAnalisisCostosDAO.count();
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "DatAnalisisCostos Count");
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
    public List<DatAnalisisCostos> findByCriteria(Object[] variables,
        Object[] variablesBetween, Object[] variablesBetweenDates)
        throws Exception {
        List<DatAnalisisCostos> list = new ArrayList<DatAnalisisCostos>();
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
            list = datAnalisisCostosDAO.findByCriteria(where);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        } finally {
        }

        return list;
    }
}
