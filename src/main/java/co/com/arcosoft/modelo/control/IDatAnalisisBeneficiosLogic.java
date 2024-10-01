package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.DatAnalisisBeneficios;
import co.com.arcosoft.modelo.dto.DatAnalisisBeneficiosDTO;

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
public interface IDatAnalisisBeneficiosLogic {
    public List<DatAnalisisBeneficios> getDatAnalisisBeneficios()
        throws Exception;

    /**
         * Save an new DatAnalisisBeneficios entity
         */
    public void saveDatAnalisisBeneficios(DatAnalisisBeneficios entity)
        throws Exception;

    /**
         * Delete an existing DatAnalisisBeneficios entity
         *
         */
    public void deleteDatAnalisisBeneficios(DatAnalisisBeneficios entity)
        throws Exception;

    /**
        * Update an existing DatAnalisisBeneficios entity
        *
        */
    public void updateDatAnalisisBeneficios(DatAnalisisBeneficios entity)
        throws Exception;

    /**
         * Load an existing DatAnalisisBeneficios entity
         *
         */
    public DatAnalisisBeneficios getDatAnalisisBeneficios(
        Long datAnalisisBeneficiosId) throws Exception;

    public List<DatAnalisisBeneficios> findByCriteria(Object[] variables,
        Object[] variablesBetween, Object[] variablesBetweenDates)
        throws Exception;

    public List<DatAnalisisBeneficios> findPageDatAnalisisBeneficios(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception;

    public Long findTotalNumberDatAnalisisBeneficios()
        throws Exception;

    public List<DatAnalisisBeneficiosDTO> getDataDatAnalisisBeneficios()
        throws Exception;
}
