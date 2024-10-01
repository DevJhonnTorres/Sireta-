package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.ListaBeneficios;
import co.com.arcosoft.modelo.dto.ListaBeneficiosDTO;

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
public interface IListaBeneficiosLogic {
    public List<ListaBeneficios> getListaBeneficios() throws Exception;

    /**
         * Save an new ListaBeneficios entity
         */
    public void saveListaBeneficios(ListaBeneficios entity)
        throws Exception;

    /**
         * Delete an existing ListaBeneficios entity
         *
         */
    public void deleteListaBeneficios(ListaBeneficios entity)
        throws Exception;

    /**
        * Update an existing ListaBeneficios entity
        *
        */
    public void updateListaBeneficios(ListaBeneficios entity)
        throws Exception;

    /**
         * Load an existing ListaBeneficios entity
         *
         */
    public ListaBeneficios getListaBeneficios(Long listaBeneficiosId)
        throws Exception;

    public List<ListaBeneficios> findByCriteria(Object[] variables,
        Object[] variablesBetween, Object[] variablesBetweenDates)
        throws Exception;

    public List<ListaBeneficios> findPageListaBeneficios(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception;

    public Long findTotalNumberListaBeneficios() throws Exception;

    public List<ListaBeneficiosDTO> getDataListaBeneficios()
        throws Exception;
    public List<ListaBeneficiosDTO> getDataListaBeneficiosByCompania(Long compania)
            throws Exception;
}
