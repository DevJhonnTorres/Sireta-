package co.com.arcosoft.presentation.businessDelegate;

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

import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.control.*;
import co.com.arcosoft.modelo.dto.*;
import co.com.arcosoft.modelo.informes.dto.AnalisisDiatraeaDTO;
import co.com.arcosoft.modelo.informes.dto.AnalisisEnfermedadDTO;
import co.com.arcosoft.modelo.informes.dto.AnalisisEnfermedadVer2DTO;
import co.com.arcosoft.modelo.informes.dto.AnalisisJeraCostoBeneficioDTO;
import co.com.arcosoft.modelo.informes.dto.AnalisisJerarquicoDTO;
import co.com.arcosoft.modelo.informes.dto.AnalisisJerarquicoEvalCriterioDTO;
import co.com.arcosoft.modelo.informes.dto.AnalisisPlagaDTO;
import co.com.arcosoft.modelo.informes.dto.AnalisisPlagaVer2DTO;
import co.com.arcosoft.modelo.informes.dto.AnalisisProcesoIndustrialDTO;
import co.com.arcosoft.modelo.informes.dto.BasculaVehiculosPesarDTO;
import co.com.arcosoft.modelo.informes.dto.BasculaVehiculosTararDTO;
import co.com.arcosoft.modelo.informes.dto.CalculoProxMttoDTO;
import co.com.arcosoft.modelo.informes.dto.CatalogProductoDTO;
import co.com.arcosoft.modelo.informes.dto.CatalogoEquiposDTO;
import co.com.arcosoft.modelo.informes.dto.ConsolidadoNominaDTO;
import co.com.arcosoft.modelo.informes.dto.ConsultaDatPlanLaborDTO;
import co.com.arcosoft.modelo.informes.dto.ConsultaEventosPorPagarDTO;
import co.com.arcosoft.modelo.informes.dto.ConsultaMttoDTO;
import co.com.arcosoft.modelo.informes.dto.ConsultaOrdenTrabajoDesDTO;
import co.com.arcosoft.modelo.informes.dto.ConsultaSolicitudesParaMttoDTO;
import co.com.arcosoft.modelo.informes.dto.ConsultaStockDTO;
import co.com.arcosoft.modelo.informes.dto.ConsultaStockMaquinariaDTO;
import co.com.arcosoft.modelo.informes.dto.ConsultaTiqueteSinAnalisisCalidadFrutoDTO;
import co.com.arcosoft.modelo.informes.dto.ConsultaTiqueteSinAnalisisCalidadFrutoDetalleDTO;
import co.com.arcosoft.modelo.informes.dto.CostosIndirectosDTO;
import co.com.arcosoft.modelo.informes.dto.CostosIndirectosEquipoDTO;
import co.com.arcosoft.modelo.informes.dto.CostosInsumosDetalladoDTO;
import co.com.arcosoft.modelo.informes.dto.CostosTotalesDTO;
import co.com.arcosoft.modelo.informes.dto.CuadroPrecipitacionDiariaDTO;
import co.com.arcosoft.modelo.informes.dto.DatosClimaticosDTO;
import co.com.arcosoft.modelo.informes.dto.DatosEvaporimetrosDTO;
import co.com.arcosoft.modelo.informes.dto.DetalleInsumosLoteDTO;
import co.com.arcosoft.modelo.informes.dto.DetalleInsumosMaquinariaDTO;
import co.com.arcosoft.modelo.informes.dto.DisponibilidadHidricaDTO;
import co.com.arcosoft.modelo.informes.dto.DistribucionAreaCultivoDTO;
import co.com.arcosoft.modelo.informes.dto.DistribucionAreaFincaDTO;
import co.com.arcosoft.modelo.informes.dto.DistribucionAreaVariedadDTO;
import co.com.arcosoft.modelo.informes.dto.EstadoOrdenTrabajoDTO;
import co.com.arcosoft.modelo.informes.dto.HorasMaquinaDetalladoDTO;
import co.com.arcosoft.modelo.informes.dto.IncidenciaEnfermedadDTO;
import co.com.arcosoft.modelo.informes.dto.InterfaceNomina85DTO;
import co.com.arcosoft.modelo.informes.dto.LineaBaseAsociacionDTO;
import co.com.arcosoft.modelo.informes.dto.LineaBaseProductorDTO;
import co.com.arcosoft.modelo.informes.dto.ListaNivel4DTO;
import co.com.arcosoft.modelo.informes.dto.ListaVariablesAnaLaboratorioDTO;
import co.com.arcosoft.modelo.informes.dto.ListaVariablesSanidadDTO;
import co.com.arcosoft.modelo.informes.dto.ListadoProximosMttoEquiposDTO;
import co.com.arcosoft.modelo.informes.dto.ListadoRecursosDTO;
import co.com.arcosoft.modelo.informes.dto.MovimientoVagonCosechaDTO;
import co.com.arcosoft.modelo.informes.dto.MttoCheckListEquipoDTO;
import co.com.arcosoft.modelo.informes.dto.MttoHorasTrabajadasEquipoDTO;
import co.com.arcosoft.modelo.informes.dto.MttoParadasFabricaDTO;
import co.com.arcosoft.modelo.informes.dto.MttoPlanFabricaDTO;
import co.com.arcosoft.modelo.informes.dto.MttoProyeccionMttoDTO;
import co.com.arcosoft.modelo.informes.dto.MttoReporteFallasEquipoDTO;
import co.com.arcosoft.modelo.informes.dto.MttoSalidaCombustibleEquipoDTO;
import co.com.arcosoft.modelo.informes.dto.NominaDetalladaDTO;
import co.com.arcosoft.modelo.informes.dto.PluviometriaDTO;
import co.com.arcosoft.modelo.informes.dto.PrecipitacionAniosDTO;
import co.com.arcosoft.modelo.informes.dto.ProduccionAcumFincaDTO;
import co.com.arcosoft.modelo.informes.dto.ProduccionCortesDTO;
import co.com.arcosoft.modelo.informes.dto.ProduccionLoteArcansasDTO;
import co.com.arcosoft.modelo.informes.dto.ProductoresPorTecnicoDTO;
import co.com.arcosoft.modelo.informes.dto.ProgramaCosechaDTO;
import co.com.arcosoft.modelo.informes.dto.ProgramaRiegosDTO;
import co.com.arcosoft.modelo.informes.dto.ProgramacionLaboresDTO;
import co.com.arcosoft.modelo.informes.dto.ProgramacionSiembraCosechaDTO;
import co.com.arcosoft.modelo.informes.dto.ProntuarioLotesDTO;
import co.com.arcosoft.modelo.informes.dto.ProyeccionLaboresLoteDTO;
import co.com.arcosoft.modelo.informes.dto.SolicitudesMttoEquipoDTO;
import co.com.arcosoft.modelo.informes.dto.TiquetesBasculaDTO;
import co.com.arcosoft.modelo.informes.dto.TiquetesBasculaDespachosInformeDTO;
import co.com.arcosoft.modelo.informes.dto.TiquetesBasculaImprimirDespachosDTO;
import co.com.arcosoft.modelo.informes.dto.TiquetesBasculaImprimirProdDTO;
import co.com.arcosoft.modelo.informes.dto.TiquetesBasculaProduccionInformeDTO;
import co.com.arcosoft.modelo.informes.dto.ValoresPosiblesVariablesSanidadVegetalDTO;
import co.com.arcosoft.modelo.informes.dto.interfaceManagerExpRegistrosMODTO;

