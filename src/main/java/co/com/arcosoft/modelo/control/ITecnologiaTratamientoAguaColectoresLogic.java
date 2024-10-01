package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.TecnologiaTratamientoAguaColectores;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaColectoresDTO;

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
public interface ITecnologiaTratamientoAguaColectoresLogic {
    public List<TecnologiaTratamientoAguaColectores> getTecnologiaTratamientoAguaColectores()
        throws Exception;

    /**
         * Save an new TecnologiaTratamientoAguaColectores entity
         */
    public void saveTecnologiaTratamientoAguaColectores(
        TecnologiaTratamientoAguaColectores entity) throws Exception;

    /**
         * Delete an existing TecnologiaTratamientoAguaColectores entity
         *
         */
    public void deleteTecnologiaTratamientoAguaColectores(
        TecnologiaTratamientoAguaColectores entity) throws Exception;

    /**
        * Update an existing TecnologiaTratamientoAguaColectores entity
        *
        */
    public void updateTecnologiaTratamientoAguaColectores(
        TecnologiaTratamientoAguaColectores entity) throws Exception;

    /**
         * Load an existing TecnologiaTratamientoAguaColectores entity
         *
         */
    public TecnologiaTratamientoAguaColectores getTecnologiaTratamientoAguaColectores(
        Long tecnologiaTratamientoAguaId) throws Exception;

    public List<TecnologiaTratamientoAguaColectores> findByCriteria(
        Object[] variables, Object[] variablesBetween,
        Object[] variablesBetweenDates) throws Exception;

    public List<TecnologiaTratamientoAguaColectores> findPageTecnologiaTratamientoAguaColectores(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception;

    public Long findTotalNumberTecnologiaTratamientoAguaColectores()
        throws Exception;

    public List<TecnologiaTratamientoAguaColectoresDTO> getDataTecnologiaTratamientoAguaColectores()
        throws Exception;
}
