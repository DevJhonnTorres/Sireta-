package co.com.arcosoft.presentation.businessDelegate2;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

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

import co.com.arcosoft.modelo.control.IAlternativaBeneficiosLogic;
import co.com.arcosoft.modelo.control.IAlternativaCostosLogic;
import co.com.arcosoft.modelo.control.IAlternativaStaLogic;
import co.com.arcosoft.modelo.control.IAnaLaboratorioLogic;
import co.com.arcosoft.modelo.control.IAnaLaboratorioVariableLogic;

import co.com.arcosoft.modelo.control.ICiudadLogic;
import co.com.arcosoft.modelo.control.ICompaniaLogic;

import co.com.arcosoft.modelo.control.ICriterioSeleccionLogic;
import co.com.arcosoft.modelo.control.IDatAnaLaboratorioDetLogic;
import co.com.arcosoft.modelo.control.IDatAnaLaboratorioLogic;
import co.com.arcosoft.modelo.control.IDatAnalisisBeneficiosLogic;
import co.com.arcosoft.modelo.control.IDatAnalisisCostosLogic;
import co.com.arcosoft.modelo.control.IDatAnalisisJerarquicoEvalCriterioLogic;
import co.com.arcosoft.modelo.control.IDatAnalisisJerarquicoSubcriterioLogic;
import co.com.arcosoft.modelo.control.IInformesLogic;
import co.com.arcosoft.modelo.control.IRecursosTtaguaLogic;
import co.com.arcosoft.modelo.control.ITecnologiaTratamientoAguaAnaerobiosLogic;
import co.com.arcosoft.modelo.control.ITecnologiaTratamientoAguaColectoresLogic;
import co.com.arcosoft.modelo.control.ITecnologiaTratamientoAguaDetalleLogic;
import co.com.arcosoft.modelo.control.ITecnologiaTratamientoAguaFacultivaLogic;
import co.com.arcosoft.modelo.control.ITecnologiaTratamientoAguaFiltroPercoladorLogic;
import co.com.arcosoft.modelo.control.ITecnologiaTratamientoAguaHumedalartificialLogic;
import co.com.arcosoft.modelo.control.ITecnologiaTratamientoAguaLodosActivadosLogic;
import co.com.arcosoft.modelo.control.ITecnologiaTratamientoAguaLogic;
import co.com.arcosoft.modelo.control.ITecnologiaTratamientoAguaSediSecundarioLogic;
import co.com.arcosoft.modelo.control.ITecnologiaTratamientoAguaSediprimaLogic;
import co.com.arcosoft.modelo.control.ITecnologiaTratamientoAguaTbiodigestorLogic;
import co.com.arcosoft.modelo.control.ITecnologiaTratamientoAguaUasbcircuLogic;

import co.com.arcosoft.modelo.control.InformesLogic;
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

import co.com.arcosoft.modelo.informes.dto.CatalogProductoDTO;
import co.com.arcosoft.modelo.informes.dto.CatalogoEquiposDTO;
import co.com.arcosoft.modelo.informes.dto.CatalogoPlanRevisionDTO;
import co.com.arcosoft.modelo.informes.dto.CierreCostosTotalesDTO;
import co.com.arcosoft.modelo.informes.dto.CompraMaderaDTO;
import co.com.arcosoft.modelo.informes.dto.ConsolidadoNominaDTO;
import co.com.arcosoft.modelo.informes.dto.ConsultaCajaMenorDTO;
import co.com.arcosoft.modelo.informes.dto.ConsultaCompraMateriaPrimaDTO;
import co.com.arcosoft.modelo.informes.dto.ConsultaCompraProductosDTO;
import co.com.arcosoft.modelo.informes.dto.ConsultaComprobantePagoDTO;
import co.com.arcosoft.modelo.informes.dto.ConsultaCostosDiferidosDTO;
import co.com.arcosoft.modelo.informes.dto.ConsultaDiferidosDTO;
import co.com.arcosoft.modelo.informes.dto.ConsultaInventarioMaderaDTO;
import co.com.arcosoft.modelo.informes.dto.ConsultaOtrosMovimientosInventarioDTO;
import co.com.arcosoft.modelo.informes.dto.ConsultaServiciosRealizadosMaquinariaDTO;
import co.com.arcosoft.modelo.informes.dto.ConsultaStockMaquinariaDTO;
import co.com.arcosoft.modelo.informes.dto.CosechasLoteDTO;
import co.com.arcosoft.modelo.informes.dto.CostosIndirectosEquipoDTO;
import co.com.arcosoft.modelo.informes.dto.CostosTecnologiaPorAlternativaTtaguaDTO;
import co.com.arcosoft.modelo.informes.dto.CostosTotalesDTO;
import co.com.arcosoft.modelo.informes.dto.CotizacionesMaderaDTO;
import co.com.arcosoft.modelo.informes.dto.CuadroPrecipitacionDiariaDTO;
import co.com.arcosoft.modelo.informes.dto.ExportarPlanRevisionDTO;
import co.com.arcosoft.modelo.informes.dto.FacturaServiciosConsolidadosDTO;
import co.com.arcosoft.modelo.informes.dto.GrosorCompraMaderaNormalDTO;
import co.com.arcosoft.modelo.informes.dto.InventarioMesMaderaDTO;
import co.com.arcosoft.modelo.informes.dto.ListaAbonosDTO;
import co.com.arcosoft.modelo.informes.dto.ListaProduccionDTO;
import co.com.arcosoft.modelo.informes.dto.ListaRecursosTtaguaDTO;
import co.com.arcosoft.modelo.informes.dto.ListaEquiposCategoriaDTO;
import co.com.arcosoft.modelo.informes.dto.ListaMaderaDTO;
import co.com.arcosoft.modelo.informes.dto.ListaNivel2ClientesmqDTO;
import co.com.arcosoft.modelo.informes.dto.ListaNivel4ClientesmqDTO;
import co.com.arcosoft.modelo.informes.dto.ListaNivel4DTO;
import co.com.arcosoft.modelo.informes.dto.ListaPlanillaNominaDTO;
import co.com.arcosoft.modelo.informes.dto.ListaPlanillaNominaDetalladoDTO;
import co.com.arcosoft.modelo.informes.dto.ListaVariablesAnaLaboratorioDTO;
import co.com.arcosoft.modelo.informes.dto.ListadoGuiaDespachoMercanciaPTDTO;
import co.com.arcosoft.modelo.informes.dto.ListadoPalletDTO;
import co.com.arcosoft.modelo.informes.dto.ListadoPedidosPTDTO;
import co.com.arcosoft.modelo.informes.dto.ListadoPinesMaquinariaDTO;
import co.com.arcosoft.modelo.informes.dto.ListadoProduccionPTDTO;
import co.com.arcosoft.modelo.informes.dto.ListadoProximosMttoEquiposDTO;
import co.com.arcosoft.modelo.informes.dto.NominaDetalladaDTO;
import co.com.arcosoft.modelo.informes.dto.PagosNotasClientesDTO;
import co.com.arcosoft.modelo.informes.dto.ProduccionAcumFincaDTO;
import co.com.arcosoft.modelo.informes.dto.ProgMttoPreventivosMaqDTO;
import co.com.arcosoft.modelo.informes.dto.ProgramacionLaboresMaqDTO;
import co.com.arcosoft.modelo.informes.dto.ProntuarioLotesDTO;
import co.com.arcosoft.modelo.informes.dto.ProyeccionLaboresLoteDTO;
import co.com.arcosoft.modelo.informes.dto.ReporteCheckListDTO;
import co.com.arcosoft.modelo.informes.dto.SolicitudesMttoEquipoDTO;
import co.com.arcosoft.modelo.informes.dto.TipoSubCuartonDTO;
import co.com.arcosoft.modelo.informes.dto.TipoSubTablaDTO;
import co.com.arcosoft.modelo.informes.dto.TiquetesBasculaDTO;
import co.com.arcosoft.modelo.informes.dto.TiquetesBasculaDespachosInformeDTO;
import co.com.arcosoft.modelo.informes.dto.logServiciosMaqDTO;

