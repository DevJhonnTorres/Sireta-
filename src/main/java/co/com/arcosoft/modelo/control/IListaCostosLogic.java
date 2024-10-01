package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.ListaCostos;
import co.com.arcosoft.modelo.dto.ListaCostosDTO;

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
public interface IListaCostosLogic {
    public List<ListaCostos> getListaCostos() throws Exception;

    /**
         * Save an new ListaCostos entity
         */
    public void saveListaCostos(ListaCostos entity) throws Exception;

    /**
         * Delete an existing ListaCostos entity
         *
         */
    public void deleteListaCostos(ListaCostos entity) throws Exception;

    /**
        * Update an existing ListaCostos entity
        *
        */
    public void updateListaCostos(ListaCostos entity) throws Exception;

    /**
         * Load an existing ListaCostos entity
         *
         */
    public ListaCostos getListaCostos(Long listaCostosId)
        throws Exception;

    public List<ListaCostos> findByCriteria(Object[] variables,
        Object[] variablesBetween, Object[] variablesBetweenDates)
        throws Exception;

    public List<ListaCostos> findPageListaCostos(String sortColumnName,
        boolean sortAscending, int startRow, int maxResults)
        throws Exception;

    public Long findTotalNumberListaCostos() throws Exception;

    public List<ListaCostosDTO> getDataListaCostos() throws Exception;
    public List<ListaCostosDTO> getDataListaCostosByCompania(Long compania) throws Exception;
}
