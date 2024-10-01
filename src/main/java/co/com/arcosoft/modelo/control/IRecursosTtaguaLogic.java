package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.RecursosTtagua;
import co.com.arcosoft.modelo.dto.RecursosTtaguaDTO;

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
public interface IRecursosTtaguaLogic {
    public List<RecursosTtagua> getRecursosTtagua() throws Exception;

    /**
         * Save an new RecursosTtagua entity
         */
    public void saveRecursosTtagua(RecursosTtagua entity)
        throws Exception;

    /**
         * Delete an existing RecursosTtagua entity
         *
         */
    public void deleteRecursosTtagua(RecursosTtagua entity)
        throws Exception;

    /**
        * Update an existing RecursosTtagua entity
        *
        */
    public void updateRecursosTtagua(RecursosTtagua entity)
        throws Exception;

    /**
         * Load an existing RecursosTtagua entity
         *
         */
    public RecursosTtagua getRecursosTtagua(Long recursosTtaguaId)
        throws Exception;

    public List<RecursosTtagua> findByCriteria(Object[] variables,
        Object[] variablesBetween, Object[] variablesBetweenDates)
        throws Exception;

    public List<RecursosTtagua> findPageRecursosTtagua(String sortColumnName,
        boolean sortAscending, int startRow, int maxResults)
        throws Exception;

    public Long findTotalNumberRecursosTtagua() throws Exception;

    public List<RecursosTtaguaDTO> getDataRecursosTtagua()
        throws Exception;
}
