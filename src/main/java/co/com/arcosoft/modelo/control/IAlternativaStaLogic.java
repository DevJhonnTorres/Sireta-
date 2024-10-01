package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.AlternativaSta;
import co.com.arcosoft.modelo.dto.AlternativaBeneficiosDTO;
import co.com.arcosoft.modelo.dto.AlternativaCostosDTO;
import co.com.arcosoft.modelo.dto.AlternativaStaDTO;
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
public interface IAlternativaStaLogic {
    public List<AlternativaSta> getAlternativaSta() throws Exception;

    /**
         * Save an new AlternativaSta entity
         */
    public void saveAlternativaSta(AlternativaSta entity, List<AlternativaBeneficiosDTO> dataAlternativaBeneficios,
			List<AlternativaCostosDTO> dataAlternativaCostos,  List<SubAlternativaStaDTO> dataAlternativaSubAlternativaSta)
    
        throws Exception;

    /**
         * Delete an existing AlternativaSta entity
         *
         */
    public void deleteAlternativaSta(AlternativaSta entity)
        throws Exception;

    /**
        * Update an existing AlternativaSta entity
        *
        */
    public void updateAlternativaSta(AlternativaSta entity, List<AlternativaBeneficiosDTO> dataAlternativaBeneficios,
			List<AlternativaCostosDTO> dataAlternativaCostos,  List<SubAlternativaStaDTO> dataAlternativaSubAlternativaSta)
    
        throws Exception;

    /**
         * Load an existing AlternativaSta entity
         *
         */
    public AlternativaSta getAlternativaSta(Long alternativaStaId)
        throws Exception;

    public List<AlternativaSta> findByCriteria(Object[] variables,
        Object[] variablesBetween, Object[] variablesBetweenDates)
        throws Exception;

    public List<AlternativaSta> findPageAlternativaSta(String sortColumnName,
        boolean sortAscending, int startRow, int maxResults)
        throws Exception;

    public Long findTotalNumberAlternativaSta() throws Exception;

    public List<AlternativaStaDTO> getDataAlternativaSta()
        throws Exception;
    public List<AlternativaStaDTO> getDataAlternativaStaByCompania(Long compania)
            throws Exception;
}
