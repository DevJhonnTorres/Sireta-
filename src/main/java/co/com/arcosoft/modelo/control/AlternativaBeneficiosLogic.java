package co.com.arcosoft.modelo.control;

import co.com.arcosoft.dataaccess.dao.*;
import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.AlternativaBeneficiosDTO;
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
@Service("AlternativaBeneficiosLogic")
public class AlternativaBeneficiosLogic implements IAlternativaBeneficiosLogic {
    private static final Logger log = LoggerFactory.getLogger(AlternativaBeneficiosLogic.class);

    /**
     * DAO injected by Spring that manages AlternativaBeneficios entities
     *
     */
    @Autowired
    private IAlternativaBeneficiosDAO alternativaBeneficiosDAO;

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

    @Transactional(readOnly = true)
    public List<AlternativaBeneficios> getAlternativaBeneficios()
        throws Exception {
        log.debug("finding all AlternativaBeneficios instances");

        List<AlternativaBeneficios> list = new ArrayList<AlternativaBeneficios>();

        try {
            list = alternativaBeneficiosDAO.findAll();
        } catch (Exception e) {
            log.error("finding all AlternativaBeneficios failed", e);
            throw new ZMessManager().new GettingException(ZMessManager.ALL +
                "AlternativaBeneficios");
        } finally {
        }

        return list;
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void saveAlternativaBeneficios(AlternativaBeneficios entity)
        throws Exception {
        log.debug("saving AlternativaBeneficios instance");

        try {
            if (entity.getAlternativaSta() == null) {
                throw new ZMessManager().new ForeignException("alternativaSta");
            }

            if (entity.getListaBeneficios() == null) {
                throw new ZMessManager().new ForeignException("listaBeneficios");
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

            if ((entity.getValorTotalBeneficios() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorTotalBeneficios(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorTotalBeneficios");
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

        


            alternativaBeneficiosDAO.save(entity);

            log.debug("save AlternativaBeneficios successful");
        } catch (Exception e) {
            log.error("save AlternativaBeneficios failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void deleteAlternativaBeneficios(AlternativaBeneficios entity)
        throws Exception {
        log.debug("deleting AlternativaBeneficios instance");

        if (entity == null) {
            throw new ZMessManager().new NullEntityExcepcion(
                "AlternativaBeneficios");
        }

        if (entity.getAlternativaBeneficiosId() == null) {
            throw new ZMessManager().new EmptyFieldException(
                "alternativaBeneficiosId");
        }

        try {
            alternativaBeneficiosDAO.delete(entity);

            log.debug("delete AlternativaBeneficios successful");
        } catch (Exception e) {
            log.error("delete AlternativaBeneficios failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void updateAlternativaBeneficios(AlternativaBeneficios entity)
        throws Exception {
        log.debug("updating AlternativaBeneficios instance");

        try {
            if (entity == null) {
                throw new ZMessManager().new NullEntityExcepcion(
                    "AlternativaBeneficios");
            }

            if (entity.getAlternativaSta() == null) {
                throw new ZMessManager().new ForeignException("alternativaSta");
            }

            if (entity.getListaBeneficios() == null) {
                throw new ZMessManager().new ForeignException("listaBeneficios");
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

            if ((entity.getValorTotalBeneficios() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorTotalBeneficios(), 12, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "valorTotalBeneficios");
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

     

            alternativaBeneficiosDAO.update(entity);

            log.debug("update AlternativaBeneficios successful");
        } catch (Exception e) {
            log.error("update AlternativaBeneficios failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = true)
    public List<AlternativaBeneficiosDTO> getDataAlternativaBeneficios()
        throws Exception {
        try {
            List<AlternativaBeneficios> alternativaBeneficios = alternativaBeneficiosDAO.findAll();

            List<AlternativaBeneficiosDTO> alternativaBeneficiosDTO = new ArrayList<AlternativaBeneficiosDTO>();

            for (AlternativaBeneficios alternativaBeneficiosTmp : alternativaBeneficios) {
                AlternativaBeneficiosDTO alternativaBeneficiosDTO2 = new AlternativaBeneficiosDTO();

                alternativaBeneficiosDTO2.setAlternativaBeneficiosId(alternativaBeneficiosTmp.getAlternativaBeneficiosId());
                alternativaBeneficiosDTO2.setFechaCreacion(alternativaBeneficiosTmp.getFechaCreacion());
                alternativaBeneficiosDTO2.setFechaModificacion(alternativaBeneficiosTmp.getFechaModificacion());
                alternativaBeneficiosDTO2.setTasaProyeccionVpn((alternativaBeneficiosTmp.getTasaProyeccionVpn() != null)
                    ? alternativaBeneficiosTmp.getTasaProyeccionVpn() : null);
                alternativaBeneficiosDTO2.setUsuarioCreacion((alternativaBeneficiosTmp.getUsuarioCreacion() != null)
                    ? alternativaBeneficiosTmp.getUsuarioCreacion() : null);
                alternativaBeneficiosDTO2.setUsuarioModificacion((alternativaBeneficiosTmp.getUsuarioModificacion() != null)
                    ? alternativaBeneficiosTmp.getUsuarioModificacion() : null);
                alternativaBeneficiosDTO2.setValorAnio0((alternativaBeneficiosTmp.getValorAnio0() != null)
                    ? alternativaBeneficiosTmp.getValorAnio0() : null);
                alternativaBeneficiosDTO2.setValorAnio1((alternativaBeneficiosTmp.getValorAnio1() != null)
                    ? alternativaBeneficiosTmp.getValorAnio1() : null);
                alternativaBeneficiosDTO2.setValorAnio10((alternativaBeneficiosTmp.getValorAnio10() != null)
                    ? alternativaBeneficiosTmp.getValorAnio10() : null);
                alternativaBeneficiosDTO2.setValorAnio11((alternativaBeneficiosTmp.getValorAnio11() != null)
                    ? alternativaBeneficiosTmp.getValorAnio11() : null);
                alternativaBeneficiosDTO2.setValorAnio12((alternativaBeneficiosTmp.getValorAnio12() != null)
                    ? alternativaBeneficiosTmp.getValorAnio12() : null);
                alternativaBeneficiosDTO2.setValorAnio13((alternativaBeneficiosTmp.getValorAnio13() != null)
                    ? alternativaBeneficiosTmp.getValorAnio13() : null);
                alternativaBeneficiosDTO2.setValorAnio14((alternativaBeneficiosTmp.getValorAnio14() != null)
                    ? alternativaBeneficiosTmp.getValorAnio14() : null);
                alternativaBeneficiosDTO2.setValorAnio15((alternativaBeneficiosTmp.getValorAnio15() != null)
                    ? alternativaBeneficiosTmp.getValorAnio15() : null);
                alternativaBeneficiosDTO2.setValorAnio16((alternativaBeneficiosTmp.getValorAnio16() != null)
                    ? alternativaBeneficiosTmp.getValorAnio16() : null);
                alternativaBeneficiosDTO2.setValorAnio17((alternativaBeneficiosTmp.getValorAnio17() != null)
                    ? alternativaBeneficiosTmp.getValorAnio17() : null);
                alternativaBeneficiosDTO2.setValorAnio18((alternativaBeneficiosTmp.getValorAnio18() != null)
                    ? alternativaBeneficiosTmp.getValorAnio18() : null);
                alternativaBeneficiosDTO2.setValorAnio19((alternativaBeneficiosTmp.getValorAnio19() != null)
                    ? alternativaBeneficiosTmp.getValorAnio19() : null);
                alternativaBeneficiosDTO2.setValorAnio2((alternativaBeneficiosTmp.getValorAnio2() != null)
                    ? alternativaBeneficiosTmp.getValorAnio2() : null);
                alternativaBeneficiosDTO2.setValorAnio20((alternativaBeneficiosTmp.getValorAnio20() != null)
                    ? alternativaBeneficiosTmp.getValorAnio20() : null);
                alternativaBeneficiosDTO2.setValorAnio21((alternativaBeneficiosTmp.getValorAnio21() != null)
                    ? alternativaBeneficiosTmp.getValorAnio21() : null);
                alternativaBeneficiosDTO2.setValorAnio22((alternativaBeneficiosTmp.getValorAnio22() != null)
                    ? alternativaBeneficiosTmp.getValorAnio22() : null);
                alternativaBeneficiosDTO2.setValorAnio23((alternativaBeneficiosTmp.getValorAnio23() != null)
                    ? alternativaBeneficiosTmp.getValorAnio23() : null);
                alternativaBeneficiosDTO2.setValorAnio24((alternativaBeneficiosTmp.getValorAnio24() != null)
                    ? alternativaBeneficiosTmp.getValorAnio24() : null);
                alternativaBeneficiosDTO2.setValorAnio25((alternativaBeneficiosTmp.getValorAnio25() != null)
                    ? alternativaBeneficiosTmp.getValorAnio25() : null);
                alternativaBeneficiosDTO2.setValorAnio26((alternativaBeneficiosTmp.getValorAnio26() != null)
                    ? alternativaBeneficiosTmp.getValorAnio26() : null);
                alternativaBeneficiosDTO2.setValorAnio27((alternativaBeneficiosTmp.getValorAnio27() != null)
                    ? alternativaBeneficiosTmp.getValorAnio27() : null);
                alternativaBeneficiosDTO2.setValorAnio28((alternativaBeneficiosTmp.getValorAnio28() != null)
                    ? alternativaBeneficiosTmp.getValorAnio28() : null);
                alternativaBeneficiosDTO2.setValorAnio29((alternativaBeneficiosTmp.getValorAnio29() != null)
                    ? alternativaBeneficiosTmp.getValorAnio29() : null);
                alternativaBeneficiosDTO2.setValorAnio3((alternativaBeneficiosTmp.getValorAnio3() != null)
                    ? alternativaBeneficiosTmp.getValorAnio3() : null);
                alternativaBeneficiosDTO2.setValorAnio4((alternativaBeneficiosTmp.getValorAnio4() != null)
                    ? alternativaBeneficiosTmp.getValorAnio4() : null);
                alternativaBeneficiosDTO2.setValorAnio5((alternativaBeneficiosTmp.getValorAnio5() != null)
                    ? alternativaBeneficiosTmp.getValorAnio5() : null);
                alternativaBeneficiosDTO2.setValorAnio6((alternativaBeneficiosTmp.getValorAnio6() != null)
                    ? alternativaBeneficiosTmp.getValorAnio6() : null);
                alternativaBeneficiosDTO2.setValorAnio7((alternativaBeneficiosTmp.getValorAnio7() != null)
                    ? alternativaBeneficiosTmp.getValorAnio7() : null);
                alternativaBeneficiosDTO2.setValorAnio8((alternativaBeneficiosTmp.getValorAnio8() != null)
                    ? alternativaBeneficiosTmp.getValorAnio8() : null);
                alternativaBeneficiosDTO2.setValorAnio9((alternativaBeneficiosTmp.getValorAnio9() != null)
                    ? alternativaBeneficiosTmp.getValorAnio9() : null);
                alternativaBeneficiosDTO2.setValorTotalBeneficios((alternativaBeneficiosTmp.getValorTotalBeneficios() != null)
                    ? alternativaBeneficiosTmp.getValorTotalBeneficios() : null);
                alternativaBeneficiosDTO2.setValorVpn((alternativaBeneficiosTmp.getValorVpn() != null)
                    ? alternativaBeneficiosTmp.getValorVpn() : null);
                alternativaBeneficiosDTO2.setAlternativaStaId_AlternativaSta((alternativaBeneficiosTmp.getAlternativaSta()
                                                                                                      .getAlternativaStaId() != null)
                    ? alternativaBeneficiosTmp.getAlternativaSta()
                                              .getAlternativaStaId() : null);
                alternativaBeneficiosDTO2.setListaBeneficiosId_ListaBeneficios((alternativaBeneficiosTmp.getListaBeneficios()
                                                                                                         != null)
                    ? alternativaBeneficiosTmp.getListaBeneficios()
                                             : null);
                alternativaBeneficiosDTO.add(alternativaBeneficiosDTO2);
            }

            return alternativaBeneficiosDTO;
        } catch (Exception e) {
            throw e;
        }
    }

    @Transactional(readOnly = true)
    public AlternativaBeneficios getAlternativaBeneficios(
        Long alternativaBeneficiosId) throws Exception {
        log.debug("getting AlternativaBeneficios instance");

        AlternativaBeneficios entity = null;

        try {
            entity = alternativaBeneficiosDAO.findById(alternativaBeneficiosId);
        } catch (Exception e) {
            log.error("get AlternativaBeneficios failed", e);
            throw new ZMessManager().new FindingException(
                "AlternativaBeneficios");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public List<AlternativaBeneficios> findPageAlternativaBeneficios(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception {
        List<AlternativaBeneficios> entity = null;

        try {
            entity = alternativaBeneficiosDAO.findPage(sortColumnName,
                    sortAscending, startRow, maxResults);
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "AlternativaBeneficios Count");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public Long findTotalNumberAlternativaBeneficios()
        throws Exception {
        Long entity = null;

        try {
            entity = alternativaBeneficiosDAO.count();
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "AlternativaBeneficios Count");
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
    public List<AlternativaBeneficios> findByCriteria(Object[] variables,
        Object[] variablesBetween, Object[] variablesBetweenDates)
        throws Exception {
        List<AlternativaBeneficios> list = new ArrayList<AlternativaBeneficios>();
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
            list = alternativaBeneficiosDAO.findByCriteria(where);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        } finally {
        }

        return list;
    }
    
    
    @Transactional(readOnly = true)
    public List<AlternativaBeneficiosDTO> getDataAlternativaBeneficiosByAlternativa(Long id)
        throws Exception {
        try {
            List<AlternativaBeneficios> alternativaBeneficios = alternativaBeneficiosDAO.findByCriteria("alternativaSta.alternativaStaId= "+ id);

            List<AlternativaBeneficiosDTO> alternativaBeneficiosDTO = new ArrayList<AlternativaBeneficiosDTO>();

            for (AlternativaBeneficios alternativaBeneficiosTmp : alternativaBeneficios) {
                AlternativaBeneficiosDTO alternativaBeneficiosDTO2 = new AlternativaBeneficiosDTO();

                alternativaBeneficiosDTO2.setAlternativaBeneficiosId(alternativaBeneficiosTmp.getAlternativaBeneficiosId());
                alternativaBeneficiosDTO2.setFechaCreacion(alternativaBeneficiosTmp.getFechaCreacion());
                alternativaBeneficiosDTO2.setFechaModificacion(alternativaBeneficiosTmp.getFechaModificacion());
                alternativaBeneficiosDTO2.setTasaProyeccionVpn((alternativaBeneficiosTmp.getTasaProyeccionVpn() != null)
                    ? alternativaBeneficiosTmp.getTasaProyeccionVpn() : null);
                alternativaBeneficiosDTO2.setUsuarioCreacion((alternativaBeneficiosTmp.getUsuarioCreacion() != null)
                    ? alternativaBeneficiosTmp.getUsuarioCreacion() : null);
                alternativaBeneficiosDTO2.setUsuarioModificacion((alternativaBeneficiosTmp.getUsuarioModificacion() != null)
                    ? alternativaBeneficiosTmp.getUsuarioModificacion() : null);
                alternativaBeneficiosDTO2.setValorAnio0((alternativaBeneficiosTmp.getValorAnio0() != null)
                    ? alternativaBeneficiosTmp.getValorAnio0() : null);
                alternativaBeneficiosDTO2.setValorAnio1((alternativaBeneficiosTmp.getValorAnio1() != null)
                    ? alternativaBeneficiosTmp.getValorAnio1() : null);
                alternativaBeneficiosDTO2.setValorAnio10((alternativaBeneficiosTmp.getValorAnio10() != null)
                    ? alternativaBeneficiosTmp.getValorAnio10() : null);
                alternativaBeneficiosDTO2.setValorAnio11((alternativaBeneficiosTmp.getValorAnio11() != null)
                    ? alternativaBeneficiosTmp.getValorAnio11() : null);
                alternativaBeneficiosDTO2.setValorAnio12((alternativaBeneficiosTmp.getValorAnio12() != null)
                    ? alternativaBeneficiosTmp.getValorAnio12() : null);
                alternativaBeneficiosDTO2.setValorAnio13((alternativaBeneficiosTmp.getValorAnio13() != null)
                    ? alternativaBeneficiosTmp.getValorAnio13() : null);
                alternativaBeneficiosDTO2.setValorAnio14((alternativaBeneficiosTmp.getValorAnio14() != null)
                    ? alternativaBeneficiosTmp.getValorAnio14() : null);
                alternativaBeneficiosDTO2.setValorAnio15((alternativaBeneficiosTmp.getValorAnio15() != null)
                    ? alternativaBeneficiosTmp.getValorAnio15() : null);
                alternativaBeneficiosDTO2.setValorAnio16((alternativaBeneficiosTmp.getValorAnio16() != null)
                    ? alternativaBeneficiosTmp.getValorAnio16() : null);
                alternativaBeneficiosDTO2.setValorAnio17((alternativaBeneficiosTmp.getValorAnio17() != null)
                    ? alternativaBeneficiosTmp.getValorAnio17() : null);
                alternativaBeneficiosDTO2.setValorAnio18((alternativaBeneficiosTmp.getValorAnio18() != null)
                    ? alternativaBeneficiosTmp.getValorAnio18() : null);
                alternativaBeneficiosDTO2.setValorAnio19((alternativaBeneficiosTmp.getValorAnio19() != null)
                    ? alternativaBeneficiosTmp.getValorAnio19() : null);
                alternativaBeneficiosDTO2.setValorAnio2((alternativaBeneficiosTmp.getValorAnio2() != null)
                    ? alternativaBeneficiosTmp.getValorAnio2() : null);
                alternativaBeneficiosDTO2.setValorAnio20((alternativaBeneficiosTmp.getValorAnio20() != null)
                    ? alternativaBeneficiosTmp.getValorAnio20() : null);
                alternativaBeneficiosDTO2.setValorAnio21((alternativaBeneficiosTmp.getValorAnio21() != null)
                    ? alternativaBeneficiosTmp.getValorAnio21() : null);
                alternativaBeneficiosDTO2.setValorAnio22((alternativaBeneficiosTmp.getValorAnio22() != null)
                    ? alternativaBeneficiosTmp.getValorAnio22() : null);
                alternativaBeneficiosDTO2.setValorAnio23((alternativaBeneficiosTmp.getValorAnio23() != null)
                    ? alternativaBeneficiosTmp.getValorAnio23() : null);
                alternativaBeneficiosDTO2.setValorAnio24((alternativaBeneficiosTmp.getValorAnio24() != null)
                    ? alternativaBeneficiosTmp.getValorAnio24() : null);
                alternativaBeneficiosDTO2.setValorAnio25((alternativaBeneficiosTmp.getValorAnio25() != null)
                    ? alternativaBeneficiosTmp.getValorAnio25() : null);
                alternativaBeneficiosDTO2.setValorAnio26((alternativaBeneficiosTmp.getValorAnio26() != null)
                    ? alternativaBeneficiosTmp.getValorAnio26() : null);
                alternativaBeneficiosDTO2.setValorAnio27((alternativaBeneficiosTmp.getValorAnio27() != null)
                    ? alternativaBeneficiosTmp.getValorAnio27() : null);
                alternativaBeneficiosDTO2.setValorAnio28((alternativaBeneficiosTmp.getValorAnio28() != null)
                    ? alternativaBeneficiosTmp.getValorAnio28() : null);
                alternativaBeneficiosDTO2.setValorAnio29((alternativaBeneficiosTmp.getValorAnio29() != null)
                    ? alternativaBeneficiosTmp.getValorAnio29() : null);
                alternativaBeneficiosDTO2.setValorAnio3((alternativaBeneficiosTmp.getValorAnio3() != null)
                    ? alternativaBeneficiosTmp.getValorAnio3() : null);
                alternativaBeneficiosDTO2.setValorAnio4((alternativaBeneficiosTmp.getValorAnio4() != null)
                    ? alternativaBeneficiosTmp.getValorAnio4() : null);
                alternativaBeneficiosDTO2.setValorAnio5((alternativaBeneficiosTmp.getValorAnio5() != null)
                    ? alternativaBeneficiosTmp.getValorAnio5() : null);
                alternativaBeneficiosDTO2.setValorAnio6((alternativaBeneficiosTmp.getValorAnio6() != null)
                    ? alternativaBeneficiosTmp.getValorAnio6() : null);
                alternativaBeneficiosDTO2.setValorAnio7((alternativaBeneficiosTmp.getValorAnio7() != null)
                    ? alternativaBeneficiosTmp.getValorAnio7() : null);
                alternativaBeneficiosDTO2.setValorAnio8((alternativaBeneficiosTmp.getValorAnio8() != null)
                    ? alternativaBeneficiosTmp.getValorAnio8() : null);
                alternativaBeneficiosDTO2.setValorAnio9((alternativaBeneficiosTmp.getValorAnio9() != null)
                    ? alternativaBeneficiosTmp.getValorAnio9() : null);
                alternativaBeneficiosDTO2.setValorTotalBeneficios((alternativaBeneficiosTmp.getValorTotalBeneficios() != null)
                    ? alternativaBeneficiosTmp.getValorTotalBeneficios() : null);
                alternativaBeneficiosDTO2.setValorVpn((alternativaBeneficiosTmp.getValorVpn() != null)
                    ? alternativaBeneficiosTmp.getValorVpn() : null);
                alternativaBeneficiosDTO2.setAlternativaStaId_AlternativaSta((alternativaBeneficiosTmp.getAlternativaSta()
                                                                                                      .getAlternativaStaId() != null)
                    ? alternativaBeneficiosTmp.getAlternativaSta()
                                              .getAlternativaStaId() : null);
                alternativaBeneficiosDTO2.setListaBeneficiosId_ListaBeneficios((alternativaBeneficiosTmp.getListaBeneficios()
                                                                                                         != null)
                    ? alternativaBeneficiosTmp.getListaBeneficios()
                                             : null);
                
                if(alternativaBeneficiosTmp.getListaBeneficios()!=null) {
                	ListaBeneficios beneficios =   logicListaBeneficios2.getListaBeneficios(alternativaBeneficiosTmp.getListaBeneficios());
                	alternativaBeneficiosDTO2.setNombreBeneficio(beneficios.getNombre());
                }else {
                	alternativaBeneficiosDTO2.setNombreBeneficio(null);
                }
                
                alternativaBeneficiosDTO.add(alternativaBeneficiosDTO2);
            }

            return alternativaBeneficiosDTO;
        } catch (Exception e) {
            throw e;
        }
    }

}
