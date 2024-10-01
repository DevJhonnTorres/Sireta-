package co.com.arcosoft.modelo.control;
 
import co.com.arcosoft.dataaccess.dao.*;
import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.CriterioSeleccionDTO;
import co.com.arcosoft.modelo.dto.SubCriterioSeleccionDTO;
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
@Service("CriterioSeleccionLogic")
public class CriterioSeleccionLogic implements ICriterioSeleccionLogic {
    private static final Logger log = LoggerFactory.getLogger(CriterioSeleccionLogic.class);

    /**
     * DAO injected by Spring that manages CriterioSeleccion entities
     *
     */
    @Autowired
    private ICriterioSeleccionDAO criterioSeleccionDAO;

    /**
    * DAO injected by Spring that manages DatAnalisisJerarquicoEvalCriterio entities
    *
    */
    @Autowired
    private IDatAnalisisJerarquicoEvalCriterioDAO datAnalisisJerarquicoEvalCriterioDAO;

    /**
    * DAO injected by Spring that manages DatAnalisisJerarquicoSubcriterio entities
    *
    */
    @Autowired
    private IDatAnalisisJerarquicoSubcriterioDAO datAnalisisJerarquicoSubcriterioDAO;

    /**
    * DAO injected by Spring that manages DatMatrizComparacionPares entities
    *
    */
    @Autowired
    private IDatMatrizComparacionParesDAO datMatrizComparacionParesDAO;

    /**
    * DAO injected by Spring that manages ProyectoCriteriosSeleccion entities
    *
    */
    @Autowired
    private IProyectoCriteriosSeleccionDAO proyectoCriteriosSeleccionDAO;

    /**
    * DAO injected by Spring that manages SubCriterioSeleccion entities
    *
    */
    @Autowired
    private ISubCriterioSeleccionDAO subCriterioSeleccionDAO;

    @Transactional(readOnly = true)
    public List<CriterioSeleccion> getCriterioSeleccion()
        throws Exception {
        log.debug("finding all CriterioSeleccion instances");

        List<CriterioSeleccion> list = new ArrayList<CriterioSeleccion>();

        try {
            list = criterioSeleccionDAO.findAll();
        } catch (Exception e) {
            log.error("finding all CriterioSeleccion failed", e);
            throw new ZMessManager().new GettingException(ZMessManager.ALL +
                "CriterioSeleccion");
        } finally {
        }

        return list;
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void saveCriterioSeleccion(CriterioSeleccion entity, List<SubCriterioSeleccionDTO>  dataSubCriterioSeleccion)
        throws Exception {
        log.debug("saving CriterioSeleccion instance");

        try {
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
                        50) == false)) {
                throw new ZMessManager().new NotValidFormatException("nombre");
            }

