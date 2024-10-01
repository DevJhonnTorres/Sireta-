package co.com.arcosoft.presentation.businessDelegate2;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;
 
import co.com.arcosoft.modelo.RecursosTtagua;
 
import co.com.arcosoft.modelo.TablaAnalitica;
import co.com.arcosoft.modelo.TablaAnaliticaDetalle;
import co.com.arcosoft.modelo.TecnologiaTratamientoAgua;
import co.com.arcosoft.modelo.TecnologiaTratamientoAguaAnaerobios;
import co.com.arcosoft.modelo.TecnologiaTratamientoAguaColectores;
import co.com.arcosoft.modelo.TecnologiaTratamientoAguaDetalle;
import co.com.arcosoft.modelo.TecnologiaTratamientoAguaFacultiva;
import co.com.arcosoft.modelo.TecnologiaTratamientoAguaFiltroPercolador;
import co.com.arcosoft.modelo.TecnologiaTratamientoAguaHumedalartificial;
import co.com.arcosoft.modelo.TecnologiaTratamientoAguaLodosActivados;
import co.com.arcosoft.modelo.TecnologiaTratamientoAguaSediSecundario;
import co.com.arcosoft.modelo.TecnologiaTratamientoAguaSediprima;
import co.com.arcosoft.modelo.TecnologiaTratamientoAguaTbiodigestor;
import co.com.arcosoft.modelo.TecnologiaTratamientoAguaUasbcircu;
 
import co.com.arcosoft.modelo.dto.RecursosTtaguaDTO;
 
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaAnaerobiosDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaColectoresDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaDetalleDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaFacultivaDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaFiltroPercoladorDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaHumedalartificialDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaLodosActivadosDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaSediSecundarioDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaSediprimaDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaTbiodigestorDTO;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaUasbcircuDTO;
import co.com.arcosoft.modelo.informes.dto.CostosTecnologiaPorAlternativaTtaguaDTO;
import co.com.arcosoft.modelo.informes.dto.ListaRecursosTtaguaDTO;
 
 

/**
 * @author Zathura Code Generator http://code.google.com/p/zathura
 *         www.zathuracode.org
 *
 *
 */
public interface IBusinessDelegator2View {

	public List<TecnologiaTratamientoAgua> getTecnologiaTratamientoAgua() throws Exception;

