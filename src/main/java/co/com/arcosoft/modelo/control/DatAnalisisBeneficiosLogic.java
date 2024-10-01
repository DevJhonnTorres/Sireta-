package co.com.arcosoft.modelo.control;

import co.com.arcosoft.dataaccess.dao.*;
import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.DatAnalisisBeneficiosDTO;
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
@Service("DatAnalisisBeneficiosLogic")
public class DatAnalisisBeneficiosLogic implements IDatAnalisisBeneficiosLogic {
    private static final Logger log = LoggerFactory.getLogger(DatAnalisisBeneficiosLogic.class);

    /**
     * DAO injected by Spring that manages DatAnalisisBeneficios entities
     *
     */
    @Autowired
    private IDatAnalisisBeneficiosDAO datAnalisisBeneficiosDAO;

    /**
    * Logic injected by Spring that manages AlternativaSta entities
    *
    */
    @Autowired
    IAlternativaStaLogic logicAlternativaSta1;

    /**
    * Logic injected by Spring that manages ListaBeneficios entities
    *
    */
    @Autowired
    IListaBeneficiosLogic logicListaBeneficios2;

    /**
    * Logic injected by Spring that manages Proyecto entities
    *
    */
    @Autowired
    IProyectoLogic logicProyecto3;

    @Transactional(readOnly = true)
    public List<DatAnalisisBeneficios> getDatAnalisisBeneficios()
        throws Exception {
        log.debug("finding all DatAnalisisBeneficios instances");

        List<DatAnalisisBeneficios> list = new ArrayList<DatAnalisisBeneficios>();

        try {
            list = datAnalisisBeneficiosDAO.findAll();
        } catch (Exception e) {
            log.error("finding all DatAnalisisBeneficios failed", e);
            throw new ZMessManager().new GettingException(ZMessManager.ALL +
                "DatAnalisisBeneficios");
        } finally {
        }

        return list;
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void saveDatAnalisisBeneficios(DatAnalisisBeneficios entity)
        throws Exception {
        log.debug("saving DatAnalisisBeneficios instance");

        try {
            if (entity.getAlternativaSta() == null) {
                throw new ZMessManager().new ForeignException("alternativaSta");
            }

            if (entity.getListaBeneficios() == null) {
                throw new ZMessManager().new ForeignException("listaBeneficios");
            }

            if (entity.getProyecto() == null) {
                throw new ZMessManager().new ForeignException("proyecto");
            }

            if ((entity.getEstado() != null) &&
                    (Utilities.checkWordAndCheckWithlength(entity.getEstado(), 1) == false)) {
                throw new ZMessManager().new NotValidFormatException("estado");
            }

            if ((entity.getTotalBeneficios() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTotalBeneficios(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "totalBeneficios");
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

            if (entity.getListaBeneficios().getListaBeneficiosId() == null) {
                throw new ZMessManager().new EmptyFieldException(
                    "listaBeneficiosId_ListaBeneficios");
            }

            if (entity.getProyecto().getProyectoId() == null) {
                throw new ZMessManager().new EmptyFieldException(
                    "proyectoId_Proyecto");
            }

         
            datAnalisisBeneficiosDAO.save(entity);

            log.debug("save DatAnalisisBeneficios successful");
        } catch (Exception e) {
            log.error("save DatAnalisisBeneficios failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void deleteDatAnalisisBeneficios(DatAnalisisBeneficios entity)
        throws Exception {
        log.debug("deleting DatAnalisisBeneficios instance");

        if (entity == null) {
            throw new ZMessManager().new NullEntityExcepcion(
                "DatAnalisisBeneficios");
        }

        if (entity.getDatAnalisisBeneficiosId() == null) {
            throw new ZMessManager().new EmptyFieldException(
                "datAnalisisBeneficiosId");
        }

        try {
            datAnalisisBeneficiosDAO.delete(entity);

            log.debug("delete DatAnalisisBeneficios successful");
        } catch (Exception e) {
            log.error("delete DatAnalisisBeneficios failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void updateDatAnalisisBeneficios(DatAnalisisBeneficios entity)
        throws Exception {
        log.debug("updating DatAnalisisBeneficios instance");

        try {
            if (entity == null) {
                throw new ZMessManager().new NullEntityExcepcion(
                    "DatAnalisisBeneficios");
            }

            if (entity.getAlternativaSta() == null) {
                throw new ZMessManager().new ForeignException("alternativaSta");
            }

            if (entity.getListaBeneficios() == null) {
                throw new ZMessManager().new ForeignException("listaBeneficios");
            }

            if (entity.getProyecto() == null) {
                throw new ZMessManager().new ForeignException("proyecto");
            }

            if ((entity.getEstado() != null) &&
                    (Utilities.checkWordAndCheckWithlength(entity.getEstado(), 1) == false)) {
                throw new ZMessManager().new NotValidFormatException("estado");
            }

            if ((entity.getTotalBeneficios() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTotalBeneficios(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "totalBeneficios");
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

            if (entity.getListaBeneficios().getListaBeneficiosId() == null) {
                throw new ZMessManager().new EmptyFieldException(
                    "listaBeneficiosId_ListaBeneficios");
            }

            if (entity.getProyecto().getProyectoId() == null) {
                throw new ZMessManager().new EmptyFieldException(
                    "proyectoId_Proyecto");
            }

            datAnalisisBeneficiosDAO.update(entity);

            log.debug("update DatAnalisisBeneficios successful");
        } catch (Exception e) {
            log.error("update DatAnalisisBeneficios failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = true)
    public List<DatAnalisisBeneficiosDTO> getDataDatAnalisisBeneficios()
        throws Exception {
        try {
            List<DatAnalisisBeneficios> datAnalisisBeneficios = datAnalisisBeneficiosDAO.findAll();

            List<DatAnalisisBeneficiosDTO> datAnalisisBeneficiosDTO = new ArrayList<DatAnalisisBeneficiosDTO>();

            for (DatAnalisisBeneficios datAnalisisBeneficiosTmp : datAnalisisBeneficios) {
                DatAnalisisBeneficiosDTO datAnalisisBeneficiosDTO2 = new DatAnalisisBeneficiosDTO();

                datAnalisisBeneficiosDTO2.setDatAnalisisBeneficiosId(datAnalisisBeneficiosTmp.getDatAnalisisBeneficiosId());
                datAnalisisBeneficiosDTO2.setCompania((datAnalisisBeneficiosTmp.getCompania() != null)
                    ? datAnalisisBeneficiosTmp.getCompania() : null);
                datAnalisisBeneficiosDTO2.setEstado((datAnalisisBeneficiosTmp.getEstado() != null)
                    ? datAnalisisBeneficiosTmp.getEstado() : null);
                datAnalisisBeneficiosDTO2.setFechaCreacion(datAnalisisBeneficiosTmp.getFechaCreacion());
                datAnalisisBeneficiosDTO2.setFechaModificacion(datAnalisisBeneficiosTmp.getFechaModificacion());
                datAnalisisBeneficiosDTO2.setTotalBeneficios((datAnalisisBeneficiosTmp.getTotalBeneficios() != null)
                    ? datAnalisisBeneficiosTmp.getTotalBeneficios() : null);
                datAnalisisBeneficiosDTO2.setUsuarioDigitacion((datAnalisisBeneficiosTmp.getUsuarioDigitacion() != null)
                    ? datAnalisisBeneficiosTmp.getUsuarioDigitacion() : null);
                datAnalisisBeneficiosDTO2.setVariable1((datAnalisisBeneficiosTmp.getVariable1() != null)
                    ? datAnalisisBeneficiosTmp.getVariable1() : null);
                datAnalisisBeneficiosDTO2.setVariable10((datAnalisisBeneficiosTmp.getVariable10() != null)
                    ? datAnalisisBeneficiosTmp.getVariable10() : null);
                datAnalisisBeneficiosDTO2.setVariable11((datAnalisisBeneficiosTmp.getVariable11() != null)
                    ? datAnalisisBeneficiosTmp.getVariable11() : null);
                datAnalisisBeneficiosDTO2.setVariable12((datAnalisisBeneficiosTmp.getVariable12() != null)
                    ? datAnalisisBeneficiosTmp.getVariable12() : null);
                datAnalisisBeneficiosDTO2.setVariable13((datAnalisisBeneficiosTmp.getVariable13() != null)
                    ? datAnalisisBeneficiosTmp.getVariable13() : null);
                datAnalisisBeneficiosDTO2.setVariable14((datAnalisisBeneficiosTmp.getVariable14() != null)
                    ? datAnalisisBeneficiosTmp.getVariable14() : null);
                datAnalisisBeneficiosDTO2.setVariable15((datAnalisisBeneficiosTmp.getVariable15() != null)
                    ? datAnalisisBeneficiosTmp.getVariable15() : null);
                datAnalisisBeneficiosDTO2.setVariable16((datAnalisisBeneficiosTmp.getVariable16() != null)
                    ? datAnalisisBeneficiosTmp.getVariable16() : null);
                datAnalisisBeneficiosDTO2.setVariable17((datAnalisisBeneficiosTmp.getVariable17() != null)
                    ? datAnalisisBeneficiosTmp.getVariable17() : null);
                datAnalisisBeneficiosDTO2.setVariable18((datAnalisisBeneficiosTmp.getVariable18() != null)
                    ? datAnalisisBeneficiosTmp.getVariable18() : null);
                datAnalisisBeneficiosDTO2.setVariable19((datAnalisisBeneficiosTmp.getVariable19() != null)
                    ? datAnalisisBeneficiosTmp.getVariable19() : null);
                datAnalisisBeneficiosDTO2.setVariable2((datAnalisisBeneficiosTmp.getVariable2() != null)
                    ? datAnalisisBeneficiosTmp.getVariable2() : null);
                datAnalisisBeneficiosDTO2.setVariable20((datAnalisisBeneficiosTmp.getVariable20() != null)
                    ? datAnalisisBeneficiosTmp.getVariable20() : null);
                datAnalisisBeneficiosDTO2.setVariable21((datAnalisisBeneficiosTmp.getVariable21() != null)
                    ? datAnalisisBeneficiosTmp.getVariable21() : null);
                datAnalisisBeneficiosDTO2.setVariable22((datAnalisisBeneficiosTmp.getVariable22() != null)
                    ? datAnalisisBeneficiosTmp.getVariable22() : null);
                datAnalisisBeneficiosDTO2.setVariable23((datAnalisisBeneficiosTmp.getVariable23() != null)
                    ? datAnalisisBeneficiosTmp.getVariable23() : null);
                datAnalisisBeneficiosDTO2.setVariable24((datAnalisisBeneficiosTmp.getVariable24() != null)
                    ? datAnalisisBeneficiosTmp.getVariable24() : null);
                datAnalisisBeneficiosDTO2.setVariable25((datAnalisisBeneficiosTmp.getVariable25() != null)
                    ? datAnalisisBeneficiosTmp.getVariable25() : null);
                datAnalisisBeneficiosDTO2.setVariable26((datAnalisisBeneficiosTmp.getVariable26() != null)
                    ? datAnalisisBeneficiosTmp.getVariable26() : null);
                datAnalisisBeneficiosDTO2.setVariable27((datAnalisisBeneficiosTmp.getVariable27() != null)
                    ? datAnalisisBeneficiosTmp.getVariable27() : null);
                datAnalisisBeneficiosDTO2.setVariable28((datAnalisisBeneficiosTmp.getVariable28() != null)
                    ? datAnalisisBeneficiosTmp.getVariable28() : null);
                datAnalisisBeneficiosDTO2.setVariable29((datAnalisisBeneficiosTmp.getVariable29() != null)
                    ? datAnalisisBeneficiosTmp.getVariable29() : null);
                datAnalisisBeneficiosDTO2.setVariable3((datAnalisisBeneficiosTmp.getVariable3() != null)
                    ? datAnalisisBeneficiosTmp.getVariable3() : null);
                datAnalisisBeneficiosDTO2.setVariable30((datAnalisisBeneficiosTmp.getVariable30() != null)
                    ? datAnalisisBeneficiosTmp.getVariable30() : null);
                datAnalisisBeneficiosDTO2.setVariable4((datAnalisisBeneficiosTmp.getVariable4() != null)
                    ? datAnalisisBeneficiosTmp.getVariable4() : null);
                datAnalisisBeneficiosDTO2.setVariable5((datAnalisisBeneficiosTmp.getVariable5() != null)
                    ? datAnalisisBeneficiosTmp.getVariable5() : null);
                datAnalisisBeneficiosDTO2.setVariable6((datAnalisisBeneficiosTmp.getVariable6() != null)
                    ? datAnalisisBeneficiosTmp.getVariable6() : null);
                datAnalisisBeneficiosDTO2.setVariable7((datAnalisisBeneficiosTmp.getVariable7() != null)
                    ? datAnalisisBeneficiosTmp.getVariable7() : null);
                datAnalisisBeneficiosDTO2.setVariable8((datAnalisisBeneficiosTmp.getVariable8() != null)
                    ? datAnalisisBeneficiosTmp.getVariable8() : null);
                datAnalisisBeneficiosDTO2.setVariable9((datAnalisisBeneficiosTmp.getVariable9() != null)
                    ? datAnalisisBeneficiosTmp.getVariable9() : null);
                datAnalisisBeneficiosDTO2.setAlternativaStaId_AlternativaSta((datAnalisisBeneficiosTmp.getAlternativaSta()
                                                                                                      .getAlternativaStaId() != null)
                    ? datAnalisisBeneficiosTmp.getAlternativaSta()
                                              .getAlternativaStaId() : null);
                datAnalisisBeneficiosDTO2.setListaBeneficiosId_ListaBeneficios((datAnalisisBeneficiosTmp.getListaBeneficios()
                                                                                                        .getListaBeneficiosId() != null)
                    ? datAnalisisBeneficiosTmp.getListaBeneficios()
                                              .getListaBeneficiosId() : null);

                if (datAnalisisBeneficiosTmp.getProyecto() != null) {
                    datAnalisisBeneficiosDTO2.setProyectoId_Proyecto(datAnalisisBeneficiosTmp.getProyecto()
                                                                                             .getProyectoId());
                } else {
                    datAnalisisBeneficiosDTO2.setProyectoId_Proyecto(null);
                }

                datAnalisisBeneficiosDTO.add(datAnalisisBeneficiosDTO2);
            }

            return datAnalisisBeneficiosDTO;
        } catch (Exception e) {
            throw e;
        }
    }

    @Transactional(readOnly = true)
    public DatAnalisisBeneficios getDatAnalisisBeneficios(
        Long datAnalisisBeneficiosId) throws Exception {
        log.debug("getting DatAnalisisBeneficios instance");

        DatAnalisisBeneficios entity = null;

        try {
            entity = datAnalisisBeneficiosDAO.findById(datAnalisisBeneficiosId);
        } catch (Exception e) {
            log.error("get DatAnalisisBeneficios failed", e);
            throw new ZMessManager().new FindingException(
                "DatAnalisisBeneficios");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public List<DatAnalisisBeneficios> findPageDatAnalisisBeneficios(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception {
        List<DatAnalisisBeneficios> entity = null;

        try {
            entity = datAnalisisBeneficiosDAO.findPage(sortColumnName,
                    sortAscending, startRow, maxResults);
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "DatAnalisisBeneficios Count");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public Long findTotalNumberDatAnalisisBeneficios()
        throws Exception {
        Long entity = null;

        try {
            entity = datAnalisisBeneficiosDAO.count();
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "DatAnalisisBeneficios Count");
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
    public List<DatAnalisisBeneficios> findByCriteria(Object[] variables,
        Object[] variablesBetween, Object[] variablesBetweenDates)
        throws Exception {
        List<DatAnalisisBeneficios> list = new ArrayList<DatAnalisisBeneficios>();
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
            list = datAnalisisBeneficiosDAO.findByCriteria(where);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        } finally {
        }

        return list;
    }
}
