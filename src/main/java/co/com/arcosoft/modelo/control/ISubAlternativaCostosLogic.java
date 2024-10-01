package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.SubAlternativaCostos;
import co.com.arcosoft.modelo.dto.SubAlternativaCostosDTO;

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
public interface ISubAlternativaCostosLogic {
    public List<SubAlternativaCostos> getSubAlternativaCostos()
        throws Exception;

    /**
         * Save an new SubAlternativaCostos entity
         */
    public void saveSubAlternativaCostos(SubAlternativaCostos entity)
        throws Exception;

    /**
         * Delete an existing SubAlternativaCostos entity
         *
         */
    public void deleteSubAlternativaCostos(SubAlternativaCostos entity)
        throws Exception;

    /**
        * Update an existing SubAlternativaCostos entity
        *
        */
    public void updateSubAlternativaCostos(SubAlternativaCostos entity)
        throws Exception;

    /**
         * Load an existing SubAlternativaCostos entity
         *
         */
    public SubAlternativaCostos getSubAlternativaCostos(
        Long subAlternativaCostosId) throws Exception;

    public List<SubAlternativaCostos> findByCriteria(Object[] variables,
        Object[] variablesBetween, Object[] variablesBetweenDates)
        throws Exception;

    public List<SubAlternativaCostos> findPageSubAlternativaCostos(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception;

    public Long findTotalNumberSubAlternativaCostos() throws Exception;

    public List<SubAlternativaCostosDTO> getDataSubAlternativaCostos()
        throws Exception;
}
