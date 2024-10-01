package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.ProyectoCriteriosSeleccion;
import co.com.arcosoft.modelo.dto.ProyectoCriteriosSeleccionDTO;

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
public interface IProyectoCriteriosSeleccionLogic {
    public List<ProyectoCriteriosSeleccion> getProyectoCriteriosSeleccion()
        throws Exception;

    /**
         * Save an new ProyectoCriteriosSeleccion entity
         */
    public void saveProyectoCriteriosSeleccion(
        ProyectoCriteriosSeleccion entity) throws Exception;

    /**
         * Delete an existing ProyectoCriteriosSeleccion entity
         *
         */
    public void deleteProyectoCriteriosSeleccion(
        ProyectoCriteriosSeleccion entity) throws Exception;

    /**
        * Update an existing ProyectoCriteriosSeleccion entity
        *
        */
    public void updateProyectoCriteriosSeleccion(
        ProyectoCriteriosSeleccion entity) throws Exception;

    /**
         * Load an existing ProyectoCriteriosSeleccion entity
         *
         */
    public ProyectoCriteriosSeleccion getProyectoCriteriosSeleccion(
        Long proyectoCriteriosId) throws Exception;

    public List<ProyectoCriteriosSeleccion> findByCriteria(Object[] variables,
        Object[] variablesBetween, Object[] variablesBetweenDates)
        throws Exception;

    public List<ProyectoCriteriosSeleccion> findPageProyectoCriteriosSeleccion(
        String sortColumnName, boolean sortAscending, int startRow,
        int maxResults) throws Exception;

    public Long findTotalNumberProyectoCriteriosSeleccion()
        throws Exception;

    public List<ProyectoCriteriosSeleccionDTO> getDataProyectoCriteriosSeleccion()
        throws Exception;
    
    public List<ProyectoCriteriosSeleccionDTO> getDataProyectoCriteriosSeleccionByProyecto(Long proyectoId)
            throws Exception;
}
