package co.com.arcosoft.modelo.control;

import co.com.arcosoft.dataaccess.dao.*;
import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.AlternativaCostosDTO;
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
@Service("AlternativaCostosLogic")
public class AlternativaCostosLogic implements IAlternativaCostosLogic {
    private static final Logger log = LoggerFactory.getLogger(AlternativaCostosLogic.class);

    /**
     * DAO injected by Spring that manages AlternativaCostos entities
     *
     */
    @Autowired
    private IAlternativaCostosDAO alternativaCostosDAO;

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

    @Transactional(readOnly = true)
    public List<AlternativaCostos> getAlternativaCostos()
        throws Exception {
        log.debug("finding all AlternativaCostos instances");

        List<AlternativaCostos> list = new ArrayList<AlternativaCostos>();

        try {
            list = alternativaCostosDAO.findAll();
        } catch (Exception e) {
            log.error("finding all AlternativaCostos failed", e);
            throw new ZMessManager().new GettingException(ZMessManager.ALL +
                "AlternativaCostos");
        } finally {
        }

        return list;
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void saveAlternativaCostos(AlternativaCostos entity)
        throws Exception {
        log.debug("saving AlternativaCostos instance");

        try {
            if (entity.getAlternativaSta() == null) {
                throw new ZMessManager().new ForeignException("alternativaSta");
            }

            if (entity.getListaCostos() == null) {
                throw new ZMessManager().new ForeignException("listaCostos");
            }

            if ((entity.getTasaProyeccionVpn() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTasaProyeccionVpn(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tasaProyeccionVpn");
            }

            if ((entity.getValorAnio0() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio0(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio0");
            }

            if ((entity.getValorAnio1() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio1(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio1");
            }

            if ((entity.getValorAnio10() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio10(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio10");
            }

            if ((entity.getValorAnio11() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio11(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio11");
            }

            if ((entity.getValorAnio12() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio12(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio12");
            }

            if ((entity.getValorAnio13() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio13(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio13");
            }

            if ((entity.getValorAnio14() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio14(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio14");
            }

            if ((entity.getValorAnio15() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio15(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio15");
            }

            if ((entity.getValorAnio16() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio16(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio16");
            }

            if ((entity.getValorAnio17() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio17(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio17");
            }

            if ((entity.getValorAnio18() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio18(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio18");
            }

            if ((entity.getValorAnio19() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio19(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio19");
            }

            if ((entity.getValorAnio2() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio2(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio2");
            }

            if ((entity.getValorAnio20() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio20(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio20");
            }

            if ((entity.getValorAnio21() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio21(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio21");
            }

            if ((entity.getValorAnio22() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio22(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio22");
            }

            if ((entity.getValorAnio23() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio23(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio23");
            }

            if ((entity.getValorAnio24() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio24(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio24");
            }

            if ((entity.getValorAnio25() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio25(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio25");
            }

            if ((entity.getValorAnio26() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio26(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio26");
            }

            if ((entity.getValorAnio27() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio27(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio27");
            }

            if ((entity.getValorAnio28() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio28(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio28");
            }

            if ((entity.getValorAnio29() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio29(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio29");
            }

            if ((entity.getValorAnio3() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio3(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio3");
            }

            if ((entity.getValorAnio4() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio4(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio4");
            }

            if ((entity.getValorAnio5() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio5(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio5");
            }

            if ((entity.getValorAnio6() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio6(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio6");
            }

            if ((entity.getValorAnio7() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio7(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio7");
            }

            if ((entity.getValorAnio8() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio8(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio8");
            }

            if ((entity.getValorAnio9() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio9(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio9");
            }

            if ((entity.getValorTotalCostos() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorTotalCostos(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorTotalCostos");
            }

            if ((entity.getValorVpn() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorVpn(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("valorVpn");
            }

            if (entity.getAlternativaSta().getAlternativaStaId() == null) {
                throw new ZMessManager().new EmptyFieldException(
                    "alternativaStaId_AlternativaSta");
            }

       

            alternativaCostosDAO.save(entity);

            log.debug("save AlternativaCostos successful");
        } catch (Exception e) {
            log.error("save AlternativaCostos failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void deleteAlternativaCostos(AlternativaCostos entity)
        throws Exception {
        log.debug("deleting AlternativaCostos instance");

        if (entity == null) {
            throw new ZMessManager().new NullEntityExcepcion(
                "AlternativaCostos");
        }

        if (entity.getAlternativaCostosId() == null) {
            throw new ZMessManager().new EmptyFieldException(
                "alternativaCostosId");
        }

        try {
            alternativaCostosDAO.delete(entity);

            log.debug("delete AlternativaCostos successful");
        } catch (Exception e) {
            log.error("delete AlternativaCostos failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void updateAlternativaCostos(AlternativaCostos entity)
        throws Exception {
        log.debug("updating AlternativaCostos instance");

        try {
            if (entity == null) {
                throw new ZMessManager().new NullEntityExcepcion(
                    "AlternativaCostos");
            }

            if (entity.getAlternativaSta() == null) {
                throw new ZMessManager().new ForeignException("alternativaSta");
            }

            if (entity.getListaCostos() == null) {
                throw new ZMessManager().new ForeignException("listaCostos");
            }

            if ((entity.getTasaProyeccionVpn() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getTasaProyeccionVpn(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "tasaProyeccionVpn");
            }

            if ((entity.getValorAnio0() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio0(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio0");
            }

            if ((entity.getValorAnio1() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio1(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio1");
            }

            if ((entity.getValorAnio10() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio10(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio10");
            }

            if ((entity.getValorAnio11() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio11(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio11");
            }

            if ((entity.getValorAnio12() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio12(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio12");
            }

            if ((entity.getValorAnio13() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio13(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio13");
            }

            if ((entity.getValorAnio14() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio14(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio14");
            }

            if ((entity.getValorAnio15() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio15(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio15");
            }

            if ((entity.getValorAnio16() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio16(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio16");
            }

            if ((entity.getValorAnio17() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio17(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio17");
            }

            if ((entity.getValorAnio18() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio18(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio18");
            }

            if ((entity.getValorAnio19() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio19(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio19");
            }

            if ((entity.getValorAnio2() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio2(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio2");
            }

            if ((entity.getValorAnio20() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio20(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio20");
            }

            if ((entity.getValorAnio21() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio21(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio21");
            }

            if ((entity.getValorAnio22() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio22(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio22");
            }

            if ((entity.getValorAnio23() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio23(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio23");
            }

            if ((entity.getValorAnio24() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio24(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio24");
            }

            if ((entity.getValorAnio25() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio25(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio25");
            }

            if ((entity.getValorAnio26() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio26(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio26");
            }

            if ((entity.getValorAnio27() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio27(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio27");
            }

            if ((entity.getValorAnio28() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio28(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio28");
            }

            if ((entity.getValorAnio29() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio29(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio29");
            }

            if ((entity.getValorAnio3() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio3(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio3");
            }

            if ((entity.getValorAnio4() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio4(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio4");
            }

            if ((entity.getValorAnio5() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio5(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio5");
            }

            if ((entity.getValorAnio6() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio6(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio6");
            }

            if ((entity.getValorAnio7() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio7(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio7");
            }

            if ((entity.getValorAnio8() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio8(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio8");
            }

            if ((entity.getValorAnio9() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorAnio9(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorAnio9");
            }

            if ((entity.getValorTotalCostos() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorTotalCostos(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorTotalCostos");
            }

            if ((entity.getValorVpn() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorVpn(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("valorVpn");
            }

            if (entity.getAlternativaSta().getAlternativaStaId() == null) {
                throw new ZMessManager().new EmptyFieldException(
                    "alternativaStaId_AlternativaSta");
            }

         

            alternativaCostosDAO.update(entity);

            log.debug("update AlternativaCostos successful");
        } catch (Exception e) {
            log.error("update AlternativaCostos failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = true)
    public List<AlternativaCostosDTO> getDataAlternativaCostos()
        throws Exception {
        try {
            List<AlternativaCostos> alternativaCostos = alternativaCostosDAO.findAll();

            List<AlternativaCostosDTO> alternativaCostosDTO = new ArrayList<AlternativaCostosDTO>();

            for (AlternativaCostos alternativaCostosTmp : alternativaCostos) {
                AlternativaCostosDTO alternativaCostosDTO2 = new AlternativaCostosDTO();

                alternativaCostosDTO2.setAlternativaCostosId(alternativaCostosTmp.getAlternativaCostosId());
                alternativaCostosDTO2.setFechaCreacion(alternativaCostosTmp.getFechaCreacion());
                alternativaCostosDTO2.setFechaModificacion(alternativaCostosTmp.getFechaModificacion());
                alternativaCostosDTO2.setTasaProyeccionVpn((alternativaCostosTmp.getTasaProyeccionVpn() != null)
                    ? alternativaCostosTmp.getTasaProyeccionVpn() : null);
                alternativaCostosDTO2.setUsuarioCreacion((alternativaCostosTmp.getUsuarioCreacion() != null)
                    ? alternativaCostosTmp.getUsuarioCreacion() : null);
                alternativaCostosDTO2.setUsuarioModificacion((alternativaCostosTmp.getUsuarioModificacion() != null)
                    ? alternativaCostosTmp.getUsuarioModificacion() : null);
                alternativaCostosDTO2.setValorAnio0((alternativaCostosTmp.getValorAnio0() != null)
                    ? alternativaCostosTmp.getValorAnio0() : null);
                alternativaCostosDTO2.setValorAnio1((alternativaCostosTmp.getValorAnio1() != null)
                    ? alternativaCostosTmp.getValorAnio1() : null);
                alternativaCostosDTO2.setValorAnio10((alternativaCostosTmp.getValorAnio10() != null)
                    ? alternativaCostosTmp.getValorAnio10() : null);
                alternativaCostosDTO2.setValorAnio11((alternativaCostosTmp.getValorAnio11() != null)
                    ? alternativaCostosTmp.getValorAnio11() : null);
                alternativaCostosDTO2.setValorAnio12((alternativaCostosTmp.getValorAnio12() != null)
                    ? alternativaCostosTmp.getValorAnio12() : null);
                alternativaCostosDTO2.setValorAnio13((alternativaCostosTmp.getValorAnio13() != null)
                    ? alternativaCostosTmp.getValorAnio13() : null);
                alternativaCostosDTO2.setValorAnio14((alternativaCostosTmp.getValorAnio14() != null)
                    ? alternativaCostosTmp.getValorAnio14() : null);
                alternativaCostosDTO2.setValorAnio15((alternativaCostosTmp.getValorAnio15() != null)
                    ? alternativaCostosTmp.getValorAnio15() : null);
                alternativaCostosDTO2.setValorAnio16((alternativaCostosTmp.getValorAnio16() != null)
                    ? alternativaCostosTmp.getValorAnio16() : null);
                alternativaCostosDTO2.setValorAnio17((alternativaCostosTmp.getValorAnio17() != null)
                    ? alternativaCostosTmp.getValorAnio17() : null);
                alternativaCostosDTO2.setValorAnio18((alternativaCostosTmp.getValorAnio18() != null)
                    ? alternativaCostosTmp.getValorAnio18() : null);
                alternativaCostosDTO2.setValorAnio19((alternativaCostosTmp.getValorAnio19() != null)
                    ? alternativaCostosTmp.getValorAnio19() : null);
                alternativaCostosDTO2.setValorAnio2((alternativaCostosTmp.getValorAnio2() != null)
                    ? alternativaCostosTmp.getValorAnio2() : null);
                alternativaCostosDTO2.setValorAnio20((alternativaCostosTmp.getValorAnio20() != null)
                    ? alternativaCostosTmp.getValorAnio20() : null);
                alternativaCostosDTO2.setValorAnio21((alternativaCostosTmp.getValorAnio21() != null)
                    ? alternativaCostosTmp.getValorAnio21() : null);
                alternativaCostosDTO2.setValorAnio22((alternativaCostosTmp.getValorAnio22() != null)
                    ? alternativaCostosTmp.getValorAnio22() : null);
                alternativaCostosDTO2.setValorAnio23((alternativaCostosTmp.getValorAnio23() != null)
                    ? alternativaCostosTmp.getValorAnio23() : null);
                alternativaCostosDTO2.setValorAnio24((alternativaCostosTmp.getValorAnio24() != null)
                    ? alternativaCostosTmp.getValorAnio24() : null);
                alternativaCostosDTO2.setValorAnio25((alternativaCostosTmp.getValorAnio25() != null)
                    ? alternativaCostosTmp.getValorAnio25() : null);
                alternativaCostosDTO2.setValorAnio26((alternativaCostosTmp.getValorAnio26() != null)
                    ? alternativaCostosTmp.getValorAnio26() : null);
                alternativaCostosDTO2.setValorAnio27((alternativaCostosTmp.getValorAnio27() != null)
                    ? alternativaCostosTmp.getValorAnio27() : null);
                alternativaCostosDTO2.setValorAnio28((alternativaCostosTmp.getValorAnio28() != null)
                    ? alternativaCostosTmp.getValorAnio28() : null);
                alternativaCostosDTO2.setValorAnio29((alternativaCostosTmp.getValorAnio29() != null)
                    ? alternativaCostosTmp.getValorAnio29() : null);
                alternativaCostosDTO2.setValorAnio3((alternativaCostosTmp.getValorAnio3() != null)
                    ? alternativaCostosTmp.getValorAnio3() : null);
                alternativaCostosDTO2.setValorAnio4((alternativaCostosTmp.getValorAnio4() != null)
                    ? alternativaCostosTmp.getValorAnio4() : null);
                alternativaCostosDTO2.setValorAnio5((alternativaCostosTmp.getValorAnio5() != null)
                    ? alternativaCostosTmp.getValorAnio5() : null);
                alternativaCostosDTO2.setValorAnio6((alternativaCostosTmp.getValorAnio6() != null)
                    ? alternativaCostosTmp.getValorAnio6() : null);
                alternativaCostosDTO2.setValorAnio7((alternativaCostosTmp.getValorAnio7() != null)
                    ? alternativaCostosTmp.getValorAnio7() : null);
                alternativaCostosDTO2.setValorAnio8((alternativaCostosTmp.getValorAnio8() != null)
                    ? alternativaCostosTmp.getValorAnio8() : null);
                alternativaCostosDTO2.setValorAnio9((alternativaCostosTmp.getValorAnio9() != null)
                    ? alternativaCostosTmp.getValorAnio9() : null);
                alternativaCostosDTO2.setValorTotalCostos((alternativaCostosTmp.getValorTotalCostos() != null)
                    ? alternativaCostosTmp.getValorTotalCostos() : null);
                alternativaCostosDTO2.setValorVpn((alternativaCostosTmp.getValorVpn() != null)
                    ? alternativaCostosTmp.getValorVpn() : null);
                alternativaCostosDTO2.setAlternativaStaId_AlternativaSta((alternativaCostosTmp.getAlternativaSta()
                                                                                              .getAlternativaStaId() != null)
                    ? alternativaCostosTmp.getAlternativaSta()
                                          .getAlternativaStaId() : null);
                alternativaCostosDTO2.setListaCostosId_ListaCostos((alternativaCostosTmp.getListaCostos()
                                                                                         != null)
                    ? alternativaCostosTmp.getListaCostos()
                    : null);
                alternativaCostosDTO.add(alternativaCostosDTO2);
            }

            return alternativaCostosDTO;
        } catch (Exception e) {
            throw e;
        }
    }

    @Transactional(readOnly = true)
    public AlternativaCostos getAlternativaCostos(Long alternativaCostosId)
        throws Exception {
        log.debug("getting AlternativaCostos instance");

        AlternativaCostos entity = null;

        try {
            entity = alternativaCostosDAO.findById(alternativaCostosId);
        } catch (Exception e) {
            log.error("get AlternativaCostos failed", e);
            throw new ZMessManager().new FindingException("AlternativaCostos");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public List<AlternativaCostos> findPageAlternativaCostos(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception {
        List<AlternativaCostos> entity = null;

        try {
            entity = alternativaCostosDAO.findPage(sortColumnName,
                    sortAscending, startRow, maxResults);
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "AlternativaCostos Count");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public Long findTotalNumberAlternativaCostos() throws Exception {
        Long entity = null;

        try {
            entity = alternativaCostosDAO.count();
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "AlternativaCostos Count");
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
    public List<AlternativaCostos> findByCriteria(Object[] variables,
        Object[] variablesBetween, Object[] variablesBetweenDates)
        throws Exception {
        List<AlternativaCostos> list = new ArrayList<AlternativaCostos>();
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
            list = alternativaCostosDAO.findByCriteria(where);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        } finally {
        }

        return list;
    }
    
    @Transactional(readOnly = true)
    public List<AlternativaCostosDTO> getDataAlternativaCostosByAlternativa(Long id)
        throws Exception {
        try {
            List<AlternativaCostos> alternativaCostos = alternativaCostosDAO.findByCriteria("alternativaSta.alternativaStaId=" +id);

            List<AlternativaCostosDTO> alternativaCostosDTO = new ArrayList<AlternativaCostosDTO>();

            for (AlternativaCostos alternativaCostosTmp : alternativaCostos) {
                AlternativaCostosDTO alternativaCostosDTO2 = new AlternativaCostosDTO();

                alternativaCostosDTO2.setAlternativaCostosId(alternativaCostosTmp.getAlternativaCostosId());
                alternativaCostosDTO2.setFechaCreacion(alternativaCostosTmp.getFechaCreacion());
                alternativaCostosDTO2.setFechaModificacion(alternativaCostosTmp.getFechaModificacion());
                alternativaCostosDTO2.setTasaProyeccionVpn((alternativaCostosTmp.getTasaProyeccionVpn() != null)
                    ? alternativaCostosTmp.getTasaProyeccionVpn() : null);
                alternativaCostosDTO2.setUsuarioCreacion((alternativaCostosTmp.getUsuarioCreacion() != null)
                    ? alternativaCostosTmp.getUsuarioCreacion() : null);
                alternativaCostosDTO2.setUsuarioModificacion((alternativaCostosTmp.getUsuarioModificacion() != null)
                    ? alternativaCostosTmp.getUsuarioModificacion() : null);
                alternativaCostosDTO2.setValorAnio0((alternativaCostosTmp.getValorAnio0() != null)
                    ? alternativaCostosTmp.getValorAnio0() : null);
                alternativaCostosDTO2.setValorAnio1((alternativaCostosTmp.getValorAnio1() != null)
                    ? alternativaCostosTmp.getValorAnio1() : null);
                alternativaCostosDTO2.setValorAnio10((alternativaCostosTmp.getValorAnio10() != null)
                    ? alternativaCostosTmp.getValorAnio10() : null);
                alternativaCostosDTO2.setValorAnio11((alternativaCostosTmp.getValorAnio11() != null)
                    ? alternativaCostosTmp.getValorAnio11() : null);
                alternativaCostosDTO2.setValorAnio12((alternativaCostosTmp.getValorAnio12() != null)
                    ? alternativaCostosTmp.getValorAnio12() : null);
                alternativaCostosDTO2.setValorAnio13((alternativaCostosTmp.getValorAnio13() != null)
                    ? alternativaCostosTmp.getValorAnio13() : null);
                alternativaCostosDTO2.setValorAnio14((alternativaCostosTmp.getValorAnio14() != null)
                    ? alternativaCostosTmp.getValorAnio14() : null);
                alternativaCostosDTO2.setValorAnio15((alternativaCostosTmp.getValorAnio15() != null)
                    ? alternativaCostosTmp.getValorAnio15() : null);
                alternativaCostosDTO2.setValorAnio16((alternativaCostosTmp.getValorAnio16() != null)
                    ? alternativaCostosTmp.getValorAnio16() : null);
                alternativaCostosDTO2.setValorAnio17((alternativaCostosTmp.getValorAnio17() != null)
                    ? alternativaCostosTmp.getValorAnio17() : null);
                alternativaCostosDTO2.setValorAnio18((alternativaCostosTmp.getValorAnio18() != null)
                    ? alternativaCostosTmp.getValorAnio18() : null);
                alternativaCostosDTO2.setValorAnio19((alternativaCostosTmp.getValorAnio19() != null)
                    ? alternativaCostosTmp.getValorAnio19() : null);
                alternativaCostosDTO2.setValorAnio2((alternativaCostosTmp.getValorAnio2() != null)
                    ? alternativaCostosTmp.getValorAnio2() : null);
                alternativaCostosDTO2.setValorAnio20((alternativaCostosTmp.getValorAnio20() != null)
                    ? alternativaCostosTmp.getValorAnio20() : null);
                alternativaCostosDTO2.setValorAnio21((alternativaCostosTmp.getValorAnio21() != null)
                    ? alternativaCostosTmp.getValorAnio21() : null);
                alternativaCostosDTO2.setValorAnio22((alternativaCostosTmp.getValorAnio22() != null)
                    ? alternativaCostosTmp.getValorAnio22() : null);
                alternativaCostosDTO2.setValorAnio23((alternativaCostosTmp.getValorAnio23() != null)
                    ? alternativaCostosTmp.getValorAnio23() : null);
                alternativaCostosDTO2.setValorAnio24((alternativaCostosTmp.getValorAnio24() != null)
                    ? alternativaCostosTmp.getValorAnio24() : null);
                alternativaCostosDTO2.setValorAnio25((alternativaCostosTmp.getValorAnio25() != null)
                    ? alternativaCostosTmp.getValorAnio25() : null);
                alternativaCostosDTO2.setValorAnio26((alternativaCostosTmp.getValorAnio26() != null)
                    ? alternativaCostosTmp.getValorAnio26() : null);
                alternativaCostosDTO2.setValorAnio27((alternativaCostosTmp.getValorAnio27() != null)
                    ? alternativaCostosTmp.getValorAnio27() : null);
                alternativaCostosDTO2.setValorAnio28((alternativaCostosTmp.getValorAnio28() != null)
                    ? alternativaCostosTmp.getValorAnio28() : null);
                alternativaCostosDTO2.setValorAnio29((alternativaCostosTmp.getValorAnio29() != null)
                    ? alternativaCostosTmp.getValorAnio29() : null);
                alternativaCostosDTO2.setValorAnio3((alternativaCostosTmp.getValorAnio3() != null)
                    ? alternativaCostosTmp.getValorAnio3() : null);
                alternativaCostosDTO2.setValorAnio4((alternativaCostosTmp.getValorAnio4() != null)
                    ? alternativaCostosTmp.getValorAnio4() : null);
                alternativaCostosDTO2.setValorAnio5((alternativaCostosTmp.getValorAnio5() != null)
                    ? alternativaCostosTmp.getValorAnio5() : null);
                alternativaCostosDTO2.setValorAnio6((alternativaCostosTmp.getValorAnio6() != null)
                    ? alternativaCostosTmp.getValorAnio6() : null);
                alternativaCostosDTO2.setValorAnio7((alternativaCostosTmp.getValorAnio7() != null)
                    ? alternativaCostosTmp.getValorAnio7() : null);
                alternativaCostosDTO2.setValorAnio8((alternativaCostosTmp.getValorAnio8() != null)
                    ? alternativaCostosTmp.getValorAnio8() : null);
                alternativaCostosDTO2.setValorAnio9((alternativaCostosTmp.getValorAnio9() != null)
                    ? alternativaCostosTmp.getValorAnio9() : null);
                alternativaCostosDTO2.setValorTotalCostos((alternativaCostosTmp.getValorTotalCostos() != null)
                    ? alternativaCostosTmp.getValorTotalCostos() : null);
                alternativaCostosDTO2.setValorVpn((alternativaCostosTmp.getValorVpn() != null)
                    ? alternativaCostosTmp.getValorVpn() : null);
                alternativaCostosDTO2.setAlternativaStaId_AlternativaSta((alternativaCostosTmp.getAlternativaSta()
                                                                                              .getAlternativaStaId() != null)
                    ? alternativaCostosTmp.getAlternativaSta()
                                          .getAlternativaStaId() : null);
                alternativaCostosDTO2.setListaCostosId_ListaCostos((alternativaCostosTmp.getListaCostos()
                                                                                         != null)
                    ? alternativaCostosTmp.getListaCostos()
                    : null);
                if(alternativaCostosTmp.getListaCostos()!=null) {
                	ListaCostos costos =   logicListaCostos2.getListaCostos(alternativaCostosTmp.getListaCostos());
                	alternativaCostosDTO2.setNombreCosto(costos.getNombre());
                }else {
                	alternativaCostosDTO2.setNombreCosto(null);
                }
                
                alternativaCostosDTO.add(alternativaCostosDTO2);
            }

            return alternativaCostosDTO;
        } catch (Exception e) {
            throw e;
        }
    }
}
