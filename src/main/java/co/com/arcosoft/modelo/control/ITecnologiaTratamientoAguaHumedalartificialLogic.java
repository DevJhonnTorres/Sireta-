package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.TecnologiaTratamientoAguaHumedalartificial;
import co.com.arcosoft.modelo.TecnologiaTratamientoAguaUasbcircu;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaAnaerobiosDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaDetalleDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaHumedalartificialDTO;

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
public interface ITecnologiaTratamientoAguaHumedalartificialLogic {
    public List<TecnologiaTratamientoAguaHumedalartificial> getTecnologiaTratamientoAguaHumedalartificial()
        throws Exception;

    /**
         * Save an new TecnologiaTratamientoAguaHumedalartificial entity
         */
    public void saveTecnologiaTratamientoAguaHumedalartificial(
        TecnologiaTratamientoAguaHumedalartificial entity,List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception;
        

    /**
         * Delete an existing TecnologiaTratamientoAguaHumedalartificial entity
         *
         */
    public void deleteTecnologiaTratamientoAguaHumedalartificial(
        TecnologiaTratamientoAguaHumedalartificial entity)
        throws Exception;

    /**
        * Update an existing TecnologiaTratamientoAguaHumedalartificial entity
        *
        */
    public void updateTecnologiaTratamientoAguaHumedalartificial(
        TecnologiaTratamientoAguaHumedalartificial entity)
        throws Exception;

    /**
         * Load an existing TecnologiaTratamientoAguaHumedalartificial entity
         *
         */
    public TecnologiaTratamientoAguaHumedalartificial getTecnologiaTratamientoAguaHumedalartificial(
        Long tecnologiaTratamientoAguaId) throws Exception;

    public List<TecnologiaTratamientoAguaHumedalartificial> findByCriteria(
        Object[] variables, Object[] variablesBetween,
        Object[] variablesBetweenDates) throws Exception;

    public List<TecnologiaTratamientoAguaHumedalartificial> findPageTecnologiaTratamientoAguaHumedalartificial(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception;

    public Long findTotalNumberTecnologiaTratamientoAguaHumedalartificial()
        throws Exception;

    public List<TecnologiaTratamientoAguaHumedalartificialDTO> getDataTecnologiaTratamientoAguaHumedalartificial()
        throws Exception;
    
    public List<TecnologiaTratamientoAguaHumedalartificialDTO> getDataTratamientoAguaHumedalByFiltros( String tipoTecno)
            throws Exception;
    
}
