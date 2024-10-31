package co.com.arcosoft.modelo.control;

import co.com.arcosoft.dataaccess.dao.IRecursosTtaguaDAO;
import co.com.arcosoft.dataaccess.dao.ITecnologiaTratamientoAguaDetalleDAO;
import co.com.arcosoft.exceptions.ZMessManager;
import co.com.arcosoft.modelo.RecursosTtagua;
import co.com.arcosoft.modelo.TecnologiaTratamientoAguaDetalle;
import co.com.arcosoft.modelo.dto.RecursosTtaguaDTO;
import co.com.arcosoft.utilities.Utilities;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * @author Zathura Code Generator http://code.google.com/p/zathura
 * www.zathuracode.org
 */
@Scope("singleton")
@Service("RecursosTtaguaLogic")
public class RecursosTtaguaLogic implements IRecursosTtaguaLogic {
    private static final Logger log = LoggerFactory.getLogger(RecursosTtaguaLogic.class);

    /**
     * DAO injected by Spring that manages RecursosTtagua entities
     */
    @Autowired
    private IRecursosTtaguaDAO recursosTtaguaDAO;

    /**
     * DAO injected by Spring that manages TecnologiaTratamientoAguaDetalle entities
     */
    @Autowired
    private ITecnologiaTratamientoAguaDetalleDAO tecnologiaTratamientoAguaDetalleDAO;

    @Transactional(readOnly = true)
    public List<RecursosTtagua> getRecursosTtagua() throws Exception {
        log.debug("finding all RecursosTtagua instances");

        List<RecursosTtagua> list = new ArrayList<RecursosTtagua>();

        try {
            list = recursosTtaguaDAO.findAll();
        } catch (Exception e) {
            log.error("finding all RecursosTtagua failed", e);
            throw new ZMessManager().new GettingException(ZMessManager.ALL +
                    "RecursosTtagua");
        } finally {
        }

        return list;
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void saveRecursosTtagua(RecursosTtagua entity)
            throws Exception {
        log.debug("saving RecursosTtagua instance");
        System.out.println(entity.toString());

        try {
            validateCamposRecursos(entity);

            recursosTtaguaDAO.save(entity);

            log.debug("save RecursosTtagua successful");
        } catch (Exception e) {
            log.error("save RecursosTtagua failed", e);
            throw e;
        } finally {
        }
    }


    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void deleteRecursosTtagua(RecursosTtagua entity)
            throws Exception {
        log.debug("deleting RecursosTtagua instance");

        if (entity == null) {
            throw new ZMessManager().new NullEntityExcepcion("RecursosTtagua");
        }

        if (entity.getRecursosTtaguaId() == null) {
            throw new ZMessManager().new EmptyFieldException("recursosTtaguaId");
        }

        List<TecnologiaTratamientoAguaDetalle> tecnologiaTratamientoAguaDetalles =
                null;

        try {
            tecnologiaTratamientoAguaDetalles = tecnologiaTratamientoAguaDetalleDAO.findByProperty("recursosTtagua.recursosTtaguaId",
                    entity.getRecursosTtaguaId());

            if (Utilities.validationsList(tecnologiaTratamientoAguaDetalles) == true) {
                throw new ZMessManager().new DeletingException(
                        "tecnologiaTratamientoAguaDetalles");
            }

            recursosTtaguaDAO.delete(entity);

            log.debug("delete RecursosTtagua successful");
        } catch (Exception e) {
            log.error("delete RecursosTtagua failed", e);
            throw e;
        } finally {
        }
    }

    public void validateCamposRecursos(RecursosTtagua entity) throws Exception {
        if (entity == null) {
            throw new ZMessManager().new NullEntityExcepcion(
                    "RecursosTtagua");
        }

        if ((entity.getClasificacion() != null) &&
                (Utilities.checkWordAndCheckWithlength(
                        entity.getClasificacion(), 300) == false)) {
            throw new ZMessManager().new NotValidFormatException(
                    "clasificacion");
        }

        if ((entity.getCodigo() != null) &&
                (Utilities.checkWordAndCheckWithlength(entity.getCodigo(),
                        20) == false)) {
            throw new ZMessManager().new NotValidFormatException("codigo");
        }

        if ((entity.getDescFormula() != null) &&
                (Utilities.checkWordAndCheckWithlength(
                        entity.getDescFormula(), 3900) == false)) {
            throw new ZMessManager().new NotValidFormatException(
                    "descFormula");
        }

        if ((entity.getDescUnidadMedida() != null) &&
                (Utilities.checkWordAndCheckWithlength(
                        entity.getDescUnidadMedida(), 60) == false)) {
            throw new ZMessManager().new NotValidFormatException(
                    "descUnidadMedida");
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
                        60) == false)) {
            throw new ZMessManager().new NotValidFormatException("nombre");
        }

