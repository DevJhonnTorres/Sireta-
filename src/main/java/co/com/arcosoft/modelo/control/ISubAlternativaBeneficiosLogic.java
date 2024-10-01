package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.SubAlternativaBeneficios;
import co.com.arcosoft.modelo.dto.SubAlternativaBeneficiosDTO;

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
public interface ISubAlternativaBeneficiosLogic {
    public List<SubAlternativaBeneficios> getSubAlternativaBeneficios()
        throws Exception;

    /**
         * Save an new SubAlternativaBeneficios entity
         */
    public void saveSubAlternativaBeneficios(SubAlternativaBeneficios entity)
        throws Exception;

    /**
         * Delete an existing SubAlternativaBeneficios entity
         *
         */
    public void deleteSubAlternativaBeneficios(SubAlternativaBeneficios entity)
        throws Exception;

    /**
        * Update an existing SubAlternativaBeneficios entity
        *
        */
    public void updateSubAlternativaBeneficios(SubAlternativaBeneficios entity)
        throws Exception;

    /**
         * Load an existing SubAlternativaBeneficios entity
         *
         */
    public SubAlternativaBeneficios getSubAlternativaBeneficios(
        Long subAlternativaBeneficiosId) throws Exception;

    public List<SubAlternativaBeneficios> findByCriteria(Object[] variables,
        Object[] variablesBetween, Object[] variablesBetweenDates)
        throws Exception;

    public List<SubAlternativaBeneficios> findPageSubAlternativaBeneficios(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception;

    public Long findTotalNumberSubAlternativaBeneficios()
        throws Exception;

    public List<SubAlternativaBeneficiosDTO> getDataSubAlternativaBeneficios()
        throws Exception;
}
