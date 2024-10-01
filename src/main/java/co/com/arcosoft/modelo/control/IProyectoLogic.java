package co.com.arcosoft.modelo.control;

import co.com.arcosoft.modelo.Proyecto;
import co.com.arcosoft.modelo.dto.ProyectoAlternativaStaDTO;
import co.com.arcosoft.modelo.dto.ProyectoCriteriosSeleccionDTO;
import co.com.arcosoft.modelo.dto.ProyectoDTO;

import java.math.BigDecimal;

import java.util.*;
import java.util.Date;
import java.util.List;
import java.util.Set;

/**
 * @author Zathura Code Generator http://code.google.com/p/zathura
 *         www.zathuracode.org
 *
 */
public interface IProyectoLogic {
	public List<Proyecto> getProyecto() throws Exception;

	/**
	 * Save an new Proyecto entity
	 */
 
	/**
	 * Delete an existing Proyecto entity
	 *
	 */
	public void deleteProyecto(Proyecto entity) throws Exception;

	/**
	 * Update an existing Proyecto entity
	 *
	 */
 
	/**
	 * Load an existing Proyecto entity
	 *
	 */
	public Proyecto getProyecto(Long proyectoId) throws Exception;

	public List<Proyecto> findByCriteria(Object[] variables, Object[] variablesBetween, Object[] variablesBetweenDates)
			throws Exception;

	public List<Proyecto> findPageProyecto(String sortColumnName, boolean sortAscending, int startRow, int maxResults)
			throws Exception;

	public Long findTotalNumberProyecto() throws Exception;

	public List<ProyectoDTO> getDataProyecto() throws Exception;

	public void saveProyecto(Proyecto entity, List<ProyectoAlternativaStaDTO> dataProyectoAlternativaSta,
			List<ProyectoCriteriosSeleccionDTO> dataProyectoCriteriosSeleccion) throws Exception;

	public void updateProyecto(Proyecto entity, List<ProyectoAlternativaStaDTO> dataProyectoAlternativaSta,
			List<ProyectoCriteriosSeleccionDTO> dataProyectoCriteriosSeleccion) throws Exception;

	public List<ProyectoDTO> getDataProyectoByCompania(Long compania) throws Exception;
}
