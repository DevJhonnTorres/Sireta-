package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.TecnologiaTratamientoAguaAnaerobios;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaAnaerobiosDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaDetalleDTO;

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
public interface ITecnologiaTratamientoAguaAnaerobiosLogic {
    public List<TecnologiaTratamientoAguaAnaerobios> getTecnologiaTratamientoAguaAnaerobios()
        throws Exception;

    /**
         * Save an new TecnologiaTratamientoAguaAnaerobios entity
         */
    public void saveTecnologiaTratamientoAguaAnaerobios(
        TecnologiaTratamientoAguaAnaerobios entity,List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception;

    /**
         * Delete an existing TecnologiaTratamientoAguaAnaerobios entity
         *
         */
    public void deleteTecnologiaTratamientoAguaAnaerobios(
        TecnologiaTratamientoAguaAnaerobios entity) throws Exception;

    /**
        * Update an existing TecnologiaTratamientoAguaAnaerobios entity
        *
        */
    public void updateTecnologiaTratamientoAguaAnaerobios(
        TecnologiaTratamientoAguaAnaerobios entity,List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception;

    /**
         * Load an existing TecnologiaTratamientoAguaAnaerobios entity
         *
         */
    public TecnologiaTratamientoAguaAnaerobios getTecnologiaTratamientoAguaAnaerobios(
        Long tecnologiaTratamientoAguaId) throws Exception;

    public List<TecnologiaTratamientoAguaAnaerobios> findByCriteria(
        Object[] variables, Object[] variablesBetween,
        Object[] variablesBetweenDates) throws Exception;

    public List<TecnologiaTratamientoAguaAnaerobios> findPageTecnologiaTratamientoAguaAnaerobios(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception;

    public Long findTotalNumberTecnologiaTratamientoAguaAnaerobios()
        throws Exception;

    public List<TecnologiaTratamientoAguaAnaerobiosDTO> getDataTecnologiaTratamientoAguaAnaerobios()
        throws Exception;
    
    public List<TecnologiaTratamientoAguaAnaerobiosDTO> getDataTratamientoAguaAnaerobiosByFiltros( String tipoTecno)
            throws Exception;
}
