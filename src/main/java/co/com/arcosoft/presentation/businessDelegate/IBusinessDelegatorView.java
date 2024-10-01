package co.com.arcosoft.presentation.businessDelegate;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

import co.com.arcosoft.modelo.*;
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
 * @author Zathura Code Generator http://code.google.com/p/zathura
 *         www.zathuracode.org
 *
 *
 */
public interface IBusinessDelegatorView {

	 

	public List<AlternativaBeneficios> getAlternativaBeneficios() throws Exception;

	public void saveAlternativaBeneficios(AlternativaBeneficios entity) throws Exception;

	public void deleteAlternativaBeneficios(AlternativaBeneficios entity) throws Exception;

	public void updateAlternativaBeneficios(AlternativaBeneficios entity) throws Exception;

	public AlternativaBeneficios getAlternativaBeneficios(Long alternativaBeneficiosId) throws Exception;

	public List<AlternativaBeneficios> findByCriteriaInAlternativaBeneficios(Object[] variables,
			Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception;

	public List<AlternativaBeneficios> findPageAlternativaBeneficios(String sortColumnName, boolean sortAscending,
			int startRow, int maxResults) throws Exception;

	public Long findTotalNumberAlternativaBeneficios() throws Exception;

	public List<AlternativaBeneficiosDTO> getDataAlternativaBeneficios() throws Exception;

	public List<AlternativaCostos> getAlternativaCostos() throws Exception;

	public void saveAlternativaCostos(AlternativaCostos entity) throws Exception;

	public void deleteAlternativaCostos(AlternativaCostos entity) throws Exception;

	public void updateAlternativaCostos(AlternativaCostos entity) throws Exception;

	public AlternativaCostos getAlternativaCostos(Long alternativaCostosId) throws Exception;

	public List<AlternativaCostos> findByCriteriaInAlternativaCostos(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception;

	public List<AlternativaCostos> findPageAlternativaCostos(String sortColumnName, boolean sortAscending, int startRow,
			int maxResults) throws Exception;

	public Long findTotalNumberAlternativaCostos() throws Exception;

	public List<AlternativaCostosDTO> getDataAlternativaCostos() throws Exception;

	public List<AlternativaSta> getAlternativaSta() throws Exception;

	public void deleteAlternativaSta(AlternativaSta entity) throws Exception;

	public void saveAlternativaSta(AlternativaSta entity, List<AlternativaBeneficiosDTO> dataAlternativaBeneficios,
			List<AlternativaCostosDTO> dataAlternativaCostos,
			List<SubAlternativaStaDTO> dataAlternativaSubAlternativaSta) throws Exception;

	public void updateAlternativaSta(AlternativaSta entity, List<AlternativaBeneficiosDTO> dataAlternativaBeneficios,
			List<AlternativaCostosDTO> dataAlternativaCostos,
			List<SubAlternativaStaDTO> dataAlternativaSubAlternativaSta) throws Exception;

	public AlternativaSta getAlternativaSta(Long alternativaStaId) throws Exception;

	public List<AlternativaSta> findByCriteriaInAlternativaSta(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception;

	public List<AlternativaSta> findPageAlternativaSta(String sortColumnName, boolean sortAscending, int startRow,
			int maxResults) throws Exception;

	public Long findTotalNumberAlternativaSta() throws Exception;

	public List<CriterioSeleccion> getCriterioSeleccion() throws Exception;

	public void saveCriterioSeleccion(CriterioSeleccion entity, List<SubCriterioSeleccionDTO> dataSubCriterioSeleccion)
			throws Exception;

	public void deleteCriterioSeleccion(CriterioSeleccion entity) throws Exception;

	public void updateCriterioSeleccion(CriterioSeleccion entity,
			List<SubCriterioSeleccionDTO> dataSubCriterioSeleccion) throws Exception;

	public CriterioSeleccion getCriterioSeleccion(Long criterioSeleccionId) throws Exception;

	public List<CriterioSeleccion> findByCriteriaInCriterioSeleccion(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception;

	public List<CriterioSeleccion> findPageCriterioSeleccion(String sortColumnName, boolean sortAscending, int startRow,
			int maxResults) throws Exception;

	public Long findTotalNumberCriterioSeleccion() throws Exception;

	public List<CriterioSeleccionDTO> getDataCriterioSeleccion() throws Exception;

	public List<DatAnalisisBeneficios> getDatAnalisisBeneficios() throws Exception;

	public void saveDatAnalisisBeneficios(DatAnalisisBeneficios entity) throws Exception;

	public void deleteDatAnalisisBeneficios(DatAnalisisBeneficios entity) throws Exception;

	public void updateDatAnalisisBeneficios(DatAnalisisBeneficios entity) throws Exception;

	public DatAnalisisBeneficios getDatAnalisisBeneficios(Long datAnalisisBeneficiosId) throws Exception;

	public List<DatAnalisisBeneficios> findByCriteriaInDatAnalisisBeneficios(Object[] variables,
			Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception;

	public List<DatAnalisisBeneficios> findPageDatAnalisisBeneficios(String sortColumnName, boolean sortAscending,
			int startRow, int maxResults) throws Exception;

	public Long findTotalNumberDatAnalisisBeneficios() throws Exception;

	public List<DatAnalisisBeneficiosDTO> getDataDatAnalisisBeneficios() throws Exception;

	public List<DatAnalisisCostos> getDatAnalisisCostos() throws Exception;

	public void saveDatAnalisisCostos(DatAnalisisCostos entity) throws Exception;

	public void deleteDatAnalisisCostos(DatAnalisisCostos entity) throws Exception;

	public void updateDatAnalisisCostos(DatAnalisisCostos entity) throws Exception;

	public DatAnalisisCostos getDatAnalisisCostos(Long datAnalisisCostosId) throws Exception;

	public List<DatAnalisisCostos> findByCriteriaInDatAnalisisCostos(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception;

	public List<DatAnalisisCostos> findPageDatAnalisisCostos(String sortColumnName, boolean sortAscending, int startRow,
			int maxResults) throws Exception;

	public Long findTotalNumberDatAnalisisCostos() throws Exception;

	public List<DatAnalisisCostosDTO> getDataDatAnalisisCostos() throws Exception;

	public List<DatAnalisisJerarquicoSubcriterio> getDatAnalisisJerarquicoSubcriterio() throws Exception;

	public void saveDatAnalisisJerarquicoSubcriterio(DatAnalisisJerarquicoSubcriterio entity) throws Exception;

	public void deleteDatAnalisisJerarquicoSubcriterio(DatAnalisisJerarquicoSubcriterio entity) throws Exception;

	public void updateDatAnalisisJerarquicoSubcriterio(DatAnalisisJerarquicoSubcriterio entity) throws Exception;

	public DatAnalisisJerarquicoSubcriterio getDatAnalisisJerarquicoSubcriterio(Long datAnalisisJerarquicoSubcriterioId)
			throws Exception;

	public List<DatAnalisisJerarquicoSubcriterio> findByCriteriaInDatAnalisisJerarquicoSubcriterio(Object[] variables,
			Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception;

	public List<DatAnalisisJerarquicoSubcriterio> findPageDatAnalisisJerarquicoSubcriterio(String sortColumnName,
			boolean sortAscending, int startRow, int maxResults) throws Exception;

	public Long findTotalNumberDatAnalisisJerarquicoSubcriterio() throws Exception;

	public List<DatAnalisisJerarquicoSubcriterioDTO> getDataDatAnalisisJerarquicoSubcriterio() throws Exception;

	public List<DatMatrizComparacionPares> getDatMatrizComparacionPares() throws Exception;

	public void saveDatMatrizComparacionPares(DatMatrizComparacionPares entity) throws Exception;

	public void deleteDatMatrizComparacionPares(DatMatrizComparacionPares entity) throws Exception;

	public void updateDatMatrizComparacionPares(DatMatrizComparacionPares entity) throws Exception;

	public DatMatrizComparacionPares getDatMatrizComparacionPares(Long datMatrizComparacionParesId) throws Exception;

	public List<DatMatrizComparacionPares> findByCriteriaInDatMatrizComparacionPares(Object[] variables,
			Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception;

	public List<DatMatrizComparacionPares> findPageDatMatrizComparacionPares(String sortColumnName,
			boolean sortAscending, int startRow, int maxResults) throws Exception;

	public Long findTotalNumberDatMatrizComparacionPares() throws Exception;

	public List<DatMatrizComparacionParesDTO> getDataDatMatrizComparacionPares() throws Exception;

	public List<ListaBeneficios> getListaBeneficios() throws Exception;

	public void saveListaBeneficios(ListaBeneficios entity) throws Exception;

	public void deleteListaBeneficios(ListaBeneficios entity) throws Exception;

	public void updateListaBeneficios(ListaBeneficios entity) throws Exception;

	public ListaBeneficios getListaBeneficios(Long listaBeneficiosId) throws Exception;

	public List<ListaBeneficios> findByCriteriaInListaBeneficios(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception;

	public List<ListaBeneficios> findPageListaBeneficios(String sortColumnName, boolean sortAscending, int startRow,
			int maxResults) throws Exception;

	public Long findTotalNumberListaBeneficios() throws Exception;

	public List<ListaBeneficiosDTO> getDataListaBeneficios() throws Exception;

	public List<ListaCostos> getListaCostos() throws Exception;

	public void saveListaCostos(ListaCostos entity) throws Exception;

	public void deleteListaCostos(ListaCostos entity) throws Exception;

	public void updateListaCostos(ListaCostos entity) throws Exception;

	public ListaCostos getListaCostos(Long listaCostosId) throws Exception;

	public List<ListaCostos> findByCriteriaInListaCostos(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception;

	public List<ListaCostos> findPageListaCostos(String sortColumnName, boolean sortAscending, int startRow,
			int maxResults) throws Exception;

	public Long findTotalNumberListaCostos() throws Exception;

	public List<ListaCostosDTO> getDataListaCostos() throws Exception;

	public List<Proyecto> getProyecto() throws Exception;

	public void deleteProyecto(Proyecto entity) throws Exception;

	public Proyecto getProyecto(Long proyectoId) throws Exception;

	public List<Proyecto> findByCriteriaInProyecto(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception;

	public List<Proyecto> findPageProyecto(String sortColumnName, boolean sortAscending, int startRow, int maxResults)
			throws Exception;

	public Long findTotalNumberProyecto() throws Exception;

	public List<ProyectoDTO> getDataProyecto() throws Exception;

	public List<ProyectoAlternativaSta> getProyectoAlternativaSta() throws Exception;

	public void saveProyectoAlternativaSta(ProyectoAlternativaSta entity) throws Exception;

	public void deleteProyectoAlternativaSta(ProyectoAlternativaSta entity) throws Exception;

	public void updateProyectoAlternativaSta(ProyectoAlternativaSta entity) throws Exception;

	public ProyectoAlternativaSta getProyectoAlternativaSta(Long proyectoAlternativaStaId) throws Exception;

	public List<ProyectoAlternativaSta> findByCriteriaInProyectoAlternativaSta(Object[] variables,
			Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception;

	public List<ProyectoAlternativaSta> findPageProyectoAlternativaSta(String sortColumnName, boolean sortAscending,
			int startRow, int maxResults) throws Exception;

	public Long findTotalNumberProyectoAlternativaSta() throws Exception;

	public List<ProyectoAlternativaStaDTO> getDataProyectoAlternativaSta() throws Exception;

	public List<ProyectoCriteriosSeleccion> getProyectoCriteriosSeleccion() throws Exception;

	public void saveProyectoCriteriosSeleccion(ProyectoCriteriosSeleccion entity) throws Exception;

	public void deleteProyectoCriteriosSeleccion(ProyectoCriteriosSeleccion entity) throws Exception;

	public void updateProyectoCriteriosSeleccion(ProyectoCriteriosSeleccion entity) throws Exception;

	public ProyectoCriteriosSeleccion getProyectoCriteriosSeleccion(Long proyectoCriteriosId) throws Exception;

	public List<ProyectoCriteriosSeleccion> findByCriteriaInProyectoCriteriosSeleccion(Object[] variables,
			Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception;

	public List<ProyectoCriteriosSeleccion> findPageProyectoCriteriosSeleccion(String sortColumnName,
			boolean sortAscending, int startRow, int maxResults) throws Exception;

	public Long findTotalNumberProyectoCriteriosSeleccion() throws Exception;

	public List<ProyectoCriteriosSeleccionDTO> getDataProyectoCriteriosSeleccion() throws Exception;

	public List<SubAlternativaBeneficios> getSubAlternativaBeneficios() throws Exception;

	public void saveSubAlternativaBeneficios(SubAlternativaBeneficios entity) throws Exception;

	public void deleteSubAlternativaBeneficios(SubAlternativaBeneficios entity) throws Exception;

	public void updateSubAlternativaBeneficios(SubAlternativaBeneficios entity) throws Exception;

	public SubAlternativaBeneficios getSubAlternativaBeneficios(Long subAlternativaBeneficiosId) throws Exception;

	public List<SubAlternativaBeneficios> findByCriteriaInSubAlternativaBeneficios(Object[] variables,
			Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception;

	public List<SubAlternativaBeneficios> findPageSubAlternativaBeneficios(String sortColumnName, boolean sortAscending,
			int startRow, int maxResults) throws Exception;

	public Long findTotalNumberSubAlternativaBeneficios() throws Exception;

	public List<SubAlternativaBeneficiosDTO> getDataSubAlternativaBeneficios() throws Exception;

	public List<SubAlternativaCostos> getSubAlternativaCostos() throws Exception;

	public void saveSubAlternativaCostos(SubAlternativaCostos entity) throws Exception;

	public void deleteSubAlternativaCostos(SubAlternativaCostos entity) throws Exception;

	public void updateSubAlternativaCostos(SubAlternativaCostos entity) throws Exception;

	public SubAlternativaCostos getSubAlternativaCostos(Long subAlternativaCostosId) throws Exception;

	public List<SubAlternativaCostos> findByCriteriaInSubAlternativaCostos(Object[] variables,
			Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception;

	public List<SubAlternativaCostos> findPageSubAlternativaCostos(String sortColumnName, boolean sortAscending,
			int startRow, int maxResults) throws Exception;

	public Long findTotalNumberSubAlternativaCostos() throws Exception;

	public List<SubAlternativaCostosDTO> getDataSubAlternativaCostos() throws Exception;

	public List<SubAlternativaSta> getSubAlternativaSta() throws Exception;

	public void saveSubAlternativaSta(SubAlternativaSta entity) throws Exception;

	public void deleteSubAlternativaSta(SubAlternativaSta entity) throws Exception;

	public void updateSubAlternativaSta(SubAlternativaSta entity) throws Exception;

	public SubAlternativaSta getSubAlternativaSta(Long subAlternativaStaId) throws Exception;

	public List<SubAlternativaSta> findByCriteriaInSubAlternativaSta(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception;

	public List<SubAlternativaSta> findPageSubAlternativaSta(String sortColumnName, boolean sortAscending, int startRow,
			int maxResults) throws Exception;

	public Long findTotalNumberSubAlternativaSta() throws Exception;

	public List<SubAlternativaStaDTO> getDataSubAlternativaSta() throws Exception;

	public List<SubCriterioSeleccion> getSubCriterioSeleccion() throws Exception;

	public void saveSubCriterioSeleccion(SubCriterioSeleccion entity) throws Exception;

	public void deleteSubCriterioSeleccion(SubCriterioSeleccion entity) throws Exception;

	public void updateSubCriterioSeleccion(SubCriterioSeleccion entity) throws Exception;

	public SubCriterioSeleccion getSubCriterioSeleccion(Long subCriterioSeleccionId) throws Exception;

	public List<SubCriterioSeleccion> findByCriteriaInSubCriterioSeleccion(Object[] variables,
			Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception;

	public List<SubCriterioSeleccion> findPageSubCriterioSeleccion(String sortColumnName, boolean sortAscending,
			int startRow, int maxResults) throws Exception;

	public Long findTotalNumberSubCriterioSeleccion() throws Exception;

	public List<SubCriterioSeleccionDTO> getDataSubCriterioSeleccion() throws Exception;

	public List<AlternativaStaDTO> getDataAlternativaSta() throws Exception;

	public List<AlternativaCostosDTO> getDataAlternativaCostosByAlternativa(Long id) throws Exception;

	public List<AlternativaBeneficiosDTO> getDataAlternativaBeneficiosByAlternativa(Long id) throws Exception;

	public List<SubAlternativaStaDTO> getDataAlternativaBySubAlternativa(Long id) throws Exception;

	public List<AlternativaStaDTO> getDataAlternativaStaByCompania(Long compania) throws Exception;

	public List<AnalisisJerarquicoDTO> analisisJerarquicoSubCriterio(Long proyectoid) throws Exception;

	public List<SubCriterioSeleccionDTO> getDataSubCriterioSeleccionByCriterio(Long idCriterioSeleccion)
			throws Exception;

	public List<CriterioSeleccionDTO> getDataCriterioSeleccionByCompania(Long compania) throws Exception;

	public List<AnalisisProcesoIndustrialDTO> pr_lista_analisis_industrial(Long compania, Date fechaInicial,
			Date fechaFinal, String tipoAnalisis, Long flagTipoAnalisis, String origenDatos, Long operario,
			Long iddetalle, Long nivel2id, Long nivel4id) throws Exception;

	public List<AnalisisJeraCostoBeneficioDTO> pr_analisis_sensibilidad_costos(Long compania, Long proyectoid,
			Long alternativaid, Double tasaProy1, Double tasaPro2, Double tasaProy3) throws Exception;

	public List<AnalisisJeraCostoBeneficioDTO> pr_consulta_priorizacion_alternativa_detallado(Long compania,
			Long proyectoid) throws Exception;

	public List<AnalisisJeraCostoBeneficioDTO> pr_cuadro_resumen_eval_alternativas(Long compania, Long proyectoid)
			throws Exception;

	public List<AnalisisJeraCostoBeneficioDTO> pr_consulta_priorizacion_alternativa_resumen(Long compania,
			Long proyectoid) throws Exception;

	public List<AnalisisJeraCostoBeneficioDTO> pr_analisis_sensibilidad_costos_detalle(Long compania, Long proyectoid,
			Long alternativaid, Double tasaProy1, Double tasaPro2, Double tasaProy3) throws Exception;

	public List<AnalisisJerarquicoEvalCriterioDTO> analisisJerarquicoEvalCriterio(Long proyectoid) throws Exception;

	public List<ListaCostosDTO> getDataListaCostosByCompania(Long compania) throws Exception;

	public List<ListaBeneficiosDTO> getDataListaBeneficiosByCompania(Long compania) throws Exception;

	public List<DatAnalisisJerarquicoEvalCriterio> getDatAnalisisJerarquicoEvalCriterio() throws Exception;

	public void saveDatAnalisisJerarquicoEvalCriterio(DatAnalisisJerarquicoEvalCriterio entity) throws Exception;

	public void deleteDatAnalisisJerarquicoEvalCriterio(DatAnalisisJerarquicoEvalCriterio entity) throws Exception;

	public void updateDatAnalisisJerarquicoEvalCriterio(DatAnalisisJerarquicoEvalCriterio entity) throws Exception;

	public DatAnalisisJerarquicoEvalCriterio getDatAnalisisJerarquicoEvalCriterio(
			Long datAnalisisJerarquicoEvalCriterioId) throws Exception;

	public List<DatAnalisisJerarquicoEvalCriterio> findByCriteriaInDatAnalisisJerarquicoEvalCriterio(Object[] variables,
			Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception;

	public List<DatAnalisisJerarquicoEvalCriterio> findPageDatAnalisisJerarquicoEvalCriterio(String sortColumnName,
			boolean sortAscending, int startRow, int maxResults) throws Exception;

	public Long findTotalNumberDatAnalisisJerarquicoEvalCriterio() throws Exception;

	public List<DatAnalisisJerarquicoEvalCriterioDTO> getDataDatAnalisisJerarquicoEvalCriterio() throws Exception;

	public void saveProyecto(Proyecto entity, List<ProyectoAlternativaStaDTO> dataProyectoAlternativaSta,
			List<ProyectoCriteriosSeleccionDTO> dataProyectoCriteriosSeleccion) throws Exception;

	public void updateProyecto(Proyecto entity, List<ProyectoAlternativaStaDTO> dataProyectoAlternativaSta,
			List<ProyectoCriteriosSeleccionDTO> dataProyectoCriteriosSeleccion) throws Exception;

	public List<ProyectoDTO> getDataProyectoByCompania(Long compania) throws Exception;

	public List<DatAnalisisJerarquicoEvalCriterioDTO> getDataDatAnalisisJerarquicoEvalCriterioByProyecto(
			Long proyectoId) throws Exception;

	public List<DatAnalisisJerarquicoSubcriterioDTO> getDataDatAnalisisJerarquicoSubcriterioByProyecto(Long proyectoId,
			Long criterioSeleccionid) throws Exception;

	public List<AnalisisJerarquicoDTO> pr_consultar_analisis_jerarquico(Long proyectoid) throws Exception;

	public List<ProyectoCriteriosSeleccionDTO> getDataProyectoCriteriosSeleccionByProyecto(Long proyectoId)
			throws Exception;

	public List<ProyectoAlternativaStaDTO> getDataProyectoAlternativaStaByProyecto(Long proyectoId) throws Exception;

	public Long pr_borrar_analisis_lab_detalle(Long anaLabId) throws Exception;

	public Long pr_borrar_analisis_lab(Long anaLabId)throws Exception;

	public Long pr_borrar_dat_ana_laboratorio_det(Long iD)throws Exception;

	public Long pr_borrar_dat_ana_laboratorio(Long iD)throws Exception;
	public List<ListaVariablesAnaLaboratorioDTO> pr_validar_existencia_analisis_lab(Long compania, Date fecha,
			String horaDigitacion, Long idAnalisis) throws Exception;
	public List<Compania> getCompania() throws Exception;

	public void saveCompania(Compania entity) throws Exception;

	public void deleteCompania(Compania entity) throws Exception;

	public void updateCompania(Compania entity) throws Exception;

	public Compania getCompania(Long companiaId) throws Exception;

	public List<Compania> findByCriteriaInCompania(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception;

	public List<Compania> findPageCompania(String sortColumnName, boolean sortAscending, int startRow, int maxResults)
			throws Exception;

	public Long findTotalNumberCompania() throws Exception;

	public List<CompaniaDTO> getDataCompania() throws Exception;
	public List<Estado> getEstado() throws Exception;

	public void saveEstado(Estado entity) throws Exception;

	public void deleteEstado(Estado entity) throws Exception;

	public void updateEstado(Estado entity) throws Exception;

	public Estado getEstado(Long estadoId) throws Exception;

	public List<Estado> findByCriteriaInEstado(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception;

	public List<Estado> findPageEstado(String sortColumnName, boolean sortAscending, int startRow, int maxResults)
			throws Exception;

	public Long findTotalNumberEstado() throws Exception;

	public List<EstadoDTO> getDataEstado() throws Exception;
	public List<Ciudad> getCiudad() throws Exception;

	public void saveCiudad(Ciudad entity) throws Exception;

	public void deleteCiudad(Ciudad entity) throws Exception;

	public void updateCiudad(Ciudad entity) throws Exception;

	public Ciudad getCiudad(Long ciudadId) throws Exception;

	public List<Ciudad> findByCriteriaInCiudad(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception;

	public List<Ciudad> findPageCiudad(String sortColumnName, boolean sortAscending, int startRow, int maxResults)
			throws Exception;

	public Long findTotalNumberCiudad() throws Exception;

	public List<CiudadDTO> getDataCiudad() throws Exception;
	

	public List<Pais> getPais() throws Exception;

	public void savePais(Pais entity) throws Exception;

	public void deletePais(Pais entity) throws Exception;

	public void updatePais(Pais entity) throws Exception;

	public Pais getPais(Long paisId) throws Exception;

	public List<Pais> findByCriteriaInPais(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception;

	public List<Pais> findPagePais(String sortColumnName, boolean sortAscending, int startRow, int maxResults)
			throws Exception;

	public Long findTotalNumberPais() throws Exception;

	public List<PaisDTO> getDataPais() throws Exception;

	public List<AnioFiscal> getAnioFiscal() throws Exception;

	public void saveAnioFiscal(AnioFiscal entity) throws Exception;

	public void deleteAnioFiscal(AnioFiscal entity) throws Exception;

	public void updateAnioFiscal(AnioFiscal entity) throws Exception;

	public AnioFiscal getAnioFiscal(Long anioFiscalId) throws Exception;

	public List<AnioFiscal> findByCriteriaInAnioFiscal(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception;

	public List<AnioFiscal> findPageAnioFiscal(String sortColumnName, boolean sortAscending, int startRow,
			int maxResults) throws Exception;

	public Long findTotalNumberAnioFiscal() throws Exception;

	public List<AnioFiscalDTO> getDataAnioFiscal() throws Exception;
	public List<GroupAuthorities> getGroupAuthorities() throws Exception;

	public void saveGroupAuthorities(GroupAuthorities entity) throws Exception;

	public void deleteGroupAuthorities(GroupAuthorities entity) throws Exception;

	public void updateGroupAuthorities(GroupAuthorities entity) throws Exception;

	public GroupAuthorities getGroupAuthorities(Long id) throws Exception;

	public List<GroupAuthorities> findByCriteriaInGroupAuthorities(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception;

	public List<GroupAuthorities> findPageGroupAuthorities(String sortColumnName, boolean sortAscending, int startRow,
			int maxResults) throws Exception;

	public Long findTotalNumberGroupAuthorities() throws Exception;

	public List<GroupAuthoritiesDTO> getDataGroupAuthorities() throws Exception;

	public List<GroupMembers> getGroupMembers() throws Exception;

	public void saveGroupMembers(GroupMembers entity) throws Exception;

	public void deleteGroupMembers(GroupMembers entity) throws Exception;

	public void updateGroupMembers(GroupMembers entity) throws Exception;

	public GroupMembers getGroupMembers(Long id) throws Exception;

	public List<GroupMembers> findByCriteriaInGroupMembers(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception;

	public List<GroupMembers> findPageGroupMembers(String sortColumnName, boolean sortAscending, int startRow,
			int maxResults) throws Exception;

	public Long findTotalNumberGroupMembers() throws Exception;

	public List<GroupMembersDTO> getDataGroupMembers() throws Exception;

	public List<Groups> getGroups() throws Exception;

	public void deleteGroups(Groups entity) throws Exception;

	public void saveGroups(Groups entity, GroupAuthorities entity2) throws Exception;

	public void updateGroups(Groups entity, GroupAuthorities entity2) throws Exception;

	public Groups getGroups(Long id) throws Exception;

	public List<Groups> findByCriteriaInGroups(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception;

	public List<Groups> findPageGroups(String sortColumnName, boolean sortAscending, int startRow, int maxResults)
			throws Exception;

	public Long findTotalNumberGroups() throws Exception;

	public List<GroupsDTO> getDataGroups() throws Exception;

	public List<Usuarios> getUsuarios() throws Exception;

	public void deleteUsuarios(Usuarios entity) throws Exception;

	public void saveUsuarios(Usuarios entity, List<String> grpUser) throws Exception;

	public void updateUsuarios(Usuarios entity, List<String> grpUser) throws Exception;

	public Usuarios getUsuarios(Long usuarioId) throws Exception;

	public List<Usuarios> findByCriteriaInUsuarios(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception;

	public List<Usuarios> findPageUsuarios(String sortColumnName, boolean sortAscending, int startRow, int maxResults)
			throws Exception;

	public Long findTotalNumberUsuarios() throws Exception;

	public List<UsuariosDTO> getDataUsuarios() throws Exception;
	public List<String> consultarItemsPorModulo(String modulo);

	public List<AnaLaboratorio> getAnaLaboratorio() throws Exception;

	public void saveAnaLaboratorio(AnaLaboratorio entity, List<AnaLaboratorioVariableDTO> dataVariablesLab)
			throws Exception;

	public void deleteAnaLaboratorio(AnaLaboratorio entity) throws Exception;

	public void updateAnaLaboratorio(AnaLaboratorio entity, List<AnaLaboratorioVariableDTO> dataVariablesLab)
			throws Exception;

	public AnaLaboratorio getAnaLaboratorio(Long anaLabId) throws Exception;

	public List<AnaLaboratorio> findByCriteriaInAnaLaboratorio(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception;

	public List<AnaLaboratorio> findPageAnaLaboratorio(String sortColumnName, boolean sortAscending, int startRow,
			int maxResults) throws Exception;

	public Long findTotalNumberAnaLaboratorio() throws Exception;

	public List<AnaLaboratorioDTO> getDataAnaLaboratorio(String origenDatos) throws Exception;

	public List<AnaLaboratorioVariable> getAnaLaboratorioVariable() throws Exception;

	public void saveAnaLaboratorioVariable(AnaLaboratorioVariable entity) throws Exception;

	public void deleteAnaLaboratorioVariable(AnaLaboratorioVariable entity) throws Exception;

	public void updateAnaLaboratorioVariable(AnaLaboratorioVariable entity) throws Exception;

	public AnaLaboratorioVariable getAnaLaboratorioVariable(Long anaLaboratorioVariableId) throws Exception;

	public List<AnaLaboratorioVariable> findByCriteriaInAnaLaboratorioVariable(Object[] variables,
			Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception;

	public List<AnaLaboratorioVariable> findPageAnaLaboratorioVariable(String sortColumnName, boolean sortAscending,
			int startRow, int maxResults) throws Exception;

	public Long findTotalNumberAnaLaboratorioVariable() throws Exception;

	public List<AnaLaboratorioVariableDTO> getDataAnaLaboratorioVariable() throws Exception;

	public List<DatAnaLaboratorio> getDatAnaLaboratorio() throws Exception;

	public void saveDatAnaLaboratorio(DatAnaLaboratorio entity,
			List<ListaVariablesAnaLaboratorioDTO> dataAnalisisLabDet) throws Exception;

	public void deleteDatAnaLaboratorio(DatAnaLaboratorio entity) throws Exception;

	public void updateDatAnaLaboratorio(DatAnaLaboratorio entity, List<DatAnaLaboratorioDetDTO> dataAnalisisLabDet,
			List<ListaVariablesAnaLaboratorioDTO> dataVariables) throws Exception;

	public DatAnaLaboratorio getDatAnaLaboratorio(Long datAnaLabId) throws Exception;

	public List<DatAnaLaboratorio> findByCriteriaInDatAnaLaboratorio(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception;

	public List<DatAnaLaboratorio> findPageDatAnaLaboratorio(String sortColumnName, boolean sortAscending, int startRow,
			int maxResults) throws Exception;

	public Long findTotalNumberDatAnaLaboratorio() throws Exception;

	public List<DatAnaLaboratorioDTO> getDataDatAnaLaboratorio() throws Exception;

	public List<DatAnaLaboratorioDet> getDatAnaLaboratorioDet() throws Exception;

	public void saveDatAnaLaboratorioDet(DatAnaLaboratorioDet entity) throws Exception;

	public void deleteDatAnaLaboratorioDet(DatAnaLaboratorioDet entity) throws Exception;

	public void updateDatAnaLaboratorioDet(DatAnaLaboratorioDet entity) throws Exception;

	public DatAnaLaboratorioDet getDatAnaLaboratorioDet(Long datAnaLaboratorioDetId) throws Exception;

	public List<DatAnaLaboratorioDet> findByCriteriaInDatAnaLaboratorioDet(Object[] variables,
			Object[] variablesBetween, Object[] variablesBetweenDates) throws Exception;

	public List<DatAnaLaboratorioDet> findPageDatAnaLaboratorioDet(String sortColumnName, boolean sortAscending,
			int startRow, int maxResults) throws Exception;

	public Long findTotalNumberDatAnaLaboratorioDet() throws Exception;

	public List<DatAnaLaboratorioDetDTO> getDataDatAnaLaboratorioDet() throws Exception;

	public List<VariableLab> getVariableLab() throws Exception;

	public void saveVariableLab(VariableLab entity) throws Exception;

	public void deleteVariableLab(VariableLab entity) throws Exception;

	public void updateVariableLab(VariableLab entity) throws Exception;

	public VariableLab getVariableLab(Long variableLabId) throws Exception;

	public List<VariableLab> findByCriteriaInVariableLab(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception;

	public List<VariableLab> findPageVariableLab(String sortColumnName, boolean sortAscending, int startRow,
			int maxResults) throws Exception;

	public Long findTotalNumberVariableLab() throws Exception;

	public List<VariableLabDTO> getDataVariableLab(String origenDatos) throws Exception;

	public List<ListaVariablesSanidadDTO> consultarListaVariablesSanidad(Long compania, Long tipoAnalisis)
			throws Exception;

	public long consultarIdUnicoDatSanVeg(Long compania) throws Exception;

	public List<AnaLaboratorioVariableDTO> getDataAnaLaboratorioVariableByVariable(Long idAnalisis) throws Exception;

	public long consultarConsecutivoDatAnalisisLaboratorio(Long compania) throws Exception;

	public long consultarIdUnicoDatAnalisisLaboratorio(Long compania) throws Exception;

	public List<ListaVariablesAnaLaboratorioDTO> consultarListaVariablesAnaLaboratorio(Long compania, Long tipoAnalisis)
			throws Exception;

	public List<DatAnaLaboratorioDetDTO> getDataDatAnaLaboratorioDetByAnalisis(Long idDatAnaLaboratorio)
			throws Exception;

	public List<DatAnaLaboratorioDTO> getDataDatAnaLaboratorioByTipoAnalisis(Long idAnalisis) throws Exception;

	public List<ItemsMenu> getItemsMenu() throws Exception;

	public void saveItemsMenu(ItemsMenu entity) throws Exception;

	public void deleteItemsMenu(ItemsMenu entity) throws Exception;

	public void updateItemsMenu(ItemsMenu entity) throws Exception;

	public ItemsMenu getItemsMenu(Long id) throws Exception;

	public List<ItemsMenu> findByCriteriaInItemsMenu(Object[] variables, Object[] variablesBetween,
			Object[] variablesBetweenDates) throws Exception;

	public List<ItemsMenu> findPageItemsMenu(String sortColumnName, boolean sortAscending, int startRow, int maxResults)
			throws Exception;

	public Long findTotalNumberItemsMenu() throws Exception;

	public List<ItemsMenuDTO> getDataItemsMenu() throws Exception;

	public List<ItemsMenuDTO> getDataItemsMenuGlosario(String modulo) throws Exception;

}