/**
 * Use a Business Delegate to reduce coupling between presentation-tier clients
 * and business services. The Business Delegate hides the underlying
 * implementation details of the business service, such as lookup and access
 * details of the EJB architecture. The Business Delegate acts as a client-side
 * business abstraction; it provides an abstraction for, and thus hides, the
 * implementation of the business services. Using a Business Delegate reduces
 * the coupling between presentation-tier clients and the system's business
 * services. Depending on the implementation strategy, the Business Delegate may
 * shield clients from possible volatility in the implementation of the business
 * service API. Potentially, this reduces the number of changes that must be
 * made to the presentation-tier client code when the business service API or
 * its underlying implementation changes.
 *
 * However, interface methods in the Business Delegate may still require
 * modification if the underlying business service API changes. Admittedly,
 * though, it is more likely that changes will be made to the business service
 * rather than to the Business Delegate.
 *
 * Often, developers are skeptical when a design goal such as abstracting the
 * business layer causes additional upfront work in return for future gains.
 * However, using this pattern or its strategies results in only a small amount
 * of additional upfront work and provides considerable benefits. The main
 * benefit is hiding the details of the underlying service. For example, the
 * client can become transparent to naming and lookup services. The Business
 * Delegate also handles the exceptions from the business services, such as
 * java.rmi.Remote exceptions, Java Messages Service (JMS) exceptions and so on.
 * The Business Delegate may intercept such service level exceptions and
 * generate application level exceptions instead. Application level exceptions
 * are easier to handle by the clients, and may be user friendly. The Business
 * Delegate may also transparently perform any retry or recovery operations
 * necessary in the event of a service failure without exposing the client to
 * the problem until it is determined that the problem is not resolvable. These
 * gains present a compelling reason to use the pattern.
 *
 * Another benefit is that the delegate may cache results and references to
 * remote business services. Caching can significantly improve performance,
 * because it limits unnecessary and potentially costly round trips over the
 * network.
 *
 * A Business Delegate uses a component called the Lookup Service. The Lookup
 * Service is responsible for hiding the underlying implementation details of
 * the business service lookup code. The Lookup Service may be written as part
 * of the Delegate, but we recommend that it be implemented as a separate
 * component, as outlined in the Service Locator pattern (See "Service Locator"
 * on page 368.)
 *
 * When the Business Delegate is used with a Session Facade, typically there is
 * a one-to-one relationship between the two. This one-to-one relationship
 * exists because logic that might have been encapsulated in a Business Delegate
 * relating to its interaction with multiple business services (creating a
 * one-to-many relationship) will often be factored back into a Session Facade.
 *
 * Finally, it should be noted that this pattern could be used to reduce
 * coupling between other tiers, not simply the presentation and the business
 * tiers.
 *
 * @author Zathura Code Generator http://code.google.com/p/zathura
 *         www.zathuracode.org
 *
 */
@Scope("singleton")
@Service("BusinessDelegator2View")
public class BusinessDelegator2View implements IBusinessDelegator2View {
	@SuppressWarnings("unused")
	private static final Logger log = LoggerFactory.getLogger(BusinessDelegator2View.class);

	@Autowired
	private ITecnologiaTratamientoAguaLogic tecnologiaTratamientoAguaLogic;
	@Autowired
	private IRecursosTtaguaLogic recursosTtaguaLogic;
	@Autowired
	private ITecnologiaTratamientoAguaDetalleLogic tecnologiaTratamientoAguaDetalleLogic;
	@Autowired
	private IInformesLogic informesLogic;
	@Autowired
	private ITecnologiaTratamientoAguaSediprimaLogic tecnologiaTratamientoAguaSediprimaLogic;
	@Autowired
	private ITecnologiaTratamientoAguaFacultivaLogic tecnologiaTratamientoAguaFacultivaLogic;
	@Autowired
	private ITecnologiaTratamientoAguaUasbcircuLogic tecnologiaTratamientoAguaUasbcircuLogic;
	@Autowired
	private ITecnologiaTratamientoAguaAnaerobiosLogic tecnologiaTratamientoAguaAnaerobiosLogic;

	@Autowired
	private ITecnologiaTratamientoAguaHumedalartificialLogic tecnologiaTratamientoAguaHumedalartificialLogic;

	@Autowired
	private ITecnologiaTratamientoAguaColectoresLogic tecnologiaTratamientoAguaColectoresLogic;
	@Autowired
	private ITecnologiaTratamientoAguaFiltroPercoladorLogic tecnologiaTratamientoAguaFiltroPercoladorLogic;
	@Autowired
	private ITecnologiaTratamientoAguaLodosActivadosLogic tecnologiaTratamientoAguaLodosActivadosLogic;
	@Autowired
	private ITecnologiaTratamientoAguaSediSecundarioLogic tecnologiaTratamientoAguaSediSecundarioLogic;
	@Autowired
	private ITecnologiaTratamientoAguaTbiodigestorLogic tecnologiaTratamientoAguaTbiodigestorLogic;

	public List<TecnologiaTratamientoAgua> getTecnologiaTratamientoAgua() throws Exception {
		return tecnologiaTratamientoAguaLogic.getTecnologiaTratamientoAgua();
	}