/**
 * Use a Business Delegate to reduce coupling between presentation-tier clients
 * and business services. The Business Delegate hides the underlying
 * implementation details of the business service, such as lookup and access
 * details of the EJB architecture.
 *
 * The Business Delegate acts as a client-side business abstraction; it provides
 * an abstraction for, and thus hides, the implementation of the business
 * services. Using a Business Delegate reduces the coupling between
 * presentation-tier clients and the system's business services. Depending on
 * the implementation strategy, the Business Delegate may shield clients from
 * possible volatility in the implementation of the business service API.
 * Potentially, this reduces the number of changes that must be made to the
 * presentation-tier client code when the business service API or its underlying
 * implementation changes.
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
 * benefit is hiding the details of the underlying Logic. For example, the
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
 * A Business Delegate uses a component called the Lookup Logic. The Lookup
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
@Service("BusinessDelegatorView")
public class BusinessDelegatorView implements IBusinessDelegatorView {

	private static final Logger log = LoggerFactory.getLogger(BusinessDelegatorView.class);
	@Autowired
	private IAnioFiscalLogic anioFiscalLogic;
	@Autowired
	private ICiudadLogic ciudadLogic;
	@Autowired
	private ICompaniaLogic companiaLogic;

	@Autowired
	private IPaisLogic paisLogic;

	@Autowired
	private IEstadoLogic estadoLogic;

	@Autowired
	private IItemsMenuLogic itemsMenuLogic;
	@Autowired
	private IInformesLogic informesLogic;
	@Autowired
	private IGroupAuthoritiesLogic groupAuthoritiesLogic;
	@Autowired
	private IGroupMembersLogic groupMembersLogic;
	@Autowired
	private IGroupsLogic groupsLogic;
	@Autowired
	private IUsuariosLogic usuariosLogic;
	@Autowired
	private IAlternativaBeneficiosLogic alternativaBeneficiosLogic;
	@Autowired
	private IAlternativaCostosLogic alternativaCostosLogic;
	@Autowired
	private IAlternativaStaLogic alternativaStaLogic;

	@Autowired
	private ICriterioSeleccionLogic criterioSeleccionLogic;
	@Autowired
	private IDatAnalisisBeneficiosLogic datAnalisisBeneficiosLogic;
	@Autowired
	private IDatAnalisisCostosLogic datAnalisisCostosLogic;
	@Autowired
	private IDatAnalisisJerarquicoSubcriterioLogic datAnalisisJerarquicoSubcriterioLogic;
	@Autowired
	private IDatMatrizComparacionParesLogic datMatrizComparacionParesLogic;

	@Autowired
	private IListaBeneficiosLogic listaBeneficiosLogic;
	@Autowired
	private IListaCostosLogic listaCostosLogic;

	@Autowired
	private IProyectoLogic proyectoLogic;
	@Autowired
	private IProyectoAlternativaStaLogic proyectoAlternativaStaLogic;
	@Autowired
	private IProyectoCriteriosSeleccionLogic proyectoCriteriosSeleccionLogic;
	@Autowired
	private ISubAlternativaBeneficiosLogic subAlternativaBeneficiosLogic;
	@Autowired
	private ISubAlternativaCostosLogic subAlternativaCostosLogic;
	@Autowired
	private ISubAlternativaStaLogic subAlternativaStaLogic;
	@Autowired
	private ISubCriterioSeleccionLogic subCriterioSeleccionLogic;

	@Autowired
	private IAnaLaboratorioLogic anaLaboratorioLogic;
	@Autowired
	private IAnaLaboratorioVariableLogic anaLaboratorioVariableLogic;
	@Autowired
	private IDatAnaLaboratorioLogic datAnaLaboratorioLogic;
	@Autowired
	private IDatAnaLaboratorioDetLogic datAnaLaboratorioDetLogic;
	@Autowired
	private IVariableLabLogic variableLabLogic;

	@Autowired
	private IDatAnalisisJerarquicoEvalCriterioLogic datAnalisisJerarquicoEvalCriterioLogic;

	@Autowired
	private IAutocompletadoLogic autocompletadoLogic;

	public List<AlternativaBeneficios> getAlternativaBeneficios() throws Exception {
		return alternativaBeneficiosLogic.getAlternativaBeneficios();
	}

	public void saveAlternativaBeneficios(AlternativaBeneficios entity) throws Exception {
		alternativaBeneficiosLogic.saveAlternativaBeneficios(entity);
	}

	public void deleteAlternativaBeneficios(AlternativaBeneficios entity) throws Exception {
		alternativaBeneficiosLogic.deleteAlternativaBeneficios(entity);
	}

	public void updateAlternativaBeneficios(AlternativaBeneficios entity) throws Exception {
		alternativaBeneficiosLogic.updateAlternativaBeneficios(entity);
	}

	public AlternativaBeneficios getAlternativaBeneficios(Long alternativaBeneficiosId) throws Exception {
		AlternativaBeneficios alternativaBeneficios = null;

		try {
			alternativaBeneficios = alternativaBeneficiosLogic.getAlternativaBeneficios(alternativaBeneficiosId);
		} catch (Exception e) {
			throw e;
		}

		return alternativaBeneficios;
	}

	public List<AlternativaBeneficios> findByCriteriaInAlternativaBeneficios(Object[] variables,
			Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception {
		return alternativaBeneficiosLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	public List<AlternativaBeneficios> findPageAlternativaBeneficios(String sortColumnName, boolean sortAscending,
			int startRow, int maxResults) throws Exception {
		return alternativaBeneficiosLogic.findPageAlternativaBeneficios(sortColumnName, sortAscending, startRow,
				maxResults);
	}

	public Long findTotalNumberAlternativaBeneficios() throws Exception {
		return alternativaBeneficiosLogic.findTotalNumberAlternativaBeneficios();
	}

	public List<AlternativaBeneficiosDTO> getDataAlternativaBeneficios() throws Exception {
		return alternativaBeneficiosLogic.getDataAlternativaBeneficios();
	}

	public List<AlternativaCostos> getAlternativaCostos() throws Exception {
		return alternativaCostosLogic.getAlternativaCostos();
	}

	public void saveAlternativaCostos(AlternativaCostos entity) throws Exception {
		alternativaCostosLogic.saveAlternativaCostos(entity);
	}

	public void deleteAlternativaCostos(AlternativaCostos entity) throws Exception {
		alternativaCostosLogic.deleteAlternativaCostos(entity);
	}

	public void updateAlternativaCostos(AlternativaCostos entity) throws Exception {
		alternativaCostosLogic.updateAlternativaCostos(entity);
	}

	public AlternativaCostos getAlternativaCostos(Long alternativaCostosId) throws Exception {
		AlternativaCostos alternativaCostos = null;

		try {
			alternativaCostos = alternativaCostosLogic.getAlternativaCostos(alternativaCostosId);
		} catch (Exception e) {
			throw e;
		}

		return alternativaCostos;
	}

	public List<AlternativaCostos> findByCriteriaInAlternativaCostos(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception {
		return alternativaCostosLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	public List<AlternativaCostos> findPageAlternativaCostos(String sortColumnName, boolean sortAscending, int startRow,
			int maxResults) throws Exception {
		return alternativaCostosLogic.findPageAlternativaCostos(sortColumnName, sortAscending, startRow, maxResults);
	}

	public Long findTotalNumberAlternativaCostos() throws Exception {
		return alternativaCostosLogic.findTotalNumberAlternativaCostos();
	}

	public List<AlternativaCostosDTO> getDataAlternativaCostos() throws Exception {
		return alternativaCostosLogic.getDataAlternativaCostos();
	}

	public List<AlternativaSta> getAlternativaSta() throws Exception {
		return alternativaStaLogic.getAlternativaSta();
	}

	public void saveAlternativaSta(AlternativaSta entity, List<AlternativaBeneficiosDTO> dataAlternativaBeneficios,
			List<AlternativaCostosDTO> dataAlternativaCostos,
			List<SubAlternativaStaDTO> dataAlternativaSubAlternativaSta) throws Exception {
		alternativaStaLogic.saveAlternativaSta(entity, dataAlternativaBeneficios, dataAlternativaCostos,
				dataAlternativaSubAlternativaSta);
	}

	public void deleteAlternativaSta(AlternativaSta entity) throws Exception {
		alternativaStaLogic.deleteAlternativaSta(entity);
	}

	public void updateAlternativaSta(AlternativaSta entity, List<AlternativaBeneficiosDTO> dataAlternativaBeneficios,
			List<AlternativaCostosDTO> dataAlternativaCostos,
			List<SubAlternativaStaDTO> dataAlternativaSubAlternativaSta) throws Exception {
		alternativaStaLogic.updateAlternativaSta(entity, dataAlternativaBeneficios, dataAlternativaCostos,
				dataAlternativaSubAlternativaSta);
	}

	public AlternativaSta getAlternativaSta(Long alternativaStaId) throws Exception {
		AlternativaSta alternativaSta = null;

		try {
			alternativaSta = alternativaStaLogic.getAlternativaSta(alternativaStaId);
		} catch (Exception e) {
			throw e;
		}

		return alternativaSta;
	}

	public List<AlternativaSta> findByCriteriaInAlternativaSta(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception {
		return alternativaStaLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	public List<AlternativaSta> findPageAlternativaSta(String sortColumnName, boolean sortAscending, int startRow,
			int maxResults) throws Exception {
		return alternativaStaLogic.findPageAlternativaSta(sortColumnName, sortAscending, startRow, maxResults);
	}

	public Long findTotalNumberAlternativaSta() throws Exception {
		return alternativaStaLogic.findTotalNumberAlternativaSta();
	}

	public List<AlternativaStaDTO> getDataAlternativaSta() throws Exception {
		return alternativaStaLogic.getDataAlternativaSta();
	}

	public List<CriterioSeleccion> getCriterioSeleccion() throws Exception {
		return criterioSeleccionLogic.getCriterioSeleccion();
	}

	public void saveCriterioSeleccion(CriterioSeleccion entity, List<SubCriterioSeleccionDTO> dataSubCriterioSeleccion)
			throws Exception {
		criterioSeleccionLogic.saveCriterioSeleccion(entity, dataSubCriterioSeleccion);
	}

	public void deleteCriterioSeleccion(CriterioSeleccion entity) throws Exception {
		criterioSeleccionLogic.deleteCriterioSeleccion(entity);
	}

	public void updateCriterioSeleccion(CriterioSeleccion entity,
			List<SubCriterioSeleccionDTO> dataSubCriterioSeleccion) throws Exception {
		criterioSeleccionLogic.updateCriterioSeleccion(entity, dataSubCriterioSeleccion);
	}

	public CriterioSeleccion getCriterioSeleccion(Long criterioSeleccionId) throws Exception {
		CriterioSeleccion criterioSeleccion = null;

		try {
			criterioSeleccion = criterioSeleccionLogic.getCriterioSeleccion(criterioSeleccionId);
		} catch (Exception e) {
			throw e;
		}

		return criterioSeleccion;
	}

	public List<CriterioSeleccion> findByCriteriaInCriterioSeleccion(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception {
		return criterioSeleccionLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	public List<CriterioSeleccion> findPageCriterioSeleccion(String sortColumnName, boolean sortAscending, int startRow,
			int maxResults) throws Exception {
		return criterioSeleccionLogic.findPageCriterioSeleccion(sortColumnName, sortAscending, startRow, maxResults);
	}

	public Long findTotalNumberCriterioSeleccion() throws Exception {
		return criterioSeleccionLogic.findTotalNumberCriterioSeleccion();
	}

	public List<CriterioSeleccionDTO> getDataCriterioSeleccion() throws Exception {
		return criterioSeleccionLogic.getDataCriterioSeleccion();
	}

	public List<DatAnalisisBeneficios> getDatAnalisisBeneficios() throws Exception {
		return datAnalisisBeneficiosLogic.getDatAnalisisBeneficios();
	}

	public void saveDatAnalisisBeneficios(DatAnalisisBeneficios entity) throws Exception {
		datAnalisisBeneficiosLogic.saveDatAnalisisBeneficios(entity);
	}

	public void deleteDatAnalisisBeneficios(DatAnalisisBeneficios entity) throws Exception {
		datAnalisisBeneficiosLogic.deleteDatAnalisisBeneficios(entity);
	}

	public void updateDatAnalisisBeneficios(DatAnalisisBeneficios entity) throws Exception {
		datAnalisisBeneficiosLogic.updateDatAnalisisBeneficios(entity);
	}

	public DatAnalisisBeneficios getDatAnalisisBeneficios(Long datAnalisisBeneficiosId) throws Exception {
		DatAnalisisBeneficios datAnalisisBeneficios = null;

		try {
			datAnalisisBeneficios = datAnalisisBeneficiosLogic.getDatAnalisisBeneficios(datAnalisisBeneficiosId);
		} catch (Exception e) {
			throw e;
		}

		return datAnalisisBeneficios;
	}

	public List<DatAnalisisBeneficios> findByCriteriaInDatAnalisisBeneficios(Object[] variables,
			Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception {
		return datAnalisisBeneficiosLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	public List<DatAnalisisBeneficios> findPageDatAnalisisBeneficios(String sortColumnName, boolean sortAscending,
			int startRow, int maxResults) throws Exception {
		return datAnalisisBeneficiosLogic.findPageDatAnalisisBeneficios(sortColumnName, sortAscending, startRow,
				maxResults);
	}

	public Long findTotalNumberDatAnalisisBeneficios() throws Exception {
		return datAnalisisBeneficiosLogic.findTotalNumberDatAnalisisBeneficios();
	}

	public List<DatAnalisisBeneficiosDTO> getDataDatAnalisisBeneficios() throws Exception {
		return datAnalisisBeneficiosLogic.getDataDatAnalisisBeneficios();
	}

	public List<DatAnalisisCostos> getDatAnalisisCostos() throws Exception {
		return datAnalisisCostosLogic.getDatAnalisisCostos();
	}

	public void saveDatAnalisisCostos(DatAnalisisCostos entity) throws Exception {
		datAnalisisCostosLogic.saveDatAnalisisCostos(entity);
	}

	public void deleteDatAnalisisCostos(DatAnalisisCostos entity) throws Exception {
		datAnalisisCostosLogic.deleteDatAnalisisCostos(entity);
	}

	public void updateDatAnalisisCostos(DatAnalisisCostos entity) throws Exception {
		datAnalisisCostosLogic.updateDatAnalisisCostos(entity);
	}

	public DatAnalisisCostos getDatAnalisisCostos(Long datAnalisisCostosId) throws Exception {
		DatAnalisisCostos datAnalisisCostos = null;

		try {
			datAnalisisCostos = datAnalisisCostosLogic.getDatAnalisisCostos(datAnalisisCostosId);
		} catch (Exception e) {
			throw e;
		}

		return datAnalisisCostos;
	}

	public List<DatAnalisisCostos> findByCriteriaInDatAnalisisCostos(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception {
		return datAnalisisCostosLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	public List<DatAnalisisCostos> findPageDatAnalisisCostos(String sortColumnName, boolean sortAscending, int startRow,
			int maxResults) throws Exception {
		return datAnalisisCostosLogic.findPageDatAnalisisCostos(sortColumnName, sortAscending, startRow, maxResults);
	}

	public Long findTotalNumberDatAnalisisCostos() throws Exception {
		return datAnalisisCostosLogic.findTotalNumberDatAnalisisCostos();
	}

	public List<DatAnalisisCostosDTO> getDataDatAnalisisCostos() throws Exception {
		return datAnalisisCostosLogic.getDataDatAnalisisCostos();
	}

	public List<DatAnalisisJerarquicoSubcriterio> getDatAnalisisJerarquicoSubcriterio() throws Exception {
		return datAnalisisJerarquicoSubcriterioLogic.getDatAnalisisJerarquicoSubcriterio();
	}

	public void saveDatAnalisisJerarquicoSubcriterio(DatAnalisisJerarquicoSubcriterio entity) throws Exception {
		datAnalisisJerarquicoSubcriterioLogic.saveDatAnalisisJerarquicoSubcriterio(entity);
	}

	public void deleteDatAnalisisJerarquicoSubcriterio(DatAnalisisJerarquicoSubcriterio entity) throws Exception {
		datAnalisisJerarquicoSubcriterioLogic.deleteDatAnalisisJerarquicoSubcriterio(entity);
	}

	public void updateDatAnalisisJerarquicoSubcriterio(DatAnalisisJerarquicoSubcriterio entity) throws Exception {
		datAnalisisJerarquicoSubcriterioLogic.updateDatAnalisisJerarquicoSubcriterio(entity);
	}

	public DatAnalisisJerarquicoSubcriterio getDatAnalisisJerarquicoSubcriterio(Long datAnalisisJerarquicoSubcriterioId)
			throws Exception {
		DatAnalisisJerarquicoSubcriterio datAnalisisJerarquicoSubcriterio = null;

		try {
			datAnalisisJerarquicoSubcriterio = datAnalisisJerarquicoSubcriterioLogic
					.getDatAnalisisJerarquicoSubcriterio(datAnalisisJerarquicoSubcriterioId);
		} catch (Exception e) {
			throw e;
		}

		return datAnalisisJerarquicoSubcriterio;
	}

	public List<DatAnalisisJerarquicoSubcriterio> findByCriteriaInDatAnalisisJerarquicoSubcriterio(Object[] variables,
			Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception {
		return datAnalisisJerarquicoSubcriterioLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	public List<DatAnalisisJerarquicoSubcriterio> findPageDatAnalisisJerarquicoSubcriterio(String sortColumnName,
			boolean sortAscending, int startRow, int maxResults) throws Exception {
		return datAnalisisJerarquicoSubcriterioLogic.findPageDatAnalisisJerarquicoSubcriterio(sortColumnName,
				sortAscending, startRow, maxResults);
	}

	public Long findTotalNumberDatAnalisisJerarquicoSubcriterio() throws Exception {
		return datAnalisisJerarquicoSubcriterioLogic.findTotalNumberDatAnalisisJerarquicoSubcriterio();
	}

	public List<DatAnalisisJerarquicoSubcriterioDTO> getDataDatAnalisisJerarquicoSubcriterio() throws Exception {
		return datAnalisisJerarquicoSubcriterioLogic.getDataDatAnalisisJerarquicoSubcriterio();
	}

	public List<DatMatrizComparacionPares> getDatMatrizComparacionPares() throws Exception {
		return datMatrizComparacionParesLogic.getDatMatrizComparacionPares();
	}

	public void saveDatMatrizComparacionPares(DatMatrizComparacionPares entity) throws Exception {
		datMatrizComparacionParesLogic.saveDatMatrizComparacionPares(entity);
	}

	public void deleteDatMatrizComparacionPares(DatMatrizComparacionPares entity) throws Exception {
		datMatrizComparacionParesLogic.deleteDatMatrizComparacionPares(entity);
	}

	public void updateDatMatrizComparacionPares(DatMatrizComparacionPares entity) throws Exception {
		datMatrizComparacionParesLogic.updateDatMatrizComparacionPares(entity);
	}

	public DatMatrizComparacionPares getDatMatrizComparacionPares(Long datMatrizComparacionParesId) throws Exception {
		DatMatrizComparacionPares datMatrizComparacionPares = null;

		try {
			datMatrizComparacionPares = datMatrizComparacionParesLogic
					.getDatMatrizComparacionPares(datMatrizComparacionParesId);
		} catch (Exception e) {
			throw e;
		}

		return datMatrizComparacionPares;
	}

	public List<DatMatrizComparacionPares> findByCriteriaInDatMatrizComparacionPares(Object[] variables,
			Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception {
		return datMatrizComparacionParesLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	public List<DatMatrizComparacionPares> findPageDatMatrizComparacionPares(String sortColumnName,
			boolean sortAscending, int startRow, int maxResults) throws Exception {
		return datMatrizComparacionParesLogic.findPageDatMatrizComparacionPares(sortColumnName, sortAscending, startRow,
				maxResults);
	}

	public Long findTotalNumberDatMatrizComparacionPares() throws Exception {
		return datMatrizComparacionParesLogic.findTotalNumberDatMatrizComparacionPares();
	}

	public List<DatMatrizComparacionParesDTO> getDataDatMatrizComparacionPares() throws Exception {
		return datMatrizComparacionParesLogic.getDataDatMatrizComparacionPares();
	}

	public List<ListaBeneficios> getListaBeneficios() throws Exception {
		return listaBeneficiosLogic.getListaBeneficios();
	}

	public void saveListaBeneficios(ListaBeneficios entity) throws Exception {
		listaBeneficiosLogic.saveListaBeneficios(entity);
	}

	public void deleteListaBeneficios(ListaBeneficios entity) throws Exception {
		listaBeneficiosLogic.deleteListaBeneficios(entity);
	}

	public void updateListaBeneficios(ListaBeneficios entity) throws Exception {
		listaBeneficiosLogic.updateListaBeneficios(entity);
	}

	public ListaBeneficios getListaBeneficios(Long listaBeneficiosId) throws Exception {
		ListaBeneficios listaBeneficios = null;

		try {
			listaBeneficios = listaBeneficiosLogic.getListaBeneficios(listaBeneficiosId);
		} catch (Exception e) {
			throw e;
		}

		return listaBeneficios;
	}

	public List<ListaBeneficios> findByCriteriaInListaBeneficios(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception {
		return listaBeneficiosLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	public List<ListaBeneficios> findPageListaBeneficios(String sortColumnName, boolean sortAscending, int startRow,
			int maxResults) throws Exception {
		return listaBeneficiosLogic.findPageListaBeneficios(sortColumnName, sortAscending, startRow, maxResults);
	}

	public Long findTotalNumberListaBeneficios() throws Exception {
		return listaBeneficiosLogic.findTotalNumberListaBeneficios();
	}

	public List<ListaBeneficiosDTO> getDataListaBeneficios() throws Exception {
		return listaBeneficiosLogic.getDataListaBeneficios();
	}

	public List<ListaCostos> getListaCostos() throws Exception {
		return listaCostosLogic.getListaCostos();
	}

	public void saveListaCostos(ListaCostos entity) throws Exception {
		listaCostosLogic.saveListaCostos(entity);
	}

	public void deleteListaCostos(ListaCostos entity) throws Exception {
		listaCostosLogic.deleteListaCostos(entity);
	}

	public void updateListaCostos(ListaCostos entity) throws Exception {
		listaCostosLogic.updateListaCostos(entity);
	}

	public ListaCostos getListaCostos(Long listaCostosId) throws Exception {
		ListaCostos listaCostos = null;

		try {
			listaCostos = listaCostosLogic.getListaCostos(listaCostosId);
		} catch (Exception e) {
			throw e;
		}

		return listaCostos;
	}

	public List<ListaCostos> findByCriteriaInListaCostos(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception {
		return listaCostosLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	public List<ListaCostos> findPageListaCostos(String sortColumnName, boolean sortAscending, int startRow,
			int maxResults) throws Exception {
		return listaCostosLogic.findPageListaCostos(sortColumnName, sortAscending, startRow, maxResults);
	}

	public Long findTotalNumberListaCostos() throws Exception {
		return listaCostosLogic.findTotalNumberListaCostos();
	}

	public List<ListaCostosDTO> getDataListaCostos() throws Exception {
		return listaCostosLogic.getDataListaCostos();
	}

	public List<Proyecto> getProyecto() throws Exception {
		return proyectoLogic.getProyecto();
	}

	public void deleteProyecto(Proyecto entity) throws Exception {
		proyectoLogic.deleteProyecto(entity);
	}

	public Proyecto getProyecto(Long proyectoId) throws Exception {
		Proyecto proyecto = null;

		try {
			proyecto = proyectoLogic.getProyecto(proyectoId);
		} catch (Exception e) {
			throw e;
		}

		return proyecto;
	}

	public List<Proyecto> findByCriteriaInProyecto(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception {
		return proyectoLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	public List<Proyecto> findPageProyecto(String sortColumnName, boolean sortAscending, int startRow, int maxResults)
			throws Exception {
		return proyectoLogic.findPageProyecto(sortColumnName, sortAscending, startRow, maxResults);
	}

	public Long findTotalNumberProyecto() throws Exception {
		return proyectoLogic.findTotalNumberProyecto();
	}

	public List<ProyectoDTO> getDataProyecto() throws Exception {
		return proyectoLogic.getDataProyecto();
	}

	public List<ProyectoAlternativaSta> getProyectoAlternativaSta() throws Exception {
		return proyectoAlternativaStaLogic.getProyectoAlternativaSta();
	}

	public void saveProyectoAlternativaSta(ProyectoAlternativaSta entity) throws Exception {
		proyectoAlternativaStaLogic.saveProyectoAlternativaSta(entity);
	}

	public void deleteProyectoAlternativaSta(ProyectoAlternativaSta entity) throws Exception {
		proyectoAlternativaStaLogic.deleteProyectoAlternativaSta(entity);
	}

	public void updateProyectoAlternativaSta(ProyectoAlternativaSta entity) throws Exception {
		proyectoAlternativaStaLogic.updateProyectoAlternativaSta(entity);
	}

	public ProyectoAlternativaSta getProyectoAlternativaSta(Long proyectoAlternativaStaId) throws Exception {
		ProyectoAlternativaSta proyectoAlternativaSta = null;

		try {
			proyectoAlternativaSta = proyectoAlternativaStaLogic.getProyectoAlternativaSta(proyectoAlternativaStaId);
		} catch (Exception e) {
			throw e;
		}

		return proyectoAlternativaSta;
	}

	public List<ProyectoAlternativaSta> findByCriteriaInProyectoAlternativaSta(Object[] variables,
			Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception {
		return proyectoAlternativaStaLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	public List<ProyectoAlternativaSta> findPageProyectoAlternativaSta(String sortColumnName, boolean sortAscending,
			int startRow, int maxResults) throws Exception {
		return proyectoAlternativaStaLogic.findPageProyectoAlternativaSta(sortColumnName, sortAscending, startRow,
				maxResults);
	}

	public Long findTotalNumberProyectoAlternativaSta() throws Exception {
		return proyectoAlternativaStaLogic.findTotalNumberProyectoAlternativaSta();
	}

	public List<ProyectoAlternativaStaDTO> getDataProyectoAlternativaSta() throws Exception {
		return proyectoAlternativaStaLogic.getDataProyectoAlternativaSta();
	}

	public List<ProyectoCriteriosSeleccion> getProyectoCriteriosSeleccion() throws Exception {
		return proyectoCriteriosSeleccionLogic.getProyectoCriteriosSeleccion();
	}

	public void saveProyectoCriteriosSeleccion(ProyectoCriteriosSeleccion entity) throws Exception {
		proyectoCriteriosSeleccionLogic.saveProyectoCriteriosSeleccion(entity);
	}

	public void deleteProyectoCriteriosSeleccion(ProyectoCriteriosSeleccion entity) throws Exception {
		proyectoCriteriosSeleccionLogic.deleteProyectoCriteriosSeleccion(entity);
	}

	public void updateProyectoCriteriosSeleccion(ProyectoCriteriosSeleccion entity) throws Exception {
		proyectoCriteriosSeleccionLogic.updateProyectoCriteriosSeleccion(entity);
	}

	public ProyectoCriteriosSeleccion getProyectoCriteriosSeleccion(Long proyectoCriteriosId) throws Exception {
		ProyectoCriteriosSeleccion proyectoCriteriosSeleccion = null;

		try {
			proyectoCriteriosSeleccion = proyectoCriteriosSeleccionLogic
					.getProyectoCriteriosSeleccion(proyectoCriteriosId);
		} catch (Exception e) {
			throw e;
		}

		return proyectoCriteriosSeleccion;
	}

	public List<ProyectoCriteriosSeleccion> findByCriteriaInProyectoCriteriosSeleccion(Object[] variables,
			Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception {
		return proyectoCriteriosSeleccionLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	public List<ProyectoCriteriosSeleccion> findPageProyectoCriteriosSeleccion(String sortColumnName,
			boolean sortAscending, int startRow, int maxResults) throws Exception {
		return proyectoCriteriosSeleccionLogic.findPageProyectoCriteriosSeleccion(sortColumnName, sortAscending,
				startRow, maxResults);
	}

	public Long findTotalNumberProyectoCriteriosSeleccion() throws Exception {
		return proyectoCriteriosSeleccionLogic.findTotalNumberProyectoCriteriosSeleccion();
	}

	public List<ProyectoCriteriosSeleccionDTO> getDataProyectoCriteriosSeleccion() throws Exception {
		return proyectoCriteriosSeleccionLogic.getDataProyectoCriteriosSeleccion();
	}

	public List<SubAlternativaBeneficios> getSubAlternativaBeneficios() throws Exception {
		return subAlternativaBeneficiosLogic.getSubAlternativaBeneficios();
	}

	public void saveSubAlternativaBeneficios(SubAlternativaBeneficios entity) throws Exception {
		subAlternativaBeneficiosLogic.saveSubAlternativaBeneficios(entity);
	}

	public void deleteSubAlternativaBeneficios(SubAlternativaBeneficios entity) throws Exception {
		subAlternativaBeneficiosLogic.deleteSubAlternativaBeneficios(entity);
	}

	public void updateSubAlternativaBeneficios(SubAlternativaBeneficios entity) throws Exception {
		subAlternativaBeneficiosLogic.updateSubAlternativaBeneficios(entity);
	}

	public SubAlternativaBeneficios getSubAlternativaBeneficios(Long subAlternativaBeneficiosId) throws Exception {
		SubAlternativaBeneficios subAlternativaBeneficios = null;

		try {
			subAlternativaBeneficios = subAlternativaBeneficiosLogic
					.getSubAlternativaBeneficios(subAlternativaBeneficiosId);
		} catch (Exception e) {
			throw e;
		}

		return subAlternativaBeneficios;
	}

	public List<SubAlternativaBeneficios> findByCriteriaInSubAlternativaBeneficios(Object[] variables,
			Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception {
		return subAlternativaBeneficiosLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	public List<SubAlternativaBeneficios> findPageSubAlternativaBeneficios(String sortColumnName, boolean sortAscending,
			int startRow, int maxResults) throws Exception {
		return subAlternativaBeneficiosLogic.findPageSubAlternativaBeneficios(sortColumnName, sortAscending, startRow,
				maxResults);
	}

	public Long findTotalNumberSubAlternativaBeneficios() throws Exception {
		return subAlternativaBeneficiosLogic.findTotalNumberSubAlternativaBeneficios();
	}

	public List<SubAlternativaBeneficiosDTO> getDataSubAlternativaBeneficios() throws Exception {
		return subAlternativaBeneficiosLogic.getDataSubAlternativaBeneficios();
	}

	public List<SubAlternativaCostos> getSubAlternativaCostos() throws Exception {
		return subAlternativaCostosLogic.getSubAlternativaCostos();
	}

	public void saveSubAlternativaCostos(SubAlternativaCostos entity) throws Exception {
		subAlternativaCostosLogic.saveSubAlternativaCostos(entity);
	}

	public void deleteSubAlternativaCostos(SubAlternativaCostos entity) throws Exception {
		subAlternativaCostosLogic.deleteSubAlternativaCostos(entity);
	}

	public void updateSubAlternativaCostos(SubAlternativaCostos entity) throws Exception {
		subAlternativaCostosLogic.updateSubAlternativaCostos(entity);
	}

	public SubAlternativaCostos getSubAlternativaCostos(Long subAlternativaCostosId) throws Exception {
		SubAlternativaCostos subAlternativaCostos = null;

		try {
			subAlternativaCostos = subAlternativaCostosLogic.getSubAlternativaCostos(subAlternativaCostosId);
		} catch (Exception e) {
			throw e;
		}

		return subAlternativaCostos;
	}

	public List<SubAlternativaCostos> findByCriteriaInSubAlternativaCostos(Object[] variables,
			Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception {
		return subAlternativaCostosLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	public List<SubAlternativaCostos> findPageSubAlternativaCostos(String sortColumnName, boolean sortAscending,
			int startRow, int maxResults) throws Exception {
		return subAlternativaCostosLogic.findPageSubAlternativaCostos(sortColumnName, sortAscending, startRow,
				maxResults);
	}

	public Long findTotalNumberSubAlternativaCostos() throws Exception {
		return subAlternativaCostosLogic.findTotalNumberSubAlternativaCostos();
	}

	public List<SubAlternativaCostosDTO> getDataSubAlternativaCostos() throws Exception {
		return subAlternativaCostosLogic.getDataSubAlternativaCostos();
	}

	public List<SubAlternativaSta> getSubAlternativaSta() throws Exception {
		return subAlternativaStaLogic.getSubAlternativaSta();
	}

	public void saveSubAlternativaSta(SubAlternativaSta entity) throws Exception {
		subAlternativaStaLogic.saveSubAlternativaSta(entity);
	}

	public void deleteSubAlternativaSta(SubAlternativaSta entity) throws Exception {
		subAlternativaStaLogic.deleteSubAlternativaSta(entity);
	}

	public void updateSubAlternativaSta(SubAlternativaSta entity) throws Exception {
		subAlternativaStaLogic.updateSubAlternativaSta(entity);
	}

	public SubAlternativaSta getSubAlternativaSta(Long subAlternativaStaId) throws Exception {
		SubAlternativaSta subAlternativaSta = null;

		try {
			subAlternativaSta = subAlternativaStaLogic.getSubAlternativaSta(subAlternativaStaId);
		} catch (Exception e) {
			throw e;
		}

		return subAlternativaSta;
	}

	public List<SubAlternativaSta> findByCriteriaInSubAlternativaSta(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception {
		return subAlternativaStaLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	public List<SubAlternativaSta> findPageSubAlternativaSta(String sortColumnName, boolean sortAscending, int startRow,
			int maxResults) throws Exception {
		return subAlternativaStaLogic.findPageSubAlternativaSta(sortColumnName, sortAscending, startRow, maxResults);
	}

	public Long findTotalNumberSubAlternativaSta() throws Exception {
		return subAlternativaStaLogic.findTotalNumberSubAlternativaSta();
	}

	public List<SubAlternativaStaDTO> getDataSubAlternativaSta() throws Exception {
		return subAlternativaStaLogic.getDataSubAlternativaSta();
	}

	public List<SubCriterioSeleccion> getSubCriterioSeleccion() throws Exception {
		return subCriterioSeleccionLogic.getSubCriterioSeleccion();
	}

	public void saveSubCriterioSeleccion(SubCriterioSeleccion entity) throws Exception {
		subCriterioSeleccionLogic.saveSubCriterioSeleccion(entity);
	}

	public void deleteSubCriterioSeleccion(SubCriterioSeleccion entity) throws Exception {
		subCriterioSeleccionLogic.deleteSubCriterioSeleccion(entity);
	}

	public void updateSubCriterioSeleccion(SubCriterioSeleccion entity) throws Exception {
		subCriterioSeleccionLogic.updateSubCriterioSeleccion(entity);
	}

	public SubCriterioSeleccion getSubCriterioSeleccion(Long subCriterioSeleccionId) throws Exception {
		SubCriterioSeleccion subCriterioSeleccion = null;

		try {
			subCriterioSeleccion = subCriterioSeleccionLogic.getSubCriterioSeleccion(subCriterioSeleccionId);
		} catch (Exception e) {
			throw e;
		}

		return subCriterioSeleccion;
	}

	public List<SubCriterioSeleccion> findByCriteriaInSubCriterioSeleccion(Object[] variables,
			Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception {
		return subCriterioSeleccionLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	public List<SubCriterioSeleccion> findPageSubCriterioSeleccion(String sortColumnName, boolean sortAscending,
			int startRow, int maxResults) throws Exception {
		return subCriterioSeleccionLogic.findPageSubCriterioSeleccion(sortColumnName, sortAscending, startRow,
				maxResults);
	}

	public Long findTotalNumberSubCriterioSeleccion() throws Exception {
		return subCriterioSeleccionLogic.findTotalNumberSubCriterioSeleccion();
	}

	public List<SubCriterioSeleccionDTO> getDataSubCriterioSeleccion() throws Exception {
		return subCriterioSeleccionLogic.getDataSubCriterioSeleccion();
	}

	public List<AnaLaboratorioDTO> getDataAnaLaboratorio(String origenDatos) throws Exception {
		return anaLaboratorioLogic.getDataAnaLaboratorio(origenDatos);
	}

	public List<AlternativaCostosDTO> getDataAlternativaCostosByAlternativa(Long id) throws Exception {
		return alternativaCostosLogic.getDataAlternativaCostosByAlternativa(id);
	}

	public List<AlternativaBeneficiosDTO> getDataAlternativaBeneficiosByAlternativa(Long id) throws Exception {
		return alternativaBeneficiosLogic.getDataAlternativaBeneficiosByAlternativa(id);
	}

	public List<SubAlternativaStaDTO> getDataAlternativaBySubAlternativa(Long id) throws Exception {
		return subAlternativaStaLogic.getDataAlternativaBySubAlternativa(id);
	}

	public List<AlternativaStaDTO> getDataAlternativaStaByCompania(Long compania) throws Exception {
		return alternativaStaLogic.getDataAlternativaStaByCompania(compania);
	}

	public List<AnalisisJerarquicoDTO> analisisJerarquicoSubCriterio(Long proyectoid) throws Exception {
		return informesLogic.analisisJerarquicoSubCriterio(proyectoid);
	}

	public List<SubCriterioSeleccionDTO> getDataSubCriterioSeleccionByCriterio(Long idCriterioSeleccion)
			throws Exception {
		return subCriterioSeleccionLogic.getDataSubCriterioSeleccionByCriterio(idCriterioSeleccion);
	}

	public List<CriterioSeleccionDTO> getDataCriterioSeleccionByCompania(Long compania) throws Exception {
		return criterioSeleccionLogic.getDataCriterioSeleccionByCompania(compania);
	}

	public List<AnalisisProcesoIndustrialDTO> pr_lista_analisis_industrial(Long compania, Date fechaInicial,
			Date fechaFinal, String tipoAnalisis, Long flagTipoAnalisis, String origenDatos, Long operario,
			Long iddetalle, Long nivel2id, Long nivel4id) throws Exception {
		return informesLogic.pr_lista_analisis_industrial(compania, fechaInicial, fechaFinal, tipoAnalisis,
				flagTipoAnalisis, origenDatos, operario, iddetalle, nivel2id, nivel4id);
	}

	public List<AnalisisJerarquicoEvalCriterioDTO> analisisJerarquicoEvalCriterio(Long proyectoid) throws Exception {
		return informesLogic.analisisJerarquicoEvalCriterio(proyectoid);
	}

	public List<AnalisisJeraCostoBeneficioDTO> pr_consulta_priorizacion_alternativa_resumen(Long compania,
			Long proyectoid) throws Exception {
		return informesLogic.pr_consulta_priorizacion_alternativa_resumen(compania, proyectoid);
	}

	public List<AnalisisJeraCostoBeneficioDTO> pr_cuadro_resumen_eval_alternativas(Long compania, Long proyectoid)
			throws Exception {
		return informesLogic.pr_cuadro_resumen_eval_alternativas(compania, proyectoid);
	}

	public List<AnalisisJeraCostoBeneficioDTO> pr_consulta_priorizacion_alternativa_detallado(Long compania,
			Long proyectoid) throws Exception {
		return informesLogic.pr_consulta_priorizacion_alternativa_detallado(compania, proyectoid);
	}

	public List<AnalisisJeraCostoBeneficioDTO> pr_analisis_sensibilidad_costos(Long compania, Long proyectoid,
			Long alternativaid, Double tasaProy1, Double tasaPro2, Double tasaProy3) throws Exception {
		return informesLogic.pr_analisis_sensibilidad_costos(compania, proyectoid, alternativaid, tasaProy1, tasaPro2,
				tasaProy3);
	}

	public List<AnalisisJeraCostoBeneficioDTO> pr_analisis_sensibilidad_costos_detalle(Long compania, Long proyectoid,
			Long alternativaid, Double tasaProy1, Double tasaPro2, Double tasaProy3) throws Exception {
		return informesLogic.pr_analisis_sensibilidad_costos_detalle(compania, proyectoid, alternativaid, tasaProy1,
				tasaPro2, tasaProy3);
	}

	public List<ListaCostosDTO> getDataListaCostosByCompania(Long compania) throws Exception {
		return listaCostosLogic.getDataListaCostosByCompania(compania);
	}

	public List<ListaBeneficiosDTO> getDataListaBeneficiosByCompania(Long compania) throws Exception {
		return listaBeneficiosLogic.getDataListaBeneficiosByCompania(compania);
	}

	public List<DatAnalisisJerarquicoEvalCriterio> getDatAnalisisJerarquicoEvalCriterio() throws Exception {
		return datAnalisisJerarquicoEvalCriterioLogic.getDatAnalisisJerarquicoEvalCriterio();
	}

	public void saveDatAnalisisJerarquicoEvalCriterio(DatAnalisisJerarquicoEvalCriterio entity) throws Exception {
		datAnalisisJerarquicoEvalCriterioLogic.saveDatAnalisisJerarquicoEvalCriterio(entity);
	}

	public void deleteDatAnalisisJerarquicoEvalCriterio(DatAnalisisJerarquicoEvalCriterio entity) throws Exception {
		datAnalisisJerarquicoEvalCriterioLogic.deleteDatAnalisisJerarquicoEvalCriterio(entity);
	}

	public void updateDatAnalisisJerarquicoEvalCriterio(DatAnalisisJerarquicoEvalCriterio entity) throws Exception {
		datAnalisisJerarquicoEvalCriterioLogic.updateDatAnalisisJerarquicoEvalCriterio(entity);
	}

	public DatAnalisisJerarquicoEvalCriterio getDatAnalisisJerarquicoEvalCriterio(
			Long datAnalisisJerarquicoEvalCriterioId) throws Exception {
		DatAnalisisJerarquicoEvalCriterio datAnalisisJerarquicoEvalCriterio = null;

		try {
			datAnalisisJerarquicoEvalCriterio = datAnalisisJerarquicoEvalCriterioLogic
					.getDatAnalisisJerarquicoEvalCriterio(datAnalisisJerarquicoEvalCriterioId);
		} catch (Exception e) {
			throw e;
		}

		return datAnalisisJerarquicoEvalCriterio;
	}

	public List<DatAnalisisJerarquicoEvalCriterio> findByCriteriaInDatAnalisisJerarquicoEvalCriterio(Object[] variables,
			Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception {
		return datAnalisisJerarquicoEvalCriterioLogic.findByCriteria(variables, variablesBetween,
				variablesBetweenDates);
	}

	public List<DatAnalisisJerarquicoEvalCriterio> findPageDatAnalisisJerarquicoEvalCriterio(String sortColumnName,
			boolean sortAscending, int startRow, int maxResults) throws Exception {
		return datAnalisisJerarquicoEvalCriterioLogic.findPageDatAnalisisJerarquicoEvalCriterio(sortColumnName,
				sortAscending, startRow, maxResults);
	}

	public Long findTotalNumberDatAnalisisJerarquicoEvalCriterio() throws Exception {
		return datAnalisisJerarquicoEvalCriterioLogic.findTotalNumberDatAnalisisJerarquicoEvalCriterio();
	}

	public List<DatAnalisisJerarquicoEvalCriterioDTO> getDataDatAnalisisJerarquicoEvalCriterio() throws Exception {
		return datAnalisisJerarquicoEvalCriterioLogic.getDataDatAnalisisJerarquicoEvalCriterio();
	}

	public void saveProyecto(Proyecto entity, List<ProyectoAlternativaStaDTO> dataProyectoAlternativaSta,
			List<ProyectoCriteriosSeleccionDTO> dataProyectoCriteriosSeleccion) throws Exception {
		proyectoLogic.saveProyecto(entity, dataProyectoAlternativaSta, dataProyectoCriteriosSeleccion);
	}

	public void updateProyecto(Proyecto entity, List<ProyectoAlternativaStaDTO> dataProyectoAlternativaSta,
			List<ProyectoCriteriosSeleccionDTO> dataProyectoCriteriosSeleccion) throws Exception {
		proyectoLogic.updateProyecto(entity, dataProyectoAlternativaSta, dataProyectoCriteriosSeleccion);
		;
	}

	public List<ProyectoDTO> getDataProyectoByCompania(Long compania) throws Exception {
		return proyectoLogic.getDataProyectoByCompania(compania);
	}

	public List<DatAnalisisJerarquicoEvalCriterioDTO> getDataDatAnalisisJerarquicoEvalCriterioByProyecto(
			Long proyectoId) throws Exception {
		return datAnalisisJerarquicoEvalCriterioLogic.getDataDatAnalisisJerarquicoEvalCriterioByProyecto(proyectoId);
	}

	public List<DatAnalisisJerarquicoSubcriterioDTO> getDataDatAnalisisJerarquicoSubcriterioByProyecto(Long proyectoId,
			Long criterioSeleccionid) throws Exception {
		return datAnalisisJerarquicoSubcriterioLogic.getDataDatAnalisisJerarquicoSubcriterioByProyecto(proyectoId,
				criterioSeleccionid);
	}

	public List<AnalisisJerarquicoDTO> pr_consultar_analisis_jerarquico(Long proyectoid) throws Exception {
		return informesLogic.pr_consultar_analisis_jerarquico(proyectoid);
	}

	public List<ProyectoCriteriosSeleccionDTO> getDataProyectoCriteriosSeleccionByProyecto(Long proyectoId)
			throws Exception {
		return proyectoCriteriosSeleccionLogic.getDataProyectoCriteriosSeleccionByProyecto(proyectoId);
	}

	public List<ProyectoAlternativaStaDTO> getDataProyectoAlternativaStaByProyecto(Long proyectoId) throws Exception {
		return proyectoAlternativaStaLogic.getDataProyectoAlternativaStaByProyecto(proyectoId);
	}

	public Long pr_borrar_analisis_lab_detalle(Long anaLabId) throws Exception {
		return informesLogic.pr_borrar_analisis_lab_detalle(anaLabId);
	}

	public Long pr_borrar_analisis_lab(Long anaLabId) throws Exception {
		return informesLogic.pr_borrar_analisis_lab(anaLabId);
	}

	public Long pr_borrar_dat_ana_laboratorio_det(Long iD) throws Exception {
		return informesLogic.pr_borrar_dat_ana_laboratorio_det(iD);
	}

	public Long pr_borrar_dat_ana_laboratorio(Long iD) throws Exception {
		return informesLogic.pr_borrar_dat_ana_laboratorio(iD);
	}

	public List<ListaVariablesAnaLaboratorioDTO> pr_validar_existencia_analisis_lab(Long compania, Date fecha,
			String horaDigitacion, Long idAnalisis) throws Exception {
		return informesLogic.pr_validar_existencia_analisis_lab(compania, fecha, horaDigitacion, idAnalisis);
	}

	@Override
	public List<Pais> getPais() throws Exception {
		return paisLogic.getPais();
	}

	@Override
	public void savePais(Pais entity) throws Exception {
		paisLogic.savePais(entity);
	}

	@Override
	public void deletePais(Pais entity) throws Exception {
		paisLogic.deletePais(entity);
	}

	@Override
	public void updatePais(Pais entity) throws Exception {
		paisLogic.updatePais(entity);
	}

	@Override
	public Pais getPais(Long paisId) throws Exception {
		Pais pais = null;

		try {
			pais = paisLogic.getPais(paisId);
		} catch (Exception e) {
			throw e;
		}

		return pais;
	}

	@Override
	public List<Pais> findByCriteriaInPais(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception {
		return paisLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	@Override
	public List<Pais> findPagePais(String sortColumnName, boolean sortAscending, int startRow, int maxResults)
			throws Exception {
		return paisLogic.findPagePais(sortColumnName, sortAscending, startRow, maxResults);
	}

	@Override
	public Long findTotalNumberPais() throws Exception {
		return paisLogic.findTotalNumberPais();
	}

	@Override
	public List<PaisDTO> getDataPais() throws Exception {
		return paisLogic.getDataPais();
	}

	@Override
	public Long findTotalNumberEstado() throws Exception {
		return estadoLogic.findTotalNumberEstado();
	}

	@Override
	public List<EstadoDTO> getDataEstado() throws Exception {
		return estadoLogic.getDataEstado();
	}

	@Override
	public List<Estado> getEstado() throws Exception {
		return estadoLogic.getEstado();
	}

	@Override
	public void saveEstado(Estado entity) throws Exception {
		estadoLogic.saveEstado(entity);
	}

	@Override
	public void deleteEstado(Estado entity) throws Exception {
		estadoLogic.deleteEstado(entity);
	}

	@Override
	public void updateEstado(Estado entity) throws Exception {
		estadoLogic.updateEstado(entity);
	}

	@Override
	public Estado getEstado(Long estadoId) throws Exception {
		Estado estado = null;

		try {
			estado = estadoLogic.getEstado(estadoId);
		} catch (Exception e) {
			throw e;
		}

		return estado;
	}

	@Override
	public List<Estado> findByCriteriaInEstado(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception {
		return estadoLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	@Override
	public List<Estado> findPageEstado(String sortColumnName, boolean sortAscending, int startRow, int maxResults)
			throws Exception {
		return estadoLogic.findPageEstado(sortColumnName, sortAscending, startRow, maxResults);
	}

	@Override
	public List<Ciudad> getCiudad() throws Exception {
		return ciudadLogic.getCiudad();
	}

	@Override
	public void saveCiudad(Ciudad entity) throws Exception {
		ciudadLogic.saveCiudad(entity);
	}

	@Override
	public void deleteCiudad(Ciudad entity) throws Exception {
		ciudadLogic.deleteCiudad(entity);
	}

	@Override
	public void updateCiudad(Ciudad entity) throws Exception {
		ciudadLogic.updateCiudad(entity);
	}

	@Override
	public Ciudad getCiudad(Long ciudadId) throws Exception {
		Ciudad ciudad = null;

		try {
			ciudad = ciudadLogic.getCiudad(ciudadId);
		} catch (Exception e) {
			throw e;
		}

		return ciudad;
	}

	@Override
	public List<Ciudad> findByCriteriaInCiudad(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception {
		return ciudadLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	@Override
	public List<Ciudad> findPageCiudad(String sortColumnName, boolean sortAscending, int startRow, int maxResults)
			throws Exception {
		return ciudadLogic.findPageCiudad(sortColumnName, sortAscending, startRow, maxResults);
	}

	@Override
	public Long findTotalNumberCiudad() throws Exception {
		return ciudadLogic.findTotalNumberCiudad();
	}

	@Override
	public List<CiudadDTO> getDataCiudad() throws Exception {
		return ciudadLogic.getDataCiudad();
	}

	@Override
	public List<Compania> getCompania() throws Exception {
		return companiaLogic.getCompania();
	}

	@Override
	public void saveCompania(Compania entity) throws Exception {
		companiaLogic.saveCompania(entity);
	}

	@Override
	public void deleteCompania(Compania entity) throws Exception {
		companiaLogic.deleteCompania(entity);
	}

	@Override
	public void updateCompania(Compania entity) throws Exception {
		companiaLogic.updateCompania(entity);
	}

	@Override
	public Compania getCompania(Long companiaId) throws Exception {
		Compania compania = null;

		try {
			compania = companiaLogic.getCompania(companiaId);
		} catch (Exception e) {
			throw e;
		}

		return compania;
	}

	@Override
	public List<Compania> findByCriteriaInCompania(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception {
		return companiaLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	@Override
	public List<Compania> findPageCompania(String sortColumnName, boolean sortAscending, int startRow, int maxResults)
			throws Exception {
		return companiaLogic.findPageCompania(sortColumnName, sortAscending, startRow, maxResults);
	}

	@Override
	public Long findTotalNumberCompania() throws Exception {
		return companiaLogic.findTotalNumberCompania();
	}

	@Override
	public List<CompaniaDTO> getDataCompania() throws Exception {
		return companiaLogic.getDataCompania();
	}

	@Override
	public List<AnioFiscal> getAnioFiscal() throws Exception {
		return anioFiscalLogic.getAnioFiscal();
	}

	@Override
	public void saveAnioFiscal(AnioFiscal entity) throws Exception {
		anioFiscalLogic.saveAnioFiscal(entity);
	}

	@Override
	public void deleteAnioFiscal(AnioFiscal entity) throws Exception {
		anioFiscalLogic.deleteAnioFiscal(entity);
	}

	@Override
	public void updateAnioFiscal(AnioFiscal entity) throws Exception {
		anioFiscalLogic.updateAnioFiscal(entity);
	}

	@Override
	public AnioFiscal getAnioFiscal(Long anioFiscalId) throws Exception {
		AnioFiscal anioFiscal = null;

		try {
			anioFiscal = anioFiscalLogic.getAnioFiscal(anioFiscalId);
		} catch (Exception e) {
			throw e;
		}

		return anioFiscal;
	}

	@Override
	public List<AnioFiscal> findByCriteriaInAnioFiscal(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception {
		return anioFiscalLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	@Override
	public List<AnioFiscal> findPageAnioFiscal(String sortColumnName, boolean sortAscending, int startRow,
			int maxResults) throws Exception {
		return anioFiscalLogic.findPageAnioFiscal(sortColumnName, sortAscending, startRow, maxResults);
	}

	@Override
	public Long findTotalNumberAnioFiscal() throws Exception {
		return anioFiscalLogic.findTotalNumberAnioFiscal();
	}

	@Override
	public List<AnioFiscalDTO> getDataAnioFiscal() throws Exception {
		return anioFiscalLogic.getDataAnioFiscal();
	}

	@Override
	public List<GroupAuthorities> getGroupAuthorities() throws Exception {
		return groupAuthoritiesLogic.getGroupAuthorities();
	}

	@Override
	public void saveGroupAuthorities(GroupAuthorities entity) throws Exception {
		groupAuthoritiesLogic.saveGroupAuthorities(entity);
	}

	@Override
	public void deleteGroupAuthorities(GroupAuthorities entity) throws Exception {
		groupAuthoritiesLogic.deleteGroupAuthorities(entity);
	}

	@Override
	public void updateGroupAuthorities(GroupAuthorities entity) throws Exception {
		groupAuthoritiesLogic.updateGroupAuthorities(entity);
	}

	@Override
	public GroupAuthorities getGroupAuthorities(Long id) throws Exception {
		GroupAuthorities groupAuthorities = null;

		try {
			groupAuthorities = groupAuthoritiesLogic.getGroupAuthorities(id);
		} catch (Exception e) {
			throw e;
		}

		return groupAuthorities;
	}

	@Override
	public List<GroupAuthorities> findByCriteriaInGroupAuthorities(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception {
		return groupAuthoritiesLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	@Override
	public List<GroupAuthorities> findPageGroupAuthorities(String sortColumnName, boolean sortAscending, int startRow,
			int maxResults) throws Exception {
		return groupAuthoritiesLogic.findPageGroupAuthorities(sortColumnName, sortAscending, startRow, maxResults);
	}

	@Override
	public Long findTotalNumberGroupAuthorities() throws Exception {
		return groupAuthoritiesLogic.findTotalNumberGroupAuthorities();
	}

	@Override
	public List<GroupAuthoritiesDTO> getDataGroupAuthorities() throws Exception {
		return groupAuthoritiesLogic.getDataGroupAuthorities();
	}

	@Override
	public List<GroupMembers> getGroupMembers() throws Exception {
		return groupMembersLogic.getGroupMembers();
	}

	@Override
	public void saveGroupMembers(GroupMembers entity) throws Exception {
		groupMembersLogic.saveGroupMembers(entity);
	}

	@Override
	public void deleteGroupMembers(GroupMembers entity) throws Exception {
		groupMembersLogic.deleteGroupMembers(entity);
	}

	@Override
	public void updateGroupMembers(GroupMembers entity) throws Exception {
		groupMembersLogic.updateGroupMembers(entity);
	}

	@Override
	public GroupMembers getGroupMembers(Long id) throws Exception {
		GroupMembers groupMembers = null;

		try {
			groupMembers = groupMembersLogic.getGroupMembers(id);
		} catch (Exception e) {
			throw e;
		}

		return groupMembers;
	}

	@Override
	public List<GroupMembers> findByCriteriaInGroupMembers(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception {
		return groupMembersLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	@Override
	public List<GroupMembers> findPageGroupMembers(String sortColumnName, boolean sortAscending, int startRow,
			int maxResults) throws Exception {
		return groupMembersLogic.findPageGroupMembers(sortColumnName, sortAscending, startRow, maxResults);
	}

	@Override
	public Long findTotalNumberGroupMembers() throws Exception {
		return groupMembersLogic.findTotalNumberGroupMembers();
	}

	@Override
	public List<GroupMembersDTO> getDataGroupMembers() throws Exception {
		return groupMembersLogic.getDataGroupMembers();
	}

	@Override
	public List<Groups> getGroups() throws Exception {
		return groupsLogic.getGroups();
	}

	@Override
	public void saveGroups(Groups entity, GroupAuthorities entity2) throws Exception {
		groupsLogic.saveGroups(entity, entity2);
	}

	@Override
	public void deleteGroups(Groups entity) throws Exception {
		groupsLogic.deleteGroups(entity);
	}

	@Override
	public void updateGroups(Groups entity, GroupAuthorities entity2) throws Exception {
		groupsLogic.updateGroups(entity, entity2);
	}

	@Override
	public Groups getGroups(Long id) throws Exception {
		Groups groups = null;

		try {
			groups = groupsLogic.getGroups(id);
		} catch (Exception e) {
			throw e;
		}

		return groups;
	}

	@Override
	public List<Groups> findByCriteriaInGroups(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception {
		return groupsLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	@Override
	public List<Groups> findPageGroups(String sortColumnName, boolean sortAscending, int startRow, int maxResults)
			throws Exception {
		return groupsLogic.findPageGroups(sortColumnName, sortAscending, startRow, maxResults);
	}

	@Override
	public Long findTotalNumberGroups() throws Exception {
		return groupsLogic.findTotalNumberGroups();
	}

	@Override
	public List<GroupsDTO> getDataGroups() throws Exception {
		return groupsLogic.getDataGroups();
	}

	@Override
	public List<Usuarios> getUsuarios() throws Exception {
		return usuariosLogic.getUsuarios();
	}

	@Override
	public void saveUsuarios(Usuarios entity, List<String> grpUser) throws Exception {
		usuariosLogic.saveUsuarios(entity, grpUser);
	}

	@Override
	public void deleteUsuarios(Usuarios entity) throws Exception {
		usuariosLogic.deleteUsuarios(entity);
	}

	@Override
	public void updateUsuarios(Usuarios entity, List<String> grpUser) throws Exception {
		usuariosLogic.updateUsuarios(entity, grpUser);
	}

	@Override
	public Usuarios getUsuarios(Long usuarioId) throws Exception {
		Usuarios usuarios = null;

		try {
			usuarios = usuariosLogic.getUsuarios(usuarioId);
		} catch (Exception e) {
			throw e;
		}

		return usuarios;
	}

	@Override
	public List<Usuarios> findByCriteriaInUsuarios(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception {
		return usuariosLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	@Override
	public List<Usuarios> findPageUsuarios(String sortColumnName, boolean sortAscending, int startRow, int maxResults)
			throws Exception {
		return usuariosLogic.findPageUsuarios(sortColumnName, sortAscending, startRow, maxResults);
	}

	@Override
	public Long findTotalNumberUsuarios() throws Exception {
		return usuariosLogic.findTotalNumberUsuarios();
	}

	@Override
	public List<UsuariosDTO> getDataUsuarios() throws Exception {
		return usuariosLogic.getDataUsuarios();
	}

	@Override
	public List<String> consultarItemsPorModulo(String modulo) {
		return autocompletadoLogic.consultarItemsPorModulo(modulo);
	}

	public List<AnaLaboratorio> getAnaLaboratorio() throws Exception {
		return anaLaboratorioLogic.getAnaLaboratorio();
	}

	public void saveAnaLaboratorio(AnaLaboratorio entity, List<AnaLaboratorioVariableDTO> dataVariablesLab)
			throws Exception {
		anaLaboratorioLogic.saveAnaLaboratorio(entity, dataVariablesLab);
	}

	public void deleteAnaLaboratorio(AnaLaboratorio entity) throws Exception {
		anaLaboratorioLogic.deleteAnaLaboratorio(entity);
	}

	public void updateAnaLaboratorio(AnaLaboratorio entity, List<AnaLaboratorioVariableDTO> dataVariablesLab)
			throws Exception {
		anaLaboratorioLogic.updateAnaLaboratorio(entity, dataVariablesLab);
	}

	public AnaLaboratorio getAnaLaboratorio(Long anaLabId) throws Exception {
		AnaLaboratorio anaLaboratorio = null;

		try {
			anaLaboratorio = anaLaboratorioLogic.getAnaLaboratorio(anaLabId);
		} catch (Exception e) {
			throw e;
		}

		return anaLaboratorio;
	}

	public List<AnaLaboratorio> findByCriteriaInAnaLaboratorio(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception {
		return anaLaboratorioLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	public List<AnaLaboratorio> findPageAnaLaboratorio(String sortColumnName, boolean sortAscending, int startRow,
			int maxResults) throws Exception {
		return anaLaboratorioLogic.findPageAnaLaboratorio(sortColumnName, sortAscending, startRow, maxResults);
	}

	public Long findTotalNumberAnaLaboratorio() throws Exception {
		return anaLaboratorioLogic.findTotalNumberAnaLaboratorio();
	}

	public List<AnaLaboratorioVariable> getAnaLaboratorioVariable() throws Exception {
		return anaLaboratorioVariableLogic.getAnaLaboratorioVariable();
	}

	public void saveAnaLaboratorioVariable(AnaLaboratorioVariable entity) throws Exception {
		anaLaboratorioVariableLogic.saveAnaLaboratorioVariable(entity);
	}

	public void deleteAnaLaboratorioVariable(AnaLaboratorioVariable entity) throws Exception {
		anaLaboratorioVariableLogic.deleteAnaLaboratorioVariable(entity);
	}

	public void updateAnaLaboratorioVariable(AnaLaboratorioVariable entity) throws Exception {
		anaLaboratorioVariableLogic.updateAnaLaboratorioVariable(entity);
	}

	public AnaLaboratorioVariable getAnaLaboratorioVariable(Long anaLaboratorioVariableId) throws Exception {
		AnaLaboratorioVariable anaLaboratorioVariable = null;

		try {
			anaLaboratorioVariable = anaLaboratorioVariableLogic.getAnaLaboratorioVariable(anaLaboratorioVariableId);
		} catch (Exception e) {
			throw e;
		}

		return anaLaboratorioVariable;
	}

	public List<AnaLaboratorioVariable> findByCriteriaInAnaLaboratorioVariable(Object[] variables,
			Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception {
		return anaLaboratorioVariableLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	public List<AnaLaboratorioVariable> findPageAnaLaboratorioVariable(String sortColumnName, boolean sortAscending,
			int startRow, int maxResults) throws Exception {
		return anaLaboratorioVariableLogic.findPageAnaLaboratorioVariable(sortColumnName, sortAscending, startRow,
				maxResults);
	}

	public Long findTotalNumberAnaLaboratorioVariable() throws Exception {
		return anaLaboratorioVariableLogic.findTotalNumberAnaLaboratorioVariable();
	}

	public List<AnaLaboratorioVariableDTO> getDataAnaLaboratorioVariable() throws Exception {
		return anaLaboratorioVariableLogic.getDataAnaLaboratorioVariable();
	}

	public List<DatAnaLaboratorio> getDatAnaLaboratorio() throws Exception {
		return datAnaLaboratorioLogic.getDatAnaLaboratorio();
	}

	public void saveDatAnaLaboratorio(DatAnaLaboratorio entity,
			List<ListaVariablesAnaLaboratorioDTO> dataAnalisisLabDet) throws Exception {
		datAnaLaboratorioLogic.saveDatAnaLaboratorio(entity, dataAnalisisLabDet);
	}

	public void deleteDatAnaLaboratorio(DatAnaLaboratorio entity) throws Exception {
		datAnaLaboratorioLogic.deleteDatAnaLaboratorio(entity);
	}

	public void updateDatAnaLaboratorio(DatAnaLaboratorio entity, List<DatAnaLaboratorioDetDTO> dataAnalisisLabDet,
			List<ListaVariablesAnaLaboratorioDTO> dataVariables) throws Exception {
		datAnaLaboratorioLogic.updateDatAnaLaboratorio(entity, dataAnalisisLabDet, dataVariables);
	}

	public DatAnaLaboratorio getDatAnaLaboratorio(Long datAnaLabId) throws Exception {
		DatAnaLaboratorio datAnaLaboratorio = null;

		try {
			datAnaLaboratorio = datAnaLaboratorioLogic.getDatAnaLaboratorio(datAnaLabId);
		} catch (Exception e) {
			throw e;
		}

		return datAnaLaboratorio;
	}

	public List<DatAnaLaboratorio> findByCriteriaInDatAnaLaboratorio(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception {
		return datAnaLaboratorioLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	public List<DatAnaLaboratorio> findPageDatAnaLaboratorio(String sortColumnName, boolean sortAscending, int startRow,
			int maxResults) throws Exception {
		return datAnaLaboratorioLogic.findPageDatAnaLaboratorio(sortColumnName, sortAscending, startRow, maxResults);
	}

	public Long findTotalNumberDatAnaLaboratorio() throws Exception {
		return datAnaLaboratorioLogic.findTotalNumberDatAnaLaboratorio();
	}

	public List<DatAnaLaboratorioDTO> getDataDatAnaLaboratorio() throws Exception {
		return datAnaLaboratorioLogic.getDataDatAnaLaboratorio();
	}

	public List<DatAnaLaboratorioDet> getDatAnaLaboratorioDet() throws Exception {
		return datAnaLaboratorioDetLogic.getDatAnaLaboratorioDet();
	}

	public void saveDatAnaLaboratorioDet(DatAnaLaboratorioDet entity) throws Exception {
		datAnaLaboratorioDetLogic.saveDatAnaLaboratorioDet(entity);
	}

	public void deleteDatAnaLaboratorioDet(DatAnaLaboratorioDet entity) throws Exception {
		datAnaLaboratorioDetLogic.deleteDatAnaLaboratorioDet(entity);
	}

	public void updateDatAnaLaboratorioDet(DatAnaLaboratorioDet entity) throws Exception {
		datAnaLaboratorioDetLogic.updateDatAnaLaboratorioDet(entity);
	}

	public DatAnaLaboratorioDet getDatAnaLaboratorioDet(Long datAnaLaboratorioDetId) throws Exception {
		DatAnaLaboratorioDet datAnaLaboratorioDet = null;

		try {
			datAnaLaboratorioDet = datAnaLaboratorioDetLogic.getDatAnaLaboratorioDet(datAnaLaboratorioDetId);
		} catch (Exception e) {
			throw e;
		}

		return datAnaLaboratorioDet;
	}

	public List<DatAnaLaboratorioDet> findByCriteriaInDatAnaLaboratorioDet(Object[] variables,
			Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception {
		return datAnaLaboratorioDetLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	public List<DatAnaLaboratorioDet> findPageDatAnaLaboratorioDet(String sortColumnName, boolean sortAscending,
			int startRow, int maxResults) throws Exception {
		return datAnaLaboratorioDetLogic.findPageDatAnaLaboratorioDet(sortColumnName, sortAscending, startRow,
				maxResults);
	}

	public Long findTotalNumberDatAnaLaboratorioDet() throws Exception {
		return datAnaLaboratorioDetLogic.findTotalNumberDatAnaLaboratorioDet();
	}

	public List<DatAnaLaboratorioDetDTO> getDataDatAnaLaboratorioDet() throws Exception {
		return datAnaLaboratorioDetLogic.getDataDatAnaLaboratorioDet();
	}

	public List<VariableLab> getVariableLab() throws Exception {
		return variableLabLogic.getVariableLab();
	}

	public void saveVariableLab(VariableLab entity) throws Exception {
		variableLabLogic.saveVariableLab(entity);
	}

	public void deleteVariableLab(VariableLab entity) throws Exception {
		variableLabLogic.deleteVariableLab(entity);
	}

	public void updateVariableLab(VariableLab entity) throws Exception {
		variableLabLogic.updateVariableLab(entity);
	}

	public VariableLab getVariableLab(Long variableLabId) throws Exception {
		VariableLab variableLab = null;

		try {
			variableLab = variableLabLogic.getVariableLab(variableLabId);
		} catch (Exception e) {
			throw e;
		}

		return variableLab;
	}

	public List<VariableLab> findByCriteriaInVariableLab(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception {
		return variableLabLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	public List<VariableLab> findPageVariableLab(String sortColumnName, boolean sortAscending, int startRow,
			int maxResults) throws Exception {
		return variableLabLogic.findPageVariableLab(sortColumnName, sortAscending, startRow, maxResults);
	}

	public Long findTotalNumberVariableLab() throws Exception {
		return variableLabLogic.findTotalNumberVariableLab();
	}

	public List<VariableLabDTO> getDataVariableLab(String origenDatos) throws Exception {
		return variableLabLogic.getDataVariableLab(origenDatos);
	}

	public List<ListaVariablesSanidadDTO> consultarListaVariablesSanidad(Long compania, Long tipoAnalisis)
			throws Exception {
		return informesLogic.consultarListaVariablesSanidad(compania, tipoAnalisis);
	}

	public long consultarIdUnicoDatSanVeg(Long compania) throws Exception {
		return informesLogic.consultarIdUnicoDatSanVeg(compania);
	}

	public List<AnaLaboratorioVariableDTO> getDataAnaLaboratorioVariableByVariable(Long idAnalisis) throws Exception {
		return anaLaboratorioVariableLogic.getDataAnaLaboratorioVariableByVariable(idAnalisis);
	}

	public long consultarConsecutivoDatAnalisisLaboratorio(Long compania) throws Exception {
		return informesLogic.consultarConsecutivoDatAnalisisLaboratorio(compania);
	}

	public long consultarIdUnicoDatAnalisisLaboratorio(Long compania) throws Exception {
		return informesLogic.consultarIdUnicoDatAnalisisLaboratorio(compania);
	}

	public List<ListaVariablesAnaLaboratorioDTO> consultarListaVariablesAnaLaboratorio(Long compania, Long tipoAnalisis)
			throws Exception {
		return informesLogic.consultarListaVariablesAnaLaboratorio(compania, tipoAnalisis);
	}

	public List<DatAnaLaboratorioDetDTO> getDataDatAnaLaboratorioDetByAnalisis(Long idDatAnaLaboratorio)
			throws Exception {
		return datAnaLaboratorioDetLogic.getDataDatAnaLaboratorioDetByAnalisis(idDatAnaLaboratorio);
	}

	public List<DatAnaLaboratorioDTO> getDataDatAnaLaboratorioByTipoAnalisis(Long idAnalisis) throws Exception {
		return datAnaLaboratorioLogic.getDataDatAnaLaboratorioByTipoAnalisis(idAnalisis);
	}

	@Override
	public List<ItemsMenu> getItemsMenu() throws Exception {
		return itemsMenuLogic.getItemsMenu();
	}

	@Override
	public void saveItemsMenu(ItemsMenu entity) throws Exception {
		itemsMenuLogic.saveItemsMenu(entity);
	}

	@Override
	public void deleteItemsMenu(ItemsMenu entity) throws Exception {
		itemsMenuLogic.deleteItemsMenu(entity);
	}

	@Override
	public void updateItemsMenu(ItemsMenu entity) throws Exception {
		itemsMenuLogic.updateItemsMenu(entity);
	}

	@Override
	public ItemsMenu getItemsMenu(Long id) throws Exception {
		ItemsMenu itemsMenu = null;

		try {
			itemsMenu = itemsMenuLogic.getItemsMenu(id);
		} catch (Exception e) {
			throw e;
		}

		return itemsMenu;
	}

	@Override
	public List<ItemsMenu> findByCriteriaInItemsMenu(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception {
		return itemsMenuLogic.findByCriteria(variables, variablesBetween, variablesBetweenDates);
	}

	@Override
	public List<ItemsMenu> findPageItemsMenu(String sortColumnName, boolean sortAscending, int startRow, int maxResults)
			throws Exception {
		return itemsMenuLogic.findPageItemsMenu(sortColumnName, sortAscending, startRow, maxResults);
	}

	@Override
	public Long findTotalNumberItemsMenu() throws Exception {
		return itemsMenuLogic.findTotalNumberItemsMenu();
	}

	@Override
	public List<ItemsMenuDTO> getDataItemsMenu() throws Exception {
		return itemsMenuLogic.getDataItemsMenu();
	}

	@Override
	public List<ItemsMenuDTO> getDataItemsMenuGlosario(String modulo) throws Exception {
		return itemsMenuLogic.getDataItemsMenuGlosario(modulo);
	}

}
