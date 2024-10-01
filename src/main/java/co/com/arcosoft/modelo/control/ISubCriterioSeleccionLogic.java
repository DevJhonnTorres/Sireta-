package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.SubCriterioSeleccion;
import co.com.arcosoft.modelo.dto.SubCriterioSeleccionDTO;

import java.math.BigDecimal;

import java.util.*;
import java.util.Date;
import java.util.List;
import java.util.Set;


/**
* @author Zathura Code Generator http://code.google.com/p/zathura
* www.zathuracode.org
*
*/
public interface ISubCriterioSeleccionLogic {
    public List<SubCriterioSeleccion> getSubCriterioSeleccion()
        throws Exception;

    /**
         * Save an new SubCriterioSeleccion entity
         */
    public void saveSubCriterioSeleccion(SubCriterioSeleccion entity)
        throws Exception;

    /**
         * Delete an existing SubCriterioSeleccion entity
         *
         */
    public void deleteSubCriterioSeleccion(SubCriterioSeleccion entity)
        throws Exception;

    /**
        * Update an existing SubCriterioSeleccion entity
        *
        */
    public void updateSubCriterioSeleccion(SubCriterioSeleccion entity)
        throws Exception;

    /**
         * Load an existing SubCriterioSeleccion entity
         *
         */
    public SubCriterioSeleccion getSubCriterioSeleccion(
        Long subCriterioSeleccionId) throws Exception;

    public List<SubCriterioSeleccion> findByCriteria(Object[] variables,
        Object[] variablesBetween, Object[] variablesBetweenDates)
        throws Exception;

    public List<SubCriterioSeleccion> findPageSubCriterioSeleccion(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception;

    public Long findTotalNumberSubCriterioSeleccion() throws Exception;

    public List<SubCriterioSeleccionDTO> getDataSubCriterioSeleccion()
        throws Exception;
    public List<SubCriterioSeleccionDTO> getDataSubCriterioSeleccionByCriterio(Long idCriterioSeleccion)
            throws Exception ;
}