            if ((entity.getObservacion() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getObservacion(), 3900) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "observacion");
            }

            if ((entity.getPeso() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPeso(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("peso");
            }
 

            criterioSeleccionDAO.save(entity);
            if (dataSubCriterioSeleccion != null) {

				for (SubCriterioSeleccionDTO valorDto : dataSubCriterioSeleccion) {

					if (valorDto.getSubCriterioSeleccionId() == null) {

						SubCriterioSeleccion valor = new SubCriterioSeleccion();

						valor.setFechaCreacion(valorDto.getFechaCreacion());
						valor.setFechaModificacion(valorDto.getFechaModificacion());
						valor.setObservacion(valorDto.getObservacion());
						valor.setNombre(valorDto.getNombre());
						valor.setEstado(valorDto.getEstado());
						valor.setInfoAdicional(valorDto.getInfoAdicional());
						valor.setInfoAdicional2(valorDto.getInfoAdicional2());
						valor.setCompania(valorDto.getCompania());
						valor.setPeso(valorDto.getPeso());
						valor.setColor(valorDto.getColor());
						valor.setCriterioSeleccion(entity);

						subCriterioSeleccionDAO.save(valor);
					}

				}
			}
            log.debug("save CriterioSeleccion successful");
        } catch (Exception e) {
            log.error("save CriterioSeleccion failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void deleteCriterioSeleccion(CriterioSeleccion entity)
        throws Exception {
        log.debug("deleting CriterioSeleccion instance");

        if (entity == null) {
            throw new ZMessManager().new NullEntityExcepcion(
                "CriterioSeleccion");
        }

        if (entity.getCriterioSeleccionId() == null) {
            throw new ZMessManager().new EmptyFieldException(
                "criterioSeleccionId");
        }

        List<DatAnalisisJerarquicoEvalCriterio> datAnalisisJerarquicoEvalCriterios =
            null;
        List<DatAnalisisJerarquicoSubcriterio> datAnalisisJerarquicoSubcriterios =
            null;
        List<DatMatrizComparacionPares> datMatrizComparacionPareses = null;
        List<ProyectoCriteriosSeleccion> proyectoCriteriosSeleccions = null;
        List<SubCriterioSeleccion> subCriterioSeleccions = null;

        try {
            datAnalisisJerarquicoEvalCriterios = datAnalisisJerarquicoEvalCriterioDAO.findByProperty("criterioSeleccion.criterioSeleccionId",
                    entity.getCriterioSeleccionId());

            if (Utilities.validationsList(datAnalisisJerarquicoEvalCriterios) == true) {
                throw new ZMessManager().new DeletingException(
                    "datAnalisisJerarquicoEvalCriterios");
            }

            datAnalisisJerarquicoSubcriterios = datAnalisisJerarquicoSubcriterioDAO.findByProperty("criterioSeleccion.criterioSeleccionId",
                    entity.getCriterioSeleccionId());

            if (Utilities.validationsList(datAnalisisJerarquicoSubcriterios) == true) {
                throw new ZMessManager().new DeletingException(
                    "datAnalisisJerarquicoSubcriterios");
            }

            datMatrizComparacionPareses = datMatrizComparacionParesDAO.findByProperty("criterioSeleccion.criterioSeleccionId",
                    entity.getCriterioSeleccionId());

            if (Utilities.validationsList(datMatrizComparacionPareses) == true) {
                throw new ZMessManager().new DeletingException(
                    "datMatrizComparacionPareses");
            }

            proyectoCriteriosSeleccions = proyectoCriteriosSeleccionDAO.findByProperty("criterioSeleccion.criterioSeleccionId",
                    entity.getCriterioSeleccionId());

            if (Utilities.validationsList(proyectoCriteriosSeleccions) == true) {
                throw new ZMessManager().new DeletingException(
                    "proyectoCriteriosSeleccions");
            }

            subCriterioSeleccions = subCriterioSeleccionDAO.findByProperty("criterioSeleccion.criterioSeleccionId",
                    entity.getCriterioSeleccionId());

            if (Utilities.validationsList(subCriterioSeleccions) == true) {
                throw new ZMessManager().new DeletingException(
                    "subCriterioSeleccions");
            }

            criterioSeleccionDAO.delete(entity);

            log.debug("delete CriterioSeleccion successful");
        } catch (Exception e) {
            log.error("delete CriterioSeleccion failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = false, propagation = Propagation.REQUIRED)
    public void updateCriterioSeleccion(CriterioSeleccion entity, List<SubCriterioSeleccionDTO>  dataSubCriterioSeleccion)
        throws Exception {
        log.debug("updating CriterioSeleccion instance");

        try {
            if (entity == null) {
                throw new ZMessManager().new NullEntityExcepcion(
                    "CriterioSeleccion");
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
                        50) == false)) {
                throw new ZMessManager().new NotValidFormatException("nombre");
            }

            if ((entity.getObservacion() != null) &&
                    (Utilities.checkWordAndCheckWithlength(
                        entity.getObservacion(), 3900) == false)) {
                throw new ZMessManager().new NotValidFormatException(
                    "observacion");
            }

            if ((entity.getPeso() != null) &&
                    (Utilities.checkNumberAndCheckWithPrecisionAndScale("" +
                        entity.getPeso(), 8, 4) == false)) {
                throw new ZMessManager().new NotValidFormatException("peso");
            }

            criterioSeleccionDAO.update(entity);

            log.debug("update CriterioSeleccion successful");
        } catch (Exception e) {
            log.error("update CriterioSeleccion failed", e);
            throw e;
        } finally {
        }
    }

    @Transactional(readOnly = true)
    public List<CriterioSeleccionDTO> getDataCriterioSeleccion()
        throws Exception {
        try {
            List<CriterioSeleccion> criterioSeleccion = criterioSeleccionDAO.findAll();

            List<CriterioSeleccionDTO> criterioSeleccionDTO = new ArrayList<CriterioSeleccionDTO>();

            for (CriterioSeleccion criterioSeleccionTmp : criterioSeleccion) {
                CriterioSeleccionDTO criterioSeleccionDTO2 = new CriterioSeleccionDTO();

                criterioSeleccionDTO2.setCriterioSeleccionId(criterioSeleccionTmp.getCriterioSeleccionId());
                criterioSeleccionDTO2.setCodigo((criterioSeleccionTmp.getCodigo() != null)
                    ? criterioSeleccionTmp.getCodigo() : null);
                criterioSeleccionDTO2.setCompania((criterioSeleccionTmp.getCompania() != null)
                    ? criterioSeleccionTmp.getCompania() : null);
                criterioSeleccionDTO2.setEstado((criterioSeleccionTmp.getEstado() != null)
                    ? criterioSeleccionTmp.getEstado() : null);
                criterioSeleccionDTO2.setFechaCreacion(criterioSeleccionTmp.getFechaCreacion());
                criterioSeleccionDTO2.setFechaModificacion(criterioSeleccionTmp.getFechaModificacion());
                criterioSeleccionDTO2.setInfoAdicional((criterioSeleccionTmp.getInfoAdicional() != null)
                    ? criterioSeleccionTmp.getInfoAdicional() : null);
                criterioSeleccionDTO2.setInfoAdicional2((criterioSeleccionTmp.getInfoAdicional2() != null)
                    ? criterioSeleccionTmp.getInfoAdicional2() : null);
                criterioSeleccionDTO2.setNombre((criterioSeleccionTmp.getNombre() != null)
                    ? criterioSeleccionTmp.getNombre() : null);
                criterioSeleccionDTO2.setObservacion((criterioSeleccionTmp.getObservacion() != null)
                    ? criterioSeleccionTmp.getObservacion() : null);
                criterioSeleccionDTO2.setPeso((criterioSeleccionTmp.getPeso() != null)
                    ? criterioSeleccionTmp.getPeso() : null);
                criterioSeleccionDTO2.setUsuarioCreacion((criterioSeleccionTmp.getUsuarioCreacion() != null)
                    ? criterioSeleccionTmp.getUsuarioCreacion() : null);
                criterioSeleccionDTO2.setUsuarioModificacion((criterioSeleccionTmp.getUsuarioModificacion() != null)
                    ? criterioSeleccionTmp.getUsuarioModificacion() : null);
                criterioSeleccionDTO.add(criterioSeleccionDTO2);
            }

            return criterioSeleccionDTO;
        } catch (Exception e) {
            throw e;
        }
    }

    @Transactional(readOnly = true)
    public CriterioSeleccion getCriterioSeleccion(Long criterioSeleccionId)
        throws Exception {
        log.debug("getting CriterioSeleccion instance");

        CriterioSeleccion entity = null;

        try {
            entity = criterioSeleccionDAO.findById(criterioSeleccionId);
        } catch (Exception e) {
            log.error("get CriterioSeleccion failed", e);
            throw new ZMessManager().new FindingException("CriterioSeleccion");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public List<CriterioSeleccion> findPageCriterioSeleccion(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception {
        List<CriterioSeleccion> entity = null;

        try {
            entity = criterioSeleccionDAO.findPage(sortColumnName,
                    sortAscending, startRow, maxResults);
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "CriterioSeleccion Count");
        } finally {
        }

        return entity;
    }

    @Transactional(readOnly = true)
    public Long findTotalNumberCriterioSeleccion() throws Exception {
        Long entity = null;

        try {
            entity = criterioSeleccionDAO.count();
        } catch (Exception e) {
            throw new ZMessManager().new FindingException(
                "CriterioSeleccion Count");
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
    public List<CriterioSeleccion> findByCriteria(Object[] variables,
        Object[] variablesBetween, Object[] variablesBetweenDates)
        throws Exception {
        List<CriterioSeleccion> list = new ArrayList<CriterioSeleccion>();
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
            list = criterioSeleccionDAO.findByCriteria(where);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        } finally {
        }

        return list;
    }
    
    
    @Transactional(readOnly = true)
    public List<CriterioSeleccionDTO> getDataCriterioSeleccionByCompania(Long compania)
        throws Exception {
        try {
            List<CriterioSeleccion> criterioSeleccion = criterioSeleccionDAO.findByCriteria("compania=" +compania);

            List<CriterioSeleccionDTO> criterioSeleccionDTO = new ArrayList<CriterioSeleccionDTO>();

            for (CriterioSeleccion criterioSeleccionTmp : criterioSeleccion) {
                CriterioSeleccionDTO criterioSeleccionDTO2 = new CriterioSeleccionDTO();

                criterioSeleccionDTO2.setCriterioSeleccionId(criterioSeleccionTmp.getCriterioSeleccionId());
                criterioSeleccionDTO2.setCodigo((criterioSeleccionTmp.getCodigo() != null)
                    ? criterioSeleccionTmp.getCodigo() : null);
                criterioSeleccionDTO2.setCompania((criterioSeleccionTmp.getCompania() != null)
                    ? criterioSeleccionTmp.getCompania() : null);
                criterioSeleccionDTO2.setEstado((criterioSeleccionTmp.getEstado() != null)
                    ? criterioSeleccionTmp.getEstado() : null);
                criterioSeleccionDTO2.setFechaCreacion(criterioSeleccionTmp.getFechaCreacion());
                criterioSeleccionDTO2.setFechaModificacion(criterioSeleccionTmp.getFechaModificacion());
                criterioSeleccionDTO2.setInfoAdicional((criterioSeleccionTmp.getInfoAdicional() != null)
                    ? criterioSeleccionTmp.getInfoAdicional() : null);
                criterioSeleccionDTO2.setInfoAdicional2((criterioSeleccionTmp.getInfoAdicional2() != null)
                    ? criterioSeleccionTmp.getInfoAdicional2() : null);
                criterioSeleccionDTO2.setNombre((criterioSeleccionTmp.getNombre() != null)
                    ? criterioSeleccionTmp.getNombre() : null);
                criterioSeleccionDTO2.setObservacion((criterioSeleccionTmp.getObservacion() != null)
                    ? criterioSeleccionTmp.getObservacion() : null);
                criterioSeleccionDTO2.setPeso((criterioSeleccionTmp.getPeso() != null)
                    ? criterioSeleccionTmp.getPeso() : null);
                criterioSeleccionDTO2.setUsuarioCreacion((criterioSeleccionTmp.getUsuarioCreacion() != null)
                    ? criterioSeleccionTmp.getUsuarioCreacion() : null);
                criterioSeleccionDTO2.setUsuarioModificacion((criterioSeleccionTmp.getUsuarioModificacion() != null)
                    ? criterioSeleccionTmp.getUsuarioModificacion() : null);
                criterioSeleccionDTO.add(criterioSeleccionDTO2);
            }

            return criterioSeleccionDTO;
        } catch (Exception e) {
            throw e;
        }
    }

}
