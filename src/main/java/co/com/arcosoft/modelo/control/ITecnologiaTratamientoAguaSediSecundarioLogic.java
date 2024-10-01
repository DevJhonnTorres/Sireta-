package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.TecnologiaTratamientoAguaSediSecundario;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaSediSecundarioDTO;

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
public interface ITecnologiaTratamientoAguaSediSecundarioLogic {
    public List<TecnologiaTratamientoAguaSediSecundario> getTecnologiaTratamientoAguaSediSecundario()
        throws Exception;

    /**
         * Save an new TecnologiaTratamientoAguaSediSecundario entity
         */
    public void saveTecnologiaTratamientoAguaSediSecundario(
        TecnologiaTratamientoAguaSediSecundario entity)
        throws Exception;

    /**
         * Delete an existing TecnologiaTratamientoAguaSediSecundario entity
         *
         */
    public void deleteTecnologiaTratamientoAguaSediSecundario(
        TecnologiaTratamientoAguaSediSecundario entity)
        throws Exception;

    /**
        * Update an existing TecnologiaTratamientoAguaSediSecundario entity
        *
        */
    public void updateTecnologiaTratamientoAguaSediSecundario(
        TecnologiaTratamientoAguaSediSecundario entity)
        throws Exception;

    /**
         * Load an existing TecnologiaTratamientoAguaSediSecundario entity
         *
         */
    public TecnologiaTratamientoAguaSediSecundario getTecnologiaTratamientoAguaSediSecundario(
        Long tecnologiaTratamientoAguaId) throws Exception;

    public List<TecnologiaTratamientoAguaSediSecundario> findByCriteria(
        Object[] variables, Object[] variablesBetween,
        Object[] variablesBetweenDates) throws Exception;

    public List<TecnologiaTratamientoAguaSediSecundario> findPageTecnologiaTratamientoAguaSediSecundario(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception;

    public Long findTotalNumberTecnologiaTratamientoAguaSediSecundario()
        throws Exception;

    public List<TecnologiaTratamientoAguaSediSecundarioDTO> getDataTecnologiaTratamientoAguaSediSecundario()
        throws Exception;
}
