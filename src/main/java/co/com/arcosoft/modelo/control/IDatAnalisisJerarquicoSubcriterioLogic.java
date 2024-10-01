package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.DatAnalisisJerarquicoSubcriterio;
import co.com.arcosoft.modelo.dto.DatAnalisisJerarquicoSubcriterioDTO;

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
public interface IDatAnalisisJerarquicoSubcriterioLogic {
    public List<DatAnalisisJerarquicoSubcriterio> getDatAnalisisJerarquicoSubcriterio()
        throws Exception;

    /**
         * Save an new DatAnalisisJerarquicoSubcriterio entity
         */
    public void saveDatAnalisisJerarquicoSubcriterio(
        DatAnalisisJerarquicoSubcriterio entity) throws Exception;

    /**
         * Delete an existing DatAnalisisJerarquicoSubcriterio entity
         *
         */
    public void deleteDatAnalisisJerarquicoSubcriterio(
        DatAnalisisJerarquicoSubcriterio entity) throws Exception;

    /**
        * Update an existing DatAnalisisJerarquicoSubcriterio entity
        *
        */
    public void updateDatAnalisisJerarquicoSubcriterio(
        DatAnalisisJerarquicoSubcriterio entity) throws Exception;

    /**
         * Load an existing DatAnalisisJerarquicoSubcriterio entity
         *
         */
    public DatAnalisisJerarquicoSubcriterio getDatAnalisisJerarquicoSubcriterio(
        Long datAnalisisJerarquicoSubcriterioId) throws Exception;

    public List<DatAnalisisJerarquicoSubcriterio> findByCriteria(
        Object[] variables, Object[] variablesBetween,
        Object[] variablesBetweenDates) throws Exception;

    public List<DatAnalisisJerarquicoSubcriterio> findPageDatAnalisisJerarquicoSubcriterio(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception;

    public Long findTotalNumberDatAnalisisJerarquicoSubcriterio()
        throws Exception;

    public List<DatAnalisisJerarquicoSubcriterioDTO> getDataDatAnalisisJerarquicoSubcriterio()
        throws Exception;
    public List<DatAnalisisJerarquicoSubcriterioDTO> getDataDatAnalisisJerarquicoSubcriterioByProyecto(Long proyectoId,
			Long criterioSeleccionid)
        throws Exception;
}
