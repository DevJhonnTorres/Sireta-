package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.SubAlternativaSta;
import co.com.arcosoft.modelo.dto.SubAlternativaStaDTO;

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
public interface ISubAlternativaStaLogic {
    public List<SubAlternativaSta> getSubAlternativaSta()
        throws Exception;

    /**
         * Save an new SubAlternativaSta entity
         */
    public void saveSubAlternativaSta(SubAlternativaSta entity)
        throws Exception;

    /**
         * Delete an existing SubAlternativaSta entity
         *
         */
    public void deleteSubAlternativaSta(SubAlternativaSta entity)
        throws Exception;

    /**
        * Update an existing SubAlternativaSta entity
        *
        */
    public void updateSubAlternativaSta(SubAlternativaSta entity)
        throws Exception;

    /**
         * Load an existing SubAlternativaSta entity
         *
         */
    public SubAlternativaSta getSubAlternativaSta(Long subAlternativaStaId)
        throws Exception;

    public List<SubAlternativaSta> findByCriteria(Object[] variables,
        Object[] variablesBetween, Object[] variablesBetweenDates)
        throws Exception;

    public List<SubAlternativaSta> findPageSubAlternativaSta(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception;

    public Long findTotalNumberSubAlternativaSta() throws Exception;

    public List<SubAlternativaStaDTO> getDataSubAlternativaSta()
        throws Exception;
    
    public List<SubAlternativaStaDTO> getDataAlternativaBySubAlternativa(Long id)
            throws Exception ;
}