	public void saveTecnologiaTratamientoAgua(TecnologiaTratamientoAgua entity,
			List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception;

	public void deleteTecnologiaTratamientoAgua(TecnologiaTratamientoAgua entity) throws Exception;

	public void updateTecnologiaTratamientoAgua(TecnologiaTratamientoAgua entity,
			List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception;

	public TecnologiaTratamientoAgua getTecnologiaTratamientoAgua(Long tecnologiaTratamientoAguaId) throws Exception;

	public List<TecnologiaTratamientoAgua> findByCriteriaInTecnologiaTratamientoAgua(Object[] variables,
			Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception;

	public List<TecnologiaTratamientoAgua> findPageTecnologiaTratamientoAgua(String sortColumnName,
			boolean sortAscending, int startRow, int maxResults) throws Exception;

	public Long findTotalNumberTecnologiaTratamientoAgua() throws Exception;

	public List<TecnologiaTratamientoAguaDTO> getDataTecnologiaTratamientoAgua() throws Exception;

	public List<TecnologiaTratamientoAguaDTO> getDataTratamientoAguaByFiltros(String tipoTecno) throws Exception;

	public void saveRecursosTtagua(RecursosTtagua entity) throws Exception;

	public void deleteRecursosTtagua(RecursosTtagua entity) throws Exception;

	public void updateRecursosTtagua(RecursosTtagua entity) throws Exception;

	public RecursosTtagua getRecursosTtagua(Long recursosTtaguaId) throws Exception;

	public List<RecursosTtagua> findByCriteriaInRecursosTtagua(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception;

	public List<RecursosTtagua> findPageRecursosTtagua(String sortColumnName, boolean sortAscending, int startRow,
			int maxResults) throws Exception;

	public Long findTotalNumberRecursosTtagua() throws Exception;

	public List<RecursosTtaguaDTO> getDataRecursosTtagua() throws Exception;

	public List<TecnologiaTratamientoAguaDetalle> getTecnologiaTratamientoAguaDetalle() throws Exception;

	public void saveTecnologiaTratamientoAguaDetalle(TecnologiaTratamientoAguaDetalle entity) throws Exception;

	public void deleteTecnologiaTratamientoAguaDetalle(TecnologiaTratamientoAguaDetalle entity) throws Exception;

	public void updateTecnologiaTratamientoAguaDetalle(TecnologiaTratamientoAguaDetalle entity) throws Exception;

	public TecnologiaTratamientoAguaDetalle getTecnologiaTratamientoAguaDetalle(Long tecnologiaTratamientoAguaDetalleId)
			throws Exception;

	public List<TecnologiaTratamientoAguaDetalle> findByCriteriaInTecnologiaTratamientoAguaDetalle(Object[] variables,
			Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception;

	public List<TecnologiaTratamientoAguaDetalle> findPageTecnologiaTratamientoAguaDetalle(String sortColumnName,
			boolean sortAscending, int startRow, int maxResults) throws Exception;

	public Long findTotalNumberTecnologiaTratamientoAguaDetalle() throws Exception;

	public List<TecnologiaTratamientoAguaDetalleDTO> getDataTecnologiaTratamientoAguaDetalle() throws Exception;

	public List<TecnologiaTratamientoAguaDetalleDTO> getDataTecnologiaTratamientoAguaDetalleByFiltro(
			Long tecnologiaTratamientoAguaId) throws Exception;

	public List<ListaRecursosTtaguaDTO> pr_lista_recursos(Long compania, String tipotecnologia) throws Exception;

	public List<TecnologiaTratamientoAguaSediprima> getTecnologiaTratamientoAguaSediprima() throws Exception;

	public void saveTecnologiaTratamientoAguaSediprima(TecnologiaTratamientoAguaSediprima entity,List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception;

	public void deleteTecnologiaTratamientoAguaSediprima(TecnologiaTratamientoAguaSediprima entity) throws Exception;

	public void updateTecnologiaTratamientoAguaSediprima(TecnologiaTratamientoAguaSediprima entity,List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception;

	public TecnologiaTratamientoAguaSediprima getTecnologiaTratamientoAguaSediprima(Long tecnologiaTratamientoAguaId)
			throws Exception;
	//filtro
	public List<TecnologiaTratamientoAguaSediprimaDTO> getDataTratamientoAguaSedimentadorByFiltros(String tipoTecno) throws Exception;

	public List<TecnologiaTratamientoAguaSediprima> findByCriteriaInTecnologiaTratamientoAguaSediprima(
			Object[] variables, Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception;

	public List<TecnologiaTratamientoAguaSediprima> findPageTecnologiaTratamientoAguaSediprima(String sortColumnName,
			boolean sortAscending, int startRow, int maxResults) throws Exception;

	public Long findTotalNumberTecnologiaTratamientoAguaSediprima() throws Exception;

	public List<TecnologiaTratamientoAguaSediprimaDTO> getDataTecnologiaTratamientoAguaSediprima() throws Exception;
	
	public List<TecnologiaTratamientoAguaFacultiva> getTecnologiaTratamientoAguaFacultiva()
	        throws Exception;

	    public void saveTecnologiaTratamientoAguaFacultiva(
	        TecnologiaTratamientoAguaFacultiva entity, List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception;

	    public void deleteTecnologiaTratamientoAguaFacultiva(
	        TecnologiaTratamientoAguaFacultiva entity) throws Exception;

	    public void updateTecnologiaTratamientoAguaFacultiva(
	        TecnologiaTratamientoAguaFacultiva entity, List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception;

	    public TecnologiaTratamientoAguaFacultiva getTecnologiaTratamientoAguaFacultiva(
	        Long tecnologiaTratamientoAguaId) throws Exception;

	    public List<TecnologiaTratamientoAguaFacultiva> findByCriteriaInTecnologiaTratamientoAguaFacultiva(
	        Object[] variables, Object[] variablesBetween,
	        Object[] variablesBetweenDates) throws Exception;

	    public List<TecnologiaTratamientoAguaFacultiva> findPageTecnologiaTratamientoAguaFacultiva(
	        String sortColumnName, boolean sortAscending, int startRow,
	        int maxResults) throws Exception;

	    public Long findTotalNumberTecnologiaTratamientoAguaFacultiva()
	        throws Exception;

	    public List<TecnologiaTratamientoAguaFacultivaDTO> getDataTecnologiaTratamientoAguaFacultiva()
	        throws Exception;
	    
	    public List<TecnologiaTratamientoAguaFacultivaDTO> getDataTratamientoAguaFacultativaByFiltros(String tipoTecno)
	            throws Exception;

	    public List<TecnologiaTratamientoAguaUasbcircu> getTecnologiaTratamientoAguaUasbcircu()
	            throws Exception;

	        public void saveTecnologiaTratamientoAguaUasbcircu(
	            TecnologiaTratamientoAguaUasbcircu entity,List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception;

	        public void deleteTecnologiaTratamientoAguaUasbcircu(
	            TecnologiaTratamientoAguaUasbcircu entity) throws Exception;

	        public void updateTecnologiaTratamientoAguaUasbcircu(
	            TecnologiaTratamientoAguaUasbcircu entity,List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception;

	        public TecnologiaTratamientoAguaUasbcircu getTecnologiaTratamientoAguaUasbcircu(
	            Long tecnologiaTratamientoAguaId) throws Exception;

	        public List<TecnologiaTratamientoAguaUasbcircu> findByCriteriaInTecnologiaTratamientoAguaUasbcircu(
	            Object[] variables, Object[] variablesBetween,
	            Object[] variablesBetweenDates) throws Exception;

	        public List<TecnologiaTratamientoAguaUasbcircu> findPageTecnologiaTratamientoAguaUasbcircu(
	            String sortColumnName, boolean sortAscending, int startRow,
	            int maxResults) throws Exception;

	        public Long findTotalNumberTecnologiaTratamientoAguaUasbcircu()
	            throws Exception;

	        public List<TecnologiaTratamientoAguaUasbcircuDTO> getDataTecnologiaTratamientoAguaUasbcircu()
	            throws Exception;
	        
	        public  List<TecnologiaTratamientoAguaUasbcircuDTO> getDataTratamientoAguaUASBByFiltros(String tipoTecno)
    	            throws Exception;
	        
	        
	        public List<TecnologiaTratamientoAguaAnaerobios> getTecnologiaTratamientoAguaAnaerobios()
	                throws Exception;

	            public void saveTecnologiaTratamientoAguaAnaerobios(
	                TecnologiaTratamientoAguaAnaerobios entity,List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception;

	            public void deleteTecnologiaTratamientoAguaAnaerobios(
	                TecnologiaTratamientoAguaAnaerobios entity) throws Exception;

	            public void updateTecnologiaTratamientoAguaAnaerobios(
	                TecnologiaTratamientoAguaAnaerobios entity,List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception;

	            public TecnologiaTratamientoAguaAnaerobios getTecnologiaTratamientoAguaAnaerobios(
	                Long tecnologiaTratamientoAguaId) throws Exception;

	            public List<TecnologiaTratamientoAguaAnaerobios> findByCriteriaInTecnologiaTratamientoAguaAnaerobios(
	                Object[] variables, Object[] variablesBetween,
	                Object[] variablesBetweenDates) throws Exception;

	            public List<TecnologiaTratamientoAguaAnaerobios> findPageTecnologiaTratamientoAguaAnaerobios(
	                String sortColumnName, boolean sortAscending, int startRow,
	                int maxResults) throws Exception;

	            public Long findTotalNumberTecnologiaTratamientoAguaAnaerobios()
	                throws Exception;

	            public List<TecnologiaTratamientoAguaAnaerobiosDTO> getDataTecnologiaTratamientoAguaAnaerobios()
	                throws Exception;
	            
	            public  List<TecnologiaTratamientoAguaAnaerobiosDTO> getDataTratamientoAguaAnaerobiosByFiltros(String tipoTecno)
    	            throws Exception;
	            public List<TecnologiaTratamientoAguaDetalleDTO> getDataTecnologiaTratamientoAguaDetalleByFiltroUasb(Long tecnologiaTratamientoAguaId)
	                    throws Exception;
	            
	            public List<TecnologiaTratamientoAguaDetalleDTO> getDataTecnologiaTratamientoAguaDetalleByFiltroSedimentador(Long tecnologiaTratamientoAguaId)
	                    throws Exception;
	            
	            public List<TecnologiaTratamientoAguaDetalleDTO> getDataTecnologiaTratamientoAguaDetalleByFiltroFacultativa(Long tecnologiaTratamientoAguaId)
	                    throws Exception;
	            
	            public List<TecnologiaTratamientoAguaDetalleDTO> getDataTecnologiaTratamientoAguaDetalleByFiltroAnaerobios(Long tecnologiaTratamientoAguaId)
	                    throws Exception;
	            
	            public List<TecnologiaTratamientoAguaHumedalartificial> getTecnologiaTratamientoAguaHumedalartificial()
	                    throws Exception;

	                public void saveTecnologiaTratamientoAguaHumedalartificial(
	                    TecnologiaTratamientoAguaHumedalartificial entity, List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle)
	                    throws Exception;

	                public void deleteTecnologiaTratamientoAguaHumedalartificial(
	                    TecnologiaTratamientoAguaHumedalartificial entity)
	                    throws Exception;

	                public void updateTecnologiaTratamientoAguaHumedalartificial(
	                    TecnologiaTratamientoAguaHumedalartificial entity)
	                    throws Exception;

	                public TecnologiaTratamientoAguaHumedalartificial getTecnologiaTratamientoAguaHumedalartificial(
	                    Long tecnologiaTratamientoAguaId) throws Exception;

	                public List<TecnologiaTratamientoAguaHumedalartificial> findByCriteriaInTecnologiaTratamientoAguaHumedalartificial(
	                    Object[] variables, Object[] variablesBetween,
	                    Object[] variablesBetweenDates) throws Exception;

	                public List<TecnologiaTratamientoAguaHumedalartificial> findPageTecnologiaTratamientoAguaHumedalartificial(
	                    String sortColumnName, boolean sortAscending, int startRow,
	                    int maxResults) throws Exception;
	                
	                public List<CostosTecnologiaPorAlternativaTtaguaDTO>  pr_comparativa_costos_tecnologia_tratamiento_agua(Long alternativa) throws Exception;

	                public Long findTotalNumberTecnologiaTratamientoAguaHumedalartificial()
	                    throws Exception;

	                public List<TecnologiaTratamientoAguaHumedalartificialDTO> getDataTecnologiaTratamientoAguaHumedalartificial()
	                    throws Exception;
	                
	                public List<TecnologiaTratamientoAguaHumedalartificialDTO> getDataTratamientoAguaHumedalByFiltros(String tipoTecno)
		                    throws Exception;
	                
	                public List<TecnologiaTratamientoAguaColectores> getTecnologiaTratamientoAguaColectores()
	                        throws Exception;

	                    public void saveTecnologiaTratamientoAguaColectores(
	                        TecnologiaTratamientoAguaColectores entity) throws Exception;

	                    public void deleteTecnologiaTratamientoAguaColectores(
	                        TecnologiaTratamientoAguaColectores entity) throws Exception;

	                    public void updateTecnologiaTratamientoAguaColectores(
	                        TecnologiaTratamientoAguaColectores entity) throws Exception;

	                    public TecnologiaTratamientoAguaColectores getTecnologiaTratamientoAguaColectores(
	                        Long tecnologiaTratamientoAguaId) throws Exception;

	                    public List<TecnologiaTratamientoAguaColectores> findByCriteriaInTecnologiaTratamientoAguaColectores(
	                        Object[] variables, Object[] variablesBetween,
	                        Object[] variablesBetweenDates) throws Exception;

	                    public List<TecnologiaTratamientoAguaColectores> findPageTecnologiaTratamientoAguaColectores(
	                        String sortColumnName, boolean sortAscending, int startRow,
	                        int maxResults) throws Exception;

	                    public Long findTotalNumberTecnologiaTratamientoAguaColectores()
	                        throws Exception;

	                    public List<TecnologiaTratamientoAguaColectoresDTO> getDataTecnologiaTratamientoAguaColectores()
	                        throws Exception;

	                    public List<TecnologiaTratamientoAguaFiltroPercolador> getTecnologiaTratamientoAguaFiltroPercolador()
	                        throws Exception;

	                    public void saveTecnologiaTratamientoAguaFiltroPercolador(
	                        TecnologiaTratamientoAguaFiltroPercolador entity)
	                        throws Exception;

	                    public void deleteTecnologiaTratamientoAguaFiltroPercolador(
	                        TecnologiaTratamientoAguaFiltroPercolador entity)
	                        throws Exception;

	                    public void updateTecnologiaTratamientoAguaFiltroPercolador(
	                        TecnologiaTratamientoAguaFiltroPercolador entity)
	                        throws Exception;

	                    public TecnologiaTratamientoAguaFiltroPercolador getTecnologiaTratamientoAguaFiltroPercolador(
	                        Long tecnologiaTratamientoAguaId) throws Exception;

	                    public List<TecnologiaTratamientoAguaFiltroPercolador> findByCriteriaInTecnologiaTratamientoAguaFiltroPercolador(
	                        Object[] variables, Object[] variablesBetween,
	                        Object[] variablesBetweenDates) throws Exception;

	                    public List<TecnologiaTratamientoAguaFiltroPercolador> findPageTecnologiaTratamientoAguaFiltroPercolador(
	                        String sortColumnName, boolean sortAscending, int startRow,
	                        int maxResults) throws Exception;

	                    public Long findTotalNumberTecnologiaTratamientoAguaFiltroPercolador()
	                        throws Exception;

	                    public List<TecnologiaTratamientoAguaFiltroPercoladorDTO> getDataTecnologiaTratamientoAguaFiltroPercolador()
	                        throws Exception;

	                    public List<TecnologiaTratamientoAguaLodosActivados> getTecnologiaTratamientoAguaLodosActivados()
	                        throws Exception;

	                    public void saveTecnologiaTratamientoAguaLodosActivados(
	                        TecnologiaTratamientoAguaLodosActivados entity)
	                        throws Exception;

	                    public void deleteTecnologiaTratamientoAguaLodosActivados(
	                        TecnologiaTratamientoAguaLodosActivados entity)
	                        throws Exception;

	                    public void updateTecnologiaTratamientoAguaLodosActivados(
	                        TecnologiaTratamientoAguaLodosActivados entity)
	                        throws Exception;

	                    public TecnologiaTratamientoAguaLodosActivados getTecnologiaTratamientoAguaLodosActivados(
	                        Long tecnologiaTratamientoAguaId) throws Exception;

	                    public List<TecnologiaTratamientoAguaLodosActivados> findByCriteriaInTecnologiaTratamientoAguaLodosActivados(
	                        Object[] variables, Object[] variablesBetween,
	                        Object[] variablesBetweenDates) throws Exception;

	                    public List<TecnologiaTratamientoAguaLodosActivados> findPageTecnologiaTratamientoAguaLodosActivados(
	                        String sortColumnName, boolean sortAscending, int startRow,
	                        int maxResults) throws Exception;

	                    public Long findTotalNumberTecnologiaTratamientoAguaLodosActivados()
	                        throws Exception;

	                    public List<TecnologiaTratamientoAguaLodosActivadosDTO> getDataTecnologiaTratamientoAguaLodosActivados()
	                        throws Exception;

	                    public List<TecnologiaTratamientoAguaSediSecundario> getTecnologiaTratamientoAguaSediSecundario()
	                        throws Exception;

	                    public void saveTecnologiaTratamientoAguaSediSecundario(
	                        TecnologiaTratamientoAguaSediSecundario entity)
	                        throws Exception;

	                    public void deleteTecnologiaTratamientoAguaSediSecundario(
	                        TecnologiaTratamientoAguaSediSecundario entity)
	                        throws Exception;

	                    public void updateTecnologiaTratamientoAguaSediSecundario(
	                        TecnologiaTratamientoAguaSediSecundario entity)
	                        throws Exception;

	                    public TecnologiaTratamientoAguaSediSecundario getTecnologiaTratamientoAguaSediSecundario(
	                        Long tecnologiaTratamientoAguaId) throws Exception;

	                    public List<TecnologiaTratamientoAguaSediSecundario> findByCriteriaInTecnologiaTratamientoAguaSediSecundario(
	                        Object[] variables, Object[] variablesBetween,
	                        Object[] variablesBetweenDates) throws Exception;

	                    public List<TecnologiaTratamientoAguaSediSecundario> findPageTecnologiaTratamientoAguaSediSecundario(
	                        String sortColumnName, boolean sortAscending, int startRow,
	                        int maxResults) throws Exception;

	                    public Long findTotalNumberTecnologiaTratamientoAguaSediSecundario()
	                        throws Exception;

	                    public List<TecnologiaTratamientoAguaSediSecundarioDTO> getDataTecnologiaTratamientoAguaSediSecundario()
	                        throws Exception;

	                    public List<TecnologiaTratamientoAguaTbiodigestor> getTecnologiaTratamientoAguaTbiodigestor()
	                        throws Exception;

	                    public void saveTecnologiaTratamientoAguaTbiodigestor(
	                        TecnologiaTratamientoAguaTbiodigestor entity) throws Exception;

	                    public void deleteTecnologiaTratamientoAguaTbiodigestor(
	                        TecnologiaTratamientoAguaTbiodigestor entity) throws Exception;

	                    public void updateTecnologiaTratamientoAguaTbiodigestor(
	                        TecnologiaTratamientoAguaTbiodigestor entity) throws Exception;

	                    public TecnologiaTratamientoAguaTbiodigestor getTecnologiaTratamientoAguaTbiodigestor(
	                        Long tecnologiaTratamientoAguaId) throws Exception;

	                    public List<TecnologiaTratamientoAguaTbiodigestor> findByCriteriaInTecnologiaTratamientoAguaTbiodigestor(
	                        Object[] variables, Object[] variablesBetween,
	                        Object[] variablesBetweenDates) throws Exception;

	                    public List<TecnologiaTratamientoAguaTbiodigestor> findPageTecnologiaTratamientoAguaTbiodigestor(
	                        String sortColumnName, boolean sortAscending, int startRow,
	                        int maxResults) throws Exception;

	                    public Long findTotalNumberTecnologiaTratamientoAguaTbiodigestor()
	                        throws Exception;

	                    public List<TecnologiaTratamientoAguaTbiodigestorDTO> getDataTecnologiaTratamientoAguaTbiodigestor()
	                        throws Exception;
}
