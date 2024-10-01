package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.TecnologiaTratamientoAguaFacultiva;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaDetalleDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaFacultivaDTO;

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
public interface ITecnologiaTratamientoAguaFacultivaLogic {
    public List<TecnologiaTratamientoAguaFacultiva> getTecnologiaTratamientoAguaFacultiva()
        throws Exception;

    /**
         * Save an new TecnologiaTratamientoAguaFacultiva entity
         */
    public void saveTecnologiaTratamientoAguaFacultiva(
        TecnologiaTratamientoAguaFacultiva entity,   List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception;

    /**
         * Delete an existing TecnologiaTratamientoAguaFacultiva entity
         *
         */
    public void deleteTecnologiaTratamientoAguaFacultiva(
        TecnologiaTratamientoAguaFacultiva entity) throws Exception;

    /**
        * Update an existing TecnologiaTratamientoAguaFacultiva entity
        *
        */
    public void updateTecnologiaTratamientoAguaFacultiva(
        TecnologiaTratamientoAguaFacultiva entity, List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception;

    /**
         * Load an existing TecnologiaTratamientoAguaFacultiva entity
         *
         */
    public TecnologiaTratamientoAguaFacultiva getTecnologiaTratamientoAguaFacultiva(
        Long tecnologiaTratamientoAguaId) throws Exception;

    public List<TecnologiaTratamientoAguaFacultiva> findByCriteria(
        Object[] variables, Object[] variablesBetween,
        Object[] variablesBetweenDates) throws Exception;

    public List<TecnologiaTratamientoAguaFacultiva> findPageTecnologiaTratamientoAguaFacultiva(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception;

    public Long findTotalNumberTecnologiaTratamientoAguaFacultiva()
        throws Exception;

    public List<TecnologiaTratamientoAguaFacultivaDTO> getDataTecnologiaTratamientoAguaFacultiva()
        throws Exception;
    
    public List<TecnologiaTratamientoAguaFacultivaDTO> getDataTratamientoAguaFacultativaByFiltros( String tipoTecno)
            throws Exception;
}
