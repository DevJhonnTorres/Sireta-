package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.AlternativaCostos;
import co.com.arcosoft.modelo.dto.AlternativaBeneficiosDTO;
import co.com.arcosoft.modelo.dto.AlternativaCostosDTO;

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
public interface IAlternativaCostosLogic {
    public List<AlternativaCostos> getAlternativaCostos()
        throws Exception;

    /**
         * Save an new AlternativaCostos entity
         */
    public void saveAlternativaCostos(AlternativaCostos entity)
        throws Exception;

    /**
         * Delete an existing AlternativaCostos entity
         *
         */
    public void deleteAlternativaCostos(AlternativaCostos entity)
        throws Exception;

    /**
        * Update an existing AlternativaCostos entity
        *
        */
    public void updateAlternativaCostos(AlternativaCostos entity)
        throws Exception;

    /**
         * Load an existing AlternativaCostos entity
         *
         */
    public AlternativaCostos getAlternativaCostos(Long alternativaCostosId)
        throws Exception;

    public List<AlternativaCostos> findByCriteria(Object[] variables,
        Object[] variablesBetween, Object[] variablesBetweenDates)
        throws Exception;

    public List<AlternativaCostos> findPageAlternativaCostos(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception;

    public Long findTotalNumberAlternativaCostos() throws Exception;

    public List<AlternativaCostosDTO> getDataAlternativaCostos()
        throws Exception;
    public List<AlternativaCostosDTO> getDataAlternativaCostosByAlternativa(Long id)
            throws Exception;
}