        if ((entity.getValorUnitario() != null) &&
                (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getValorUnitario(), 8, 4) == false)) {
            throw new ZMessManager().new NotValidFormatException(
                    "valorUnitario");
        }

        if ((entity.getValorUniSediPrima() != null) &&
                (Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getValorUniSediPrima(), 8, 4) == false)) {
            throw new ZMessManager().new NotValidFormatException("valorUniSediPrima");
        }

        if ((entity.getValorUniLagunaAlta() != null) &&
                (Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getValorUniLagunaAlta(), 8, 4) == false)) {
            throw new ZMessManager().new NotValidFormatException("valorUniLagunaAlta");
        }

        if ((entity.getValorUniTanqueSeptico() != null) &&
                (Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getValorUniTanqueSeptico(), 8, 4) == false)) {
            throw new ZMessManager().new NotValidFormatException("valorUniTanqueSeptico");
        }

        if ((entity.getValorUniUasb() != null) &&
                (Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getValorUniUasb(), 8, 4) == false)) {
            throw new ZMessManager().new NotValidFormatException("valorUniUasb");
        }

        if ((entity.getValorUniSediSecundario() != null) &&
                (Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getValorUniSediSecundario(), 8, 4) == false)) {
            throw new ZMessManager().new NotValidFormatException("valorUniSediSecundario");
        }

        if ((entity.getValorUniLodosActivados() != null) &&
                (Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getValorUniLodosActivados(), 8, 4) == false)) {
            throw new ZMessManager().new NotValidFormatException("valorUniLodosActivados");
        }

        if ((entity.getValorUniBiodigestor() != null) &&
                (Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getValorUniBiodigestor(), 8, 4) == false)) {
            throw new ZMessManager().new NotValidFormatException("valorUniBiodigestor");
        }

        if ((entity.getValorUniColectores() != null) &&
                (Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getValorUniColectores(), 8, 4) == false)) {
            throw new ZMessManager().new NotValidFormatException("valorUniColectores");
        }

        if ((entity.getValorUniFpercolador() != null) &&
                (Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getValorUniFpercolador(), 8, 4) == false)) {
            throw new ZMessManager().new NotValidFormatException("valorUniFpercolador");
        }

        if ((entity.getValorUniFiltroAnaerobio() != null) &&
                (Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getValorUniFiltroAnaerobio(), 8, 4) == false)) {
            throw new ZMessManager().new NotValidFormatException("valorUniFiltroAnaerobio");
        }

        if ((entity.getValorUniHumedal() != null) &&
                (Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getValorUniHumedal(), 8, 4) == false)) {
            throw new ZMessManager().new NotValidFormatException("valorUniHumedal");
        }

        if ((entity.getValorUniLagunaFacultativaBafles() != null) &&
                (Utilities.checkNumberAndCheckWithPrecisionAndScale("" + entity.getValorUniLagunaFacultativaBafles(), 8, 4) == false)) {
            throw new ZMessManager().new NotValidFormatException("valorUniLagunaFacultativaBafles");
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void updateRecursosTtagua(RecursosTtagua entity)
            throws Exception {
        log.debug("updating RecursosTtagua instance");

        try {
            validateCamposRecursos(entity);

            recursosTtaguaDAO.update(entity);

            log.debug("update RecursosTtagua successful");
        } catch (Exception e) {
            log.error("update RecursosTtagua failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = true)
    public List<RecursosTtaguaDTO> getDataRecursosTtagua()
            throws Exception {
        try {
            List<RecursosTtagua> recursosTtagua = recursosTtaguaDAO.findAll();

            List<RecursosTtaguaDTO> recursosTtaguaDTO = new ArrayList<RecursosTtaguaDTO>();

            for (RecursosTtagua recursosTtaguaTmp : recursosTtagua) {
                RecursosTtaguaDTO recursosTtaguaDTO2 = new RecursosTtaguaDTO();

                recursosTtaguaDTO2.setRecursosTtaguaId(recursosTtaguaTmp.getRecursosTtaguaId());
                recursosTtaguaDTO2.setClasificacion((recursosTtaguaTmp.getClasificacion() != null)
                        ? recursosTtaguaTmp.getClasificacion() : null);

                recursosTtaguaDTO2.setTipoTecnologia((recursosTtaguaTmp.getTipoTecnologia() != null)
                        ? recursosTtaguaTmp.getTipoTecnologia() : null);

                recursosTtaguaDTO2.setCodigo((recursosTtaguaTmp.getCodigo() != null)
                        ? recursosTtaguaTmp.getCodigo() : null);
                recursosTtaguaDTO2.setCompania((recursosTtaguaTmp.getCompania() != null)
                        ? recursosTtaguaTmp.getCompania() : null);
                recursosTtaguaDTO2.setDescFormula((recursosTtaguaTmp.getDescFormula() != null)
                        ? recursosTtaguaTmp.getDescFormula() : null);
                recursosTtaguaDTO2.setDescUnidadMedida((recursosTtaguaTmp.getDescUnidadMedida() != null)
                        ? recursosTtaguaTmp.getDescUnidadMedida() : null);
                recursosTtaguaDTO2.setEstado((recursosTtaguaTmp.getEstado() != null)
                        ? recursosTtaguaTmp.getEstado() : null);
                recursosTtaguaDTO2.setFechaCreacion(recursosTtaguaTmp.getFechaCreacion());
                recursosTtaguaDTO2.setFechaModificacion(recursosTtaguaTmp.getFechaModificacion());
                recursosTtaguaDTO2.setInfoAdicional((recursosTtaguaTmp.getInfoAdicional() != null)
                        ? recursosTtaguaTmp.getInfoAdicional() : null);
                recursosTtaguaDTO2.setInfoAdicional2((recursosTtaguaTmp.getInfoAdicional2() != null)
                        ? recursosTtaguaTmp.getInfoAdicional2() : null);
                recursosTtaguaDTO2.setNombre((recursosTtaguaTmp.getNombre() != null)
                        ? recursosTtaguaTmp.getNombre() : null);
                recursosTtaguaDTO2.setUsuarioDigitacion((recursosTtaguaTmp.getUsuarioDigitacion() != null)
                        ? recursosTtaguaTmp.getUsuarioDigitacion() : null);
                recursosTtaguaDTO2.setValorUnitario((recursosTtaguaTmp.getValorUnitario() != null)
                        ? recursosTtaguaTmp.getValorUnitario() : null);
//                Valores unitarios Teccnologias
                recursosTtaguaDTO2.setValorUniSediPrima((recursosTtaguaTmp.getValorUniSediPrima() != null)
                        ? recursosTtaguaTmp.getValorUniSediPrima() : null);
                recursosTtaguaDTO2.setValorUniLagunaAlta((recursosTtaguaTmp.getValorUniLagunaAlta() != null)
                        ? recursosTtaguaTmp.getValorUniLagunaAlta() : null);
                recursosTtaguaDTO2.setValorUniTanqueSeptico((recursosTtaguaTmp.getValorUniTanqueSeptico() != null)
                        ? recursosTtaguaTmp.getValorUniTanqueSeptico() : null);
                recursosTtaguaDTO2.setValorUniUasb((recursosTtaguaTmp.getValorUniUasb() != null)
                        ? recursosTtaguaTmp.getValorUniUasb() : null);
                recursosTtaguaDTO2.setValorUniSediSecundario((recursosTtaguaTmp.getValorUniSediSecundario() != null)
                        ? recursosTtaguaTmp.getValorUniSediSecundario() : null);
                recursosTtaguaDTO2.setValorUniLodosActivados((recursosTtaguaTmp.getValorUniLodosActivados() != null)
                        ? recursosTtaguaTmp.getValorUniLodosActivados() : null);
                recursosTtaguaDTO2.setValorUniBiodigestor((recursosTtaguaTmp.getValorUniBiodigestor() != null)
                        ? recursosTtaguaTmp.getValorUniBiodigestor() : null);
                recursosTtaguaDTO2.setValorUniColectores((recursosTtaguaTmp.getValorUniColectores() != null)
                        ? recursosTtaguaTmp.getValorUniColectores() : null);
                recursosTtaguaDTO2.setValorUniFpercolador((recursosTtaguaTmp.getValorUniFpercolador() != null)
                        ? recursosTtaguaTmp.getValorUniFpercolador() : null);
                recursosTtaguaDTO2.setValorUniFiltroAnaerobio((recursosTtaguaTmp.getValorUniFiltroAnaerobio() != null)
                        ? recursosTtaguaTmp.getValorUniFiltroAnaerobio() : null);
                recursosTtaguaDTO2.setValorUniHumedal((recursosTtaguaTmp.getValorUniHumedal() != null)
                        ? recursosTtaguaTmp.getValorUniHumedal() : null);
                recursosTtaguaDTO2.setValorUniLagunaFacultativaBafles((recursosTtaguaTmp.getValorUniLagunaFacultativaBafles() != null)
                        ? recursosTtaguaTmp.getValorUniLagunaFacultativaBafles() : null);

                recursosTtaguaDTO.add(recursosTtaguaDTO2);

            }

            return recursosTtaguaDTO;
        } catch (Exception e) {
            throw e;
        }
    }

    @Transactional(readOnly = true)
    public RecursosTtagua getRecursosTtagua(Long recursosTtaguaId)
            throws Exception {
        log.debug("getting RecursosTtagua instance");

        RecursosTtagua entity = null;

        try {
            entity = recursosTtaguaDAO.findById(recursosTtaguaId);
        } catch (Exception e) {
            log.error("get RecursosTtagua failed", e);
            throw new ZMessManager().new FindingException("RecursosTtagua");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public List<RecursosTtagua> findPageRecursosTtagua(String sortColumnName,
                                                       boolean sortAscending, int startRow, int maxResults)
            throws Exception {
        List<RecursosTtagua> entity = null;

        try {
            entity = recursosTtaguaDAO.findPage(sortColumnName, sortAscending,
                    startRow, maxResults);
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                    "RecursosTtagua Count");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public Long findTotalNumberRecursosTtagua() throws Exception {
        Long entity = null;

        try {
            entity = recursosTtaguaDAO.count();
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                    "RecursosTtagua Count");
        } finally {
        }

        return entity;
    }

    /**
     * @param variables                 este arreglo debera tener:
     *                                 <p>
     *                                 [0] = String variable = (String) varibles[i]; representa como se llama la
     *                                 variable en el pojo
     *                                 <p>
     *                                 [1] = Boolean booVariable = (Boolean) varibles[i + 1]; representa si el
     *                                 valor necesita o no ''(comillas simples)usado para campos de tipo string
     *                                 <p>
     *                                 [2] = Object value = varibles[i + 2]; representa el valor que se va a
     *                                 buscar en la BD
     *                                 <p>
     *                                 [3] = String comparator = (String) varibles[i + 3]; representa que tipo
     *                                 de busqueda voy a hacer.., ejemplo: where nombre=william o where nombre<>william,
     *                                 en este campo iria el tipo de comparador que quiero si es = o <>
     *                                 <p>
     *                                 Se itera de 4 en 4..., entonces 4 registros del arreglo representan 1
     *                                 busqueda en un campo, si se ponen mas pues el continuara buscando en lo
     *                                 que se le ingresen en los otros 4
     * @param variablesBetween         la diferencia son estas dos posiciones
     *                                 <p>
     *                                 [0] = String variable = (String) varibles[j]; la variable ne la BD que va
     *                                 a ser buscada en un rango
     *                                 <p>
     *                                 [1] = Object value = varibles[j + 1]; valor 1 para buscar en un rango
     *                                 <p>
     *                                 [2] = Object value2 = varibles[j + 2]; valor 2 para buscar en un rango
     *                                 ejempolo: a > 1 and a < 5 --> 1 seria value y 5 seria value2
     *                                 <p>
     *                                 [3] = String comparator1 = (String) varibles[j + 3]; comparador 1
     *                                 ejemplo: a comparator1 1 and a < 5
     *                                 <p>
     *                                 [4] = String comparator2 = (String) varibles[j + 4]; comparador 2
     *                                 ejemplo: a comparador1>1  and a comparador2<5  (el original: a > 1 and a <
     *                                 5) *
     * @param variablesBetweenDates(en este caso solo para mysql)
     *                                 [0] = String variable = (String) varibles[k]; el nombre de la variable que hace referencia a
     *                                 una fecha
     *                                 <p>
     *                                 [1] = Object object1 = varibles[k + 2]; fecha 1 a comparar(deben ser
     *                                 dates)
     *                                 <p>
     *                                 [2] = Object object2 = varibles[k + 3]; fecha 2 a comparar(deben ser
     *                                 dates)
     *                                 <p>
     *                                 esto hace un between entre las dos fechas.
     * @return lista con los objetos que se necesiten
     * @throws Exception
     */
    @Transactional(readOnly = true)
    public List<RecursosTtagua> findByCriteria(Object[] variables,
                                               Object[] variablesBetween, Object[] variablesBetweenDates)
            throws Exception {
        List<RecursosTtagua> list = new ArrayList<RecursosTtagua>();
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
            list = recursosTtaguaDAO.findByCriteria(where);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        } finally {
        }

        return list;
    }
}
