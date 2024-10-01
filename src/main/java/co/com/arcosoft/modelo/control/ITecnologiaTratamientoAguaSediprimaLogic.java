package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.TecnologiaTratamientoAguaSediprima;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaDetalleDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaSediprimaDTO;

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
public interface ITecnologiaTratamientoAguaSediprimaLogic {
    public List<TecnologiaTratamientoAguaSediprima> getTecnologiaTratamientoAguaSediprima()
        throws Exception;

    /**
         * Save an new TecnologiaTratamientoAguaSediprima entity
         */
    public void saveTecnologiaTratamientoAguaSediprima(
        TecnologiaTratamientoAguaSediprima entity,List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception;

    /**
         * Delete an existing TecnologiaTratamientoAguaSediprima entity
         *
         */
    public void deleteTecnologiaTratamientoAguaSediprima(
        TecnologiaTratamientoAguaSediprima entity) throws Exception;

    /**
        * Update an existing TecnologiaTratamientoAguaSediprima entity
        *
        */
    public void updateTecnologiaTratamientoAguaSediprima(
        TecnologiaTratamientoAguaSediprima entity,List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception;

    /**
         * Load an existing TecnologiaTratamientoAguaSediprima entity
         *
         */
    public TecnologiaTratamientoAguaSediprima getTecnologiaTratamientoAguaSediprima(
        Long tecnologiaTratamientoAguaId) throws Exception;

    public List<TecnologiaTratamientoAguaSediprima> findByCriteria(
        Object[] variables, Object[] variablesBetween,
        Object[] variablesBetweenDates) throws Exception;

    public List<TecnologiaTratamientoAguaSediprima> findPageTecnologiaTratamientoAguaSediprima(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception;

    public Long findTotalNumberTecnologiaTratamientoAguaSediprima()
        throws Exception;

    public List<TecnologiaTratamientoAguaSediprimaDTO> getDataTecnologiaTratamientoAguaSediprima()
        throws Exception;
    
    public List<TecnologiaTratamientoAguaSediprimaDTO> getDataTratamientoAguaSedimentadorByFiltros( String tipoTecno)
            throws Exception;
}
