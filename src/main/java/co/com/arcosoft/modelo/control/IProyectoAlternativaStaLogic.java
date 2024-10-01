package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.ProyectoAlternativaSta;
import co.com.arcosoft.modelo.dto.ProyectoAlternativaStaDTO;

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
public interface IProyectoAlternativaStaLogic {
    public List<ProyectoAlternativaSta> getProyectoAlternativaSta()
        throws Exception;

    /**
         * Save an new ProyectoAlternativaSta entity
         */
    public void saveProyectoAlternativaSta(ProyectoAlternativaSta entity)
        throws Exception;

    /**
         * Delete an existing ProyectoAlternativaSta entity
         *
         */
    public void deleteProyectoAlternativaSta(ProyectoAlternativaSta entity)
        throws Exception;

    /**
        * Update an existing ProyectoAlternativaSta entity
        *
        */
    public void updateProyectoAlternativaSta(ProyectoAlternativaSta entity)
        throws Exception;

    /**
         * Load an existing ProyectoAlternativaSta entity
         *
         */
    public ProyectoAlternativaSta getProyectoAlternativaSta(
        Long proyectoAlternativaStaId) throws Exception;

    public List<ProyectoAlternativaSta> findByCriteria(Object[] variables,
        Object[] variablesBetween, Object[] variablesBetweenDates)
        throws Exception;

    public List<ProyectoAlternativaSta> findPageProyectoAlternativaSta(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception;

    public Long findTotalNumberProyectoAlternativaSta()
        throws Exception;

    public List<ProyectoAlternativaStaDTO> getDataProyectoAlternativaSta()
        throws Exception;
    public List<ProyectoAlternativaStaDTO> getDataProyectoAlternativaStaByProyecto(Long proyectoId)
            throws Exception;
}
