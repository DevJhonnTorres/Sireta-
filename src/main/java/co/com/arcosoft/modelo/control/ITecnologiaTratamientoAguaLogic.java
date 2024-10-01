package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.TecnologiaTratamientoAgua;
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
public interface ITecnologiaTratamientoAguaLogic {
    public List<TecnologiaTratamientoAgua> getTecnologiaTratamientoAgua()
        throws Exception;

    /**
         * Save an new TecnologiaTratamientoAgua entity
         */
    public void saveTecnologiaTratamientoAgua(TecnologiaTratamientoAgua entity,List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle)
        throws Exception;

    /**
         * Delete an existing TecnologiaTratamientoAgua entity
         *
         */
    public void deleteTecnologiaTratamientoAgua(
        TecnologiaTratamientoAgua entity) throws Exception;

    /**
        * Update an existing TecnologiaTratamientoAgua entity
        *
        */
    public void updateTecnologiaTratamientoAgua(
        TecnologiaTratamientoAgua entity,List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception;

    /**
         * Load an existing TecnologiaTratamientoAgua entity
         *
         */
    public TecnologiaTratamientoAgua getTecnologiaTratamientoAgua(
        Long tecnologiaTratamientoAguaId) throws Exception;

    public List<TecnologiaTratamientoAgua> findByCriteria(Object[] variables,
        Object[] variablesBetween, Object[] variablesBetweenDates)
        throws Exception;

    public List<TecnologiaTratamientoAgua> findPageTecnologiaTratamientoAgua(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception;

    public Long findTotalNumberTecnologiaTratamientoAgua()
        throws Exception;

    public List<TecnologiaTratamientoAguaDTO> getDataTecnologiaTratamientoAgua()
        throws Exception;
    
    public List<TecnologiaTratamientoAguaDTO> getDataTratamientoAguaByFiltros( String tipoTecno)
            throws Exception;
}
