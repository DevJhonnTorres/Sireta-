package co.com.arcosoft.modelo.control;

import co.com.arcosoft.dataaccess.dao.*;
import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.ProyectoAlternativaStaDTO;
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
@Service("ProyectoAlternativaStaLogic")
public class ProyectoAlternativaStaLogic implements IProyectoAlternativaStaLogic {
    private static final Logger log = LoggerFactory.getLogger(ProyectoAlternativaStaLogic.class);

    /**
     * DAO injected by Spring that manages ProyectoAlternativaSta entities
     *
     */
    @Autowired
    private IProyectoAlternativaStaDAO proyectoAlternativaStaDAO;

    /**
    * Logic injected by Spring that manages AlternativaSta entities
    *
    */
    @Autowired
    IAlternativaStaLogic logicAlternativaSta1;

    /**
    * Logic injected by Spring that manages Proyecto entities
    *
    */
    @Autowired
    IProyectoLogic logicProyecto2;

    @Transactional(readOnly = true)
    public List<ProyectoAlternativaSta> getProyectoAlternativaSta()
        throws Exception {
        log.debug("finding all ProyectoAlternativaSta instances");

        List<ProyectoAlternativaSta> list = new ArrayList<ProyectoAlternativaSta>();

        try {
            list = proyectoAlternativaStaDAO.findAll();
        } catch (Exception e) {
            log.error("finding all ProyectoAlternativaSta failed", e);
            throw new ZMessManager().new GettingException(ZMessManager.ALL +
                "ProyectoAlternativaSta");
        } finally {
        }

        return list;
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void saveProyectoAlternativaSta(ProyectoAlternativaSta entity)
        throws Exception {
        log.debug("saving ProyectoAlternativaSta instance");

        try {
            if (entity.getAlternativaSta() == null) {
                throw new ZMessManager().new ForeignException("alternativaSta");
            }

            if (entity.getProyecto() == null) {
                throw new ZMessManager().new ForeignException("proyecto");
            }
 

         
 

            proyectoAlternativaStaDAO.save(entity);

            log.debug("save ProyectoAlternativaSta successful");
        } catch (Exception e) {
            log.error("save ProyectoAlternativaSta failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void deleteProyectoAlternativaSta(ProyectoAlternativaSta entity)
        throws Exception {
        log.debug("deleting ProyectoAlternativaSta instance");

        if (entity == null) {
            throw new ZMessManager().new NullEntityExcepcion(
                "ProyectoAlternativaSta");
        }

        if (entity.getProyectoAlternativaStaId() == null) {
            throw new ZMessManager().new EmptyFieldException(
                "proyectoAlternativaStaId");
        }

        try {
            proyectoAlternativaStaDAO.delete(entity);

            log.debug("delete ProyectoAlternativaSta successful");
        } catch (Exception e) {
            log.error("delete ProyectoAlternativaSta failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void updateProyectoAlternativaSta(ProyectoAlternativaSta entity)
        throws Exception {
        log.debug("updating ProyectoAlternativaSta instance");

        try {
            if (entity == null) {
                throw new ZMessManager().new NullEntityExcepcion(
                    "ProyectoAlternativaSta");
            }

            if (entity.getAlternativaSta() == null) {
                throw new ZMessManager().new ForeignException("alternativaSta");
            }

            if (entity.getProyecto() == null) {
                throw new ZMessManager().new ForeignException("proyecto");
            }

          
            if (entity.getProyecto().getProyectoId() == null) {
                throw new ZMessManager().new EmptyFieldException(
                    "proyectoId_Proyecto");
            }

            proyectoAlternativaStaDAO.update(entity);

            log.debug("update ProyectoAlternativaSta successful");
        } catch (Exception e) {
            log.error("update ProyectoAlternativaSta failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = true)
    public List<ProyectoAlternativaStaDTO> getDataProyectoAlternativaSta()
        throws Exception {
        try {
            List<ProyectoAlternativaSta> proyectoAlternativaSta = proyectoAlternativaStaDAO.findAll();

            List<ProyectoAlternativaStaDTO> proyectoAlternativaStaDTO = new ArrayList<ProyectoAlternativaStaDTO>();

            for (ProyectoAlternativaSta proyectoAlternativaStaTmp : proyectoAlternativaSta) {
                ProyectoAlternativaStaDTO proyectoAlternativaStaDTO2 = new ProyectoAlternativaStaDTO();

                proyectoAlternativaStaDTO2.setProyectoAlternativaStaId(proyectoAlternativaStaTmp.getProyectoAlternativaStaId());
                proyectoAlternativaStaDTO2.setFechaCreacion(proyectoAlternativaStaTmp.getFechaCreacion());
                proyectoAlternativaStaDTO2.setFechaModificacion(proyectoAlternativaStaTmp.getFechaModificacion());
                proyectoAlternativaStaDTO2.setSecuencia((proyectoAlternativaStaTmp.getSecuencia() != null)
                    ? proyectoAlternativaStaTmp.getSecuencia() : null);
                proyectoAlternativaStaDTO2.setUsuarioCreacion((proyectoAlternativaStaTmp.getUsuarioCreacion() != null)
                    ? proyectoAlternativaStaTmp.getUsuarioCreacion() : null);
                proyectoAlternativaStaDTO2.setUsuarioModificacion((proyectoAlternativaStaTmp.getUsuarioModificacion() != null)
                    ? proyectoAlternativaStaTmp.getUsuarioModificacion() : null);
                proyectoAlternativaStaDTO2.setAlternativaStaId_AlternativaSta((proyectoAlternativaStaTmp.getAlternativaSta() != null)
                    ? proyectoAlternativaStaTmp.getAlternativaSta() : null);

                if (proyectoAlternativaStaTmp.getProyecto() != null) {
                    proyectoAlternativaStaDTO2.setProyectoId_Proyecto(proyectoAlternativaStaTmp.getProyecto()
                                                                                               .getProyectoId());
                } else {
                    proyectoAlternativaStaDTO2.setProyectoId_Proyecto(null);
                }

                proyectoAlternativaStaDTO.add(proyectoAlternativaStaDTO2);
            }

            return proyectoAlternativaStaDTO;
        } catch (Exception e) {
            throw e;
        }
    }

    @Transactional(readOnly = true)
    public ProyectoAlternativaSta getProyectoAlternativaSta(
        Long proyectoAlternativaStaId) throws Exception {
        log.debug("getting ProyectoAlternativaSta instance");

        ProyectoAlternativaSta entity = null;

        try {
            entity = proyectoAlternativaStaDAO.findById(proyectoAlternativaStaId);
        } catch (Exception e) {
            log.error("get ProyectoAlternativaSta failed", e);
            throw new ZMessManager().new FindingException(
                "ProyectoAlternativaSta");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public List<ProyectoAlternativaSta> findPageProyectoAlternativaSta(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception {
        List<ProyectoAlternativaSta> entity = null;

        try {
            entity = proyectoAlternativaStaDAO.findPage(sortColumnName,
                    sortAscending, startRow, maxResults);
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "ProyectoAlternativaSta Count");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public Long findTotalNumberProyectoAlternativaSta()
        throws Exception {
        Long entity = null;

        try {
            entity = proyectoAlternativaStaDAO.count();
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "ProyectoAlternativaSta Count");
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
    public List<ProyectoAlternativaSta> findByCriteria(Object[] variables,
        Object[] variablesBetween, Object[] variablesBetweenDates)
        throws Exception {
        List<ProyectoAlternativaSta> list = new ArrayList<ProyectoAlternativaSta>();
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
            list = proyectoAlternativaStaDAO.findByCriteria(where);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        } finally {
        }

        return list;
    }
    
    @Transactional(readOnly = true)
    public List<ProyectoAlternativaStaDTO> getDataProyectoAlternativaStaByProyecto(Long proyectoId)
        throws Exception {
        try {
            List<ProyectoAlternativaSta> proyectoAlternativaSta = proyectoAlternativaStaDAO.findByCriteria("proyecto.proyectoId=" +proyectoId);

            List<ProyectoAlternativaStaDTO> proyectoAlternativaStaDTO = new ArrayList<ProyectoAlternativaStaDTO>();

            for (ProyectoAlternativaSta proyectoAlternativaStaTmp : proyectoAlternativaSta) {
                ProyectoAlternativaStaDTO proyectoAlternativaStaDTO2 = new ProyectoAlternativaStaDTO();

                proyectoAlternativaStaDTO2.setProyectoAlternativaStaId(proyectoAlternativaStaTmp.getProyectoAlternativaStaId());
                proyectoAlternativaStaDTO2.setFechaCreacion(proyectoAlternativaStaTmp.getFechaCreacion());
                proyectoAlternativaStaDTO2.setFechaModificacion(proyectoAlternativaStaTmp.getFechaModificacion());
                proyectoAlternativaStaDTO2.setSecuencia((proyectoAlternativaStaTmp.getSecuencia() != null)
                    ? proyectoAlternativaStaTmp.getSecuencia() : null);
                proyectoAlternativaStaDTO2.setUsuarioCreacion((proyectoAlternativaStaTmp.getUsuarioCreacion() != null)
                    ? proyectoAlternativaStaTmp.getUsuarioCreacion() : null);
                proyectoAlternativaStaDTO2.setUsuarioModificacion((proyectoAlternativaStaTmp.getUsuarioModificacion() != null)
                    ? proyectoAlternativaStaTmp.getUsuarioModificacion() : null);
                proyectoAlternativaStaDTO2.setAlternativaStaId_AlternativaSta((proyectoAlternativaStaTmp.getAlternativaSta() != null)
                    ? proyectoAlternativaStaTmp.getAlternativaSta() : null);

                if (proyectoAlternativaStaTmp.getProyecto() != null) {
                    proyectoAlternativaStaDTO2.setProyectoId_Proyecto(proyectoAlternativaStaTmp.getProyecto()
                                                                                               .getProyectoId());
                } else {
                    proyectoAlternativaStaDTO2.setProyectoId_Proyecto(null);
                }
                if(proyectoAlternativaStaTmp.getAlternativaSta()!=null) {
                	AlternativaSta alternativa =   logicAlternativaSta1.getAlternativaSta(proyectoAlternativaStaTmp.getAlternativaSta());
                	proyectoAlternativaStaDTO2.setNombreAlternativaSta(alternativa.getNombre());
                }else {
                	proyectoAlternativaStaDTO2.setNombreAlternativaSta(null);
                }
                proyectoAlternativaStaDTO.add(proyectoAlternativaStaDTO2);
            }

            return proyectoAlternativaStaDTO;
        } catch (Exception e) {
            throw e;
        }
    }
}
