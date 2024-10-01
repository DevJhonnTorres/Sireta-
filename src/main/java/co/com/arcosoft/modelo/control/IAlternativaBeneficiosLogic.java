package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.AlternativaBeneficios;
import co.com.arcosoft.modelo.dto.AlternativaBeneficiosDTO;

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
public interface IAlternativaBeneficiosLogic {
    public List<AlternativaBeneficios> getAlternativaBeneficios()
        throws Exception;

    /**
         * Save an new AlternativaBeneficios entity
         */
    public void saveAlternativaBeneficios(AlternativaBeneficios entity)
        throws Exception;

    /**
         * Delete an existing AlternativaBeneficios entity
         *
         */
    public void deleteAlternativaBeneficios(AlternativaBeneficios entity)
        throws Exception;

    /**
        * Update an existing AlternativaBeneficios entity
        *
        */
    public void updateAlternativaBeneficios(AlternativaBeneficios entity)
        throws Exception;

    /**
         * Load an existing AlternativaBeneficios entity
         *
         */
    public AlternativaBeneficios getAlternativaBeneficios(
        Long alternativaBeneficiosId) throws Exception;

    public List<AlternativaBeneficios> findByCriteria(Object[] variables,
        Object[] variablesBetween, Object[] variablesBetweenDates)
        throws Exception;

    public List<AlternativaBeneficios> findPageAlternativaBeneficios(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception;

    public Long findTotalNumberAlternativaBeneficios()
        throws Exception;

    public List<AlternativaBeneficiosDTO> getDataAlternativaBeneficios()
        throws Exception;
    
    public List<AlternativaBeneficiosDTO> getDataAlternativaBeneficiosByAlternativa(Long id)
            throws Exception;
}
