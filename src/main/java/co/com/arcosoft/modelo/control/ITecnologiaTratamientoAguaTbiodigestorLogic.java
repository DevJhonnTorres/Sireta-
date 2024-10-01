package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.TecnologiaTratamientoAguaTbiodigestor;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaTbiodigestorDTO;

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
public interface ITecnologiaTratamientoAguaTbiodigestorLogic {
    public List<TecnologiaTratamientoAguaTbiodigestor> getTecnologiaTratamientoAguaTbiodigestor()
        throws Exception;

    /**
         * Save an new TecnologiaTratamientoAguaTbiodigestor entity
         */
    public void saveTecnologiaTratamientoAguaTbiodigestor(
        TecnologiaTratamientoAguaTbiodigestor entity) throws Exception;

    /**
         * Delete an existing TecnologiaTratamientoAguaTbiodigestor entity
         *
         */
    public void deleteTecnologiaTratamientoAguaTbiodigestor(
        TecnologiaTratamientoAguaTbiodigestor entity) throws Exception;

    /**
        * Update an existing TecnologiaTratamientoAguaTbiodigestor entity
        *
        */
    public void updateTecnologiaTratamientoAguaTbiodigestor(
        TecnologiaTratamientoAguaTbiodigestor entity) throws Exception;

    /**
         * Load an existing TecnologiaTratamientoAguaTbiodigestor entity
         *
         */
    public TecnologiaTratamientoAguaTbiodigestor getTecnologiaTratamientoAguaTbiodigestor(
        Long tecnologiaTratamientoAguaId) throws Exception;

    public List<TecnologiaTratamientoAguaTbiodigestor> findByCriteria(
        Object[] variables, Object[] variablesBetween,
        Object[] variablesBetweenDates) throws Exception;

    public List<TecnologiaTratamientoAguaTbiodigestor> findPageTecnologiaTratamientoAguaTbiodigestor(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception;

    public Long findTotalNumberTecnologiaTratamientoAguaTbiodigestor()
        throws Exception;

    public List<TecnologiaTratamientoAguaTbiodigestorDTO> getDataTecnologiaTratamientoAguaTbiodigestor()
        throws Exception;
}
