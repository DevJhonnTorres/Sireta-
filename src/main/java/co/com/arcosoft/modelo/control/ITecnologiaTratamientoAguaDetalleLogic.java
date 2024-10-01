package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.TecnologiaTratamientoAguaDetalle;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaDetalleDTO;

import java.math.BigDecimal;

import java.util.*;
import java.util.Date;
import java.util.List;
import java.util.Set;

import org.springframework.transaction.annotation.Transactional;


/**
* @author Zathura Code Generator http://code.google.com/p/zathura
* www.zathuracode.org
*
*/
public interface ITecnologiaTratamientoAguaDetalleLogic {
    public List<TecnologiaTratamientoAguaDetalle> getTecnologiaTratamientoAguaDetalle()
        throws Exception;

    /**
         * Save an new TecnologiaTratamientoAguaDetalle entity
         */
    public void saveTecnologiaTratamientoAguaDetalle(
        TecnologiaTratamientoAguaDetalle entity) throws Exception;

    /**
         * Delete an existing TecnologiaTratamientoAguaDetalle entity
         *
         */
    public void deleteTecnologiaTratamientoAguaDetalle(
        TecnologiaTratamientoAguaDetalle entity) throws Exception;

    /**
        * Update an existing TecnologiaTratamientoAguaDetalle entity
        *
        */
    public void updateTecnologiaTratamientoAguaDetalle(
        TecnologiaTratamientoAguaDetalle entity) throws Exception;

    /**
         * Load an existing TecnologiaTratamientoAguaDetalle entity
         *
         */
    public TecnologiaTratamientoAguaDetalle getTecnologiaTratamientoAguaDetalle(
        Long tecnologiaTratamientoAguaDetalleId) throws Exception;

    public List<TecnologiaTratamientoAguaDetalle> findByCriteria(
        Object[] variables, Object[] variablesBetween,
        Object[] variablesBetweenDates) throws Exception;

    public List<TecnologiaTratamientoAguaDetalle> findPageTecnologiaTratamientoAguaDetalle(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception;

    public Long findTotalNumberTecnologiaTratamientoAguaDetalle()
        throws Exception;

    public List<TecnologiaTratamientoAguaDetalleDTO> getDataTecnologiaTratamientoAguaDetalle()
        throws Exception;
    
    
    public List<TecnologiaTratamientoAguaDetalleDTO> getDataTecnologiaTratamientoAguaDetalleByFiltro(Long tecnologiaTratamientoAguaId)
        throws Exception;
    
    public List<TecnologiaTratamientoAguaDetalleDTO> getDataTecnologiaTratamientoAguaDetalleByFiltroUasb(Long tecnologiaTratamientoAguaId)
            throws Exception;
    
    public List<TecnologiaTratamientoAguaDetalleDTO> getDataTecnologiaTratamientoAguaDetalleByFiltroSedimentador(Long tecnologiaTratamientoAguaId)
            throws Exception;
    
    public List<TecnologiaTratamientoAguaDetalleDTO> getDataTecnologiaTratamientoAguaDetalleByFiltroFacultativa(Long tecnologiaTratamientoAguaId)
            throws Exception;
    
    public List<TecnologiaTratamientoAguaDetalleDTO> getDataTecnologiaTratamientoAguaDetalleByFiltroAnaerobios(Long tecnologiaTratamientoAguaId)
            throws Exception;
}
