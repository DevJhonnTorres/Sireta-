package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.DatAnalisisCostos;
import co.com.arcosoft.modelo.dto.DatAnalisisCostosDTO;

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
public interface IDatAnalisisCostosLogic {
    public List<DatAnalisisCostos> getDatAnalisisCostos()
        throws Exception;

    /**
         * Save an new DatAnalisisCostos entity
         */
    public void saveDatAnalisisCostos(DatAnalisisCostos entity)
        throws Exception;

    /**
         * Delete an existing DatAnalisisCostos entity
         *
         */
    public void deleteDatAnalisisCostos(DatAnalisisCostos entity)
        throws Exception;

    /**
        * Update an existing DatAnalisisCostos entity
        *
        */
    public void updateDatAnalisisCostos(DatAnalisisCostos entity)
        throws Exception;

    /**
         * Load an existing DatAnalisisCostos entity
         *
         */
    public DatAnalisisCostos getDatAnalisisCostos(Long datAnalisisCostosId)
        throws Exception;

    public List<DatAnalisisCostos> findByCriteria(Object[] variables,
        Object[] variablesBetween, Object[] variablesBetweenDates)
        throws Exception;

    public List<DatAnalisisCostos> findPageDatAnalisisCostos(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception;

    public Long findTotalNumberDatAnalisisCostos() throws Exception;

    public List<DatAnalisisCostosDTO> getDataDatAnalisisCostos()
        throws Exception;
}
