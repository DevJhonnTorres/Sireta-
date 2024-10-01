package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.TecnologiaTratamientoAguaFiltroPercolador;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaFiltroPercoladorDTO;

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
public interface ITecnologiaTratamientoAguaFiltroPercoladorLogic {
    public List<TecnologiaTratamientoAguaFiltroPercolador> getTecnologiaTratamientoAguaFiltroPercolador()
        throws Exception;

    /**
         * Save an new TecnologiaTratamientoAguaFiltroPercolador entity
         */
    public void saveTecnologiaTratamientoAguaFiltroPercolador(
        TecnologiaTratamientoAguaFiltroPercolador entity)
        throws Exception;

    /**
         * Delete an existing TecnologiaTratamientoAguaFiltroPercolador entity
         *
         */
    public void deleteTecnologiaTratamientoAguaFiltroPercolador(
        TecnologiaTratamientoAguaFiltroPercolador entity)
        throws Exception;

    /**
        * Update an existing TecnologiaTratamientoAguaFiltroPercolador entity
        *
        */
    public void updateTecnologiaTratamientoAguaFiltroPercolador(
        TecnologiaTratamientoAguaFiltroPercolador entity)
        throws Exception;

    /**
         * Load an existing TecnologiaTratamientoAguaFiltroPercolador entity
         *
         */
    public TecnologiaTratamientoAguaFiltroPercolador getTecnologiaTratamientoAguaFiltroPercolador(
        Long tecnologiaTratamientoAguaId) throws Exception;

    public List<TecnologiaTratamientoAguaFiltroPercolador> findByCriteria(
        Object[] variables, Object[] variablesBetween,
        Object[] variablesBetweenDates) throws Exception;

    public List<TecnologiaTratamientoAguaFiltroPercolador> findPageTecnologiaTratamientoAguaFiltroPercolador(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception;

    public Long findTotalNumberTecnologiaTratamientoAguaFiltroPercolador()
        throws Exception;

    public List<TecnologiaTratamientoAguaFiltroPercoladorDTO> getDataTecnologiaTratamientoAguaFiltroPercolador()
        throws Exception;
}
