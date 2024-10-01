package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.TecnologiaTratamientoAguaUasbcircu;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaDetalleDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaSediprimaDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaUasbcircuDTO;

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
public interface ITecnologiaTratamientoAguaUasbcircuLogic {
    public List<TecnologiaTratamientoAguaUasbcircu> getTecnologiaTratamientoAguaUasbcircu()
        throws Exception;

    /**
         * Save an new TecnologiaTratamientoAguaUasbcircu entity
         */
    public void saveTecnologiaTratamientoAguaUasbcircu(
        TecnologiaTratamientoAguaUasbcircu entity,List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception;

    /**
         * Delete an existing TecnologiaTratamientoAguaUasbcircu entity
         *
         */
    public void deleteTecnologiaTratamientoAguaUasbcircu(
        TecnologiaTratamientoAguaUasbcircu entity) throws Exception;

    /**
        * Update an existing TecnologiaTratamientoAguaUasbcircu entity
        *
        */
    public void updateTecnologiaTratamientoAguaUasbcircu(
        TecnologiaTratamientoAguaUasbcircu entity,List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception;

    /**
         * Load an existing TecnologiaTratamientoAguaUasbcircu entity
         *
         */
    public TecnologiaTratamientoAguaUasbcircu getTecnologiaTratamientoAguaUasbcircu(
        Long tecnologiaTratamientoAguaId) throws Exception;

    public List<TecnologiaTratamientoAguaUasbcircu> findByCriteria(
        Object[] variables, Object[] variablesBetween,
        Object[] variablesBetweenDates) throws Exception;

    public List<TecnologiaTratamientoAguaUasbcircu> findPageTecnologiaTratamientoAguaUasbcircu(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception;

    public Long findTotalNumberTecnologiaTratamientoAguaUasbcircu()
        throws Exception;

    public List<TecnologiaTratamientoAguaUasbcircuDTO> getDataTecnologiaTratamientoAguaUasbcircu()
        throws Exception;
    
    public List<TecnologiaTratamientoAguaUasbcircuDTO> getDataTratamientoAguaUASBByFiltros( String tipoTecno)
            throws Exception;
}
