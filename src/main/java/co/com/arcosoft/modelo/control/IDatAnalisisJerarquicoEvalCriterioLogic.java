package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.DatAnalisisJerarquicoEvalCriterio;
import co.com.arcosoft.modelo.dto.DatAnalisisJerarquicoEvalCriterioDTO;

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
public interface IDatAnalisisJerarquicoEvalCriterioLogic {
    public List<DatAnalisisJerarquicoEvalCriterio> getDatAnalisisJerarquicoEvalCriterio()
        throws Exception;

    /**
         * Save an new DatAnalisisJerarquicoEvalCriterio entity
         */
    public void saveDatAnalisisJerarquicoEvalCriterio(
        DatAnalisisJerarquicoEvalCriterio entity) throws Exception;

    /**
         * Delete an existing DatAnalisisJerarquicoEvalCriterio entity
         *
         */
    public void deleteDatAnalisisJerarquicoEvalCriterio(
        DatAnalisisJerarquicoEvalCriterio entity) throws Exception;

    /**
        * Update an existing DatAnalisisJerarquicoEvalCriterio entity
        *
        */
    public void updateDatAnalisisJerarquicoEvalCriterio(
        DatAnalisisJerarquicoEvalCriterio entity) throws Exception;

    /**
         * Load an existing DatAnalisisJerarquicoEvalCriterio entity
         *
         */
    public DatAnalisisJerarquicoEvalCriterio getDatAnalisisJerarquicoEvalCriterio(
        Long datAnalisisJerarquicoEvalCriterioId) throws Exception;

    public List<DatAnalisisJerarquicoEvalCriterio> findByCriteria(
        Object[] variables, Object[] variablesBetween,
        Object[] variablesBetweenDates) throws Exception;

    public List<DatAnalisisJerarquicoEvalCriterio> findPageDatAnalisisJerarquicoEvalCriterio(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception;

    public Long findTotalNumberDatAnalisisJerarquicoEvalCriterio()
        throws Exception;

    public List<DatAnalisisJerarquicoEvalCriterioDTO> getDataDatAnalisisJerarquicoEvalCriterio()
        throws Exception;
    
    public List<DatAnalisisJerarquicoEvalCriterioDTO> getDataDatAnalisisJerarquicoEvalCriterioByProyecto(Long proyectoId)
            throws Exception;
}
