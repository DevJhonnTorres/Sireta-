package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.TecnologiaTratamientoAguaLodosActivados;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaLodosActivadosDTO;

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
public interface ITecnologiaTratamientoAguaLodosActivadosLogic {
    public List<TecnologiaTratamientoAguaLodosActivados> getTecnologiaTratamientoAguaLodosActivados()
        throws Exception;

    /**
         * Save an new TecnologiaTratamientoAguaLodosActivados entity
         */
    public void saveTecnologiaTratamientoAguaLodosActivados(
        TecnologiaTratamientoAguaLodosActivados entity)
        throws Exception;

    /**
         * Delete an existing TecnologiaTratamientoAguaLodosActivados entity
         *
         */
    public void deleteTecnologiaTratamientoAguaLodosActivados(
        TecnologiaTratamientoAguaLodosActivados entity)
        throws Exception;

    /**
        * Update an existing TecnologiaTratamientoAguaLodosActivados entity
        *
        */
    public void updateTecnologiaTratamientoAguaLodosActivados(
        TecnologiaTratamientoAguaLodosActivados entity)
        throws Exception;

    /**
         * Load an existing TecnologiaTratamientoAguaLodosActivados entity
         *
         */
    public TecnologiaTratamientoAguaLodosActivados getTecnologiaTratamientoAguaLodosActivados(
        Long tecnologiaTratamientoAguaId) throws Exception;

    public List<TecnologiaTratamientoAguaLodosActivados> findByCriteria(
        Object[] variables, Object[] variablesBetween,
        Object[] variablesBetweenDates) throws Exception;

    public List<TecnologiaTratamientoAguaLodosActivados> findPageTecnologiaTratamientoAguaLodosActivados(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception;

    public Long findTotalNumberTecnologiaTratamientoAguaLodosActivados()
        throws Exception;

    public List<TecnologiaTratamientoAguaLodosActivadosDTO> getDataTecnologiaTratamientoAguaLodosActivados()
        throws Exception;
}
