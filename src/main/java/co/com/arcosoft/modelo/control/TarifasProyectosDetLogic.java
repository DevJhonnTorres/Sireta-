package co.com.arcosoft.modelo.control;

import co.com.arcosoft.dataaccess.dao.ITarifasProyectosDetDAO;
import co.com.arcosoft.exceptions.ZMessManager;
import co.com.arcosoft.modelo.TarifasProyectosDet;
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

@Scope("singleton")
@Service("TarifasProyectosDetLogic")
public class TarifasProyectosDetLogic implements ITarifasProyectosDetLogic {
    private static final Logger log = LoggerFactory.getLogger(TarifasProyectosDetLogic.class);

    @Autowired
    private ITarifasProyectosDetDAO tarifasProyectosDetDAO;

    @Transactional(readOnly = true)
    public List<TarifasProyectosDet> getRecursosCalculados() throws Exception {
        List<TarifasProyectosDet> list;

        try {
            list = tarifasProyectosDetDAO.findAll();
        } catch (Exception e) {
            throw new ZMessManager().new GettingException(ZMessManager.ALL + "RecursosCalculados");
        }

        return list;
    }

    @Transactional(propagation = Propagation.REQUIRED, readOnly = false)
    public void saveRecursosCalculados(TarifasProyectosDet entity) throws Exception {
        try {
            if (entity == null) {
                throw new ZMessManager().new NullEntityExcepcion("RecursosCalculados");
            }

            // Validaciones personalizadas
            if (entity.getNombreRecurso() == null || entity.getNombreRecurso().isEmpty()) {
                throw new ZMessManager().new EmptyFieldException("NombreRecurso");
            }

            tarifasProyectosDetDAO.save(entity);
        } catch (Exception e) {
            throw e;
        }
    }

    @Transactional(propagation = Propagation.REQUIRED, readOnly = false)
    public void updateRecursosCalculados(TarifasProyectosDet entity) throws Exception {
        log.debug("Updating RecursosCalculados instance");

        try {
            if (entity == null) {
                throw new ZMessManager().new NullEntityExcepcion("RecursosCalculados");
            }

            tarifasProyectosDetDAO.update(entity);
            log.debug("Update RecursosCalculados successful");
        } catch (Exception e) {
            log.error("Update RecursosCalculados failed", e);
            throw e;
        }
    }

    @Transactional(propagation = Propagation.REQUIRED, readOnly = false)
    public void deleteRecursosCalculados(TarifasProyectosDet entity) throws Exception {
        log.debug("Deleting RecursosCalculados instance");

        try {
            if (entity == null) {
                throw new ZMessManager().new NullEntityExcepcion("RecursosCalculados");
            }

            tarifasProyectosDetDAO.delete(entity);
            log.debug("Delete RecursosCalculados successful");
        } catch (Exception e) {
            log.error("Delete RecursosCalculados failed", e);
            throw e;
        }
    }

    @Transactional(readOnly = true)
    public TarifasProyectosDet getRecursosCalculados(Long id) throws Exception {
        log.debug("Getting RecursosCalculados instance");

        TarifasProyectosDet entity;

        try {
            entity = tarifasProyectosDetDAO.findById(id);
        } catch (Exception e) {
            log.error("Get RecursosCalculados failed", e);
            throw new ZMessManager().new FindingException("RecursosCalculados");
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public List<TarifasProyectosDet> findByCriteria(Object[] variables, Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception {
        List<TarifasProyectosDet> list = new ArrayList<>();
        String where = "";
        String tempWhere = "";

        // Procesar variables normales
        if (variables != null) {
            for (int i = 0; i < variables.length; i++) {
                if ((variables[i] != null) && (variables[i + 1] != null) && (variables[i + 2] != null) && (variables[i + 3] != null)) {
                    String variable = (String) variables[i];
                    Boolean booVariable = (Boolean) variables[i + 1];
                    Object value = variables[i + 2];
                    String comparator = (String) variables[i + 3];

                    if (booVariable) { // Si necesita comillas simples
                        tempWhere = (tempWhere.isEmpty())
                                ? ("(model." + variable + " " + comparator + " '" + value + "')")
                                : (tempWhere + " AND (model." + variable + " " + comparator + " '" + value + "')");
                    } else { // No necesita comillas simples
                        tempWhere = (tempWhere.isEmpty())
                                ? ("(model." + variable + " " + comparator + " " + value + ")")
                                : (tempWhere + " AND (model." + variable + " " + comparator + " " + value + ")");
                    }
                }
                i = i + 3; // Avanzar el índice porque procesamos 4 elementos por iteración
            }
        }

        // Procesar variables entre rangos
        if (variablesBetween != null) {
            for (int j = 0; j < variablesBetween.length; j++) {
                if ((variablesBetween[j] != null) && (variablesBetween[j + 1] != null) && (variablesBetween[j + 2] != null)
                        && (variablesBetween[j + 3] != null) && (variablesBetween[j + 4] != null)) {
                    String variable = (String) variablesBetween[j];
                    Object value1 = variablesBetween[j + 1];
                    Object value2 = variablesBetween[j + 2];
                    String comparator1 = (String) variablesBetween[j + 3];
                    String comparator2 = (String) variablesBetween[j + 4];

                    tempWhere = (tempWhere.isEmpty())
                            ? ("(" + value1 + " " + comparator1 + " model." + variable + " AND model." + variable + " " + comparator2 + " " + value2 + ")")
                            : (tempWhere + " AND (" + value1 + " " + comparator1 + " model." + variable + " AND model." + variable + " " + comparator2 + " " + value2 + ")");
                }
                j = j + 4; // Avanzar el índice porque procesamos 5 elementos por iteración
            }
        }

        // Procesar variables entre fechas
        if (variablesBetweenDates != null) {
            for (int k = 0; k < variablesBetweenDates.length; k++) {
                if ((variablesBetweenDates[k] != null) && (variablesBetweenDates[k + 1] != null) && (variablesBetweenDates[k + 2] != null)) {
                    String variable = (String) variablesBetweenDates[k];
                    Object object1 = variablesBetweenDates[k + 1];
                    Object object2 = variablesBetweenDates[k + 2];
                    String value1;
                    String value2;

                    try {
                        Date date1 = (Date) object1;
                        Date date2 = (Date) object2;
                        value1 = Utilities.formatDateWithoutTimeInAStringForBetweenWhere(date1);
                        value2 = Utilities.formatDateWithoutTimeInAStringForBetweenWhere(date2);
                    } catch (Exception e) {
                        throw new Exception("Error formateando fechas", e);
                    }

                    tempWhere = (tempWhere.isEmpty())
                            ? ("(model." + variable + " BETWEEN '" + value1 + "' AND '" + value2 + "')")
                            : (tempWhere + " AND (model." + variable + " BETWEEN '" + value1 + "' AND '" + value2 + "')");
                }
                k = k + 2;
            }
        }

        where = tempWhere.isEmpty() ? null : "(" + tempWhere + ")";

        try {
            list = tarifasProyectosDetDAO.findByCriteria(where);
        } catch (Exception e) {
            log.error("Error ejecutando findByCriteria en RecursosCalculados", e);
            throw e;
        }

        return list;
    }

}
