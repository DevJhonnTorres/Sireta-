package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.CriterioSeleccion;
import co.com.arcosoft.modelo.dto.CriterioSeleccionDTO;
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
public interface ICriterioSeleccionLogic {
    public List<CriterioSeleccion> getCriterioSeleccion()
        throws Exception;

    /**
         * Save an new CriterioSeleccion entity
         */
    public void saveCriterioSeleccion(CriterioSeleccion entity, List<SubCriterioSeleccionDTO>  dataSubCriterioSeleccion)
        throws Exception;

    /**
         * Delete an existing CriterioSeleccion entity
         *
         */
    public void deleteCriterioSeleccion(CriterioSeleccion entity)
        throws Exception;

    /**
        * Update an existing CriterioSeleccion entity
        *
        */
    public void updateCriterioSeleccion(CriterioSeleccion entity, List<SubCriterioSeleccionDTO>  dataSubCriterioSeleccion)
        throws Exception;

    /**
         * Load an existing CriterioSeleccion entity
         *
         */
    public CriterioSeleccion getCriterioSeleccion(Long criterioSeleccionId)
        throws Exception;

    public List<CriterioSeleccion> findByCriteria(Object[] variables,
        Object[] variablesBetween, Object[] variablesBetweenDates)
        throws Exception;

    public List<CriterioSeleccion> findPageCriterioSeleccion(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception;

    public Long findTotalNumberCriterioSeleccion() throws Exception;

    public List<CriterioSeleccionDTO> getDataCriterioSeleccion()
        throws Exception;
    public List<CriterioSeleccionDTO> getDataCriterioSeleccionByCompania(Long compania)
            throws Exception ;
}
