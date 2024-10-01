package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.DatMatrizComparacionPares;
import co.com.arcosoft.modelo.dto.DatMatrizComparacionParesDTO;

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
public interface IDatMatrizComparacionParesLogic {
    public List<DatMatrizComparacionPares> getDatMatrizComparacionPares()
        throws Exception;

    /**
         * Save an new DatMatrizComparacionPares entity
         */
    public void saveDatMatrizComparacionPares(DatMatrizComparacionPares entity)
        throws Exception;

    /**
         * Delete an existing DatMatrizComparacionPares entity
         *
         */
    public void deleteDatMatrizComparacionPares(
        DatMatrizComparacionPares entity) throws Exception;

    /**
        * Update an existing DatMatrizComparacionPares entity
        *
        */
    public void updateDatMatrizComparacionPares(
        DatMatrizComparacionPares entity) throws Exception;

    /**
         * Load an existing DatMatrizComparacionPares entity
         *
         */
    public DatMatrizComparacionPares getDatMatrizComparacionPares(
        Long datMatrizComparacionParesId) throws Exception;

    public List<DatMatrizComparacionPares> findByCriteria(Object[] variables,
        Object[] variablesBetween, Object[] variablesBetweenDates)
        throws Exception;

    public List<DatMatrizComparacionPares> findPageDatMatrizComparacionPares(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception;

    public Long findTotalNumberDatMatrizComparacionPares()
        throws Exception;

    public List<DatMatrizComparacionParesDTO> getDataDatMatrizComparacionPares()
        throws Exception;
}