	public void saveTecnologiaTratamientoAgua(TecnologiaTratamientoAgua entity,
			List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception {
		tecnologiaTratamientoAguaLogic.saveTecnologiaTratamientoAgua(entity, dataDetalle);
	}

	public void deleteTecnologiaTratamientoAgua(TecnologiaTratamientoAgua entity) throws Exception {
		tecnologiaTratamientoAguaLogic.deleteTecnologiaTratamientoAgua(entity);
	}

	public void updateTecnologiaTratamientoAgua(TecnologiaTratamientoAgua entity,
			List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception {
		tecnologiaTratamientoAguaLogic.updateTecnologiaTratamientoAgua(entity, dataDetalle);
	}

	public TecnologiaTratamientoAgua getTecnologiaTratamientoAgua(Long tecnologiaTratamientoAguaId) throws Exception {
		TecnologiaTratamientoAgua tecnologiaTratamientoAgua = null;

		try {
			tecnologiaTratamientoAgua = tecnologiaTratamientoAguaLogic
					.getTecnologiaTratamientoAgua(tecnologiaTratamientoAguaId);
		} catch (Exception e) {
			throw e;
		}

		return tecnologiaTratamientoAgua;
	}

	public List<TecnologiaTratamientoAgua> findByCriteriaInTecnologiaTratamientoAgua(Object[] variables,
			Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception {
		return tecnologiaTratamientoAguaLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	public List<TecnologiaTratamientoAgua> findPageTecnologiaTratamientoAgua(String sortColumnName,
			boolean sortAscending, int startRow, int maxResults) throws Exception {
		return tecnologiaTratamientoAguaLogic.findPageTecnologiaTratamientoAgua(sortColumnName, sortAscending, startRow,
				maxResults);
	}

	public Long findTotalNumberTecnologiaTratamientoAgua() throws Exception {
		return tecnologiaTratamientoAguaLogic.findTotalNumberTecnologiaTratamientoAgua();
	}

	public List<TecnologiaTratamientoAguaDTO> getDataTecnologiaTratamientoAgua() throws Exception {
		return tecnologiaTratamientoAguaLogic.getDataTecnologiaTratamientoAgua();
	}

	public List<TecnologiaTratamientoAguaDTO> getDataTratamientoAguaByFiltros(String tipoTecno) throws Exception {
		return tecnologiaTratamientoAguaLogic.getDataTratamientoAguaByFiltros(tipoTecno);
	}

	public List<RecursosTtagua> getRecursosTtagua() throws Exception {
		return recursosTtaguaLogic.getRecursosTtagua();
	}

	public void saveRecursosTtagua(RecursosTtagua entity) throws Exception {
		recursosTtaguaLogic.saveRecursosTtagua(entity);
	}

	public void deleteRecursosTtagua(RecursosTtagua entity) throws Exception {
		recursosTtaguaLogic.deleteRecursosTtagua(entity);
	}

	public void updateRecursosTtagua(RecursosTtagua entity) throws Exception {
		recursosTtaguaLogic.updateRecursosTtagua(entity);
	}

	public RecursosTtagua getRecursosTtagua(Long recursosTtaguaId) throws Exception {
		RecursosTtagua recursosTtagua = null;

		try {
			recursosTtagua = recursosTtaguaLogic.getRecursosTtagua(recursosTtaguaId);
		} catch (Exception e) {
			throw e;
		}

		return recursosTtagua;
	}

	public List<RecursosTtagua> findByCriteriaInRecursosTtagua(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception {
		return recursosTtaguaLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	public List<RecursosTtagua> findPageRecursosTtagua(String sortColumnName, boolean sortAscending, int startRow,
			int maxResults) throws Exception {
		return recursosTtaguaLogic.findPageRecursosTtagua(sortColumnName, sortAscending, startRow, maxResults);
	}

	public Long findTotalNumberRecursosTtagua() throws Exception {
		return recursosTtaguaLogic.findTotalNumberRecursosTtagua();
	}

	public List<RecursosTtaguaDTO> getDataRecursosTtagua() throws Exception {
		return recursosTtaguaLogic.getDataRecursosTtagua();
	}

	public List<TecnologiaTratamientoAguaDetalle> getTecnologiaTratamientoAguaDetalle() throws Exception {
		return tecnologiaTratamientoAguaDetalleLogic.getTecnologiaTratamientoAguaDetalle();
	}

	public void saveTecnologiaTratamientoAguaDetalle(TecnologiaTratamientoAguaDetalle entity) throws Exception {
		tecnologiaTratamientoAguaDetalleLogic.saveTecnologiaTratamientoAguaDetalle(entity);
	}

	public void deleteTecnologiaTratamientoAguaDetalle(TecnologiaTratamientoAguaDetalle entity) throws Exception {
		tecnologiaTratamientoAguaDetalleLogic.deleteTecnologiaTratamientoAguaDetalle(entity);
	}

	public void updateTecnologiaTratamientoAguaDetalle(TecnologiaTratamientoAguaDetalle entity) throws Exception {
		tecnologiaTratamientoAguaDetalleLogic.updateTecnologiaTratamientoAguaDetalle(entity);
	}

	public TecnologiaTratamientoAguaDetalle getTecnologiaTratamientoAguaDetalle(Long tecnologiaTratamientoAguaDetalleId)
			throws Exception {
		TecnologiaTratamientoAguaDetalle tecnologiaTratamientoAguaDetalle = null;

		try {
			tecnologiaTratamientoAguaDetalle = tecnologiaTratamientoAguaDetalleLogic
					.getTecnologiaTratamientoAguaDetalle(tecnologiaTratamientoAguaDetalleId);
		} catch (Exception e) {
			throw e;
		}

		return tecnologiaTratamientoAguaDetalle;
	}

	public List<TecnologiaTratamientoAguaDetalle> findByCriteriaInTecnologiaTratamientoAguaDetalle(Object[] variables,
			Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception {
		return tecnologiaTratamientoAguaDetalleLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	public List<TecnologiaTratamientoAguaDetalle> findPageTecnologiaTratamientoAguaDetalle(String sortColumnName,
			boolean sortAscending, int startRow, int maxResults) throws Exception {
		return tecnologiaTratamientoAguaDetalleLogic.findPageTecnologiaTratamientoAguaDetalle(sortColumnName,
				sortAscending, startRow, maxResults);
	}

	public Long findTotalNumberTecnologiaTratamientoAguaDetalle() throws Exception {
		return tecnologiaTratamientoAguaDetalleLogic.findTotalNumberTecnologiaTratamientoAguaDetalle();
	}

	public List<TecnologiaTratamientoAguaDetalleDTO> getDataTecnologiaTratamientoAguaDetalle() throws Exception {
		return tecnologiaTratamientoAguaDetalleLogic.getDataTecnologiaTratamientoAguaDetalle();
	}

	public List<TecnologiaTratamientoAguaDetalleDTO> getDataTecnologiaTratamientoAguaDetalleByFiltro(
			Long tecnologiaTratamientoAguaId) throws Exception {
		return tecnologiaTratamientoAguaDetalleLogic
				.getDataTecnologiaTratamientoAguaDetalleByFiltro(tecnologiaTratamientoAguaId);
	}

	public List<ListaRecursosTtaguaDTO> pr_lista_recursos(Long compania, String tipotecnologia) throws Exception {
		return informesLogic.pr_lista_recursos(compania, tipotecnologia);
	}

	public List<TecnologiaTratamientoAguaSediprima> getTecnologiaTratamientoAguaSediprima() throws Exception {
		return tecnologiaTratamientoAguaSediprimaLogic.getTecnologiaTratamientoAguaSediprima();
	}

	public void saveTecnologiaTratamientoAguaSediprima(TecnologiaTratamientoAguaSediprima entity,
			List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception {
		tecnologiaTratamientoAguaSediprimaLogic.saveTecnologiaTratamientoAguaSediprima(entity, dataDetalle);
	}

	public void deleteTecnologiaTratamientoAguaSediprima(TecnologiaTratamientoAguaSediprima entity) throws Exception {
		tecnologiaTratamientoAguaSediprimaLogic.deleteTecnologiaTratamientoAguaSediprima(entity);
	}

	public void updateTecnologiaTratamientoAguaSediprima(TecnologiaTratamientoAguaSediprima entity,
			List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception {
		tecnologiaTratamientoAguaSediprimaLogic.updateTecnologiaTratamientoAguaSediprima(entity, dataDetalle);
	}

	public TecnologiaTratamientoAguaSediprima getTecnologiaTratamientoAguaSediprima(Long tecnologiaTratamientoAguaId)
			throws Exception {
		TecnologiaTratamientoAguaSediprima tecnologiaTratamientoAguaSediprima = null;

		try {
			tecnologiaTratamientoAguaSediprima = tecnologiaTratamientoAguaSediprimaLogic
					.getTecnologiaTratamientoAguaSediprima(tecnologiaTratamientoAguaId);
		} catch (Exception e) {
			throw e;
		}

		return tecnologiaTratamientoAguaSediprima;
	}

	public List<TecnologiaTratamientoAguaSediprima> findByCriteriaInTecnologiaTratamientoAguaSediprima(
			Object[] variables, Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception {
		return tecnologiaTratamientoAguaSediprimaLogic.findByCriteria(variables, variablesBetween,
				variablesBetweenDates);
	}

	public List<TecnologiaTratamientoAguaSediprima> findPageTecnologiaTratamientoAguaSediprima(String sortColumnName,
			boolean sortAscending, int startRow, int maxResults) throws Exception {
		return tecnologiaTratamientoAguaSediprimaLogic.findPageTecnologiaTratamientoAguaSediprima(sortColumnName,
				sortAscending, startRow, maxResults);
	}

	public Long findTotalNumberTecnologiaTratamientoAguaSediprima() throws Exception {
		return tecnologiaTratamientoAguaSediprimaLogic.findTotalNumberTecnologiaTratamientoAguaSediprima();
	}

	// filtro

	public List<TecnologiaTratamientoAguaSediprimaDTO> getDataTratamientoAguaSedimentadorByFiltros(String tipoTecno)
			throws Exception {
		return tecnologiaTratamientoAguaSediprimaLogic.getDataTratamientoAguaSedimentadorByFiltros(tipoTecno);
	}

	public List<TecnologiaTratamientoAguaSediprimaDTO> getDataTecnologiaTratamientoAguaSediprima() throws Exception {
		return tecnologiaTratamientoAguaSediprimaLogic.getDataTecnologiaTratamientoAguaSediprima();
	}

	public List<TecnologiaTratamientoAguaFacultiva> getTecnologiaTratamientoAguaFacultiva() throws Exception {
		return tecnologiaTratamientoAguaFacultivaLogic.getTecnologiaTratamientoAguaFacultiva();
	}

	public void saveTecnologiaTratamientoAguaFacultiva(TecnologiaTratamientoAguaFacultiva entity,
			List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception {
		tecnologiaTratamientoAguaFacultivaLogic.saveTecnologiaTratamientoAguaFacultiva(entity, dataDetalle);
	}

	public void deleteTecnologiaTratamientoAguaFacultiva(TecnologiaTratamientoAguaFacultiva entity) throws Exception {
		tecnologiaTratamientoAguaFacultivaLogic.deleteTecnologiaTratamientoAguaFacultiva(entity);
	}

	public void updateTecnologiaTratamientoAguaFacultiva(TecnologiaTratamientoAguaFacultiva entity,
			List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception {
		tecnologiaTratamientoAguaFacultivaLogic.updateTecnologiaTratamientoAguaFacultiva(entity, dataDetalle);
	}

	public TecnologiaTratamientoAguaFacultiva getTecnologiaTratamientoAguaFacultiva(Long tecnologiaTratamientoAguaId)
			throws Exception {
		TecnologiaTratamientoAguaFacultiva tecnologiaTratamientoAguaFacultiva = null;

		try {
			tecnologiaTratamientoAguaFacultiva = tecnologiaTratamientoAguaFacultivaLogic
					.getTecnologiaTratamientoAguaFacultiva(tecnologiaTratamientoAguaId);
		} catch (Exception e) {
			throw e;
		}

		return tecnologiaTratamientoAguaFacultiva;
	}

	public List<TecnologiaTratamientoAguaFacultiva> findByCriteriaInTecnologiaTratamientoAguaFacultiva(
			Object[] variables, Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception {
		return tecnologiaTratamientoAguaFacultivaLogic.findByCriteria(variables, variablesBetween,
				variablesBetweenDates);
	}

	public List<TecnologiaTratamientoAguaFacultiva> findPageTecnologiaTratamientoAguaFacultiva(String sortColumnName,
			boolean sortAscending, int startRow, int maxResults) throws Exception {
		return tecnologiaTratamientoAguaFacultivaLogic.findPageTecnologiaTratamientoAguaFacultiva(sortColumnName,
				sortAscending, startRow, maxResults);
	}

	public Long findTotalNumberTecnologiaTratamientoAguaFacultiva() throws Exception {
		return tecnologiaTratamientoAguaFacultivaLogic.findTotalNumberTecnologiaTratamientoAguaFacultiva();
	}

	public List<TecnologiaTratamientoAguaFacultivaDTO> getDataTecnologiaTratamientoAguaFacultiva() throws Exception {
		return tecnologiaTratamientoAguaFacultivaLogic.getDataTecnologiaTratamientoAguaFacultiva();
	}

	public List<TecnologiaTratamientoAguaFacultivaDTO> getDataTratamientoAguaFacultativaByFiltros(String tipoTecno)
			throws Exception {
		return tecnologiaTratamientoAguaFacultivaLogic.getDataTratamientoAguaFacultativaByFiltros(tipoTecno);
	}

	public List<TecnologiaTratamientoAguaUasbcircu> getTecnologiaTratamientoAguaUasbcircu() throws Exception {
		return tecnologiaTratamientoAguaUasbcircuLogic.getTecnologiaTratamientoAguaUasbcircu();
	}

	public void saveTecnologiaTratamientoAguaUasbcircu(TecnologiaTratamientoAguaUasbcircu entity,
			List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception {
		tecnologiaTratamientoAguaUasbcircuLogic.saveTecnologiaTratamientoAguaUasbcircu(entity, dataDetalle);
	}

	public void deleteTecnologiaTratamientoAguaUasbcircu(TecnologiaTratamientoAguaUasbcircu entity) throws Exception {
		tecnologiaTratamientoAguaUasbcircuLogic.deleteTecnologiaTratamientoAguaUasbcircu(entity);
	}

	public void updateTecnologiaTratamientoAguaUasbcircu(TecnologiaTratamientoAguaUasbcircu entity,
			List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception {
		tecnologiaTratamientoAguaUasbcircuLogic.updateTecnologiaTratamientoAguaUasbcircu(entity, dataDetalle);
	}

	public TecnologiaTratamientoAguaUasbcircu getTecnologiaTratamientoAguaUasbcircu(Long tecnologiaTratamientoAguaId)
			throws Exception {
		TecnologiaTratamientoAguaUasbcircu tecnologiaTratamientoAguaUasbcircu = null;

		try {
			tecnologiaTratamientoAguaUasbcircu = tecnologiaTratamientoAguaUasbcircuLogic
					.getTecnologiaTratamientoAguaUasbcircu(tecnologiaTratamientoAguaId);
		} catch (Exception e) {
			throw e;
		}

		return tecnologiaTratamientoAguaUasbcircu;
	}

	public List<TecnologiaTratamientoAguaUasbcircu> findByCriteriaInTecnologiaTratamientoAguaUasbcircu(
			Object[] variables, Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception {
		return tecnologiaTratamientoAguaUasbcircuLogic.findByCriteria(variables, variablesBetween,
				variablesBetweenDates);
	}

	public List<TecnologiaTratamientoAguaUasbcircu> findPageTecnologiaTratamientoAguaUasbcircu(String sortColumnName,
			boolean sortAscending, int startRow, int maxResults) throws Exception {
		return tecnologiaTratamientoAguaUasbcircuLogic.findPageTecnologiaTratamientoAguaUasbcircu(sortColumnName,
				sortAscending, startRow, maxResults);
	}

	public Long findTotalNumberTecnologiaTratamientoAguaUasbcircu() throws Exception {
		return tecnologiaTratamientoAguaUasbcircuLogic.findTotalNumberTecnologiaTratamientoAguaUasbcircu();
	}

	public List<TecnologiaTratamientoAguaUasbcircuDTO> getDataTecnologiaTratamientoAguaUasbcircu() throws Exception {
		return tecnologiaTratamientoAguaUasbcircuLogic.getDataTecnologiaTratamientoAguaUasbcircu();
	}

	public List<TecnologiaTratamientoAguaUasbcircuDTO> getDataTratamientoAguaUASBByFiltros(String tipoTecno)
			throws Exception {
		return tecnologiaTratamientoAguaUasbcircuLogic.getDataTratamientoAguaUASBByFiltros(tipoTecno);
	}

	public List<TecnologiaTratamientoAguaAnaerobios> getTecnologiaTratamientoAguaAnaerobios() throws Exception {
		return tecnologiaTratamientoAguaAnaerobiosLogic.getTecnologiaTratamientoAguaAnaerobios();
	}

	public void saveTecnologiaTratamientoAguaAnaerobios(TecnologiaTratamientoAguaAnaerobios entity,
			List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception {
		tecnologiaTratamientoAguaAnaerobiosLogic.saveTecnologiaTratamientoAguaAnaerobios(entity, dataDetalle);
	}

	public void deleteTecnologiaTratamientoAguaAnaerobios(TecnologiaTratamientoAguaAnaerobios entity) throws Exception {
		tecnologiaTratamientoAguaAnaerobiosLogic.deleteTecnologiaTratamientoAguaAnaerobios(entity);
	}

	public void updateTecnologiaTratamientoAguaAnaerobios(TecnologiaTratamientoAguaAnaerobios entity,
			List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception {
		tecnologiaTratamientoAguaAnaerobiosLogic.updateTecnologiaTratamientoAguaAnaerobios(entity, dataDetalle);
	}

	public TecnologiaTratamientoAguaAnaerobios getTecnologiaTratamientoAguaAnaerobios(Long tecnologiaTratamientoAguaId)
			throws Exception {
		TecnologiaTratamientoAguaAnaerobios tecnologiaTratamientoAguaAnaerobios = null;

		try {
			tecnologiaTratamientoAguaAnaerobios = tecnologiaTratamientoAguaAnaerobiosLogic
					.getTecnologiaTratamientoAguaAnaerobios(tecnologiaTratamientoAguaId);
		} catch (Exception e) {
			throw e;
		}

		return tecnologiaTratamientoAguaAnaerobios;
	}

	public List<TecnologiaTratamientoAguaAnaerobios> findByCriteriaInTecnologiaTratamientoAguaAnaerobios(
			Object[] variables, Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception {
		return tecnologiaTratamientoAguaAnaerobiosLogic.findByCriteria(variables, variablesBetween,
				variablesBetweenDates);
	}

	public List<TecnologiaTratamientoAguaAnaerobios> findPageTecnologiaTratamientoAguaAnaerobios(String sortColumnName,
			boolean sortAscending, int startRow, int maxResults) throws Exception {
		return tecnologiaTratamientoAguaAnaerobiosLogic.findPageTecnologiaTratamientoAguaAnaerobios(sortColumnName,
				sortAscending, startRow, maxResults);
	}

	public Long findTotalNumberTecnologiaTratamientoAguaAnaerobios() throws Exception {
		return tecnologiaTratamientoAguaAnaerobiosLogic.findTotalNumberTecnologiaTratamientoAguaAnaerobios();
	}

	public List<TecnologiaTratamientoAguaAnaerobiosDTO> getDataTecnologiaTratamientoAguaAnaerobios() throws Exception {
		return tecnologiaTratamientoAguaAnaerobiosLogic.getDataTecnologiaTratamientoAguaAnaerobios();
	}

	public List<TecnologiaTratamientoAguaAnaerobiosDTO> getDataTratamientoAguaAnaerobiosByFiltros(String tipoTecno)
			throws Exception {
		return tecnologiaTratamientoAguaAnaerobiosLogic.getDataTratamientoAguaAnaerobiosByFiltros(tipoTecno);
	}

	public List<TecnologiaTratamientoAguaDetalleDTO> getDataTecnologiaTratamientoAguaDetalleByFiltroUasb(
			Long tecnologiaTratamientoAguaId) throws Exception {
		return tecnologiaTratamientoAguaDetalleLogic
				.getDataTecnologiaTratamientoAguaDetalleByFiltroUasb(tecnologiaTratamientoAguaId);
	}

	public List<TecnologiaTratamientoAguaDetalleDTO> getDataTecnologiaTratamientoAguaDetalleByFiltroSedimentador(
			Long tecnologiaTratamientoAguaId) throws Exception {
		return tecnologiaTratamientoAguaDetalleLogic
				.getDataTecnologiaTratamientoAguaDetalleByFiltroSedimentador(tecnologiaTratamientoAguaId);
	}

	public List<TecnologiaTratamientoAguaDetalleDTO> getDataTecnologiaTratamientoAguaDetalleByFiltroFacultativa(
			Long tecnologiaTratamientoAguaId) throws Exception {
		return tecnologiaTratamientoAguaDetalleLogic
				.getDataTecnologiaTratamientoAguaDetalleByFiltroFacultativa(tecnologiaTratamientoAguaId);
	}

	public List<TecnologiaTratamientoAguaDetalleDTO> getDataTecnologiaTratamientoAguaDetalleByFiltroAnaerobios(
			Long tecnologiaTratamientoAguaId) throws Exception {
		return tecnologiaTratamientoAguaDetalleLogic
				.getDataTecnologiaTratamientoAguaDetalleByFiltroAnaerobios(tecnologiaTratamientoAguaId);
	}

	public List<TecnologiaTratamientoAguaHumedalartificial> getTecnologiaTratamientoAguaHumedalartificial()
			throws Exception {
		return tecnologiaTratamientoAguaHumedalartificialLogic.getTecnologiaTratamientoAguaHumedalartificial();
	}

	public void saveTecnologiaTratamientoAguaHumedalartificial(TecnologiaTratamientoAguaHumedalartificial entity,
			List<TecnologiaTratamientoAguaDetalleDTO> dataDetalle) throws Exception {
		tecnologiaTratamientoAguaHumedalartificialLogic.saveTecnologiaTratamientoAguaHumedalartificial(entity,
				dataDetalle);
	}

	public void deleteTecnologiaTratamientoAguaHumedalartificial(TecnologiaTratamientoAguaHumedalartificial entity)
			throws Exception {
		tecnologiaTratamientoAguaHumedalartificialLogic.deleteTecnologiaTratamientoAguaHumedalartificial(entity);
	}

	public void updateTecnologiaTratamientoAguaHumedalartificial(TecnologiaTratamientoAguaHumedalartificial entity)
			throws Exception {
		tecnologiaTratamientoAguaHumedalartificialLogic.updateTecnologiaTratamientoAguaHumedalartificial(entity);
	}

	public TecnologiaTratamientoAguaHumedalartificial getTecnologiaTratamientoAguaHumedalartificial(
			Long tecnologiaTratamientoAguaId) throws Exception {
		TecnologiaTratamientoAguaHumedalartificial tecnologiaTratamientoAguaHumedalartificial = null;

		try {
			tecnologiaTratamientoAguaHumedalartificial = tecnologiaTratamientoAguaHumedalartificialLogic
					.getTecnologiaTratamientoAguaHumedalartificial(tecnologiaTratamientoAguaId);
		} catch (Exception e) {
			throw e;
		}

		return tecnologiaTratamientoAguaHumedalartificial;
	}

	public List<TecnologiaTratamientoAguaHumedalartificial> findByCriteriaInTecnologiaTratamientoAguaHumedalartificial(
			Object[] variables, Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception {
		return tecnologiaTratamientoAguaHumedalartificialLogic.findByCriteria(variables, variablesBetween,
				variablesBetweenDates);
	}

	public List<TecnologiaTratamientoAguaHumedalartificial> findPageTecnologiaTratamientoAguaHumedalartificial(
			String sortColumnName, boolean sortAscending, int startRow, int maxResults) throws Exception {
		return tecnologiaTratamientoAguaHumedalartificialLogic.findPageTecnologiaTratamientoAguaHumedalartificial(
				sortColumnName, sortAscending, startRow, maxResults);
	}

	public Long findTotalNumberTecnologiaTratamientoAguaHumedalartificial() throws Exception {
		return tecnologiaTratamientoAguaHumedalartificialLogic
				.findTotalNumberTecnologiaTratamientoAguaHumedalartificial();
	}

	public List<TecnologiaTratamientoAguaHumedalartificialDTO> getDataTecnologiaTratamientoAguaHumedalartificial()
			throws Exception {
		return tecnologiaTratamientoAguaHumedalartificialLogic.getDataTecnologiaTratamientoAguaHumedalartificial();
	}

	public List<CostosTecnologiaPorAlternativaTtaguaDTO> pr_comparativa_costos_tecnologia_tratamiento_agua(
			Long alternativa) throws Exception {
		return informesLogic.pr_comparativa_costos_tecnologia_tratamiento_agua(alternativa);
	}

	public List<TecnologiaTratamientoAguaHumedalartificialDTO> getDataTratamientoAguaHumedalByFiltros(String tipoTecno)
			throws Exception {
		return tecnologiaTratamientoAguaHumedalartificialLogic.getDataTratamientoAguaHumedalByFiltros(tipoTecno);
	}

	public List<TecnologiaTratamientoAguaColectores> getTecnologiaTratamientoAguaColectores() throws Exception {
		return tecnologiaTratamientoAguaColectoresLogic.getTecnologiaTratamientoAguaColectores();
	}

	public void saveTecnologiaTratamientoAguaColectores(TecnologiaTratamientoAguaColectores entity) throws Exception {
		tecnologiaTratamientoAguaColectoresLogic.saveTecnologiaTratamientoAguaColectores(entity);
	}

	public void deleteTecnologiaTratamientoAguaColectores(TecnologiaTratamientoAguaColectores entity) throws Exception {
		tecnologiaTratamientoAguaColectoresLogic.deleteTecnologiaTratamientoAguaColectores(entity);
	}

	public void updateTecnologiaTratamientoAguaColectores(TecnologiaTratamientoAguaColectores entity) throws Exception {
		tecnologiaTratamientoAguaColectoresLogic.updateTecnologiaTratamientoAguaColectores(entity);
	}

	public TecnologiaTratamientoAguaColectores getTecnologiaTratamientoAguaColectores(Long tecnologiaTratamientoAguaId)
			throws Exception {
		TecnologiaTratamientoAguaColectores tecnologiaTratamientoAguaColectores = null;

		try {
			tecnologiaTratamientoAguaColectores = tecnologiaTratamientoAguaColectoresLogic
					.getTecnologiaTratamientoAguaColectores(tecnologiaTratamientoAguaId);
		} catch (Exception e) {
			throw e;
		}

		return tecnologiaTratamientoAguaColectores;
	}

	public List<TecnologiaTratamientoAguaColectores> findByCriteriaInTecnologiaTratamientoAguaColectores(
			Object[] variables, Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception {
		return tecnologiaTratamientoAguaColectoresLogic.findByCriteria(variables, variablesBetween,
				variablesBetweenDates);
	}

	public List<TecnologiaTratamientoAguaColectores> findPageTecnologiaTratamientoAguaColectores(String sortColumnName,
			boolean sortAscending, int startRow, int maxResults) throws Exception {
		return tecnologiaTratamientoAguaColectoresLogic.findPageTecnologiaTratamientoAguaColectores(sortColumnName,
				sortAscending, startRow, maxResults);
	}

	public Long findTotalNumberTecnologiaTratamientoAguaColectores() throws Exception {
		return tecnologiaTratamientoAguaColectoresLogic.findTotalNumberTecnologiaTratamientoAguaColectores();
	}

	public List<TecnologiaTratamientoAguaColectoresDTO> getDataTecnologiaTratamientoAguaColectores() throws Exception {
		return tecnologiaTratamientoAguaColectoresLogic.getDataTecnologiaTratamientoAguaColectores();
	}

	public List<TecnologiaTratamientoAguaFiltroPercolador> getTecnologiaTratamientoAguaFiltroPercolador()
			throws Exception {
		return tecnologiaTratamientoAguaFiltroPercoladorLogic.getTecnologiaTratamientoAguaFiltroPercolador();
	}

	public void saveTecnologiaTratamientoAguaFiltroPercolador(TecnologiaTratamientoAguaFiltroPercolador entity)
			throws Exception {
		tecnologiaTratamientoAguaFiltroPercoladorLogic.saveTecnologiaTratamientoAguaFiltroPercolador(entity);
	}

	public void deleteTecnologiaTratamientoAguaFiltroPercolador(TecnologiaTratamientoAguaFiltroPercolador entity)
			throws Exception {
		tecnologiaTratamientoAguaFiltroPercoladorLogic.deleteTecnologiaTratamientoAguaFiltroPercolador(entity);
	}

	public void updateTecnologiaTratamientoAguaFiltroPercolador(TecnologiaTratamientoAguaFiltroPercolador entity)
			throws Exception {
		tecnologiaTratamientoAguaFiltroPercoladorLogic.updateTecnologiaTratamientoAguaFiltroPercolador(entity);
	}

	public TecnologiaTratamientoAguaFiltroPercolador getTecnologiaTratamientoAguaFiltroPercolador(
			Long tecnologiaTratamientoAguaId) throws Exception {
		TecnologiaTratamientoAguaFiltroPercolador tecnologiaTratamientoAguaFiltroPercolador = null;

		try {
			tecnologiaTratamientoAguaFiltroPercolador = tecnologiaTratamientoAguaFiltroPercoladorLogic
					.getTecnologiaTratamientoAguaFiltroPercolador(tecnologiaTratamientoAguaId);
		} catch (Exception e) {
			throw e;
		}

		return tecnologiaTratamientoAguaFiltroPercolador;
	}

	public List<TecnologiaTratamientoAguaFiltroPercolador> findByCriteriaInTecnologiaTratamientoAguaFiltroPercolador(
			Object[] variables, Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception {
		return tecnologiaTratamientoAguaFiltroPercoladorLogic.findByCriteria(variables, variablesBetween,
				variablesBetweenDates);
	}

	public List<TecnologiaTratamientoAguaFiltroPercolador> findPageTecnologiaTratamientoAguaFiltroPercolador(
			String sortColumnName, boolean sortAscending, int startRow, int maxResults) throws Exception {
		return tecnologiaTratamientoAguaFiltroPercoladorLogic
				.findPageTecnologiaTratamientoAguaFiltroPercolador(sortColumnName, sortAscending, startRow, maxResults);
	}

	public Long findTotalNumberTecnologiaTratamientoAguaFiltroPercolador() throws Exception {
		return tecnologiaTratamientoAguaFiltroPercoladorLogic
				.findTotalNumberTecnologiaTratamientoAguaFiltroPercolador();
	}

	public List<TecnologiaTratamientoAguaFiltroPercoladorDTO> getDataTecnologiaTratamientoAguaFiltroPercolador()
			throws Exception {
		return tecnologiaTratamientoAguaFiltroPercoladorLogic.getDataTecnologiaTratamientoAguaFiltroPercolador();
	}

	public List<TecnologiaTratamientoAguaLodosActivados> getTecnologiaTratamientoAguaLodosActivados() throws Exception {
		return tecnologiaTratamientoAguaLodosActivadosLogic.getTecnologiaTratamientoAguaLodosActivados();
	}

	public void saveTecnologiaTratamientoAguaLodosActivados(TecnologiaTratamientoAguaLodosActivados entity)
			throws Exception {
		tecnologiaTratamientoAguaLodosActivadosLogic.saveTecnologiaTratamientoAguaLodosActivados(entity);
	}

	public void deleteTecnologiaTratamientoAguaLodosActivados(TecnologiaTratamientoAguaLodosActivados entity)
			throws Exception {
		tecnologiaTratamientoAguaLodosActivadosLogic.deleteTecnologiaTratamientoAguaLodosActivados(entity);
	}

	public void updateTecnologiaTratamientoAguaLodosActivados(TecnologiaTratamientoAguaLodosActivados entity)
			throws Exception {
		tecnologiaTratamientoAguaLodosActivadosLogic.updateTecnologiaTratamientoAguaLodosActivados(entity);
	}

	public TecnologiaTratamientoAguaLodosActivados getTecnologiaTratamientoAguaLodosActivados(
			Long tecnologiaTratamientoAguaId) throws Exception {
		TecnologiaTratamientoAguaLodosActivados tecnologiaTratamientoAguaLodosActivados = null;

		try {
			tecnologiaTratamientoAguaLodosActivados = tecnologiaTratamientoAguaLodosActivadosLogic
					.getTecnologiaTratamientoAguaLodosActivados(tecnologiaTratamientoAguaId);
		} catch (Exception e) {
			throw e;
		}

		return tecnologiaTratamientoAguaLodosActivados;
	}

	public List<TecnologiaTratamientoAguaLodosActivados> findByCriteriaInTecnologiaTratamientoAguaLodosActivados(
			Object[] variables, Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception {
		return tecnologiaTratamientoAguaLodosActivadosLogic.findByCriteria(variables, variablesBetween,
				variablesBetweenDates);
	}

	public List<TecnologiaTratamientoAguaLodosActivados> findPageTecnologiaTratamientoAguaLodosActivados(
			String sortColumnName, boolean sortAscending, int startRow, int maxResults) throws Exception {
		return tecnologiaTratamientoAguaLodosActivadosLogic
				.findPageTecnologiaTratamientoAguaLodosActivados(sortColumnName, sortAscending, startRow, maxResults);
	}

	public Long findTotalNumberTecnologiaTratamientoAguaLodosActivados() throws Exception {
		return tecnologiaTratamientoAguaLodosActivadosLogic.findTotalNumberTecnologiaTratamientoAguaLodosActivados();
	}

	public List<TecnologiaTratamientoAguaLodosActivadosDTO> getDataTecnologiaTratamientoAguaLodosActivados()
			throws Exception {
		return tecnologiaTratamientoAguaLodosActivadosLogic.getDataTecnologiaTratamientoAguaLodosActivados();
	}

	public List<TecnologiaTratamientoAguaSediSecundario> getTecnologiaTratamientoAguaSediSecundario() throws Exception {
		return tecnologiaTratamientoAguaSediSecundarioLogic.getTecnologiaTratamientoAguaSediSecundario();
	}

	public void saveTecnologiaTratamientoAguaSediSecundario(TecnologiaTratamientoAguaSediSecundario entity)
			throws Exception {
		tecnologiaTratamientoAguaSediSecundarioLogic.saveTecnologiaTratamientoAguaSediSecundario(entity);
	}

	public void deleteTecnologiaTratamientoAguaSediSecundario(TecnologiaTratamientoAguaSediSecundario entity)
			throws Exception {
		tecnologiaTratamientoAguaSediSecundarioLogic.deleteTecnologiaTratamientoAguaSediSecundario(entity);
	}

	public void updateTecnologiaTratamientoAguaSediSecundario(TecnologiaTratamientoAguaSediSecundario entity)
			throws Exception {
		tecnologiaTratamientoAguaSediSecundarioLogic.updateTecnologiaTratamientoAguaSediSecundario(entity);
	}

	public TecnologiaTratamientoAguaSediSecundario getTecnologiaTratamientoAguaSediSecundario(
			Long tecnologiaTratamientoAguaId) throws Exception {
		TecnologiaTratamientoAguaSediSecundario tecnologiaTratamientoAguaSediSecundario = null;

		try {
			tecnologiaTratamientoAguaSediSecundario = tecnologiaTratamientoAguaSediSecundarioLogic
					.getTecnologiaTratamientoAguaSediSecundario(tecnologiaTratamientoAguaId);
		} catch (Exception e) {
			throw e;
		}

		return tecnologiaTratamientoAguaSediSecundario;
	}

	public List<TecnologiaTratamientoAguaSediSecundario> findByCriteriaInTecnologiaTratamientoAguaSediSecundario(
			Object[] variables, Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception {
		return tecnologiaTratamientoAguaSediSecundarioLogic.findByCriteria(variables, variablesBetween,
				variablesBetweenDates);
	}

	public List<TecnologiaTratamientoAguaSediSecundario> findPageTecnologiaTratamientoAguaSediSecundario(
			String sortColumnName, boolean sortAscending, int startRow, int maxResults) throws Exception {
		return tecnologiaTratamientoAguaSediSecundarioLogic
				.findPageTecnologiaTratamientoAguaSediSecundario(sortColumnName, sortAscending, startRow, maxResults);
	}

	public Long findTotalNumberTecnologiaTratamientoAguaSediSecundario() throws Exception {
		return tecnologiaTratamientoAguaSediSecundarioLogic.findTotalNumberTecnologiaTratamientoAguaSediSecundario();
	}

	public List<TecnologiaTratamientoAguaSediSecundarioDTO> getDataTecnologiaTratamientoAguaSediSecundario()
			throws Exception {
		return tecnologiaTratamientoAguaSediSecundarioLogic.getDataTecnologiaTratamientoAguaSediSecundario();
	}

	public List<TecnologiaTratamientoAguaTbiodigestor> getTecnologiaTratamientoAguaTbiodigestor() throws Exception {
		return tecnologiaTratamientoAguaTbiodigestorLogic.getTecnologiaTratamientoAguaTbiodigestor();
	}

	public void saveTecnologiaTratamientoAguaTbiodigestor(TecnologiaTratamientoAguaTbiodigestor entity)
			throws Exception {
		tecnologiaTratamientoAguaTbiodigestorLogic.saveTecnologiaTratamientoAguaTbiodigestor(entity);
	}

	public void deleteTecnologiaTratamientoAguaTbiodigestor(TecnologiaTratamientoAguaTbiodigestor entity)
			throws Exception {
		tecnologiaTratamientoAguaTbiodigestorLogic.deleteTecnologiaTratamientoAguaTbiodigestor(entity);
	}

	public void updateTecnologiaTratamientoAguaTbiodigestor(TecnologiaTratamientoAguaTbiodigestor entity)
			throws Exception {
		tecnologiaTratamientoAguaTbiodigestorLogic.updateTecnologiaTratamientoAguaTbiodigestor(entity);
	}

	public TecnologiaTratamientoAguaTbiodigestor getTecnologiaTratamientoAguaTbiodigestor(
			Long tecnologiaTratamientoAguaId) throws Exception {
		TecnologiaTratamientoAguaTbiodigestor tecnologiaTratamientoAguaTbiodigestor = null;

		try {
			tecnologiaTratamientoAguaTbiodigestor = tecnologiaTratamientoAguaTbiodigestorLogic
					.getTecnologiaTratamientoAguaTbiodigestor(tecnologiaTratamientoAguaId);
		} catch (Exception e) {
			throw e;
		}

		return tecnologiaTratamientoAguaTbiodigestor;
	}

	public List<TecnologiaTratamientoAguaTbiodigestor> findByCriteriaInTecnologiaTratamientoAguaTbiodigestor(
			Object[] variables, Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception {
		return tecnologiaTratamientoAguaTbiodigestorLogic.findByCriteria(variables, variablesBetween,
				variablesBetweenDates);
	}

	public List<TecnologiaTratamientoAguaTbiodigestor> findPageTecnologiaTratamientoAguaTbiodigestor(
			String sortColumnName, boolean sortAscending, int startRow, int maxResults) throws Exception {
		return tecnologiaTratamientoAguaTbiodigestorLogic.findPageTecnologiaTratamientoAguaTbiodigestor(sortColumnName,
				sortAscending, startRow, maxResults);
	}

	public Long findTotalNumberTecnologiaTratamientoAguaTbiodigestor() throws Exception {
		return tecnologiaTratamientoAguaTbiodigestorLogic.findTotalNumberTecnologiaTratamientoAguaTbiodigestor();
	}

	public List<TecnologiaTratamientoAguaTbiodigestorDTO> getDataTecnologiaTratamientoAguaTbiodigestor()
			throws Exception {
		return tecnologiaTratamientoAguaTbiodigestorLogic.getDataTecnologiaTratamientoAguaTbiodigestor();
	}
}