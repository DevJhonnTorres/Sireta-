package co.com.arcosoft.presentation.backingBeans;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.Serializable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import javax.faces.event.ActionEvent;
import javax.faces.model.SelectItem;
import javax.servlet.ServletContext;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.primefaces.PrimeFaces;
import org.primefaces.component.calendar.Calendar;
import org.primefaces.component.commandbutton.CommandButton;
import org.primefaces.component.inputtext.InputText;
import org.primefaces.component.inputtextarea.InputTextarea;
import org.primefaces.component.selectonemenu.SelectOneMenu;
import org.primefaces.component.selectoneradio.SelectOneRadio;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
 

import org.primefaces.component.calendar.*;
import org.primefaces.component.commandbutton.CommandButton;
import org.primefaces.component.inputtext.InputText;
import org.primefaces.component.inputtextarea.InputTextarea;
import org.primefaces.component.selectonemenu.SelectOneMenu;
import org.primefaces.component.selectoneradio.SelectOneRadio;
import org.primefaces.event.CellEditEvent;
import org.primefaces.event.RowEditEvent;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.StreamedContent;
import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.AlternativaBeneficiosDTO;
import co.com.arcosoft.modelo.dto.AlternativaCostosDTO;
import co.com.arcosoft.modelo.dto.DatAnalisisJerarquicoEvalCriterioDTO;
import co.com.arcosoft.modelo.dto.DatAnalisisJerarquicoSubcriterioDTO;
import co.com.arcosoft.modelo.dto.ProyectoAlternativaStaDTO;
import co.com.arcosoft.modelo.dto.ProyectoCriteriosSeleccionDTO;
import co.com.arcosoft.modelo.dto.ProyectoDTO;
import co.com.arcosoft.modelo.informes.dto.AnalisisJerarquicoDTO;
import co.com.arcosoft.modelo.informes.dto.AnalisisJerarquicoEvalCriterioDTO;
import co.com.arcosoft.presentation.businessDelegate.IBusinessDelegatorView;
import co.com.arcosoft.presentation.businessDelegate2.IBusinessDelegator2View;
import co.com.arcosoft.utilities.FacesUtils;
/**
 * @author Zathura Code Generator http://code.google.com/p/zathura
 *         www.zathuracode.org
 *
 */
@ManagedBean
@ViewScoped
public class ProyectoAnaJerSubCriterioView implements Serializable {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LoggerFactory.getLogger(ProyectoAnaJerSubCriterioView.class);
	private InputText txtAreaDeInfiltracion;
	private InputText txtCargaDbo5;
	private InputText txtCargaDqo;
	private InputText txtCargaSst;
	private InputText txtCaudalDeInfiltracion;
	private InputText txtCaudalMaximo;
	private InputText txtCaudalMedioDiario;
	private InputText txtCaudalNoResidencial;
	private InputText txtCaudalonDeAguaResidencialDomestica;
	private InputText txtCodigo;
	private InputText txtCoeficienteDeInfiltracion;
	private InputText txtCoeficonDeRetorno;
	private InputText txtCompania;
	private InputText txtDbo;
	private InputTextarea txtDescripcion;
	private InputText txtDotacionNeta;
	private InputText txtDqo;
	private SelectOneRadio txtEstado;
	private InputText txtFactorMayoracionDiario;
	private InputTextarea txtInfoAdicional;
	private InputTextarea txtInfoAdicional2;
	private InputTextarea txtNombre;
	private InputText txtPoblacion;
	private InputText txtSst;
	private InputText txtUsuarioCreacion;
	private InputText txtUsuarioModificacion;

	/******************* proyecciones ***/
	private InputText txtAreaDeInfiltracionProy;
	private InputText txtCargaDbo5Proy;
	private InputText txtCargaDqoProy;
	private InputText txtCargaSstProy;
	private InputText txtCaudalDeInfiltracionProy;
	private InputText txtCaudalMaximoProy;
	private InputText txtCaudalMedioDiarioProy;
	private InputText txtCaudalNoResidencialProy;
	private InputText txtCaudalonDeAguaResidencialDomesticaProy;
	private InputText txtCoeficienteDeInfiltracionProy;
	private InputText txtCoeficonDeRetornoProy;
	private InputText txtDboProy;
	private InputText txtDotacionNetaProy;
	private InputText txtDqoProy;
	private InputText txtFactorMayoracionDiarioProy;
	private InputText txtPoblacionProy;
	private InputText txtSstProy;

	private InputText txtProyectoId;
	private Calendar txtFechaCreacion;
	private Calendar txtFechaModificacion;
	private CommandButton btnSave;
	private CommandButton btnModify;
	private CommandButton btnDelete;
	private CommandButton btnClear;
	private List<ProyectoDTO> data;
	private ProyectoDTO selectedProyecto;
	private Proyecto entity;
	private boolean showDialog;
    @ManagedProperty(value = "#{BusinessDelegatorView}")
    private IBusinessDelegatorView businessDelegatorView;
    
    @ManagedProperty(value = "#{BusinessDelegator2View}")
    private IBusinessDelegator2View businessDelegator2View;


	private List<ProyectoAlternativaStaDTO> dataProyectoAlternativaSta;
	private List<AlternativaBeneficiosDTO> dataProyectoBeneficios;
	private List<AlternativaCostosDTO> dataProyectoCostos;
	private List<ProyectoCriteriosSeleccionDTO> dataProyectoCriteriosSeleccion;

	private ProyectoAlternativaStaDTO selectProyectoAlternativaSta;
	private AlternativaBeneficiosDTO selectProyectoBeneficios;
	private AlternativaCostosDTO selectProyectoCostos;
	private ProyectoCriteriosSeleccionDTO selectProyectoCriteriosSeleccion;

	private SelectOneMenu txtCiudadId_Ciudad;
	SelectItem[] selectCiudad;
	private List<Ciudad> ciudad;

	private SelectOneMenu txtBeneficios;
	SelectItem[] selectItemBeneficios;
	private List<ListaBeneficios> beneficios;

	private SelectOneMenu txtCostos;
	SelectItem[] selectItemCostos;
	private List<ListaCostos> costos;

	private SelectOneMenu txtAlternativaSta;
	SelectItem[] selectItemAlternativaSta;
	private List<AlternativaSta> alternativaSta;

	private SelectOneMenu txtCriterioSeleccion;
	SelectItem[] selectItemCriterioSeleccion;
	private List<CriterioSeleccion> criterioSeleccion;
	
	private SelectOneMenu txtSubCriterioSeleccion;
	SelectItem[] selectItemSubCriterioSeleccion;
	private List<SubCriterioSeleccion> subCriterioSeleccion;

	private InputText txtAnioBase;
	private InputText txtAnioProyeccion;

	private CommandButton agregarBeneficios;
	private CommandButton agregarCriterios;
	private CommandButton agregarCostos;
	private CommandButton agregarAlternativaSta;

	private SelectOneMenu txtEstadoId_Estado;
	SelectItem[] selectEstado;
	private String visibleDialog;
	private String modificarValores;
	
	/*** ***** Analisis Jerarquico Sub Criterio  - alternativas***** ***/

	private final static List<String> VALID_COLUMN_KEYS = Arrays.asList("proyectoId_Proyecto",
			"alternativaStaId_AlternativaSta", "nomAlternativa", "criterioSeleccionId_CriterioSeleccion", "nomCriterio",
			"subCriterioSeleccionId_SubCriterioSeleccion", "nomSubCriterio", "alternativa1", "alternativa2", "alternativa3",
			"alternativa4", "alternativa5", "alternativa6", "alternativa7", "alternativa8", "alternativa9", "alternativa10", "alternativa11",
			"alternativa12", "alternativa13", "alternativa14", "alternativa15", "alternativa16", "alternativa17", "alternativa18",
			"alternativa19", "alternativa20" , "mtzNormalizada1", "mtzNormalizada2", "mtzNormalizada3",
			"mtzNormalizada4", "mtzNormalizada5", "mtzNormalizada6", "mtzNormalizada7",
			"mtzNormalizada8", "mtzNormalizada9", "mtzNormalizada10", "mtzNormalizada11",
			"mtzNormalizada12", "mtzNormalizada13", "mtzNormalizada14", "mtzNormalizada15",
			"mtzNormalizada16", "mtzNormalizada17", "mtzNormalizada18", "mtzNormalizada19",
			"mtzNormalizada20" );
	
	
	private String columnTemplate = "";
	private String variableMatriz = "";
	private List<ColumnModel> columnsVar;
	private List<ColumnModel> columnsMtz;

	private List<AnalisisJerarquicoDTO> filteredData;

	private List<DatAnalisisJerarquicoSubcriterioDTO> dataDetalle;
	private DatAnalisisJerarquicoSubcriterioDTO selectedDetalle;
	private DatAnalisisJerarquicoSubcriterio entityDetalle;

	private StreamedContent file;
	private String visible = "hidden";
	private String disableButton = "true";

	private CommandButton btnConsultar;
	
	private InputText txtProyectoId2;
	private InputTextarea txtNombre2;
	private DatAnalisisJerarquicoEvalCriterio entityDetalleCriterio;

	
	/***************************************/
	/*** ***** Analisis Jerarquico Criterios ***** ***/

	private final static List<String> VALID_COLUMN_KEYS1 = Arrays.asList("proyectoId_Proyecto",
			 "criterioSeleccionId_CriterioSeleccion", "nomCriterio",
			"subCriterioSeleccionId_SubCriterioSeleccion", "nomSubCriterio", "criterio1", "criterio2", "criterio3",
			"criterio4", "criterio5", "criterio6", "criterio7", "criterio8", "criterio9", "criterio10", "criterio11",
			"criterio12", "criterio13", "criterio14", "criterio15", "criterio16", "criterio17", "criterio18",
			"criterio19", "criterio20" , "mtzNormalizada1", "mtzNormalizada2", "mtzNormalizada3",
			"mtzNormalizada4", "mtzNormalizada5", "mtzNormalizada6", "mtzNormalizada7",
			"mtzNormalizada8", "mtzNormalizada9", "mtzNormalizada10", "mtzNormalizada11",
			"mtzNormalizada12", "mtzNormalizada13", "mtzNormalizada14", "mtzNormalizada15",
			"mtzNormalizada16", "mtzNormalizada17", "mtzNormalizada18", "mtzNormalizada19",
			"mtzNormalizada20" );
	
	
	private String columnTemplateCriterio = "";
	private String variableMatrizCriterio = "";
	private List<ColumnModel> columnsVarCriterio;
	private List<ColumnModel> columnsMtzCriterio;

	private List<AnalisisJerarquicoEvalCriterioDTO> filteredDataCriterio;

	private List<DatAnalisisJerarquicoEvalCriterioDTO> dataDetalleCriterio;
	private DatAnalisisJerarquicoEvalCriterioDTO selectedDetalleCriterio;

	private StreamedContent fileCriterio;
	private String visibleCriterio = "hidden";
	private String disableButtonCriterio = "true";

	private CommandButton btnConsultarCriterio;
	private CommandButton btnListarCriterio;
	
	private Long numeroRegistrosPagina;
	private Long numeroPaginas;
	
	public ProyectoAnaJerSubCriterioView() {
		super();
	}

	public String action_new() {
		action_clear();
		selectedProyecto = null;
		setShowDialog(true);

		return "";
	}

	public String action_clear() {
		entity = null;
		selectedProyecto = null;
		PrimeFaces.current().resetInputs(":dialogProyecto :frm");

		if (txtCostos != null) {
			txtCostos.setValue(null);
			txtCostos.setDisabled(false);
		}


		if (btnConsultarCriterio != null) {
			btnConsultarCriterio.setValue(null);
			btnConsultarCriterio.setDisabled(false);
		}

		if (btnListarCriterio != null) {
		 
			btnListarCriterio.setDisabled(false);
		}

		
		if (txtAlternativaSta != null) {
			txtAlternativaSta.setValue(null);
			txtAlternativaSta.setDisabled(false);
		}

		if (txtBeneficios != null) {
			txtBeneficios.setValue(null);
			txtBeneficios.setDisabled(false);
		}

		if (txtCriterioSeleccion != null) {
			txtCriterioSeleccion.setValue(null);
			txtCriterioSeleccion.setDisabled(false);
		}
		if (dataProyectoAlternativaSta != null) {
			dataProyectoAlternativaSta = null;
		}
		if (dataProyectoBeneficios != null) {
			dataProyectoBeneficios = null;
		}
		if (dataProyectoCostos != null) {
			dataProyectoCostos = null;
		}
		if (dataProyectoCriteriosSeleccion != null) {
			dataProyectoCriteriosSeleccion = null;
		}

		if (txtAreaDeInfiltracion != null) {
			txtAreaDeInfiltracion.setValue(null);
			txtAreaDeInfiltracion.setDisabled(false);
		}

		if (txtCargaDbo5 != null) {
			txtCargaDbo5.setValue(null);
			txtCargaDbo5.setDisabled(false);
		}

		if (txtCargaDqo != null) {
			txtCargaDqo.setValue(null);
			txtCargaDqo.setDisabled(false);
		}

		if (txtCargaSst != null) {
			txtCargaSst.setValue(null);
			txtCargaSst.setDisabled(false);
		}

		if (txtCaudalDeInfiltracion != null) {
			txtCaudalDeInfiltracion.setValue(null);
			txtCaudalDeInfiltracion.setDisabled(false);
		}

		if (txtCaudalMaximo != null) {
			txtCaudalMaximo.setValue(null);
			txtCaudalMaximo.setDisabled(false);
		}

		if (txtCaudalMedioDiario != null) {
			txtCaudalMedioDiario.setValue(null);
			txtCaudalMedioDiario.setDisabled(false);
		}

		if (txtCaudalNoResidencial != null) {
			txtCaudalNoResidencial.setValue(null);
			txtCaudalNoResidencial.setDisabled(false);
		}

		if (txtCaudalonDeAguaResidencialDomestica != null) {
			txtCaudalonDeAguaResidencialDomestica.setValue(null);
			txtCaudalonDeAguaResidencialDomestica.setDisabled(false);
		}

		if (txtCodigo != null) {
			txtCodigo.setValue(null);
			txtCodigo.setDisabled(false);
		}

		if (txtCoeficienteDeInfiltracion != null) {
			txtCoeficienteDeInfiltracion.setValue(null);
			txtCoeficienteDeInfiltracion.setDisabled(false);
		}

		if (txtCoeficonDeRetorno != null) {
			txtCoeficonDeRetorno.setValue(null);
			txtCoeficonDeRetorno.setDisabled(false);
		}

		if (txtCompania != null) {
			txtCompania.setValue(null);
			txtCompania.setDisabled(false);
		}

		if (txtDbo != null) {
			txtDbo.setValue(null);
			txtDbo.setDisabled(false);
		}

		if (txtDescripcion != null) {
			txtDescripcion.setValue(null);
			txtDescripcion.setDisabled(false);
		}

		if (txtDotacionNeta != null) {
			txtDotacionNeta.setValue(null);
			txtDotacionNeta.setDisabled(false);
		}

		if (txtDqo != null) {
			txtDqo.setValue(null);
			txtDqo.setDisabled(false);
		}

		if (txtEstado != null) {
			txtEstado.setValue("A");
			txtEstado.setDisabled(false);
		}

		if (txtFactorMayoracionDiario != null) {
			txtFactorMayoracionDiario.setValue(null);
			txtFactorMayoracionDiario.setDisabled(false);
		}

		if (txtInfoAdicional != null) {
			txtInfoAdicional.setValue(null);
			txtInfoAdicional.setDisabled(false);
		}

		if (txtInfoAdicional2 != null) {
			txtInfoAdicional2.setValue(null);
			txtInfoAdicional2.setDisabled(false);
		}

		if (txtNombre != null) {
			txtNombre.setValue(null);
			txtNombre.setDisabled(false);
		}

		if (txtPoblacion != null) {
			txtPoblacion.setValue(null);
			txtPoblacion.setDisabled(false);
		}

		if (txtSst != null) {
			txtSst.setValue(null);
			txtSst.setDisabled(false);
		}

		if (txtUsuarioCreacion != null) {
			txtUsuarioCreacion.setValue(null);
			txtUsuarioCreacion.setDisabled(false);
		}

		if (txtUsuarioModificacion != null) {
			txtUsuarioModificacion.setValue(null);
			txtUsuarioModificacion.setDisabled(false);
		}

		if (txtCiudadId_Ciudad != null) {
			txtCiudadId_Ciudad.setValue(null);
			txtCiudadId_Ciudad.setDisabled(false);
		}

		if (txtFechaCreacion != null) {
			txtFechaCreacion.setValue(null);
			txtFechaCreacion.setDisabled(false);
		}

		if (txtFechaModificacion != null) {
			txtFechaModificacion.setValue(null);
			txtFechaModificacion.setDisabled(false);
		}

		if (txtProyectoId != null) {
			txtProyectoId.setValue(null);
			txtProyectoId.setDisabled(false);
		}

		if (btnSave != null) {
			btnSave.setDisabled(false);
		}

		if (btnDelete != null) {
			btnDelete.setDisabled(false);
		}
		if (agregarBeneficios != null) {
			agregarBeneficios.setDisabled(false);
		}
		if (agregarCriterios != null) {
			agregarCriterios.setDisabled(false);
		}
		if (agregarCostos != null) {
			agregarCostos.setDisabled(false);
		}
		if (agregarAlternativaSta != null) {
			agregarAlternativaSta.setDisabled(false);
		}

		if (txtAreaDeInfiltracionProy != null) {
			txtAreaDeInfiltracionProy.setValue(null);
			txtAreaDeInfiltracionProy.setDisabled(false);
		}

		if (txtCargaDbo5Proy != null) {
			txtCargaDbo5Proy.setValue(null);
			txtCargaDbo5Proy.setDisabled(false);
		}

		if (txtCargaDqoProy != null) {
			txtCargaDqoProy.setValue(null);
			txtCargaDqoProy.setDisabled(false);
		}

		if (txtCargaSstProy != null) {
			txtCargaSstProy.setValue(null);
			txtCargaSstProy.setDisabled(false);
		}

		if (txtCaudalDeInfiltracionProy != null) {
			txtCaudalDeInfiltracionProy.setValue(null);
			txtCaudalDeInfiltracionProy.setDisabled(false);
		}

		if (txtCaudalMaximoProy != null) {
			txtCaudalMaximoProy.setValue(null);
			txtCaudalMaximoProy.setDisabled(false);
		}

		if (txtCaudalMedioDiarioProy != null) {
			txtCaudalMedioDiarioProy.setValue(null);
			txtCaudalMedioDiarioProy.setDisabled(false);
		}

		if (txtCaudalNoResidencialProy != null) {
			txtCaudalNoResidencialProy.setValue(null);
			txtCaudalNoResidencialProy.setDisabled(false);
		}

		if (txtCaudalonDeAguaResidencialDomesticaProy != null) {
			txtCaudalonDeAguaResidencialDomesticaProy.setValue(null);
			txtCaudalonDeAguaResidencialDomesticaProy.setDisabled(false);
		}

		if (txtCoeficienteDeInfiltracionProy != null) {
			txtCoeficienteDeInfiltracionProy.setValue(null);
			txtCoeficienteDeInfiltracionProy.setDisabled(false);
		}

		if (txtCoeficonDeRetornoProy != null) {
			txtCoeficonDeRetornoProy.setValue(null);
			txtCoeficonDeRetornoProy.setDisabled(false);
		}

		if (txtDboProy != null) {
			txtDboProy.setValue(null);
			txtDboProy.setDisabled(false);
		}

		if (txtDotacionNetaProy != null) {
			txtDotacionNetaProy.setValue(null);
			txtDotacionNetaProy.setDisabled(false);
		}

		if (txtDqoProy != null) {
			txtDqoProy.setValue(null);
			txtDqoProy.setDisabled(false);
		}

		if (txtFactorMayoracionDiarioProy != null) {
			txtFactorMayoracionDiarioProy.setValue(null);
			txtFactorMayoracionDiarioProy.setDisabled(false);
		}

		if (txtPoblacionProy != null) {
			txtPoblacionProy.setValue(null);
			txtPoblacionProy.setDisabled(false);
		}

		if (txtSstProy != null) {
			txtSstProy.setValue(null);
			txtSstProy.setDisabled(false);
		}
		return "";
	}

	public void listener_txtFechaCreacion() {
		Date inputDate = (Date) txtFechaCreacion.getValue();
		DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		FacesContext.getCurrentInstance().addMessage("",
				new FacesMessage("Selected Date " + dateFormat.format(inputDate)));
	}

	public void listener_txtFechaModificacion() {
		Date inputDate = (Date) txtFechaModificacion.getValue();
		DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		FacesContext.getCurrentInstance().addMessage("",
				new FacesMessage("Selected Date " + dateFormat.format(inputDate)));
	}

	public String action_edit(ActionEvent evt) {
		
		dataDetalle = null;
		selectedProyecto = (ProyectoDTO) (evt.getComponent().getAttributes().get("selectedProyecto"));
		columnTemplate = "";
		variableMatriz = "";
		try {

			Long id = selectedProyecto.getProyectoId();
			Long criterioSeleccionid = FacesUtils.checkLong(txtCriterioSeleccion);
			Object[] condicion = { "proyectoId", true, id, "=" };
			List<Proyecto> lista = (id != null) ? businessDelegatorView.findByCriteriaInProyecto(condicion, null, null)
					: null;

			if (lista != null && lista.size() > 0) {
				entity = lista.get(0);

				txtNombre.setValue(entity.getNombre());
				txtNombre.setDisabled(false);
				txtCriterioSeleccion.setDisabled(true);
				txtProyectoId.setValue(entity.getProyectoId());

				cargarColumnas();

				//dataDetalle = null;
				//dataDetalle = businessDelegatorView
					//	.getDataDatAnalisisJerarquicoSubcriterioByProyecto(entity.getProyectoId(),criterioSeleccionid);
 
				Object[] condicionDetalle = { "proyecto.proyectoId", true, id, "=" , "criterioSeleccion.criterioSeleccionId", true, criterioSeleccionid, "="  };
				List<DatAnalisisJerarquicoSubcriterio> listaDet = (id != null) ?
							businessDelegatorView.findByCriteriaInDatAnalisisJerarquicoSubcriterio(condicionDetalle, null, null)
						: null;
				
				if (listaDet != null && listaDet.size()>0) {
					btnConsultar.setDisabled(true);
					txtCriterioSeleccion.setDisabled(false);
				} else {
					btnConsultar.setDisabled(false);
					txtCriterioSeleccion.setDisabled(true);
				}

				setShowDialog(true);
			}

		} catch (Exception e) {
			entity = null;
		}

		return "";
	}

	
public String action_editCriterio(ActionEvent evt) {
		
		dataDetalleCriterio = null;
		selectedProyecto = (ProyectoDTO) (evt.getComponent().getAttributes().get("selectedProyecto"));
		columnTemplateCriterio= "";
		variableMatrizCriterio = "";
		try {

			Long id = selectedProyecto.getProyectoId();
		//	Long criterioSeleccionid = FacesUtils.checkLong(txtCriterioSeleccion);
			Object[] condicion = { "proyectoId", true, id, "=" };
			List<Proyecto> lista = (id != null) ? businessDelegatorView.findByCriteriaInProyecto(condicion, null, null)
					: null;

			if (lista != null && lista.size() > 0) {
				entity = lista.get(0);

				txtNombre2.setValue(entity.getNombre());
				txtNombre2.setDisabled(false);
			 	txtProyectoId2.setValue(entity.getProyectoId());

				cargarColumnasCriterio();

				//dataDetalle = null;
				//dataDetalle = businessDelegatorView
					//	.getDataDatAnalisisJerarquicoSubcriterioByProyecto(entity.getProyectoId(),criterioSeleccionid);
 
				Object[] condicionDetalle = { "proyecto.proyectoId", true, id, "=" };
				List<DatAnalisisJerarquicoEvalCriterio> listaDet = (id != null) ?
							businessDelegatorView.findByCriteriaInDatAnalisisJerarquicoEvalCriterio(condicionDetalle, null, null)
						: null;
				
				if (listaDet != null && listaDet.size()>0) {
					btnConsultarCriterio.setDisabled(true);
				//	btnListarCriterio.setDisabled(false);
					 
				} else {
					btnConsultarCriterio.setDisabled(false);
			//		btnListarCriterio.setDisabled(false);
					 
				}

				setShowDialog(true);
			}

		} catch (Exception e) {
			entity = null;
		}

		return "";
	}


	public String action_save() {
		try {
			if ((selectedProyecto == null) && (entity == null)) {
				action_create();
			} else {
				action_modify();
			}

			data = null;
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_create() {
		try {
			entity = new Proyecto();

			Long compania = new Long(getCompaniaIdSession());
			Long usuarioId = new Long(getUsuarioIdSession());
			Date date = new Date();
			String estado = "A";
			entity.setCompania(compania);
			entity.setEstado(estado);
			entity.setFechaModificacion(date);
			entity.setUsuarioModificacion(usuarioId);
			entity.setCodigo(FacesUtils.checkString(txtCodigo));
			entity.setDescripcion(FacesUtils.checkString(txtDescripcion));
			entity.setInfoAdicional(FacesUtils.checkString(txtInfoAdicional));
			entity.setInfoAdicional2(FacesUtils.checkString(txtInfoAdicional2));
			entity.setNombre(FacesUtils.checkString(txtNombre));
			entity.setPoblacion(FacesUtils.checkDouble(txtPoblacion));
			entity.setCiudad((FacesUtils.checkLong(txtCiudadId_Ciudad) != null)
					? businessDelegatorView.getCiudad(FacesUtils.checkLong(txtCiudadId_Ciudad))
					: null);

			businessDelegatorView.saveProyecto(entity, dataProyectoAlternativaSta, dataProyectoCriteriosSeleccion);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYSAVED);
			action_clear();
		} catch (Exception e) {
			entity = null;
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_modify() {
		try {
			if (entity == null) {
				Long proyectoId = new Long(selectedProyecto.getProyectoId());
				entity = businessDelegatorView.getProyecto(proyectoId);
			}
			Long compania = new Long(getCompaniaIdSession());
			Long usuarioId = new Long(getUsuarioIdSession());
			Date date = new Date();
			String estado = "A";
			entity.setCompania(compania);
			entity.setEstado(estado);
			entity.setFechaModificacion(date);
			entity.setUsuarioModificacion(usuarioId);
			entity.setCodigo(FacesUtils.checkString(txtCodigo));
			entity.setDescripcion(FacesUtils.checkString(txtDescripcion));
			entity.setInfoAdicional(FacesUtils.checkString(txtInfoAdicional));
			entity.setInfoAdicional2(FacesUtils.checkString(txtInfoAdicional2));
			entity.setNombre(FacesUtils.checkString(txtNombre));
			entity.setPoblacion(FacesUtils.checkDouble(txtPoblacion));
			entity.setCiudad((FacesUtils.checkLong(txtCiudadId_Ciudad) != null)
					? businessDelegatorView.getCiudad(FacesUtils.checkLong(txtCiudadId_Ciudad))
					: null);

			businessDelegatorView.updateProyecto(entity, dataProyectoAlternativaSta, dataProyectoCriteriosSeleccion);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
			action_clear();
		} catch (Exception e) {
			data = null;
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_delete_datatable(ActionEvent evt) {
		try {
			selectedProyecto = (ProyectoDTO) (evt.getComponent().getAttributes().get("selectedProyecto"));

			Long proyectoId = new Long(selectedProyecto.getProyectoId());
			entity = businessDelegatorView.getProyecto(proyectoId);
			action_delete();
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_delete_master() {
		try {
			Long proyectoId = FacesUtils.checkLong(txtProyectoId);
			entity = businessDelegatorView.getProyecto(proyectoId);
			action_delete();
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public void action_delete() throws Exception {
		try {
			businessDelegatorView.deleteProyecto(entity);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYDELETED);
			action_clear();
			data = null;
		} catch (Exception e) {
			throw e;
		}
	}

	public String action_closeDialog() {
		setShowDialog(false);
		action_clear();

		return "";
	}

	public String actionDeleteDataTableEditable(ActionEvent evt) {
		try {
			selectedProyecto = (ProyectoDTO) (evt.getComponent().getAttributes().get("selectedProyecto"));

			Long proyectoId = new Long(selectedProyecto.getProyectoId());
			entity = businessDelegatorView.getProyecto(proyectoId);
			businessDelegatorView.deleteProyecto(entity);
			data.remove(selectedProyecto);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYDELETED);
			action_clear();
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public InputText getTxtAreaDeInfiltracion() {
		return txtAreaDeInfiltracion;
	}

	public void setTxtAreaDeInfiltracion(InputText txtAreaDeInfiltracion) {
		this.txtAreaDeInfiltracion = txtAreaDeInfiltracion;
	}

	public InputText getTxtCargaDbo5() {
		return txtCargaDbo5;
	}

	public void setTxtCargaDbo5(InputText txtCargaDbo5) {
		this.txtCargaDbo5 = txtCargaDbo5;
	}

	public InputText getTxtCargaDqo() {
		return txtCargaDqo;
	}

	public void setTxtCargaDqo(InputText txtCargaDqo) {
		this.txtCargaDqo = txtCargaDqo;
	}

	public InputText getTxtCargaSst() {
		return txtCargaSst;
	}

	public void setTxtCargaSst(InputText txtCargaSst) {
		this.txtCargaSst = txtCargaSst;
	}

	public InputText getTxtCaudalDeInfiltracion() {
		return txtCaudalDeInfiltracion;
	}

	public void setTxtCaudalDeInfiltracion(InputText txtCaudalDeInfiltracion) {
		this.txtCaudalDeInfiltracion = txtCaudalDeInfiltracion;
	}

	public InputText getTxtCaudalMaximo() {
		return txtCaudalMaximo;
	}

	public void setTxtCaudalMaximo(InputText txtCaudalMaximo) {
		this.txtCaudalMaximo = txtCaudalMaximo;
	}

	public InputText getTxtCaudalMedioDiario() {
		return txtCaudalMedioDiario;
	}

	public void setTxtCaudalMedioDiario(InputText txtCaudalMedioDiario) {
		this.txtCaudalMedioDiario = txtCaudalMedioDiario;
	}

	public InputText getTxtCaudalNoResidencial() {
		return txtCaudalNoResidencial;
	}

	public void setTxtCaudalNoResidencial(InputText txtCaudalNoResidencial) {
		this.txtCaudalNoResidencial = txtCaudalNoResidencial;
	}

	public InputText getTxtCaudalonDeAguaResidencialDomestica() {
		return txtCaudalonDeAguaResidencialDomestica;
	}

	public void setTxtCaudalonDeAguaResidencialDomestica(InputText txtCaudalonDeAguaResidencialDomestica) {
		this.txtCaudalonDeAguaResidencialDomestica = txtCaudalonDeAguaResidencialDomestica;
	}

	public InputText getTxtCodigo() {
		return txtCodigo;
	}

	public void setTxtCodigo(InputText txtCodigo) {
		this.txtCodigo = txtCodigo;
	}

	public InputText getTxtCoeficienteDeInfiltracion() {
		return txtCoeficienteDeInfiltracion;
	}

	public void setTxtCoeficienteDeInfiltracion(InputText txtCoeficienteDeInfiltracion) {
		this.txtCoeficienteDeInfiltracion = txtCoeficienteDeInfiltracion;
	}

	public InputText getTxtCoeficonDeRetorno() {
		return txtCoeficonDeRetorno;
	}

	public void setTxtCoeficonDeRetorno(InputText txtCoeficonDeRetorno) {
		this.txtCoeficonDeRetorno = txtCoeficonDeRetorno;
	}

	public InputText getTxtCompania() {
		return txtCompania;
	}

	public void setTxtCompania(InputText txtCompania) {
		this.txtCompania = txtCompania;
	}

	public InputText getTxtDbo() {
		return txtDbo;
	}

	public void setTxtDbo(InputText txtDbo) {
		this.txtDbo = txtDbo;
	}

	public InputText getTxtDotacionNeta() {
		return txtDotacionNeta;
	}

	public void setTxtDotacionNeta(InputText txtDotacionNeta) {
		this.txtDotacionNeta = txtDotacionNeta;
	}

	public InputText getTxtDqo() {
		return txtDqo;
	}

	public void setTxtDqo(InputText txtDqo) {
		this.txtDqo = txtDqo;
	}

	public InputText getTxtFactorMayoracionDiario() {
		return txtFactorMayoracionDiario;
	}

	public void setTxtFactorMayoracionDiario(InputText txtFactorMayoracionDiario) {
		this.txtFactorMayoracionDiario = txtFactorMayoracionDiario;
	}

	public InputText getTxtPoblacion() {
		return txtPoblacion;
	}

	public void setTxtPoblacion(InputText txtPoblacion) {
		this.txtPoblacion = txtPoblacion;
	}

	public InputText getTxtSst() {
		return txtSst;
	}

	public void setTxtSst(InputText txtSst) {
		this.txtSst = txtSst;
	}

	public InputText getTxtUsuarioCreacion() {
		return txtUsuarioCreacion;
	}

	public void setTxtUsuarioCreacion(InputText txtUsuarioCreacion) {
		this.txtUsuarioCreacion = txtUsuarioCreacion;
	}

	public InputText getTxtUsuarioModificacion() {
		return txtUsuarioModificacion;
	}

	public void setTxtUsuarioModificacion(InputText txtUsuarioModificacion) {
		this.txtUsuarioModificacion = txtUsuarioModificacion;
	}

	public SelectOneMenu getTxtCiudadId_Ciudad() {
		return txtCiudadId_Ciudad;
	}

	public void setTxtCiudadId_Ciudad(SelectOneMenu txtCiudadId_Ciudad) {
		this.txtCiudadId_Ciudad = txtCiudadId_Ciudad;
	}

	public Calendar getTxtFechaCreacion() {
		return txtFechaCreacion;
	}

	public void setTxtFechaCreacion(Calendar txtFechaCreacion) {
		this.txtFechaCreacion = txtFechaCreacion;
	}

	public Calendar getTxtFechaModificacion() {
		return txtFechaModificacion;
	}

	public void setTxtFechaModificacion(Calendar txtFechaModificacion) {
		this.txtFechaModificacion = txtFechaModificacion;
	}

	public InputText getTxtProyectoId() {
		return txtProyectoId;
	}

	public void setTxtProyectoId(InputText txtProyectoId) {
		this.txtProyectoId = txtProyectoId;
	}

	public List<ProyectoDTO> getData() {
		try {
			if (data == null) {
				Long compania = new Long(getCompaniaIdSession());
				Long usuarioId = new Long(getUsuarioIdSession());
				if (usuarioId == 1L) {
				data = businessDelegatorView.getDataProyecto();
				}else {
					data = businessDelegatorView.getDataProyectoByCompania(compania);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return data;
	}

	public void setData(List<ProyectoDTO> proyectoDTO) {
		this.data = proyectoDTO;
	}

	public ProyectoDTO getSelectedProyecto() {
		return selectedProyecto;
	}

	public void setSelectedProyecto(ProyectoDTO proyecto) {
		this.selectedProyecto = proyecto;
	}

	public CommandButton getBtnSave() {
		return btnSave;
	}

	public void setBtnSave(CommandButton btnSave) {
		this.btnSave = btnSave;
	}

	public CommandButton getBtnModify() {
		return btnModify;
	}

	public void setBtnModify(CommandButton btnModify) {
		this.btnModify = btnModify;
	}

	public CommandButton getBtnDelete() {
		return btnDelete;
	}

	public void setBtnDelete(CommandButton btnDelete) {
		this.btnDelete = btnDelete;
	}

	public CommandButton getBtnClear() {
		return btnClear;
	}

	public void setBtnClear(CommandButton btnClear) {
		this.btnClear = btnClear;
	}

	public TimeZone getTimeZone() {
		return java.util.TimeZone.getDefault();
	}

 

	public boolean isShowDialog() {
		return showDialog;
	}

	public void setShowDialog(boolean showDialog) {
		this.showDialog = showDialog;
	}

	public SelectItem[] getSelectCiudad() {
		try {
			if (txtEstadoId_Estado.getValue() != null) {
				Long idEstadoResidencia = FacesUtils.checkLong(txtEstadoId_Estado);
				// Criteria
				Object[] condicion = { "estado", true, "A", "=", "departamento.estadoId", true, idEstadoResidencia,
						"=" };
				List<Ciudad> lista = businessDelegatorView.findByCriteriaInCiudad(condicion, null, null);
				selectCiudad = new SelectItem[lista.size()];

				int i = 0;
				for (Ciudad c : lista) {

					selectCiudad[i] = new SelectItem(c.getCiudadId(), c.getNombre());

					i++;

				}

			}

		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
			e.printStackTrace();
		}

		return selectCiudad;
	}

	public void setSelectCiudad(SelectItem[] selectCiudad) {
		this.selectCiudad = selectCiudad;
	}

	public Proyecto getEntity() {
		return entity;
	}

	public void setEntity(Proyecto entity) {
		this.entity = entity;
	}

	public List<ProyectoAlternativaStaDTO> getDataProyectoAlternativaSta() {
		return dataProyectoAlternativaSta;
	}

	public void setDataProyectoAlternativaSta(List<ProyectoAlternativaStaDTO> dataProyectoAlternativaSta) {
		this.dataProyectoAlternativaSta = dataProyectoAlternativaSta;
	}

	public List<AlternativaBeneficiosDTO> getDataProyectoBeneficios() {
		return dataProyectoBeneficios;
	}

	public void setDataProyectoBeneficios(List<AlternativaBeneficiosDTO> dataProyectoBeneficios) {
		this.dataProyectoBeneficios = dataProyectoBeneficios;
	}

	public List<AlternativaCostosDTO> getDataProyectoCostos() {
		return dataProyectoCostos;
	}

	public void setDataProyectoCostos(List<AlternativaCostosDTO> dataProyectoCostos) {
		this.dataProyectoCostos = dataProyectoCostos;
	}

	public List<ProyectoCriteriosSeleccionDTO> getDataProyectoCriteriosSeleccion() {
		return dataProyectoCriteriosSeleccion;
	}

	public void setDataProyectoCriteriosSeleccion(List<ProyectoCriteriosSeleccionDTO> dataProyectoCriteriosSeleccion) {
		this.dataProyectoCriteriosSeleccion = dataProyectoCriteriosSeleccion;
	}

	public ProyectoAlternativaStaDTO getSelectProyectoAlternativaSta() {
		return selectProyectoAlternativaSta;
	}

	public void setSelectProyectoAlternativaSta(ProyectoAlternativaStaDTO selectProyectoAlternativaSta) {
		this.selectProyectoAlternativaSta = selectProyectoAlternativaSta;
	}

	public AlternativaBeneficiosDTO getSelectProyectoBeneficios() {
		return selectProyectoBeneficios;
	}

	public void setSelectProyectoBeneficios(AlternativaBeneficiosDTO selectProyectoBeneficios) {
		this.selectProyectoBeneficios = selectProyectoBeneficios;
	}

	public AlternativaCostosDTO getSelectProyectoCostos() {
		return selectProyectoCostos;
	}

	public void setSelectProyectoCostos(AlternativaCostosDTO selectProyectoCostos) {
		this.selectProyectoCostos = selectProyectoCostos;
	}

	public ProyectoCriteriosSeleccionDTO getSelectProyectoCriteriosSeleccion() {
		return selectProyectoCriteriosSeleccion;
	}

	public void setSelectProyectoCriteriosSeleccion(ProyectoCriteriosSeleccionDTO selectProyectoCriteriosSeleccion) {
		this.selectProyectoCriteriosSeleccion = selectProyectoCriteriosSeleccion;
	}

	public List<Ciudad> getCiudad() {
		return ciudad;
	}

	public void setCiudad(List<Ciudad> ciudad) {
		this.ciudad = ciudad;
	}

	public void setTxtDescripcion(InputTextarea txtDescripcion) {
		this.txtDescripcion = txtDescripcion;
	}

	public void setTxtEstado(SelectOneRadio txtEstado) {
		this.txtEstado = txtEstado;
	}

	public void setTxtInfoAdicional(InputTextarea txtInfoAdicional) {
		this.txtInfoAdicional = txtInfoAdicional;
	}

	public void setTxtInfoAdicional2(InputTextarea txtInfoAdicional2) {
		this.txtInfoAdicional2 = txtInfoAdicional2;
	}

	public void setTxtNombre(InputTextarea txtNombre) {
		this.txtNombre = txtNombre;
	}

	public InputTextarea getTxtDescripcion() {
		return txtDescripcion;
	}

	public SelectOneRadio getTxtEstado() {
		return txtEstado;
	}

	public InputTextarea getTxtInfoAdicional() {
		return txtInfoAdicional;
	}

	public InputTextarea getTxtInfoAdicional2() {
		return txtInfoAdicional2;
	}

	public InputTextarea getTxtNombre() {
		return txtNombre;
	}

	public String getLoginSession() throws Exception {

		FacesContext fc = FacesContext.getCurrentInstance();
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		String login = null;
		String passWord = null;

		if (auth != null) {

			login = auth.getName();

		} else {

			throw new Exception("No user logged in ");

		}

		return login;
	}

	public String getCompaniaIdSession() throws Exception {

		String compania = null;

		Object[] condicion = { "login", true, getLoginSession(), "=" };
		List<Usuarios> u = businessDelegatorView.findByCriteriaInUsuarios(condicion, null, null);

		if (u != null) {
			for (Usuarios usuarios : u) {
				compania = usuarios.getCompania().getCompaniaId().toString();
			}
		}

		return compania;
	}

	public String getUsuarioIdSession() throws Exception {

		String usuarioId = null;

		Object[] condicion = { "login", true, getLoginSession(), "=" };
		List<Usuarios> u = businessDelegatorView.findByCriteriaInUsuarios(condicion, null, null);

		if (u != null) {
			for (Usuarios usuarios : u) {
				usuarioId = usuarios.getUsuarioId().toString();
			}
		}

		return usuarioId;
	}

	public String actionDeleteProyectoAlternativaSta(ActionEvent evt) {
		try {
			selectProyectoAlternativaSta = (ProyectoAlternativaStaDTO) (evt.getComponent().getAttributes()
					.get("selectProyectoAlternativaSta"));

			if (selectProyectoAlternativaSta.getProyectoAlternativaStaId() == null) {
				dataProyectoAlternativaSta.remove(selectProyectoAlternativaSta);
			} else {
				Long id = new Long(selectProyectoAlternativaSta.getProyectoAlternativaStaId());
				ProyectoAlternativaSta entity = businessDelegatorView.getProyectoAlternativaSta(id);
				businessDelegatorView.deleteProyectoAlternativaSta(entity);
				dataProyectoAlternativaSta.remove(selectProyectoAlternativaSta);
			}

		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String actionDeleteProyectoCriteriosSeleccion(ActionEvent evt) {
		try {
			selectProyectoCriteriosSeleccion = (ProyectoCriteriosSeleccionDTO) (evt.getComponent().getAttributes()
					.get("selectProyectoCriteriosSeleccion"));

			if (selectProyectoCriteriosSeleccion.getProyectoCriteriosId() == null) {
				dataProyectoCriteriosSeleccion.remove(selectProyectoCriteriosSeleccion);
			} else {
				Long id = new Long(selectProyectoCriteriosSeleccion.getProyectoCriteriosId());
				ProyectoCriteriosSeleccion entity = businessDelegatorView.getProyectoCriteriosSeleccion(id);
				businessDelegatorView.deleteProyectoCriteriosSeleccion(entity);
				dataProyectoCriteriosSeleccion.remove(selectProyectoCriteriosSeleccion);
			}

		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	/**** agregar criteriosSeleccion **/
	public List<ProyectoCriteriosSeleccionDTO> getCriteriosSeleccion() {

		if (dataProyectoCriteriosSeleccion == null || dataProyectoCriteriosSeleccion.size() == 0) {
			return null;
		} else {
			return dataProyectoCriteriosSeleccion;
		}

	}

	public void action_agregarCriteriosSeleccion() throws Exception {

		if (txtCriterioSeleccion.getValue() != null) {
			Long CriteriosSeleccionId = FacesUtils.checkLong(txtCriterioSeleccion);
			CriterioSeleccion criteriosSeleccion = businessDelegatorView.getCriterioSeleccion(CriteriosSeleccionId);
			String nombreCriterio = criteriosSeleccion.getNombre();
			Date fechaCreacion = new Date();

			Long usuarioId = new Long(getUsuarioIdSession());

			if (dataProyectoCriteriosSeleccion == null) {
				dataProyectoCriteriosSeleccion = new ArrayList<ProyectoCriteriosSeleccionDTO>();

			}

			boolean existeProducto = false;
			if (dataProyectoCriteriosSeleccion.size() > 0) {

				for (ProyectoCriteriosSeleccionDTO d : dataProyectoCriteriosSeleccion) {

					if (d.getCriterioSeleccionId_CriterioSeleccion()
							.longValue() == criteriosSeleccion.getCriterioSeleccionId().longValue()) {

						existeProducto = true;

						FacesContext.getCurrentInstance().addMessage(null,
								new FacesMessage(FacesMessage.SEVERITY_WARN,
										"El Criterio seleccionado "
												+ nombreCriterio
												+ " ya fue agregado a la lista, por favor seleccione otro. ",
										"Upps!"));
						break;
					}
				}

			}

			if (existeProducto == false) {

				ProyectoCriteriosSeleccionDTO ProyectoCriteriosSeleccionDTO2 = new ProyectoCriteriosSeleccionDTO();
				ProyectoCriteriosSeleccionDTO2.setFechaCreacion(fechaCreacion);
				ProyectoCriteriosSeleccionDTO2.setUsuarioCreacion(usuarioId);
				ProyectoCriteriosSeleccionDTO2.setNombreCriterio(nombreCriterio);
				ProyectoCriteriosSeleccionDTO2.setFechaModificacion(fechaCreacion);
				ProyectoCriteriosSeleccionDTO2.setCriterioSeleccionId_CriterioSeleccion(CriteriosSeleccionId);

				dataProyectoCriteriosSeleccion.add(ProyectoCriteriosSeleccionDTO2);
			}
			usuarioId = null;
			fechaCreacion = null;
			nombreCriterio = null;
			txtCriterioSeleccion.setValue(null);
		} else {
			FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN,
					"Verifique que el campo criterio de selección tenga datos  ", "Upps!"));

		}

	}

	/**** agregar AlternativasSta **/
	public List<ProyectoAlternativaStaDTO> getAlternativasSta() {

		if (dataProyectoAlternativaSta == null || dataProyectoAlternativaSta.size() == 0) {
			return null;
		} else {
			return dataProyectoAlternativaSta;
		}

	}

	public void action_agregarAlternativaSta() throws Exception {

		if (txtAlternativaSta.getValue() != null) {
			Long alternativaStaId = FacesUtils.checkLong(txtAlternativaSta);
			AlternativaSta alternativaSta = businessDelegatorView.getAlternativaSta(alternativaStaId);
			String nombreAlternativaSta = alternativaSta.getNombre();
			Date fechaCreacion = new Date();

			Long usuarioId = new Long(getUsuarioIdSession());

			if (dataProyectoAlternativaSta == null) {
				dataProyectoAlternativaSta = new ArrayList<ProyectoAlternativaStaDTO>();

			}

			boolean existeProducto = false;
			if (dataProyectoAlternativaSta.size() > 0) {

				for (ProyectoAlternativaStaDTO d : dataProyectoAlternativaSta) {

					if (d.getAlternativaStaId_AlternativaSta().longValue() == alternativaSta
							.getAlternativaStaId().longValue()) {

						existeProducto = true;

						FacesContext.getCurrentInstance().addMessage(null,
								new FacesMessage(FacesMessage.SEVERITY_WARN,
										"La alternativa seleccionada "
												+ nombreAlternativaSta
												+ " ya fue agregado a la lista, por favor seleccione otro. ",
										"Upps!"));
						break;
					}

				}

			}

			if (existeProducto == false) {
				ProyectoAlternativaStaDTO ProyectoAlternativaStaDTO2 = new ProyectoAlternativaStaDTO();
				ProyectoAlternativaStaDTO2.setFechaCreacion(fechaCreacion);
				ProyectoAlternativaStaDTO2.setUsuarioCreacion(usuarioId);
				ProyectoAlternativaStaDTO2.setNombreAlternativaSta(nombreAlternativaSta);
				ProyectoAlternativaStaDTO2.setFechaModificacion(fechaCreacion);
				ProyectoAlternativaStaDTO2.setAlternativaStaId_AlternativaSta(alternativaStaId);

				if (dataProyectoAlternativaSta.size() < 10) {
					dataProyectoAlternativaSta.add(ProyectoAlternativaStaDTO2);
				} else {
					FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN,
							"No se pueden agregar más de 10 alternativas de selección ", "Upps!"));
				}

			}
			usuarioId = null;
			fechaCreacion = null;
			nombreAlternativaSta = null;
			txtAlternativaSta.setValue(null);
		} else {
			FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN, "Upps!",
					"Verifique que el campo criterio de selección tenga datos  "));

		}

	}

	public SelectOneMenu getTxtBeneficios() {
		return txtBeneficios;
	}

	public void setTxtBeneficios(SelectOneMenu txtBeneficios) {
		this.txtBeneficios = txtBeneficios;
	}

	public SelectOneMenu getTxtCostos() {
		return txtCostos;
	}

	public void setTxtCostos(SelectOneMenu txtCostos) {
		this.txtCostos = txtCostos;
	}

	public SelectOneMenu getTxtAlternativaSta() {
		return txtAlternativaSta;
	}

	public void setTxtAlternativaSta(SelectOneMenu txtAlternativaSta) {
		this.txtAlternativaSta = txtAlternativaSta;
	}

	public SelectOneMenu getTxtCriterioSeleccion() {
		return txtCriterioSeleccion;
	}

	public void setTxtCriterioSeleccion(SelectOneMenu txtCriterioSeleccion) {
		this.txtCriterioSeleccion = txtCriterioSeleccion;
	}

	public CommandButton getAgregarBeneficios() {
		return agregarBeneficios;
	}

	public void setAgregarBeneficios(CommandButton agregarBeneficios) {
		this.agregarBeneficios = agregarBeneficios;
	}

	public CommandButton getAgregarCriterios() {
		return agregarCriterios;
	}

	public void setAgregarCriterios(CommandButton agregarCriterios) {
		this.agregarCriterios = agregarCriterios;
	}

	public CommandButton getAgregarCostos() {
		return agregarCostos;
	}

	public void setAgregarCostos(CommandButton agregarCostos) {
		this.agregarCostos = agregarCostos;
	}

	public CommandButton getAgregarAlternativaSta() {
		return agregarAlternativaSta;
	}

	public void setAgregarAlternativaSta(CommandButton agregarAlternativaSta) {
		this.agregarAlternativaSta = agregarAlternativaSta;
	}

	public SelectItem[] getSelectItemAlternativaSta() {

		if (alternativaSta == null || alternativaSta.size() == 0) {
			try {
				Object[] condicion = { "estado", true, "A", "=" };
				List<AlternativaSta> lista = businessDelegatorView.findByCriteriaInAlternativaSta(condicion, null,
						null);
				selectItemAlternativaSta = new SelectItem[lista.size()];

				int i = 0;
				for (AlternativaSta c : lista) {
					selectItemAlternativaSta[i] = new SelectItem(c.getAlternativaStaId(), c.getNombre());
					i++;

				}

			} catch (Exception e) {
				FacesUtils.addErrorMessage(e.getMessage());
				e.printStackTrace();
			}
		}
		return selectItemAlternativaSta;
	}

	public void setSelectItemAlternativaSta(SelectItem[] selectItemAlternativaSta) {
		this.selectItemAlternativaSta = selectItemAlternativaSta;
	}

	public SelectItem[] getSelectItemCostos() {

		if (costos == null || costos.size() == 0) {
			try {
				Object[] condicion = { "estado", true, "A", "=" };
				List<ListaCostos> lista = businessDelegatorView.findByCriteriaInListaCostos(condicion, null, null);
				selectItemCostos = new SelectItem[lista.size()];

				int i = 0;
				for (ListaCostos c : lista) {
					selectItemCostos[i] = new SelectItem(c.getListaCostosId(), c.getNombre());
					i++;

				}

			} catch (Exception e) {
				FacesUtils.addErrorMessage(e.getMessage());
				e.printStackTrace();
			}
		}
		return selectItemCostos;
	}

	public void setSelectItemCostos(SelectItem[] selectItemCostos) {
		this.selectItemCostos = selectItemCostos;
	}

	public SelectItem[] getSelectItemBeneficios() {

		if (beneficios == null || beneficios.size() == 0) {
			try {
				Object[] condicion = { "estado", true, "A", "=" };
				List<ListaBeneficios> lista = businessDelegatorView.findByCriteriaInListaBeneficios(condicion, null,
						null);
				selectItemBeneficios = new SelectItem[lista.size()];

				int i = 0;
				for (ListaBeneficios c : lista) {
					selectItemBeneficios[i] = new SelectItem(c.getListaBeneficiosId(), c.getNombre());
					i++;

				}

			} catch (Exception e) {
				FacesUtils.addErrorMessage(e.getMessage());
				e.printStackTrace();
			}
		}
		return selectItemBeneficios;
	}

	public void setSelectItemBeneficios(SelectItem[] selectItemBeneficios) {
		this.selectItemBeneficios = selectItemBeneficios;
	}

	public SelectItem[] getSelectItemCriterioSeleccion() {

		if (criterioSeleccion == null || criterioSeleccion.size() == 0) {
			try {
				Object[] condicion = { "estado", true, "A", "=" };
				List<CriterioSeleccion> lista = businessDelegatorView.findByCriteriaInCriterioSeleccion(condicion, null,
						null);
				selectItemCriterioSeleccion = new SelectItem[lista.size()];

				int i = 0;
				for (CriterioSeleccion c : lista) {
					selectItemCriterioSeleccion[i] = new SelectItem(c.getCriterioSeleccionId(), c.getNombre());
					i++;

				}

			} catch (Exception e) {
				FacesUtils.addErrorMessage(e.getMessage());
				e.printStackTrace();
			}
		}
		return selectItemCriterioSeleccion;
	}

	public void setSelectItemCriterioSeleccion(SelectItem[] selectItemCriterioSeleccion) {
		this.selectItemCriterioSeleccion = selectItemCriterioSeleccion;
	}
	
	public SelectItem[] getSelectItemSubCriterioSeleccion() {
		if(txtCriterioSeleccion.getValue()!=null) {
			Long criterioSeleccion =FacesUtils.checkLong(txtCriterioSeleccion);
			if (subCriterioSeleccion == null || subCriterioSeleccion.size() == 0) {
				try {
					
					
					Object[] condicion = { "estado", true, "A", "=", "criterioSeleccion.criterioSeleccionId", true, criterioSeleccion,"="   };
					List<SubCriterioSeleccion> lista = businessDelegatorView.findByCriteriaInSubCriterioSeleccion(condicion, null,
							null);
					selectItemSubCriterioSeleccion = new SelectItem[lista.size()];
	
					int i = 0;
					for (SubCriterioSeleccion c : lista) {
						selectItemSubCriterioSeleccion[i] = new SelectItem(c.getSubCriterioSeleccionId(), c.getNombre());
						i++;
	
					}
	
				} catch (Exception e) {
					FacesUtils.addErrorMessage(e.getMessage());
					e.printStackTrace();
				}
			}
		}
		return selectItemSubCriterioSeleccion;
	}

	public void setSelectItemSubCriterioSeleccion(SelectItem[] selectItemSubCriterioSeleccion) {
		this.selectItemSubCriterioSeleccion = selectItemSubCriterioSeleccion;
	}


	public InputText getTxtAnioBase() {
		return txtAnioBase;
	}

	public void setTxtAnioBase(InputText txtAnioBase) {
		this.txtAnioBase = txtAnioBase;
	}

	public InputText getTxtAnioProyeccion() {
		return txtAnioProyeccion;
	}

	public void setTxtAnioProyeccion(InputText txtAnioProyeccion) {
		this.txtAnioProyeccion = txtAnioProyeccion;
	}

	public InputText getTxtAreaDeInfiltracionProy() {
		return txtAreaDeInfiltracionProy;
	}

	public void setTxtAreaDeInfiltracionProy(InputText txtAreaDeInfiltracionProy) {
		this.txtAreaDeInfiltracionProy = txtAreaDeInfiltracionProy;
	}

	public InputText getTxtCargaDbo5Proy() {
		return txtCargaDbo5Proy;
	}

	public void setTxtCargaDbo5Proy(InputText txtCargaDbo5Proy) {
		this.txtCargaDbo5Proy = txtCargaDbo5Proy;
	}

	public InputText getTxtCargaDqoProy() {
		return txtCargaDqoProy;
	}

	public void setTxtCargaDqoProy(InputText txtCargaDqoProy) {
		this.txtCargaDqoProy = txtCargaDqoProy;
	}

	public InputText getTxtCargaSstProy() {
		return txtCargaSstProy;
	}

	public void setTxtCargaSstProy(InputText txtCargaSstProy) {
		this.txtCargaSstProy = txtCargaSstProy;
	}

	public InputText getTxtCaudalDeInfiltracionProy() {
		return txtCaudalDeInfiltracionProy;
	}

	public void setTxtCaudalDeInfiltracionProy(InputText txtCaudalDeInfiltracionProy) {
		this.txtCaudalDeInfiltracionProy = txtCaudalDeInfiltracionProy;
	}

	public InputText getTxtCaudalMaximoProy() {
		return txtCaudalMaximoProy;
	}

	public void setTxtCaudalMaximoProy(InputText txtCaudalMaximoProy) {
		this.txtCaudalMaximoProy = txtCaudalMaximoProy;
	}

	public InputText getTxtCaudalMedioDiarioProy() {
		return txtCaudalMedioDiarioProy;
	}

	public void setTxtCaudalMedioDiarioProy(InputText txtCaudalMedioDiarioProy) {
		this.txtCaudalMedioDiarioProy = txtCaudalMedioDiarioProy;
	}

	public InputText getTxtCaudalNoResidencialProy() {
		return txtCaudalNoResidencialProy;
	}

	public void setTxtCaudalNoResidencialProy(InputText txtCaudalNoResidencialProy) {
		this.txtCaudalNoResidencialProy = txtCaudalNoResidencialProy;
	}

	public InputText getTxtCaudalonDeAguaResidencialDomesticaProy() {
		return txtCaudalonDeAguaResidencialDomesticaProy;
	}

	public void setTxtCaudalonDeAguaResidencialDomesticaProy(InputText txtCaudalonDeAguaResidencialDomesticaProy) {
		this.txtCaudalonDeAguaResidencialDomesticaProy = txtCaudalonDeAguaResidencialDomesticaProy;
	}

	public InputText getTxtCoeficienteDeInfiltracionProy() {
		return txtCoeficienteDeInfiltracionProy;
	}

	public void setTxtCoeficienteDeInfiltracionProy(InputText txtCoeficienteDeInfiltracionProy) {
		this.txtCoeficienteDeInfiltracionProy = txtCoeficienteDeInfiltracionProy;
	}

	public InputText getTxtCoeficonDeRetornoProy() {
		return txtCoeficonDeRetornoProy;
	}

	public void setTxtCoeficonDeRetornoProy(InputText txtCoeficonDeRetornoProy) {
		this.txtCoeficonDeRetornoProy = txtCoeficonDeRetornoProy;
	}

	public InputText getTxtDboProy() {
		return txtDboProy;
	}

	public void setTxtDboProy(InputText txtDboProy) {
		this.txtDboProy = txtDboProy;
	}

	public InputText getTxtDotacionNetaProy() {
		return txtDotacionNetaProy;
	}

	public void setTxtDotacionNetaProy(InputText txtDotacionNetaProy) {
		this.txtDotacionNetaProy = txtDotacionNetaProy;
	}

	public InputText getTxtDqoProy() {
		return txtDqoProy;
	}

	public void setTxtDqoProy(InputText txtDqoProy) {
		this.txtDqoProy = txtDqoProy;
	}

	public InputText getTxtFactorMayoracionDiarioProy() {
		return txtFactorMayoracionDiarioProy;
	}

	public void setTxtFactorMayoracionDiarioProy(InputText txtFactorMayoracionDiarioProy) {
		this.txtFactorMayoracionDiarioProy = txtFactorMayoracionDiarioProy;
	}

	public InputText getTxtPoblacionProy() {
		return txtPoblacionProy;
	}

	public void setTxtPoblacionProy(InputText txtPoblacionProy) {
		this.txtPoblacionProy = txtPoblacionProy;
	}

	public InputText getTxtSstProy() {
		return txtSstProy;
	}

	public void setTxtSstProy(InputText txtSstProy) {
		this.txtSstProy = txtSstProy;
	}

	public List<CriterioSeleccion> getCriterioSeleccion() {
		return criterioSeleccion;
	}

	public void setCriterioSeleccion(List<CriterioSeleccion> criterioSeleccion) {
		this.criterioSeleccion = criterioSeleccion;
	}

	public SelectOneMenu getTxtEstadoId_Estado() {
		return txtEstadoId_Estado;
	}

	public void setTxtEstadoId_Estado(SelectOneMenu txtEstadoId_Estado) {
		this.txtEstadoId_Estado = txtEstadoId_Estado;
	}

	public SelectItem[] getSelectEstado() {
		try {

			// Criteria
			Object[] condicion = { "estado", true, "A", "=" };
			List<Estado> lista = businessDelegatorView.findByCriteriaInEstado(condicion, null, null);
			selectEstado = new SelectItem[lista.size()];

			int i = 0;
			for (Estado c : lista) {
				selectEstado[i] = new SelectItem(c.getEstadoId(), c.getNombre());
				i++;

			}

		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
			e.printStackTrace();
		}

		return selectEstado;
	}

	public void setSelectEstado(SelectItem[] selectEstado) {
		this.selectEstado = selectEstado;
	}

	@SuppressWarnings("serial")
	static public class ColumnModel implements Serializable {

		private String header;
		private String property;

		public ColumnModel(String header, String property) {
			this.header = header;
			this.property = property;
		}

		public String getHeader() {
			return header;
		}

		public String getProperty() {
			return property;
		}
	}

	public void cargarAnalisisJerarquicoSubCriterio(ActionEvent evt) {

		selectedProyecto = (ProyectoDTO) (evt.getComponent().getAttributes().get("selectedProyecto"));
		columnTemplate = "";
		variableMatriz = "";

		try {

			Long proyectoid = FacesUtils.checkLong(txtProyectoId);
			Long criterioSeleccionid = FacesUtils.checkLong(txtCriterioSeleccion);
			if (proyectoid != null) {

				filteredData = businessDelegatorView.analisisJerarquicoSubCriterio(proyectoid);
				FacesContext context = FacesContext.getCurrentInstance();
				context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO,
						"Proceso exitoso, diríjase a la pestaña Análisis jerárquico de alternativas y presione Clic en el botón **Refrescar tabla**",
						" "));

				crearNuevosRegistros(proyectoid,criterioSeleccionid);

				cargarColumnas();

			} else {

				data = null;
				columnsVar = null;
				columnsMtz = null;
				columnTemplate = "";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void crearNuevosRegistros(Long proyectoId, Long criterioSeleccionid) throws Exception {

		Object[] condicion = { "proyecto.proyectoId", true, proyectoId, "=" };
		List<DatAnalisisJerarquicoSubcriterio> lista = businessDelegatorView
				.findByCriteriaInDatAnalisisJerarquicoSubcriterio(condicion, null, null);

		if (lista == null || lista.isEmpty() == true) {

			if (filteredData != null && filteredData.isEmpty() != true) {

				for (AnalisisJerarquicoDTO data : filteredData) {

					DatAnalisisJerarquicoSubcriterio entity = new DatAnalisisJerarquicoSubcriterio();

					entity.setProyecto(businessDelegatorView.getProyecto(data.getProyecto_id().longValue()));
					if(data.getAlternativa_sta_id().longValue()!=0) {
					entity.setAlternativaSta(
							businessDelegatorView.getAlternativaSta(data.getAlternativa_sta_id().longValue()));
					}
					entity.setCriterioSeleccion(
							businessDelegatorView.getCriterioSeleccion(data.getCriterio_seleccion_id().longValue()));
					
					  entity.setSubCriterioSeleccion(businessDelegatorView
					 .getSubCriterioSeleccion(data.getSub_criterio_seleccion_id().longValue()));
					 
					entity.setCompania(Long.parseLong(getCompaniaIdSession()));
					entity.setFechaCreacion(new Date());
					entity.setEstado("A");
					entity.setUsuarioDigitacion(Long.parseLong(getUsuarioIdSession()));
					entity.setVariable1(data.getAlt1().doubleValue());
					entity.setVariable2(data.getAlt2().doubleValue());
					entity.setVariable3(data.getAlt3().doubleValue());
					entity.setVariable4(data.getAlt4().doubleValue());
					entity.setVariable5(data.getAlt5().doubleValue());
					entity.setVariable6(data.getAlt6().doubleValue());
					entity.setVariable7(data.getAlt7().doubleValue());
					entity.setVariable8(data.getAlt8().doubleValue());
					entity.setVariable9(data.getAlt9().doubleValue());
					entity.setVariable10(data.getAlt10().doubleValue());
					entity.setVariable11(data.getAlt11().doubleValue());
					entity.setVariable12(data.getAlt12().doubleValue());
					entity.setVariable13(data.getAlt13().doubleValue());
					entity.setVariable14(data.getAlt14().doubleValue());
					entity.setVariable15(data.getAlt15().doubleValue());
					entity.setVariable16(data.getAlt16().doubleValue());
					entity.setVariable17(data.getAlt17().doubleValue());
					entity.setVariable18(data.getAlt18().doubleValue());
					entity.setVariable19(data.getAlt19().doubleValue());
					entity.setVariable20(data.getAlt20().doubleValue());
					entity.setMatrizNormalizada1(data.getMtz1().doubleValue());
					entity.setMatrizNormalizada2(data.getMtz2().doubleValue());
					entity.setMatrizNormalizada3(data.getMtz3().doubleValue());
					entity.setMatrizNormalizada4(data.getMtz4().doubleValue());
					entity.setMatrizNormalizada5(data.getMtz5().doubleValue());
					entity.setMatrizNormalizada6(data.getMtz6().doubleValue());
					entity.setMatrizNormalizada7(data.getMtz7().doubleValue());
					entity.setMatrizNormalizada8(data.getMtz8().doubleValue());
					entity.setMatrizNormalizada9(data.getMtz9().doubleValue());
					entity.setMatrizNormalizada10(data.getMtz10().doubleValue());
					entity.setMatrizNormalizada11(data.getMtz11().doubleValue());
					entity.setMatrizNormalizada12(data.getMtz12().doubleValue());
					entity.setMatrizNormalizada13(data.getMtz13().doubleValue());
					entity.setMatrizNormalizada14(data.getMtz14().doubleValue());
					entity.setMatrizNormalizada15(data.getMtz15().doubleValue());
					entity.setMatrizNormalizada16(data.getMtz16().doubleValue());
					entity.setMatrizNormalizada17(data.getMtz17().doubleValue());
					entity.setMatrizNormalizada18(data.getMtz18().doubleValue());
					entity.setMatrizNormalizada19(data.getMtz19().doubleValue());
					entity.setMatrizNormalizada20(data.getMtz20().doubleValue());
					entity.setVectorPromedio(0.0);
					entity.setRelacionConsistencia(0.0);

					entity.setSecuencia(data.getSecuencia().longValue());
					entity.setTipoValor(data.getTipoValor());
					businessDelegatorView.saveDatAnalisisJerarquicoSubcriterio(entity);
					btnConsultar.setDisabled(true);
					txtCriterioSeleccion.setDisabled(false);
				}
			}
		}

		

	}
	
	public void consultarAnalisisPorCriterio() throws Exception {
		numeroRegistrosPagina = 0L;
		Long proyectoid = FacesUtils.checkLong(txtProyectoId);
		Long criterioSeleccionid = FacesUtils.checkLong(txtCriterioSeleccion);
			
		Object[] condicion3 = { "proyecto.proyectoId", true, proyectoid, "="};
		List<ProyectoAlternativaSta> listaPA = businessDelegatorView
				.findByCriteriaInProyectoAlternativaSta(condicion3, null, null);
		if(listaPA!=null && listaPA.size()>0) {
			int numAlternativa= listaPA.size();
			numeroRegistrosPagina =numAlternativa+1L;
		}
		
		dataDetalle= null;
		
		dataDetalle = businessDelegatorView.getDataDatAnalisisJerarquicoSubcriterioByProyecto(proyectoid, criterioSeleccionid);
		
		
	}
	/*
	public void consultarAnalisisPorSubCriterio() throws Exception {
		Long proyectoid = FacesUtils.checkLong(txtProyectoId);
		Long criterioSeleccionid = FacesUtils.checkLong(txtCriterioSeleccion);
		Long subCriterioSeleccionid = FacesUtils.checkLong(txtSubCriterioSeleccion);
		
		dataDetalle= null;
		
		dataDetalle = businessDelegatorView.getDataDatAnalisisJerarquicoSubcriterioByProyecto(proyectoid, criterioSeleccionid, subCriterioSeleccionid);
		
		
	}
*/

	
	public void consultarAnalisisPorProyecto() throws Exception {
		Long proyectoid = FacesUtils.checkLong(txtProyectoId2);
	//	Long criterioSeleccionid = FacesUtils.checkLong(txtCriterioSeleccion);
		
		dataDetalleCriterio= null;
		
		dataDetalleCriterio = businessDelegatorView.getDataDatAnalisisJerarquicoEvalCriterioByProyecto(proyectoid);
		
		
	}

	 public void cellEdit(CellEditEvent event) throws Exception {
		selectedDetalle = (DatAnalisisJerarquicoSubcriterioDTO) (event.getComponent().getAttributes()
				.get("selectedDetalle"));

		Long proyectoId = FacesUtils.checkLong(txtProyectoId);
		Long criterioSeleccionid = FacesUtils.checkLong(txtCriterioSeleccion);
		Long datAnalisisJerarquicoSubcriterioId = selectedDetalle.getDatAnalisisJerarquicoSubcriterioId();
		Long subCriterioSeleccionId = selectedDetalle.getSubCriterioSeleccionId_SubCriterioSeleccion().longValue();
		
		Double suma = 0.0;
		Double matriz = 0.0;

		if (selectedDetalle != null) {

			String columnaCell = event.getColumn().getHeaderText();
			Object oldValue = event.getOldValue();
			Object newValue = event.getNewValue();

			DatAnalisisJerarquicoSubcriterio detalleAnalisis = businessDelegatorView
					.getDatAnalisisJerarquicoSubcriterio(datAnalisisJerarquicoSubcriterioId);
			
			detalleAnalisis.setVariable1(selectedDetalle.getAlternativa1());
			detalleAnalisis.setVariable1(selectedDetalle.getAlternativa1().doubleValue());
			detalleAnalisis.setVariable2(selectedDetalle.getAlternativa2().doubleValue());
			detalleAnalisis.setVariable3(selectedDetalle.getAlternativa3().doubleValue());
			detalleAnalisis.setVariable4(selectedDetalle.getAlternativa4().doubleValue());
			detalleAnalisis.setVariable5(selectedDetalle.getAlternativa5().doubleValue());
			detalleAnalisis.setVariable6(selectedDetalle.getAlternativa6().doubleValue());
			detalleAnalisis.setVariable7(selectedDetalle.getAlternativa7().doubleValue());
			detalleAnalisis.setVariable8(selectedDetalle.getAlternativa8().doubleValue());
			detalleAnalisis.setVariable9(selectedDetalle.getAlternativa9().doubleValue());
			detalleAnalisis.setVariable10(selectedDetalle.getAlternativa10().doubleValue());
			detalleAnalisis.setVariable11(selectedDetalle.getAlternativa11().doubleValue());
			detalleAnalisis.setVariable12(selectedDetalle.getAlternativa12().doubleValue());
			detalleAnalisis.setVariable13(selectedDetalle.getAlternativa13().doubleValue());
			detalleAnalisis.setVariable14(selectedDetalle.getAlternativa14().doubleValue());
			detalleAnalisis.setVariable15(selectedDetalle.getAlternativa15().doubleValue());
			detalleAnalisis.setVariable16(selectedDetalle.getAlternativa16().doubleValue());
			detalleAnalisis.setVariable17(selectedDetalle.getAlternativa17().doubleValue());
			detalleAnalisis.setVariable18(selectedDetalle.getAlternativa18().doubleValue());
			detalleAnalisis.setVariable19(selectedDetalle.getAlternativa19().doubleValue());
			detalleAnalisis.setVariable20(selectedDetalle.getAlternativa20().doubleValue());
			
			// detalleAnalisis.setVectorPromedio(0.0);
			// detalleAnalisis.setRelacionConsistencia(0.0);

			businessDelegatorView.updateDatAnalisisJerarquicoSubcriterio(detalleAnalisis);
			
			Double variableAcum1	=	0.0;
			Double variableAcum2	=	0.0;
			Double variableAcum3	=	0.0;
			Double variableAcum4	=	0.0;
			Double variableAcum5	=	0.0;
			Double variableAcum6	=	0.0;
			Double variableAcum7	=	0.0;
			Double variableAcum8	=	0.0;
			Double variableAcum9	=	0.0;
			Double variableAcum10	=	0.0;
			Double variableAcum11	=	0.0;
			Double variableAcum12	=	0.0;
			Double variableAcum13	=	0.0;
			Double variableAcum14	=	0.0;
			Double variableAcum15	=	0.0;
			Double variableAcum16	=	0.0;
			Double variableAcum17	=	0.0;
			Double variableAcum18	=	0.0;
			Double variableAcum19	=	0.0;
			Double variableAcum20	=	0.0;

			Double variableAcumMtz1	=	0.0;
			Double variableAcumMtz2	=	0.0;
			Double variableAcumMtz3	=	0.0;
			Double variableAcumMtz4	=	0.0;
			Double variableAcumMtz5	=	0.0;
			Double variableAcumMtz6	=	0.0;
			Double variableAcumMtz7	=	0.0;
			Double variableAcumMtz8	=	0.0;
			Double variableAcumMtz9	=	0.0;
			Double variableAcumMtz10	=	0.0;
			Double variableAcumMtz11	=	0.0;
			Double variableAcumMtz12	=	0.0;
			Double variableAcumMtz13	=	0.0;
			Double variableAcumMtz14	=	0.0;
			Double variableAcumMtz15	=	0.0;
			Double variableAcumMtz16	=	0.0;
			Double variableAcumMtz17	=	0.0;
			Double variableAcumMtz18	=	0.0;
			Double variableAcumMtz19	=	0.0;
			Double variableAcumMtz20	=	0.0;
			
			Object[] condicionAcumulado = { "proyecto.proyectoId", true, proyectoId, "=",
					"criterioSeleccion.criterioSeleccionId", true,
					criterioSeleccionid, "=" ,
					"tipoValor", true,  "ACUMULADO",	"=" ,
					 "subCriterioSeleccion.subCriterioSeleccionId", true, subCriterioSeleccionId, "="
			};
			List<DatAnalisisJerarquicoSubcriterio> listaDet = businessDelegatorView
					.findByCriteriaInDatAnalisisJerarquicoSubcriterio(condicionAcumulado, null, null);

			if (listaDet != null && listaDet.size() > 0) {
				DatAnalisisJerarquicoSubcriterio entityAcumulado = listaDet.get(0);
				
				
				
					Object[] condicionDigitado = { "proyecto.proyectoId", true, proyectoId, "=",
							"criterioSeleccion.criterioSeleccionId", true,
							criterioSeleccionid, "=" ,
							"tipoValor", true,  "DIGITADO",	 "=" ,
							 "subCriterioSeleccion.subCriterioSeleccionId", true, subCriterioSeleccionId, "="
					};
					List<DatAnalisisJerarquicoSubcriterio> listaDetDigitado = businessDelegatorView
							.findByCriteriaInDatAnalisisJerarquicoSubcriterio(condicionDigitado, null, null);
						if (listaDetDigitado != null && listaDetDigitado.size() > 0) {
							for (DatAnalisisJerarquicoSubcriterio valor : listaDetDigitado) {
								variableAcum1	+= valor.getVariable1();
								variableAcum2	+= valor.getVariable2();
								variableAcum3	+= valor.getVariable3();
								variableAcum4	+= valor.getVariable4();
								variableAcum5	+= valor.getVariable5();
								variableAcum6	+= valor.getVariable6();
								variableAcum7	+= valor.getVariable7();
								variableAcum8	+= valor.getVariable8();
								variableAcum9	+= valor.getVariable9();
								variableAcum10	+= valor.getVariable10();
								variableAcum11	+= valor.getVariable11();
								variableAcum12	+= valor.getVariable12();
								variableAcum13	+= valor.getVariable13();
								variableAcum14	+= valor.getVariable14();
								variableAcum15	+= valor.getVariable15();
								variableAcum16	+= valor.getVariable16();
								variableAcum17	+= valor.getVariable17();
								variableAcum18	+= valor.getVariable18();
								variableAcum19	+= valor.getVariable19();
								variableAcum20	+= valor.getVariable20();

							}
						}
					
					
						
					entityAcumulado.setVariable1(variableAcum1);
					entityAcumulado.setVariable2(variableAcum2);
					entityAcumulado.setVariable3(variableAcum3);
					entityAcumulado.setVariable4(variableAcum4);
					entityAcumulado.setVariable5(variableAcum5);
					entityAcumulado.setVariable6(variableAcum6);
					entityAcumulado.setVariable7(variableAcum7);
					entityAcumulado.setVariable8(variableAcum8);
					entityAcumulado.setVariable9(variableAcum9);
					entityAcumulado.setVariable10(variableAcum10);
					entityAcumulado.setVariable11(variableAcum11);
					entityAcumulado.setVariable12(variableAcum12);
					entityAcumulado.setVariable13(variableAcum13);
					entityAcumulado.setVariable14(variableAcum14);
					entityAcumulado.setVariable15(variableAcum15);
					entityAcumulado.setVariable16(variableAcum16);
					entityAcumulado.setVariable17(variableAcum17);
					entityAcumulado.setVariable18(variableAcum18);
					entityAcumulado.setVariable19(variableAcum19);
					entityAcumulado.setVariable20(variableAcum20);

					businessDelegatorView.updateDatAnalisisJerarquicoSubcriterio(entityAcumulado);
				
			}
			
			
			Object[] condicionMatriz = { "proyecto.proyectoId", true, proyectoId, "=",
					"criterioSeleccion.criterioSeleccionId", true,
					criterioSeleccionid, "=" ,
					"tipoValor", true,  "DIGITADO",	 "=" ,
					 "subCriterioSeleccion.subCriterioSeleccionId", true, subCriterioSeleccionId, "="
			};
			List<DatAnalisisJerarquicoSubcriterio> listaCalMatNormalizadora = businessDelegatorView
					.findByCriteriaInDatAnalisisJerarquicoSubcriterio(condicionMatriz, null, null);
				if (listaCalMatNormalizadora != null && listaCalMatNormalizadora.size() > 0) {
					Double cantRegistos = (double) listaCalMatNormalizadora.size();
					for (DatAnalisisJerarquicoSubcriterio valor : listaCalMatNormalizadora) {
						
						valor.setMatrizNormalizada1((double) Math.round( (valor.getVariable1().doubleValue() /variableAcum1)*100)/100);
						valor.setMatrizNormalizada2((double) Math.round( (valor.getVariable2().doubleValue()/variableAcum2)*100)/100);
						valor.setMatrizNormalizada3((double) Math.round( (valor.getVariable3().doubleValue()/variableAcum3)*100)/100);
						valor.setMatrizNormalizada4((double) Math.round( (valor.getVariable4().doubleValue()/variableAcum4)*100)/100);
						valor.setMatrizNormalizada5((double) Math.round( (valor.getVariable5().doubleValue()/variableAcum5)*100)/100);
						valor.setMatrizNormalizada6((double) Math.round( (valor.getVariable6().doubleValue()/variableAcum6)*100)/100);
						valor.setMatrizNormalizada7((double) Math.round( (valor.getVariable7().doubleValue()/variableAcum7)*100)/100);
						valor.setMatrizNormalizada8((double) Math.round( (valor.getVariable8().doubleValue()/variableAcum8)*100)/100);
						valor.setMatrizNormalizada9((double) Math.round( (valor.getVariable9().doubleValue()/variableAcum9)*100)/100);
						valor.setMatrizNormalizada10((double) Math.round( (valor.getVariable10().doubleValue()/variableAcum10)*100)/100);
						valor.setMatrizNormalizada11((double) Math.round( (valor.getVariable11().doubleValue()/variableAcum11)*100)/100);
						valor.setMatrizNormalizada12((double) Math.round( (valor.getVariable12().doubleValue()/variableAcum12)*100)/100);
						valor.setMatrizNormalizada13((double) Math.round( (valor.getVariable13().doubleValue()/variableAcum13)*100)/100);
						valor.setMatrizNormalizada14((double) Math.round( (valor.getVariable14().doubleValue()/variableAcum14)*100)/100);
						valor.setMatrizNormalizada15((double) Math.round( (valor.getVariable15().doubleValue()/variableAcum15)*100)/100);
						valor.setMatrizNormalizada16((double) Math.round( (valor.getVariable16().doubleValue()/variableAcum16)*100)/100);
						valor.setMatrizNormalizada17((double) Math.round( (valor.getVariable17().doubleValue()/variableAcum17)*100)/100);
						valor.setMatrizNormalizada18((double) Math.round( (valor.getVariable18().doubleValue()/variableAcum18)*100)/100);
						valor.setMatrizNormalizada19((double) Math.round( (valor.getVariable19().doubleValue()/variableAcum19)*100)/100);
						valor.setMatrizNormalizada20((double) Math.round( (valor.getVariable20().doubleValue()/variableAcum20)*100)/100);
						
					valor.setVectorPromedio(
							(double) Math.round( ((valor.getMatrizNormalizada1() + valor.getMatrizNormalizada2()
							+ valor.getMatrizNormalizada3() + valor.getMatrizNormalizada4()
							+ valor.getMatrizNormalizada5() + valor.getMatrizNormalizada6()
							+ valor.getMatrizNormalizada7() + valor.getMatrizNormalizada8()
							+ valor.getMatrizNormalizada9() + valor.getMatrizNormalizada10()
							+ valor.getMatrizNormalizada11() + valor.getMatrizNormalizada12()
							+ valor.getMatrizNormalizada13() + valor.getMatrizNormalizada14()
							+ valor.getMatrizNormalizada15() + valor.getMatrizNormalizada16()
							+ valor.getMatrizNormalizada17() + valor.getMatrizNormalizada18()
							+ valor.getMatrizNormalizada19() + valor.getMatrizNormalizada20()) / cantRegistos)*100)/100);
					
					businessDelegatorView.updateDatAnalisisJerarquicoSubcriterio(valor);
					}
				}
				
				
				Object[] condicionAcumuladoMtz = { "proyecto.proyectoId", true, proyectoId, "=",
						"criterioSeleccion.criterioSeleccionId", true,
						criterioSeleccionid, "=" ,
						"tipoValor", true,  "ACUMULADO",	"=" ,
						 "subCriterioSeleccion.subCriterioSeleccionId", true, subCriterioSeleccionId, "="
				};
				List<DatAnalisisJerarquicoSubcriterio> listaMtz = businessDelegatorView
						.findByCriteriaInDatAnalisisJerarquicoSubcriterio(condicionAcumuladoMtz, null, null);

				if (listaMtz != null && listaMtz.size() > 0) {
					DatAnalisisJerarquicoSubcriterio entityAcumuladoMtz = listaMtz.get(0);
					
						Object[] condicionDigitadoX = { "proyecto.proyectoId", true, proyectoId, "=",
								"criterioSeleccion.criterioSeleccionId", true,
								criterioSeleccionid, "=" ,
								"tipoValor", true,  "DIGITADO",	 "=" ,
								 "subCriterioSeleccion.subCriterioSeleccionId", true, subCriterioSeleccionId, "="
						};
						List<DatAnalisisJerarquicoSubcriterio> listaDetDigitadoX = businessDelegatorView
								.findByCriteriaInDatAnalisisJerarquicoSubcriterio(condicionDigitadoX, null, null);
							if (listaDetDigitadoX != null && listaDetDigitadoX.size() > 0) {
								for (DatAnalisisJerarquicoSubcriterio valor : listaDetDigitadoX) {
									variableAcumMtz1	+= valor.getMatrizNormalizada1();
									variableAcumMtz2	+= valor.getMatrizNormalizada2();
									variableAcumMtz3	+= valor.getMatrizNormalizada3();
									variableAcumMtz4	+= valor.getMatrizNormalizada4();
									variableAcumMtz5	+= valor.getMatrizNormalizada5();
									variableAcumMtz6	+= valor.getMatrizNormalizada6();
									variableAcumMtz7	+= valor.getMatrizNormalizada7();
									variableAcumMtz8	+= valor.getMatrizNormalizada8();
									variableAcumMtz9	+= valor.getMatrizNormalizada9();
									variableAcumMtz10	+= valor.getMatrizNormalizada10();
									variableAcumMtz11	+= valor.getMatrizNormalizada11();
									variableAcumMtz12	+= valor.getMatrizNormalizada12();
									variableAcumMtz13	+= valor.getMatrizNormalizada13();
									variableAcumMtz14	+= valor.getMatrizNormalizada14();
									variableAcumMtz15	+= valor.getMatrizNormalizada15();
									variableAcumMtz16	+= valor.getMatrizNormalizada16();
									variableAcumMtz17	+= valor.getMatrizNormalizada17();
									variableAcumMtz18	+= valor.getMatrizNormalizada18();
									variableAcumMtz19	+= valor.getMatrizNormalizada19();
									variableAcumMtz20	+= valor.getMatrizNormalizada20();

								}
							}
						
						
							
						entityAcumuladoMtz.setMatrizNormalizada1(variableAcumMtz1);
						entityAcumuladoMtz.setMatrizNormalizada2(variableAcumMtz2);
						entityAcumuladoMtz.setMatrizNormalizada3(variableAcumMtz3);
						entityAcumuladoMtz.setMatrizNormalizada4(variableAcumMtz4);
						entityAcumuladoMtz.setMatrizNormalizada5(variableAcumMtz5);
						entityAcumuladoMtz.setMatrizNormalizada6(variableAcumMtz6);
						entityAcumuladoMtz.setMatrizNormalizada7(variableAcumMtz7);
						entityAcumuladoMtz.setMatrizNormalizada8(variableAcumMtz8);
						entityAcumuladoMtz.setMatrizNormalizada9(variableAcumMtz9);
						entityAcumuladoMtz.setMatrizNormalizada10(variableAcumMtz10);
						entityAcumuladoMtz.setMatrizNormalizada11(variableAcumMtz11);
						entityAcumuladoMtz.setMatrizNormalizada12(variableAcumMtz12);
						entityAcumuladoMtz.setMatrizNormalizada13(variableAcumMtz13);
						entityAcumuladoMtz.setMatrizNormalizada14(variableAcumMtz14);
						entityAcumuladoMtz.setMatrizNormalizada15(variableAcumMtz15);
						entityAcumuladoMtz.setMatrizNormalizada16(variableAcumMtz16);
						entityAcumuladoMtz.setMatrizNormalizada17(variableAcumMtz17);
						entityAcumuladoMtz.setMatrizNormalizada18(variableAcumMtz18);
						entityAcumuladoMtz.setMatrizNormalizada19(variableAcumMtz19);
						entityAcumuladoMtz.setMatrizNormalizada20(variableAcumMtz20);

						businessDelegatorView.updateDatAnalisisJerarquicoSubcriterio(entityAcumuladoMtz);
					
				}
			
			
		
			selectedDetalle = null;
			dataDetalle = null;
			dataDetalle = businessDelegatorView.getDataDatAnalisisJerarquicoSubcriterioByProyecto(proyectoId,  criterioSeleccionid);
			
			variableAcum1	=	0.0;
			variableAcum2	=	0.0;
			variableAcum3	=	0.0;
			variableAcum4	=	0.0;
			variableAcum5	=	0.0;
			variableAcum6	=	0.0;
			variableAcum7	=	0.0;
			variableAcum8	=	0.0;
			variableAcum9	=	0.0;
			variableAcum10	=	0.0;
			variableAcum11	=	0.0;
			variableAcum12	=	0.0;
			variableAcum13	=	0.0;
			variableAcum14	=	0.0;
			variableAcum15	=	0.0;
			variableAcum16	=	0.0;
			variableAcum17	=	0.0;
			variableAcum18	=	0.0;
			variableAcum19	=	0.0;
			variableAcum20	=	0.0;
			variableAcumMtz1	=	0.0;
			variableAcumMtz2	=	0.0;
			variableAcumMtz3	=	0.0;
			variableAcumMtz4	=	0.0;
			variableAcumMtz5	=	0.0;
			variableAcumMtz6	=	0.0;
			variableAcumMtz7	=	0.0;
			variableAcumMtz8	=	0.0;
			variableAcumMtz9	=	0.0;
			variableAcumMtz10	=	0.0;
			variableAcumMtz11	=	0.0;
			variableAcumMtz12	=	0.0;
			variableAcumMtz13	=	0.0;
			variableAcumMtz14	=	0.0;
			variableAcumMtz15	=	0.0;
			variableAcumMtz16	=	0.0;
			variableAcumMtz17	=	0.0;
			variableAcumMtz18	=	0.0;
			variableAcumMtz19	=	0.0;
			variableAcumMtz20	=	0.0;
			
		 
		}
	}
	
	 
	 

	public String exportToPyGExcel(ActionEvent evt) throws Exception {
		selectedProyecto = (ProyectoDTO) (evt.getComponent().getAttributes().get("selectedProyecto"));

		Long proyectoId = selectedProyecto.getProyectoId();

		Object[] condicion = { "proyecto.proyectoId", true, proyectoId, "=" };
		List<ProyectoAlternativaSta> lista = (proyectoId != null)
				? businessDelegatorView.findByCriteriaInProyectoAlternativaSta(condicion, null, null)
				: null;
		int cantidadAlternativas = 0;
		if (lista != null && lista.size() > 0) {
			cantidadAlternativas = lista.size();
		}

		if (proyectoId != null) {

			try {
				List<AnalisisJerarquicoDTO> data = null;

				InputStream stream = null;
				String filename = " ";

				FacesContext context = FacesContext.getCurrentInstance();
				ServletContext servletContext = (ServletContext) FacesContext.getCurrentInstance().getExternalContext()
						.getContext();

				filename = servletContext.getRealPath("") + File.separator + "informes" + File.separator
						+ "DatosAnalisisJerarquico.xlsx";

				data = businessDelegatorView.pr_consultar_analisis_jerarquico(proyectoId);

				try {

					File excelSalida = new File(filename);
					FileInputStream fis = new FileInputStream(excelSalida);
					XSSFWorkbook book = new XSSFWorkbook(fis);
					XSSFSheet sheet = book.getSheetAt(0);

					XSSFRow row = sheet.createRow(1);
					XSSFCell cell = null;

					sheet.setForceFormulaRecalculation(true);
					CellStyle style = book.createCellStyle();
					style.setFillForegroundColor(IndexedColors.WHITE.getIndex());
					style.setFillPattern(CellStyle.SOLID_FOREGROUND);
					style.setFillPattern(CellStyle.SOLID_FOREGROUND);
					style.setBorderLeft((CellStyle.BORDER_MEDIUM));
					style.setBorderRight((CellStyle.BORDER_MEDIUM));
					style.setBorderTop((CellStyle.BORDER_MEDIUM));
					style.setBorderBottom((CellStyle.BORDER_MEDIUM));

					CellStyle style1 = book.createCellStyle();
					style1.setFillForegroundColor(IndexedColors.WHITE.getIndex());
					style1.setFillPattern(CellStyle.SOLID_FOREGROUND);
					style1.setBorderLeft((CellStyle.BORDER_MEDIUM));
					style1.setBorderRight((CellStyle.BORDER_MEDIUM));
					style1.setBorderTop((CellStyle.BORDER_MEDIUM));
					style1.setBorderBottom((CellStyle.BORDER_MEDIUM));

					// Encabezado

					CellStyle style2 = book.createCellStyle();
					style2.setFillForegroundColor(IndexedColors.SEA_GREEN.getIndex());
					style2.setFillPattern(CellStyle.SOLID_FOREGROUND);
					style2.setAlignment(CellStyle.ALIGN_CENTER);
					style2.setBorderLeft((CellStyle.BORDER_MEDIUM));
					style2.setBorderRight((CellStyle.BORDER_MEDIUM));
					style2.setBorderTop((CellStyle.BORDER_MEDIUM));
					style2.setBorderBottom((CellStyle.BORDER_MEDIUM));

					style2.setAlignment(CellStyle.ALIGN_CENTER);

					Font font = book.createFont();
					font.setColor(IndexedColors.WHITE.getIndex());
					font.setFontHeightInPoints((short) 11);
					font.setBold(true);
					font.setFontName("Calibri");

					style2.setFont(font);

					CellStyle style3 = book.createCellStyle();
					style3.setFillForegroundColor(IndexedColors.WHITE.getIndex());
					style3.setFillPattern(CellStyle.SOLID_FOREGROUND);
					style3.setBorderLeft((CellStyle.BORDER_MEDIUM));
					style3.setBorderRight((CellStyle.BORDER_MEDIUM));
					style3.setBorderTop((CellStyle.BORDER_MEDIUM));
					style3.setBorderBottom((CellStyle.BORDER_MEDIUM));

					XSSFCellStyle dollarStyle = book.createCellStyle();
					DataFormat df = book.createDataFormat();
					style3.setDataFormat(df.getFormat("#,##0.000"));

					if (cantidadAlternativas == 1) {
						if (data != null) {

							cell = row.createCell(0);
							cell.setCellValue("PROYECTOID");
							cell.setCellStyle(style2);
							cell = row.createCell(1);
							cell.setCellValue("ALTERNATIVASTAID");
							cell.setCellStyle(style2);
							cell = row.createCell(2);
							cell.setCellValue("ALTERNATIVA");
							cell.setCellStyle(style2);
							cell = row.createCell(3);
							cell.setCellValue("CRITERIOSELECCIONID");
							cell.setCellStyle(style2);
							cell = row.createCell(4);
							cell.setCellValue("CRITERIO SELECCION");
							cell.setCellStyle(style2);
							cell = row.createCell(5);
							cell.setCellValue("SUBCRITERIOSELECCIONID");
							cell.setCellStyle(style2);
							cell = row.createCell(6);
							cell.setCellValue("SUBCRITERIO SELECCION");
							cell.setCellStyle(style2);
							cell = row.createCell(7);
							cell.setCellValue("ALTERNATIVA 1");
							cell.setCellStyle(style2);

							cell = row.createCell(8);
							cell.setCellValue("MATRIZ NORMALIZADA 1");
							cell.setCellStyle(style2);

							cell = row.createCell(9);
							cell.setCellValue("VECTOR PROMEDIO");
							cell.setCellStyle(style2);
							cell = row.createCell(10);
							cell.setCellValue("RELACIONCONSISTENCIA");
							cell.setCellStyle(style2);
							cell = row.createCell(11);
							cell.setCellValue("DATANALISISGERARQUICOSUBCRITERIOID");
							cell.setCellStyle(style2);

							int pos_i = 2;

							for (AnalisisJerarquicoDTO reporteDTO : data) {

								row = sheet.createRow(pos_i);
								cell = row.createCell(0);
								cell.setCellValue(reporteDTO.getProyecto_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(1);
								cell.setCellValue(reporteDTO.getAlternativa_sta_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(2);
								cell.setCellValue(reporteDTO.getNom_alternativa());
								cell.setCellStyle(style);
								cell = row.createCell(3);
								cell.setCellValue(reporteDTO.getCriterio_seleccion_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(4);
								cell.setCellValue(reporteDTO.getNom_criterio());
								cell.setCellStyle(style);
								cell = row.createCell(5);
								cell.setCellValue(reporteDTO.getSub_criterio_seleccion_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(6);
								cell.setCellValue(reporteDTO.getNom_subcriterio());
								cell.setCellStyle(style);
								cell = row.createCell(7);
								cell.setCellValue(reporteDTO.getAlt1().doubleValue());
								cell.setCellStyle(style);

								cell = row.createCell(8);
								cell.setCellValue(reporteDTO.getMtz1().doubleValue());
								cell.setCellStyle(style);

								cell = row.createCell(9);
								cell.setCellValue(reporteDTO.getVector_promedio().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(10);
								cell.setCellValue(reporteDTO.getRelacion_consistencia().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(11);
								cell.setCellValue(reporteDTO.getDat_analisis_jerarquico_subcriterio_id().longValue());
								cell.setCellStyle(style);

								pos_i++;

							}
						} else {

							context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Lo sentimos!",
									"No existe informacion asociada a los criterios de busqueda seleccionados "));
						}

					}

					if (cantidadAlternativas == 2) {
						if (data != null) {

							cell = row.createCell(0);
							cell.setCellValue("PROYECTOID");
							cell.setCellStyle(style2);
							cell = row.createCell(1);
							cell.setCellValue("ALTERNATIVASTAID");
							cell.setCellStyle(style2);
							cell = row.createCell(2);
							cell.setCellValue("ALTERNATIVA");
							cell.setCellStyle(style2);
							cell = row.createCell(3);
							cell.setCellValue("CRITERIOSELECCIONID");
							cell.setCellStyle(style2);
							cell = row.createCell(4);
							cell.setCellValue("CRITERIO SELECCION");
							cell.setCellStyle(style2);
							cell = row.createCell(5);
							cell.setCellValue("SUBCRITERIOSELECCIONID");
							cell.setCellStyle(style2);
							cell = row.createCell(6);
							cell.setCellValue("SUBCRITERIO SELECCION");
							cell.setCellStyle(style2);
							cell = row.createCell(7);
							cell.setCellValue("ALTERNATIVA 1");
							cell.setCellStyle(style2);
							cell = row.createCell(8);
							cell.setCellValue("ALTERNATIVA 2");
							cell.setCellStyle(style2);

							cell = row.createCell(9);
							cell.setCellValue("MATRIZ NORMALIZADA 1");
							cell.setCellStyle(style2);
							cell = row.createCell(10);
							cell.setCellValue("MATRIZ NORMALIZADA 2");
							cell.setCellStyle(style2);

							cell = row.createCell(11);
							cell.setCellValue("VECTOR PROMEDIO");
							cell.setCellStyle(style2);
							cell = row.createCell(12);
							cell.setCellValue("RELACIONCONSISTENCIA");
							cell.setCellStyle(style2);
							cell = row.createCell(13);
							cell.setCellValue("DATANALISISGERARQUICOSUBCRITERIOID");
							cell.setCellStyle(style2);

							int pos_i = 2;

							for (AnalisisJerarquicoDTO reporteDTO : data) {

								row = sheet.createRow(pos_i);
								cell = row.createCell(0);
								cell.setCellValue(reporteDTO.getProyecto_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(1);
								cell.setCellValue(reporteDTO.getAlternativa_sta_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(2);
								cell.setCellValue(reporteDTO.getNom_alternativa());
								cell.setCellStyle(style);
								cell = row.createCell(3);
								cell.setCellValue(reporteDTO.getCriterio_seleccion_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(4);
								cell.setCellValue(reporteDTO.getNom_criterio());
								cell.setCellStyle(style);
								cell = row.createCell(5);
								cell.setCellValue(reporteDTO.getSub_criterio_seleccion_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(6);
								cell.setCellValue(reporteDTO.getNom_subcriterio());
								cell.setCellStyle(style);
								cell = row.createCell(7);
								cell.setCellValue(reporteDTO.getAlt1().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(8);
								cell.setCellValue(reporteDTO.getAlt2().doubleValue());
								cell.setCellStyle(style);

								cell = row.createCell(9);
								cell.setCellValue(reporteDTO.getMtz1().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(10);
								cell.setCellValue(reporteDTO.getMtz2().doubleValue());
								cell.setCellStyle(style);

								cell = row.createCell(11);
								cell.setCellValue(reporteDTO.getVector_promedio().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(12);
								cell.setCellValue(reporteDTO.getRelacion_consistencia().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(13);
								cell.setCellValue(reporteDTO.getDat_analisis_jerarquico_subcriterio_id().longValue());
								cell.setCellStyle(style);

								pos_i++;

							}
						} else {

							context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Lo sentimos!",
									"No existe informacion asociada a los criterios de busqueda seleccionados "));
						}

					}
					if (cantidadAlternativas == 3) {
						if (data != null) {

							cell = row.createCell(0);
							cell.setCellValue("PROYECTOID");
							cell.setCellStyle(style2);
							cell = row.createCell(1);
							cell.setCellValue("ALTERNATIVASTAID");
							cell.setCellStyle(style2);
							cell = row.createCell(2);
							cell.setCellValue("ALTERNATIVA");
							cell.setCellStyle(style2);
							cell = row.createCell(3);
							cell.setCellValue("CRITERIOSELECCIONID");
							cell.setCellStyle(style2);
							cell = row.createCell(4);
							cell.setCellValue("CRITERIO SELECCION");
							cell.setCellStyle(style2);
							cell = row.createCell(5);
							cell.setCellValue("SUBCRITERIOSELECCIONID");
							cell.setCellStyle(style2);
							cell = row.createCell(6);
							cell.setCellValue("SUBCRITERIO SELECCION");
							cell.setCellStyle(style2);
							cell = row.createCell(7);
							cell.setCellValue("ALTERNATIVA 1");
							cell.setCellStyle(style2);
							cell = row.createCell(8);
							cell.setCellValue("ALTERNATIVA 2");
							cell.setCellStyle(style2);
							cell = row.createCell(9);
							cell.setCellValue("ALTERNATIVA 3");
							cell.setCellStyle(style2);

							cell = row.createCell(10);
							cell.setCellValue("MATRIZ NORMALIZADA 1");
							cell.setCellStyle(style2);
							cell = row.createCell(11);
							cell.setCellValue("MATRIZ NORMALIZADA 2");
							cell.setCellStyle(style2);
							cell = row.createCell(12);
							cell.setCellValue("MATRIZ NORMALIZADA 3");
							cell.setCellStyle(style2);

							cell = row.createCell(13);
							cell.setCellValue("VECTOR PROMEDIO");
							cell.setCellStyle(style2);
							cell = row.createCell(14);
							cell.setCellValue("RELACIONCONSISTENCIA");
							cell.setCellStyle(style2);
							cell = row.createCell(15);
							cell.setCellValue("DATANALISISGERARQUICOSUBCRITERIOID");
							cell.setCellStyle(style2);

							int pos_i = 2;

							for (AnalisisJerarquicoDTO reporteDTO : data) {

								row = sheet.createRow(pos_i);

								cell = row.createCell(0);
								cell.setCellValue(reporteDTO.getProyecto_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(1);
								cell.setCellValue(reporteDTO.getAlternativa_sta_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(2);
								cell.setCellValue(reporteDTO.getNom_alternativa());
								cell.setCellStyle(style);
								cell = row.createCell(3);
								cell.setCellValue(reporteDTO.getCriterio_seleccion_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(4);
								cell.setCellValue(reporteDTO.getNom_criterio());
								cell.setCellStyle(style);
								cell = row.createCell(5);
								cell.setCellValue(reporteDTO.getSub_criterio_seleccion_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(6);
								cell.setCellValue(reporteDTO.getNom_subcriterio());
								cell.setCellStyle(style);
								cell = row.createCell(7);
								cell.setCellValue(reporteDTO.getAlt1().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(8);
								cell.setCellValue(reporteDTO.getAlt2().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(9);
								cell.setCellValue(reporteDTO.getAlt3().doubleValue());
								cell.setCellStyle(style);

								cell = row.createCell(10);
								cell.setCellValue(reporteDTO.getMtz1().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(11);
								cell.setCellValue(reporteDTO.getMtz2().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(12);
								cell.setCellValue(reporteDTO.getMtz3().doubleValue());
								cell.setCellStyle(style);

								cell = row.createCell(13);
								cell.setCellValue(reporteDTO.getVector_promedio().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(14);
								cell.setCellValue(reporteDTO.getRelacion_consistencia().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(15);
								cell.setCellValue(reporteDTO.getDat_analisis_jerarquico_subcriterio_id().longValue());
								cell.setCellStyle(style);

								pos_i++;

							}
						} else {

							context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Lo sentimos!",
									"No existe informacion asociada a los criterios de busqueda seleccionados "));
						}

					}
					if (cantidadAlternativas == 4) {
						if (data != null) {

							cell = row.createCell(0);
							cell.setCellValue("PROYECTOID");
							cell.setCellStyle(style2);
							cell = row.createCell(1);
							cell.setCellValue("ALTERNATIVASTAID");
							cell.setCellStyle(style2);
							cell = row.createCell(2);
							cell.setCellValue("ALTERNATIVA");
							cell.setCellStyle(style2);
							cell = row.createCell(3);
							cell.setCellValue("CRITERIOSELECCIONID");
							cell.setCellStyle(style2);
							cell = row.createCell(4);
							cell.setCellValue("CRITERIO SELECCION");
							cell.setCellStyle(style2);
							cell = row.createCell(5);
							cell.setCellValue("SUBCRITERIOSELECCIONID");
							cell.setCellStyle(style2);
							cell = row.createCell(6);
							cell.setCellValue("SUBCRITERIO SELECCION");
							cell.setCellStyle(style2);
							cell = row.createCell(7);
							cell.setCellValue("ALTERNATIVA 1");
							cell.setCellStyle(style2);
							cell = row.createCell(8);
							cell.setCellValue("ALTERNATIVA 2");
							cell.setCellStyle(style2);
							cell = row.createCell(9);
							cell.setCellValue("ALTERNATIVA 3");
							cell.setCellStyle(style2);
							cell = row.createCell(10);
							cell.setCellValue("ALTERNATIVA 4");
							cell.setCellStyle(style2);

							cell = row.createCell(11);
							cell.setCellValue("MATRIZ NORMALIZADA 1");
							cell.setCellStyle(style2);
							cell = row.createCell(12);
							cell.setCellValue("MATRIZ NORMALIZADA 2");
							cell.setCellStyle(style2);
							cell = row.createCell(13);
							cell.setCellValue("MATRIZ NORMALIZADA 3");
							cell.setCellStyle(style2);
							cell = row.createCell(14);
							cell.setCellValue("MATRIZ NORMALIZADA 4");
							cell.setCellStyle(style2);

							cell = row.createCell(15);
							cell.setCellValue("VECTOR PROMEDIO");
							cell.setCellStyle(style2);
							cell = row.createCell(16);
							cell.setCellValue("RELACIONCONSISTENCIA");
							cell.setCellStyle(style2);
							cell = row.createCell(17);
							cell.setCellValue("DATANALISISGERARQUICOSUBCRITERIOID");
							cell.setCellStyle(style2);

							int pos_i = 2;

							for (AnalisisJerarquicoDTO reporteDTO : data) {

								row = sheet.createRow(pos_i);
								cell = row.createCell(0);
								cell.setCellValue(reporteDTO.getProyecto_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(1);
								cell.setCellValue(reporteDTO.getAlternativa_sta_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(2);
								cell.setCellValue(reporteDTO.getNom_alternativa());
								cell.setCellStyle(style);
								cell = row.createCell(3);
								cell.setCellValue(reporteDTO.getCriterio_seleccion_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(4);
								cell.setCellValue(reporteDTO.getNom_criterio());
								cell.setCellStyle(style);
								cell = row.createCell(5);
								cell.setCellValue(reporteDTO.getSub_criterio_seleccion_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(6);
								cell.setCellValue(reporteDTO.getNom_subcriterio());
								cell.setCellStyle(style);
								cell = row.createCell(7);
								cell.setCellValue(reporteDTO.getAlt1().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(8);
								cell.setCellValue(reporteDTO.getAlt2().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(9);
								cell.setCellValue(reporteDTO.getAlt3().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(10);
								cell.setCellValue(reporteDTO.getAlt4().doubleValue());
								cell.setCellStyle(style);

								cell = row.createCell(11);
								cell.setCellValue(reporteDTO.getMtz1().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(12);
								cell.setCellValue(reporteDTO.getMtz2().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(13);
								cell.setCellValue(reporteDTO.getMtz3().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(14);
								cell.setCellValue(reporteDTO.getMtz4().doubleValue());
								cell.setCellStyle(style);

								cell = row.createCell(15);
								cell.setCellValue(reporteDTO.getVector_promedio().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(16);
								cell.setCellValue(reporteDTO.getRelacion_consistencia().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(17);
								cell.setCellValue(reporteDTO.getDat_analisis_jerarquico_subcriterio_id().longValue());
								cell.setCellStyle(style);

								pos_i++;

							}
						} else {

							context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Lo sentimos!",
									"No existe informacion asociada a los criterios de busqueda seleccionados "));
						}

					}
					if (cantidadAlternativas == 5) {
						if (data != null) {

							cell = row.createCell(0);
							cell.setCellValue("PROYECTOID");
							cell.setCellStyle(style2);
							cell = row.createCell(1);
							cell.setCellValue("ALTERNATIVASTAID");
							cell.setCellStyle(style2);
							cell = row.createCell(2);
							cell.setCellValue("ALTERNATIVA");
							cell.setCellStyle(style2);
							cell = row.createCell(3);
							cell.setCellValue("CRITERIOSELECCIONID");
							cell.setCellStyle(style2);
							cell = row.createCell(4);
							cell.setCellValue("CRITERIO SELECCION");
							cell.setCellStyle(style2);
							cell = row.createCell(5);
							cell.setCellValue("SUBCRITERIOSELECCIONID");
							cell.setCellStyle(style2);
							cell = row.createCell(6);
							cell.setCellValue("SUBCRITERIO SELECCION");
							cell.setCellStyle(style2);
							cell = row.createCell(7);
							cell.setCellValue("ALTERNATIVA 1");
							cell.setCellStyle(style2);
							cell = row.createCell(8);
							cell.setCellValue("ALTERNATIVA 2");
							cell.setCellStyle(style2);
							cell = row.createCell(9);
							cell.setCellValue("ALTERNATIVA 3");
							cell.setCellStyle(style2);
							cell = row.createCell(10);
							cell.setCellValue("ALTERNATIVA 4");
							cell.setCellStyle(style2);
							cell = row.createCell(11);
							cell.setCellValue("ALTERNATIVA 5");
							cell.setCellStyle(style2);

							cell = row.createCell(12);
							cell.setCellValue("MATRIZ NORMALIZADA 1");
							cell.setCellStyle(style2);
							cell = row.createCell(13);
							cell.setCellValue("MATRIZ NORMALIZADA 2");
							cell.setCellStyle(style2);
							cell = row.createCell(14);
							cell.setCellValue("MATRIZ NORMALIZADA 3");
							cell.setCellStyle(style2);
							cell = row.createCell(15);
							cell.setCellValue("MATRIZ NORMALIZADA 4");
							cell.setCellStyle(style2);
							cell = row.createCell(16);
							cell.setCellValue("MATRIZ NORMALIZADA 5");
							cell.setCellStyle(style2);

							cell = row.createCell(17);
							cell.setCellValue("VECTOR PROMEDIO");
							cell.setCellStyle(style2);
							cell = row.createCell(18);
							cell.setCellValue("RELACIONCONSISTENCIA");
							cell.setCellStyle(style2);
							cell = row.createCell(19);
							cell.setCellValue("DATANALISISGERARQUICOSUBCRITERIOID");
							cell.setCellStyle(style2);

							int pos_i = 2;

							for (AnalisisJerarquicoDTO reporteDTO : data) {

								row = sheet.createRow(pos_i);
								cell = row.createCell(0);
								cell.setCellValue(reporteDTO.getProyecto_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(1);
								cell.setCellValue(reporteDTO.getAlternativa_sta_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(2);
								cell.setCellValue(reporteDTO.getNom_alternativa());
								cell.setCellStyle(style);
								cell = row.createCell(3);
								cell.setCellValue(reporteDTO.getCriterio_seleccion_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(4);
								cell.setCellValue(reporteDTO.getNom_criterio());
								cell.setCellStyle(style);
								cell = row.createCell(5);
								cell.setCellValue(reporteDTO.getSub_criterio_seleccion_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(6);
								cell.setCellValue(reporteDTO.getNom_subcriterio());
								cell.setCellStyle(style);
								cell = row.createCell(7);
								cell.setCellValue(reporteDTO.getAlt1().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(8);
								cell.setCellValue(reporteDTO.getAlt2().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(9);
								cell.setCellValue(reporteDTO.getAlt3().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(10);
								cell.setCellValue(reporteDTO.getAlt4().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(11);
								cell.setCellValue(reporteDTO.getAlt5().doubleValue());
								cell.setCellStyle(style);

								cell = row.createCell(12);
								cell.setCellValue(reporteDTO.getMtz1().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(13);
								cell.setCellValue(reporteDTO.getMtz2().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(14);
								cell.setCellValue(reporteDTO.getMtz3().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(15);
								cell.setCellValue(reporteDTO.getMtz4().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(16);
								cell.setCellValue(reporteDTO.getMtz5().doubleValue());
								cell.setCellStyle(style);

								cell = row.createCell(18);
								cell.setCellValue(reporteDTO.getVector_promedio().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(18);
								cell.setCellValue(reporteDTO.getRelacion_consistencia().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(19);
								cell.setCellValue(reporteDTO.getDat_analisis_jerarquico_subcriterio_id().longValue());
								cell.setCellStyle(style);

								pos_i++;

							}
						} else {

							context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Lo sentimos!",
									"No existe informacion asociada a los criterios de busqueda seleccionados "));
						}

					}
					if (cantidadAlternativas == 6) {
						if (data != null) {

							cell = row.createCell(0);
							cell.setCellValue("PROYECTOID");
							cell.setCellStyle(style2);
							cell = row.createCell(1);
							cell.setCellValue("ALTERNATIVASTAID");
							cell.setCellStyle(style2);
							cell = row.createCell(2);
							cell.setCellValue("ALTERNATIVA");
							cell.setCellStyle(style2);
							cell = row.createCell(3);
							cell.setCellValue("CRITERIOSELECCIONID");
							cell.setCellStyle(style2);
							cell = row.createCell(4);
							cell.setCellValue("CRITERIO SELECCION");
							cell.setCellStyle(style2);
							cell = row.createCell(5);
							cell.setCellValue("SUBCRITERIOSELECCIONID");
							cell.setCellStyle(style2);
							cell = row.createCell(6);
							cell.setCellValue("SUBCRITERIO SELECCION");
							cell.setCellStyle(style2);
							cell = row.createCell(7);
							cell.setCellValue("ALTERNATIVA 1");
							cell.setCellStyle(style2);
							cell = row.createCell(8);
							cell.setCellValue("ALTERNATIVA 2");
							cell.setCellStyle(style2);
							cell = row.createCell(9);
							cell.setCellValue("ALTERNATIVA 3");
							cell.setCellStyle(style2);
							cell = row.createCell(10);
							cell.setCellValue("ALTERNATIVA 4");
							cell.setCellStyle(style2);
							cell = row.createCell(11);
							cell.setCellValue("ALTERNATIVA 5");
							cell.setCellStyle(style2);
							cell = row.createCell(12);
							cell.setCellValue("ALTERNATIVA 6");
							cell.setCellStyle(style2);

							cell = row.createCell(13);
							cell.setCellValue("MATRIZ NORMALIZADA 1");
							cell.setCellStyle(style2);
							cell = row.createCell(14);
							cell.setCellValue("MATRIZ NORMALIZADA 2");
							cell.setCellStyle(style2);
							cell = row.createCell(15);
							cell.setCellValue("MATRIZ NORMALIZADA 3");
							cell.setCellStyle(style2);
							cell = row.createCell(16);
							cell.setCellValue("MATRIZ NORMALIZADA 4");
							cell.setCellStyle(style2);
							cell = row.createCell(17);
							cell.setCellValue("MATRIZ NORMALIZADA 5");
							cell.setCellStyle(style2);
							cell = row.createCell(18);
							cell.setCellValue("MATRIZ NORMALIZADA 6");
							cell.setCellStyle(style2);

							cell = row.createCell(19);
							cell.setCellValue("VECTOR PROMEDIO");
							cell.setCellStyle(style2);
							cell = row.createCell(20);
							cell.setCellValue("RELACIONCONSISTENCIA");
							cell.setCellStyle(style2);
							cell = row.createCell(21);
							cell.setCellValue("DATANALISISGERARQUICOSUBCRITERIOID");
							cell.setCellStyle(style2);

							int pos_i = 2;

							for (AnalisisJerarquicoDTO reporteDTO : data) {

								row = sheet.createRow(pos_i);
								cell = row.createCell(0);
								cell.setCellValue(reporteDTO.getProyecto_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(1);
								cell.setCellValue(reporteDTO.getAlternativa_sta_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(2);
								cell.setCellValue(reporteDTO.getNom_alternativa());
								cell.setCellStyle(style);
								cell = row.createCell(3);
								cell.setCellValue(reporteDTO.getCriterio_seleccion_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(4);
								cell.setCellValue(reporteDTO.getNom_criterio());
								cell.setCellStyle(style);
								cell = row.createCell(5);
								cell.setCellValue(reporteDTO.getSub_criterio_seleccion_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(6);
								cell.setCellValue(reporteDTO.getNom_subcriterio());
								cell.setCellStyle(style);

								cell = row.createCell(7);
								cell.setCellValue(reporteDTO.getAlt1().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(8);
								cell.setCellValue(reporteDTO.getAlt2().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(9);
								cell.setCellValue(reporteDTO.getAlt3().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(10);
								cell.setCellValue(reporteDTO.getAlt4().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(11);
								cell.setCellValue(reporteDTO.getAlt5().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(12);
								cell.setCellValue(reporteDTO.getAlt6().doubleValue());
								cell.setCellStyle(style);

								cell = row.createCell(13);
								cell.setCellValue(reporteDTO.getMtz1().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(14);
								cell.setCellValue(reporteDTO.getMtz2().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(15);
								cell.setCellValue(reporteDTO.getMtz3().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(16);
								cell.setCellValue(reporteDTO.getMtz4().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(17);
								cell.setCellValue(reporteDTO.getMtz5().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(18);
								cell.setCellValue(reporteDTO.getMtz6().doubleValue());
								cell.setCellStyle(style);

								cell = row.createCell(19);
								cell.setCellValue(reporteDTO.getVector_promedio().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(20);
								cell.setCellValue(reporteDTO.getRelacion_consistencia().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(21);
								cell.setCellValue(reporteDTO.getDat_analisis_jerarquico_subcriterio_id().longValue());
								cell.setCellStyle(style);

								pos_i++;

							}
						} else {

							context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Lo sentimos!",
									"No existe informacion asociada a los criterios de busqueda seleccionados "));
						}

					}
					if (cantidadAlternativas == 7) {
						if (data != null) {

							cell = row.createCell(0);
							cell.setCellValue("PROYECTOID");
							cell.setCellStyle(style2);
							cell = row.createCell(1);
							cell.setCellValue("ALTERNATIVASTAID");
							cell.setCellStyle(style2);
							cell = row.createCell(2);
							cell.setCellValue("ALTERNATIVA");
							cell.setCellStyle(style2);
							cell = row.createCell(3);
							cell.setCellValue("CRITERIOSELECCIONID");
							cell.setCellStyle(style2);
							cell = row.createCell(4);
							cell.setCellValue("CRITERIO SELECCION");
							cell.setCellStyle(style2);
							cell = row.createCell(5);
							cell.setCellValue("SUBCRITERIOSELECCIONID");
							cell.setCellStyle(style2);
							cell = row.createCell(6);
							cell.setCellValue("SUBCRITERIO SELECCION");
							cell.setCellStyle(style2);
							cell = row.createCell(7);
							cell.setCellValue("ALTERNATIVA 1");
							cell.setCellStyle(style2);
							cell = row.createCell(8);
							cell.setCellValue("ALTERNATIVA 2");
							cell.setCellStyle(style2);
							cell = row.createCell(9);
							cell.setCellValue("ALTERNATIVA 3");
							cell.setCellStyle(style2);
							cell = row.createCell(10);
							cell.setCellValue("ALTERNATIVA 4");
							cell.setCellStyle(style2);
							cell = row.createCell(11);
							cell.setCellValue("ALTERNATIVA 5");
							cell.setCellStyle(style2);
							cell = row.createCell(12);
							cell.setCellValue("ALTERNATIVA 6");
							cell.setCellStyle(style2);
							cell = row.createCell(13);
							cell.setCellValue("ALTERNATIVA 7");
							cell.setCellStyle(style2);

							cell = row.createCell(14);
							cell.setCellValue("MATRIZ NORMALIZADA 1");
							cell.setCellStyle(style2);
							cell = row.createCell(15);
							cell.setCellValue("MATRIZ NORMALIZADA 2");
							cell.setCellStyle(style2);
							cell = row.createCell(16);
							cell.setCellValue("MATRIZ NORMALIZADA 3");
							cell.setCellStyle(style2);
							cell = row.createCell(17);
							cell.setCellValue("MATRIZ NORMALIZADA 4");
							cell.setCellStyle(style2);
							cell = row.createCell(18);
							cell.setCellValue("MATRIZ NORMALIZADA 5");
							cell.setCellStyle(style2);
							cell = row.createCell(19);
							cell.setCellValue("MATRIZ NORMALIZADA 6");
							cell.setCellStyle(style2);
							cell = row.createCell(20);
							cell.setCellValue("MATRIZ NORMALIZADA 7");
							cell.setCellStyle(style2);

							cell = row.createCell(21);
							cell.setCellValue("VECTOR PROMEDIO");
							cell.setCellStyle(style2);
							cell = row.createCell(22);
							cell.setCellValue("RELACIONCONSISTENCIA");
							cell.setCellStyle(style2);
							cell = row.createCell(23);
							cell.setCellValue("DATANALISISGERARQUICOSUBCRITERIOID");
							cell.setCellStyle(style2);

							int pos_i = 2;

							for (AnalisisJerarquicoDTO reporteDTO : data) {

								row = sheet.createRow(pos_i);
								cell = row.createCell(0);
								cell.setCellValue(reporteDTO.getProyecto_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(1);
								cell.setCellValue(reporteDTO.getAlternativa_sta_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(2);
								cell.setCellValue(reporteDTO.getNom_alternativa());
								cell.setCellStyle(style);
								cell = row.createCell(3);
								cell.setCellValue(reporteDTO.getCriterio_seleccion_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(4);
								cell.setCellValue(reporteDTO.getNom_criterio());
								cell.setCellStyle(style);
								cell = row.createCell(5);
								cell.setCellValue(reporteDTO.getSub_criterio_seleccion_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(6);
								cell.setCellValue(reporteDTO.getNom_subcriterio());
								cell.setCellStyle(style);
								cell = row.createCell(7);
								cell.setCellValue(reporteDTO.getAlt1().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(8);
								cell.setCellValue(reporteDTO.getAlt2().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(9);
								cell.setCellValue(reporteDTO.getAlt3().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(10);
								cell.setCellValue(reporteDTO.getAlt4().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(11);
								cell.setCellValue(reporteDTO.getAlt5().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(12);
								cell.setCellValue(reporteDTO.getAlt6().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(13);
								cell.setCellValue(reporteDTO.getAlt7().doubleValue());
								cell.setCellStyle(style);

								cell = row.createCell(14);
								cell.setCellValue(reporteDTO.getMtz1().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(15);
								cell.setCellValue(reporteDTO.getMtz2().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(16);
								cell.setCellValue(reporteDTO.getMtz3().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(17);
								cell.setCellValue(reporteDTO.getMtz4().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(18);
								cell.setCellValue(reporteDTO.getMtz5().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(19);
								cell.setCellValue(reporteDTO.getMtz6().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(20);
								cell.setCellValue(reporteDTO.getMtz7().doubleValue());
								cell.setCellStyle(style);

								cell = row.createCell(21);
								cell.setCellValue(reporteDTO.getVector_promedio().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(22);
								cell.setCellValue(reporteDTO.getRelacion_consistencia().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(23);
								cell.setCellValue(reporteDTO.getDat_analisis_jerarquico_subcriterio_id().longValue());
								cell.setCellStyle(style);

								pos_i++;

							}
						} else {

							context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Lo sentimos!",
									"No existe informacion asociada a los criterios de busqueda seleccionados "));
						}

					}
					if (cantidadAlternativas == 8) {
						if (data != null) {

							cell = row.createCell(0);
							cell.setCellValue("PROYECTOID");
							cell.setCellStyle(style2);
							cell = row.createCell(1);
							cell.setCellValue("ALTERNATIVASTAID");
							cell.setCellStyle(style2);
							cell = row.createCell(2);
							cell.setCellValue("ALTERNATIVA");
							cell.setCellStyle(style2);
							cell = row.createCell(3);
							cell.setCellValue("CRITERIOSELECCIONID");
							cell.setCellStyle(style2);
							cell = row.createCell(4);
							cell.setCellValue("CRITERIO SELECCION");
							cell.setCellStyle(style2);
							cell = row.createCell(5);
							cell.setCellValue("SUBCRITERIOSELECCIONID");
							cell.setCellStyle(style2);
							cell = row.createCell(6);
							cell.setCellValue("SUBCRITERIO SELECCION");
							cell.setCellStyle(style2);
							cell = row.createCell(7);
							cell.setCellValue("ALTERNATIVA 1");
							cell.setCellStyle(style2);
							cell = row.createCell(8);
							cell.setCellValue("ALTERNATIVA 2");
							cell.setCellStyle(style2);
							cell = row.createCell(9);
							cell.setCellValue("ALTERNATIVA 3");
							cell.setCellStyle(style2);
							cell = row.createCell(10);
							cell.setCellValue("ALTERNATIVA 4");
							cell.setCellStyle(style2);
							cell = row.createCell(11);
							cell.setCellValue("ALTERNATIVA 5");
							cell.setCellStyle(style2);
							cell = row.createCell(12);
							cell.setCellValue("ALTERNATIVA 6");
							cell.setCellStyle(style2);
							cell = row.createCell(13);
							cell.setCellValue("ALTERNATIVA 7");
							cell.setCellStyle(style2);

							cell = row.createCell(14);
							cell.setCellValue("ALTERNATIVA 8");
							cell.setCellStyle(style2);

							cell = row.createCell(15);
							cell.setCellValue("MATRIZ NORMALIZADA 1");
							cell.setCellStyle(style2);
							cell = row.createCell(16);
							cell.setCellValue("MATRIZ NORMALIZADA 2");
							cell.setCellStyle(style2);
							cell = row.createCell(17);
							cell.setCellValue("MATRIZ NORMALIZADA 3");
							cell.setCellStyle(style2);
							cell = row.createCell(18);
							cell.setCellValue("MATRIZ NORMALIZADA 4");
							cell.setCellStyle(style2);
							cell = row.createCell(19);
							cell.setCellValue("MATRIZ NORMALIZADA 5");
							cell.setCellStyle(style2);
							cell = row.createCell(20);
							cell.setCellValue("MATRIZ NORMALIZADA 6");
							cell.setCellStyle(style2);
							cell = row.createCell(21);
							cell.setCellValue("MATRIZ NORMALIZADA 7");
							cell.setCellStyle(style2);
							cell = row.createCell(22);
							cell.setCellValue("MATRIZ NORMALIZADA 8");
							cell.setCellStyle(style2);

							cell = row.createCell(23);
							cell.setCellValue("VECTOR PROMEDIO");
							cell.setCellStyle(style2);
							cell = row.createCell(24);
							cell.setCellValue("RELACIONCONSISTENCIA");
							cell.setCellStyle(style2);
							cell = row.createCell(25);
							cell.setCellValue("DATANALISISGERARQUICOSUBCRITERIOID");
							cell.setCellStyle(style2);

							int pos_i = 2;

							for (AnalisisJerarquicoDTO reporteDTO : data) {

								row = sheet.createRow(pos_i);
								cell = row.createCell(0);
								cell.setCellValue(reporteDTO.getProyecto_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(1);
								cell.setCellValue(reporteDTO.getAlternativa_sta_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(2);
								cell.setCellValue(reporteDTO.getNom_alternativa());
								cell.setCellStyle(style);
								cell = row.createCell(3);
								cell.setCellValue(reporteDTO.getCriterio_seleccion_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(4);
								cell.setCellValue(reporteDTO.getNom_criterio());
								cell.setCellStyle(style);
								cell = row.createCell(5);
								cell.setCellValue(reporteDTO.getSub_criterio_seleccion_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(6);
								cell.setCellValue(reporteDTO.getNom_subcriterio());
								cell.setCellStyle(style);
								cell = row.createCell(7);
								cell.setCellValue(reporteDTO.getAlt1().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(8);
								cell.setCellValue(reporteDTO.getAlt2().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(9);
								cell.setCellValue(reporteDTO.getAlt3().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(10);
								cell.setCellValue(reporteDTO.getAlt4().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(11);
								cell.setCellValue(reporteDTO.getAlt5().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(12);
								cell.setCellValue(reporteDTO.getAlt6().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(13);
								cell.setCellValue(reporteDTO.getAlt7().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(14);
								cell.setCellValue(reporteDTO.getAlt8().doubleValue());
								cell.setCellStyle(style);

								cell = row.createCell(15);
								cell.setCellValue(reporteDTO.getMtz1().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(16);
								cell.setCellValue(reporteDTO.getMtz2().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(17);
								cell.setCellValue(reporteDTO.getMtz3().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(18);
								cell.setCellValue(reporteDTO.getMtz4().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(19);
								cell.setCellValue(reporteDTO.getMtz5().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(20);
								cell.setCellValue(reporteDTO.getMtz6().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(21);
								cell.setCellValue(reporteDTO.getMtz7().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(22);
								cell.setCellValue(reporteDTO.getMtz8().doubleValue());
								cell.setCellStyle(style);

								cell = row.createCell(23);
								cell.setCellValue(reporteDTO.getVector_promedio().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(24);
								cell.setCellValue(reporteDTO.getRelacion_consistencia().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(25);
								cell.setCellValue(reporteDTO.getDat_analisis_jerarquico_subcriterio_id().longValue());
								cell.setCellStyle(style);

								pos_i++;

							}
						} else {

							context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Lo sentimos!",
									"No existe informacion asociada a los criterios de busqueda seleccionados "));
						}

					}
					if (cantidadAlternativas == 9) {
						if (data != null) {

							cell = row.createCell(0);
							cell.setCellValue("PROYECTOID");
							cell.setCellStyle(style2);
							cell = row.createCell(1);
							cell.setCellValue("ALTERNATIVASTAID");
							cell.setCellStyle(style2);
							cell = row.createCell(2);
							cell.setCellValue("ALTERNATIVA");
							cell.setCellStyle(style2);
							cell = row.createCell(3);
							cell.setCellValue("CRITERIOSELECCIONID");
							cell.setCellStyle(style2);
							cell = row.createCell(4);
							cell.setCellValue("CRITERIO SELECCION");
							cell.setCellStyle(style2);
							cell = row.createCell(5);
							cell.setCellValue("SUBCRITERIOSELECCIONID");
							cell.setCellStyle(style2);
							cell = row.createCell(6);
							cell.setCellValue("SUBCRITERIO SELECCION");
							cell.setCellStyle(style2);
							cell = row.createCell(7);
							cell.setCellValue("ALTERNATIVA 1");
							cell.setCellStyle(style2);
							cell = row.createCell(8);
							cell.setCellValue("ALTERNATIVA 2");
							cell.setCellStyle(style2);
							cell = row.createCell(9);
							cell.setCellValue("ALTERNATIVA 3");
							cell.setCellStyle(style2);
							cell = row.createCell(10);
							cell.setCellValue("ALTERNATIVA 4");
							cell.setCellStyle(style2);
							cell = row.createCell(11);
							cell.setCellValue("ALTERNATIVA 5");
							cell.setCellStyle(style2);
							cell = row.createCell(12);
							cell.setCellValue("ALTERNATIVA 6");
							cell.setCellStyle(style2);
							cell = row.createCell(13);
							cell.setCellValue("ALTERNATIVA 7");
							cell.setCellStyle(style2);

							cell = row.createCell(14);
							cell.setCellValue("ALTERNATIVA 8");
							cell.setCellStyle(style2);
							cell = row.createCell(15);
							cell.setCellValue("ALTERNATIVA 9");
							cell.setCellStyle(style2);

							cell = row.createCell(16);
							cell.setCellValue("MATRIZ NORMALIZADA 1");
							cell.setCellStyle(style2);
							cell = row.createCell(17);
							cell.setCellValue("MATRIZ NORMALIZADA 2");
							cell.setCellStyle(style2);
							cell = row.createCell(18);
							cell.setCellValue("MATRIZ NORMALIZADA 3");
							cell.setCellStyle(style2);
							cell = row.createCell(19);
							cell.setCellValue("MATRIZ NORMALIZADA 4");
							cell.setCellStyle(style2);
							cell = row.createCell(20);
							cell.setCellValue("MATRIZ NORMALIZADA 5");
							cell.setCellStyle(style2);
							cell = row.createCell(21);
							cell.setCellValue("MATRIZ NORMALIZADA 6");
							cell.setCellStyle(style2);
							cell = row.createCell(22);
							cell.setCellValue("MATRIZ NORMALIZADA 7");
							cell.setCellStyle(style2);
							cell = row.createCell(23);
							cell.setCellValue("MATRIZ NORMALIZADA 8");
							cell.setCellStyle(style2);
							cell = row.createCell(24);
							cell.setCellValue("MATRIZ NORMALIZADA 9");
							cell.setCellStyle(style2);

							cell = row.createCell(25);
							cell.setCellValue("VECTOR PROMEDIO");
							cell.setCellStyle(style2);
							cell = row.createCell(26);
							cell.setCellValue("RELACIONCONSISTENCIA");
							cell.setCellStyle(style2);
							cell = row.createCell(27);
							cell.setCellValue("DATANALISISGERARQUICOSUBCRITERIOID");
							cell.setCellStyle(style2);

							int pos_i = 2;

							for (AnalisisJerarquicoDTO reporteDTO : data) {

								row = sheet.createRow(pos_i);
								cell = row.createCell(0);
								cell.setCellValue(reporteDTO.getProyecto_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(1);
								cell.setCellValue(reporteDTO.getAlternativa_sta_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(2);
								cell.setCellValue(reporteDTO.getNom_alternativa());
								cell.setCellStyle(style);
								cell = row.createCell(3);
								cell.setCellValue(reporteDTO.getCriterio_seleccion_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(4);
								cell.setCellValue(reporteDTO.getNom_criterio());
								cell.setCellStyle(style);
								cell = row.createCell(5);
								cell.setCellValue(reporteDTO.getSub_criterio_seleccion_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(6);
								cell.setCellValue(reporteDTO.getNom_subcriterio());
								cell.setCellStyle(style);
								cell = row.createCell(7);
								cell.setCellValue(reporteDTO.getAlt1().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(8);
								cell.setCellValue(reporteDTO.getAlt2().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(9);
								cell.setCellValue(reporteDTO.getAlt3().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(10);
								cell.setCellValue(reporteDTO.getAlt4().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(11);
								cell.setCellValue(reporteDTO.getAlt5().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(12);
								cell.setCellValue(reporteDTO.getAlt6().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(13);
								cell.setCellValue(reporteDTO.getAlt7().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(14);
								cell.setCellValue(reporteDTO.getAlt8().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(15);
								cell.setCellValue(reporteDTO.getAlt9().doubleValue());
								cell.setCellStyle(style);

								cell = row.createCell(16);
								cell.setCellValue(reporteDTO.getMtz1().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(17);
								cell.setCellValue(reporteDTO.getMtz2().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(18);
								cell.setCellValue(reporteDTO.getMtz3().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(19);
								cell.setCellValue(reporteDTO.getMtz4().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(20);
								cell.setCellValue(reporteDTO.getMtz5().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(21);
								cell.setCellValue(reporteDTO.getMtz6().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(22);
								cell.setCellValue(reporteDTO.getMtz7().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(23);
								cell.setCellValue(reporteDTO.getMtz8().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(24);
								cell.setCellValue(reporteDTO.getMtz9().doubleValue());
								cell.setCellStyle(style);

								cell = row.createCell(25);
								cell.setCellValue(reporteDTO.getVector_promedio().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(26);
								cell.setCellValue(reporteDTO.getRelacion_consistencia().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(27);
								cell.setCellValue(reporteDTO.getDat_analisis_jerarquico_subcriterio_id().longValue());
								cell.setCellStyle(style);

								pos_i++;

							}
						} else {

							context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Lo sentimos!",
									"No existe informacion asociada a los criterios de busqueda seleccionados "));
						}

					}
					if (cantidadAlternativas == 10) {
						if (data != null) {

							cell = row.createCell(0);
							cell.setCellValue("PROYECTOID");
							cell.setCellStyle(style2);
							cell = row.createCell(1);
							cell.setCellValue("ALTERNATIVASTAID");
							cell.setCellStyle(style2);
							cell = row.createCell(2);
							cell.setCellValue("ALTERNATIVA");
							cell.setCellStyle(style2);
							cell = row.createCell(3);
							cell.setCellValue("CRITERIOSELECCIONID");
							cell.setCellStyle(style2);
							cell = row.createCell(4);
							cell.setCellValue("CRITERIO SELECCION");
							cell.setCellStyle(style2);
							cell = row.createCell(5);
							cell.setCellValue("SUBCRITERIOSELECCIONID");
							cell.setCellStyle(style2);
							cell = row.createCell(6);
							cell.setCellValue("SUBCRITERIO SELECCION");
							cell.setCellStyle(style2);
							cell = row.createCell(7);
							cell.setCellValue("ALTERNATIVA 1");
							cell.setCellStyle(style2);
							cell = row.createCell(8);
							cell.setCellValue("ALTERNATIVA 2");
							cell.setCellStyle(style2);
							cell = row.createCell(9);
							cell.setCellValue("ALTERNATIVA 3");
							cell.setCellStyle(style2);
							cell = row.createCell(10);
							cell.setCellValue("ALTERNATIVA 4");
							cell.setCellStyle(style2);
							cell = row.createCell(11);
							cell.setCellValue("ALTERNATIVA 5");
							cell.setCellStyle(style2);
							cell = row.createCell(12);
							cell.setCellValue("ALTERNATIVA 6");
							cell.setCellStyle(style2);
							cell = row.createCell(13);
							cell.setCellValue("ALTERNATIVA 7");
							cell.setCellStyle(style2);

							cell = row.createCell(14);
							cell.setCellValue("ALTERNATIVA 8");
							cell.setCellStyle(style2);
							cell = row.createCell(15);
							cell.setCellValue("ALTERNATIVA 9");
							cell.setCellStyle(style2);
							cell = row.createCell(16);
							cell.setCellValue("ALTERNATIVA 10");
							cell.setCellStyle(style2);

							cell = row.createCell(17);
							cell.setCellValue("MATRIZ NORMALIZADA 1");
							cell.setCellStyle(style2);
							cell = row.createCell(18);
							cell.setCellValue("MATRIZ NORMALIZADA 2");
							cell.setCellStyle(style2);
							cell = row.createCell(19);
							cell.setCellValue("MATRIZ NORMALIZADA 3");
							cell.setCellStyle(style2);
							cell = row.createCell(20);
							cell.setCellValue("MATRIZ NORMALIZADA 4");
							cell.setCellStyle(style2);
							cell = row.createCell(21);
							cell.setCellValue("MATRIZ NORMALIZADA 5");
							cell.setCellStyle(style2);
							cell = row.createCell(22);
							cell.setCellValue("MATRIZ NORMALIZADA 6");
							cell.setCellStyle(style2);
							cell = row.createCell(23);
							cell.setCellValue("MATRIZ NORMALIZADA 7");
							cell.setCellStyle(style2);
							cell = row.createCell(24);
							cell.setCellValue("MATRIZ NORMALIZADA 8");
							cell.setCellStyle(style2);
							cell = row.createCell(25);
							cell.setCellValue("MATRIZ NORMALIZADA 9");
							cell.setCellStyle(style2);
							cell = row.createCell(26);
							cell.setCellValue("MATRIZ NORMALIZADA 10");
							cell.setCellStyle(style2);

							cell = row.createCell(27);
							cell.setCellValue("VECTOR PROMEDIO");
							cell.setCellStyle(style2);
							cell = row.createCell(28);
							cell.setCellValue("RELACIONCONSISTENCIA");
							cell.setCellStyle(style2);
							cell = row.createCell(29);
							cell.setCellValue("DATANALISISGERARQUICOSUBCRITERIOID");
							cell.setCellStyle(style2);

							int pos_i = 2;

							for (AnalisisJerarquicoDTO reporteDTO : data) {

								row = sheet.createRow(pos_i);
								cell = row.createCell(0);
								cell.setCellValue(reporteDTO.getProyecto_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(1);
								cell.setCellValue(reporteDTO.getAlternativa_sta_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(2);
								cell.setCellValue(reporteDTO.getNom_alternativa());
								cell.setCellStyle(style);
								cell = row.createCell(3);
								cell.setCellValue(reporteDTO.getCriterio_seleccion_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(4);
								cell.setCellValue(reporteDTO.getNom_criterio());
								cell.setCellStyle(style);
								cell = row.createCell(5);
								cell.setCellValue(reporteDTO.getSub_criterio_seleccion_id().longValue());
								cell.setCellStyle(style);
								cell = row.createCell(6);
								cell.setCellValue(reporteDTO.getNom_subcriterio());
								cell.setCellStyle(style);
								cell = row.createCell(7);
								cell.setCellValue(reporteDTO.getAlt1().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(8);
								cell.setCellValue(reporteDTO.getAlt2().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(9);
								cell.setCellValue(reporteDTO.getAlt3().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(10);
								cell.setCellValue(reporteDTO.getAlt4().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(11);
								cell.setCellValue(reporteDTO.getAlt5().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(12);
								cell.setCellValue(reporteDTO.getAlt6().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(13);
								cell.setCellValue(reporteDTO.getAlt7().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(14);
								cell.setCellValue(reporteDTO.getAlt8().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(15);
								cell.setCellValue(reporteDTO.getAlt9().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(16);
								cell.setCellValue(reporteDTO.getAlt10().doubleValue());
								cell.setCellStyle(style);

								cell = row.createCell(17);
								cell.setCellValue(reporteDTO.getMtz1().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(18);
								cell.setCellValue(reporteDTO.getMtz2().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(19);
								cell.setCellValue(reporteDTO.getMtz3().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(20);
								cell.setCellValue(reporteDTO.getMtz4().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(21);
								cell.setCellValue(reporteDTO.getMtz5().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(22);
								cell.setCellValue(reporteDTO.getMtz6().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(23);
								cell.setCellValue(reporteDTO.getMtz7().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(24);
								cell.setCellValue(reporteDTO.getMtz8().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(25);
								cell.setCellValue(reporteDTO.getMtz9().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(26);
								cell.setCellValue(reporteDTO.getMtz10().doubleValue());
								cell.setCellStyle(style);

								cell = row.createCell(27);
								cell.setCellValue(reporteDTO.getVector_promedio().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(28);
								cell.setCellValue(reporteDTO.getRelacion_consistencia().doubleValue());
								cell.setCellStyle(style);
								cell = row.createCell(29);
								cell.setCellValue(reporteDTO.getDat_analisis_jerarquico_subcriterio_id().longValue());
								cell.setCellStyle(style);

								pos_i++;

							}
						} else {

							context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Lo sentimos!",
									"No existe informacion asociada a los criterios de busqueda seleccionados "));
						}
					}

					int numFilas = data.size() + 1;

					for (int i = 0; i < numFilas; i++) {
						sheet.autoSizeColumn(i);
					}

					String rutaDescarga = servletContext.getRealPath("") + File.separator + "tmp_reportes"
							+ File.separator;
					FileOutputStream os = new FileOutputStream(new File(rutaDescarga + excelSalida.getName()));

					book.write(os);
					System.out.println("Writing on Excel file Finished ...");

					os.close();
					book.close();
					fis.close();

					stream = ((ServletContext) FacesContext.getCurrentInstance().getExternalContext().getContext())
							.getResourceAsStream("/tmp_reportes/" + excelSalida.getName());

					file = new DefaultStreamedContent(stream, "application/xlsx", "DatosAnalisisJerarquico.xlsx");

					context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Proceso Exitoso",
							"El informe se ha generado con exito, ahora puedes Descargar el informe"));

					visible = "visible";
					disableButton = "false";

				} catch (Exception e) {

					e.printStackTrace();

					context.addMessage(null,
							new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Error: " + e.getMessage()));
				}

			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return "";

	}

	public void cargarColumnas() {

		try {

			Long proyectoid = FacesUtils.checkLong(txtProyectoId);

			Object[] condicion = { "proyecto.proyectoId", true, proyectoid, "=" };
			List<ProyectoAlternativaSta> lista = (proyectoid != null)
					? businessDelegatorView.findByCriteriaInProyectoAlternativaSta(condicion, null, null)
					: null;

			if (lista != null && lista.size() > 0) {
				for (int i = 1; i <= lista.size(); i++) {
					columnTemplate += "alternativa" + i + " ";
					variableMatriz += "mtzNormalizada" + i + " ";
				}
			}

			String[] columnVarKeys = columnTemplate.split(" ");
			columnsVar = new ArrayList<ColumnModel>();

			for (String columnVarKey : columnVarKeys) {
				String key = columnVarKey.trim();

				if (VALID_COLUMN_KEYS.contains(key)) {
					columnsVar.add(new ColumnModel(columnVarKey.toUpperCase(), columnVarKey));
				}
			}

			String[] columnMtzKeys = variableMatriz.split(" ");
			columnsMtz = new ArrayList<ColumnModel>();

			for (String columnMtzKey : columnMtzKeys) {
				String key = columnMtzKey.trim();

				if (VALID_COLUMN_KEYS.contains(key)) {
					columnsMtz.add(new ColumnModel(columnMtzKey.toUpperCase(), columnMtzKey));
				}
			}

			columnTemplate = columnTemplate + variableMatriz;

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static List<String> getValidColumnKeys() {
		return VALID_COLUMN_KEYS;
	}

	public String getColumnTemplate() {
		return columnTemplate;
	}

	public String getVariableMatriz() {
		return variableMatriz;
	}

	public List<ColumnModel> getColumnsVar() {
		return columnsVar;
	}

	public List<ColumnModel> getColumnsMtz() {
		return columnsMtz;
	}

	public List<AnalisisJerarquicoDTO> getFilteredData() {
		return filteredData;
	}

	
	
	public List<DatAnalisisJerarquicoSubcriterioDTO> getDataDetalle() {
	return dataDetalle;
	}

	public DatAnalisisJerarquicoSubcriterio getEntityDetalle() {
		return entityDetalle;
	}

	public StreamedContent getFile() {
		return file;
	}

	public String getVisible() {
		return visible;
	}

	public String getDisableButton() {
		return disableButton;
	}

	public CommandButton getBtnConsultar() {
		return btnConsultar;
	}

	public void setColumnTemplate(String columnTemplate) {
		this.columnTemplate = columnTemplate;
	}

	public void setVariableMatriz(String variableMatriz) {
		this.variableMatriz = variableMatriz;
	}

	public void setColumnsVar(List<ColumnModel> columnsVar) {
		this.columnsVar = columnsVar;
	}

	public void setColumnsMtz(List<ColumnModel> columnsMtz) {
		this.columnsMtz = columnsMtz;
	}

	public void setFilteredData(List<AnalisisJerarquicoDTO> filteredData) {
		this.filteredData = filteredData;
	}

	public void setDataDetalle(List<DatAnalisisJerarquicoSubcriterioDTO> dataDetalle) {
		this.dataDetalle = dataDetalle;
	}

	public void setEntityDetalle(DatAnalisisJerarquicoSubcriterio entityDetalle) {
		this.entityDetalle = entityDetalle;
	}

	public void setFile(StreamedContent file) {
		this.file = file;
	}

	public void setVisible(String visible) {
		this.visible = visible;
	}

	public void setDisableButton(String disableButton) {
		this.disableButton = disableButton;
	}

	public void setBtnConsultar(CommandButton btnConsultar) {
		this.btnConsultar = btnConsultar;
	}

	public String borrarAnalisisJerarquico(ActionEvent evt) {
		selectedProyecto = (ProyectoDTO) (evt.getComponent().getAttributes().get("selectedProyecto"));
		try {

			Long id = selectedProyecto.getProyectoId();
			Object[] condicion = { "proyectoId", true, id, "=" };
			List<Proyecto> lista = (id != null) ? businessDelegatorView.findByCriteriaInProyecto(condicion, null, null)
					: null;
			if (lista != null && lista.size() > 0) {
				entity = lista.get(0);

				Object[] condicionDetalle = { "proyecto.proyectoId", true, id, "=" };
				List<DatAnalisisJerarquicoSubcriterio> listaAnalisis = (id != null)
						? businessDelegatorView.findByCriteriaInDatAnalisisJerarquicoSubcriterio(condicionDetalle, null,
								null)
						: null;

				if (listaAnalisis != null && listaAnalisis.size() > 0) {
					for (int i = 0; i < listaAnalisis.size(); i++) {
						DatAnalisisJerarquicoSubcriterio entityDet = listaAnalisis.get(i);
						businessDelegatorView.deleteDatAnalisisJerarquicoSubcriterio(entityDet);
					}

				}
				
				Object[] condicionDetalleCriterio = { "proyecto.proyectoId", true, id, "=" };
				List<DatAnalisisJerarquicoEvalCriterio> listaAnalisisCriterio = (id != null)
						? businessDelegatorView.findByCriteriaInDatAnalisisJerarquicoEvalCriterio(condicionDetalleCriterio, null,
								null)
						: null;
				if (listaAnalisisCriterio != null && listaAnalisisCriterio.size() > 0) {
					for (int i = 0; i < listaAnalisisCriterio.size(); i++) {
						DatAnalisisJerarquicoEvalCriterio entityDetCriterio = listaAnalisisCriterio.get(i);
						businessDelegatorView.deleteDatAnalisisJerarquicoEvalCriterio(entityDetCriterio);
					}

				}
				

			}
			FacesContext context = FacesContext.getCurrentInstance();
			context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO,
					"Fueron eliminados los datos de  análisis asociados al proyecto", " "));

		} catch (Exception e) {
			entity = null;
		}

		return "";
	}

	public void action_dialogPesos() {
		visibleDialog = "true";
	}

	public String getVisibleDialog() {
		return visibleDialog;
	}

	public void setVisibleDialog(String visibleDialog) {
		this.visibleDialog = visibleDialog;
	}

	public String getModificarValores() {
		return modificarValores;
	}

	public void setModificarValores(String modificarValores) {
		this.modificarValores = modificarValores;
	}

	/****************** evaluación por criterio de selección ***/

	public void cargarAnalisisJerarquicoEvalCriteiro(ActionEvent evt) {

		selectedProyecto = (ProyectoDTO) (evt.getComponent().getAttributes().get("selectedProyecto"));
		columnTemplateCriterio = "";
		variableMatrizCriterio = "";

		try {

			Long proyectoid = FacesUtils.checkLong(txtProyectoId2);
		//	Long criterioSeleccionid = FacesUtils.checkLong(txtCriterioSeleccion);
			if (proyectoid != null) {

				filteredDataCriterio = businessDelegatorView.analisisJerarquicoEvalCriterio(proyectoid);
				FacesContext context = FacesContext.getCurrentInstance();
				context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO,
						"Proceso exitoso, diríjase a la pestaña Análisis jerárquico de alternativas y presione Clic en el botón **Refrescar tabla**",
						" "));

				crearNuevosRegistrosEvalCriterio(proyectoid);

				cargarColumnasCriterio();

			} else {

				data = null;
				columnsVarCriterio = null;
				columnsMtzCriterio = null;
				columnTemplateCriterio = "";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void crearNuevosRegistrosEvalCriterio(Long proyectoId) throws Exception {

		Object[] condicion = { "proyecto.proyectoId", true, proyectoId, "=" };
		List<DatAnalisisJerarquicoEvalCriterio> lista = businessDelegatorView
				.findByCriteriaInDatAnalisisJerarquicoEvalCriterio(condicion, null, null);

		if (lista == null || lista.isEmpty() == true) {

			if (filteredDataCriterio != null && filteredDataCriterio.isEmpty() != true) {

				for (AnalisisJerarquicoEvalCriterioDTO data : filteredDataCriterio) {

					DatAnalisisJerarquicoEvalCriterio entity = new DatAnalisisJerarquicoEvalCriterio();

					entity.setProyecto(businessDelegatorView.getProyecto(data.getProyecto_id().longValue()));
					if(data.getCriterio_seleccion_id().longValue()!=0) {
					entity.setCriterioSeleccion(
							businessDelegatorView.getCriterioSeleccion(data.getCriterio_seleccion_id().longValue()));
					}
					if(data.getSub_criterio_seleccion_id().longValue()!=0) {
						entity.setSubCriterioSeleccion(
								businessDelegatorView.getSubCriterioSeleccion(data.getSub_criterio_seleccion_id().longValue()));
						}
					
				
					
					  entity.setSubCriterioSeleccion(businessDelegatorView
					  .getSubCriterioSeleccion(data.getSub_criterio_seleccion_id().longValue()));
					 
					entity.setCompania(Long.parseLong(getCompaniaIdSession()));
					entity.setFechaCreacion(new Date());
					entity.setEstado("A");
					entity.setUsuarioDigitacion(Long.parseLong(getUsuarioIdSession()));
					entity.setVariable1(data.getCriterio1().doubleValue());
					entity.setVariable2(data.getCriterio2().doubleValue());
					entity.setVariable3(data.getCriterio3().doubleValue());
					entity.setVariable4(data.getCriterio4().doubleValue());
					entity.setVariable5(data.getCriterio5().doubleValue());
					entity.setVariable6(data.getCriterio6().doubleValue());
					entity.setVariable7(data.getCriterio7().doubleValue());
					entity.setVariable8(data.getCriterio8().doubleValue());
					entity.setVariable9(data.getCriterio9().doubleValue());
					entity.setVariable10(data.getCriterio10().doubleValue());
					entity.setVariable11(data.getCriterio11().doubleValue());
					entity.setVariable12(data.getCriterio12().doubleValue());
					entity.setVariable13(data.getCriterio13().doubleValue());
					entity.setVariable14(data.getCriterio14().doubleValue());
					entity.setVariable15(data.getCriterio15().doubleValue());
					entity.setVariable16(data.getCriterio16().doubleValue());
					entity.setVariable17(data.getCriterio17().doubleValue());
					entity.setVariable18(data.getCriterio18().doubleValue());
					entity.setVariable19(data.getCriterio19().doubleValue());
					entity.setVariable20(data.getCriterio20().doubleValue());
					entity.setMatrizNormalizada1(data.getMtz1().doubleValue());
					entity.setMatrizNormalizada2(data.getMtz2().doubleValue());
					entity.setMatrizNormalizada3(data.getMtz3().doubleValue());
					entity.setMatrizNormalizada4(data.getMtz4().doubleValue());
					entity.setMatrizNormalizada5(data.getMtz5().doubleValue());
					entity.setMatrizNormalizada6(data.getMtz6().doubleValue());
					entity.setMatrizNormalizada7(data.getMtz7().doubleValue());
					entity.setMatrizNormalizada8(data.getMtz8().doubleValue());
					entity.setMatrizNormalizada9(data.getMtz9().doubleValue());
					entity.setMatrizNormalizada10(data.getMtz10().doubleValue());
					entity.setMatrizNormalizada11(data.getMtz11().doubleValue());
					entity.setMatrizNormalizada12(data.getMtz12().doubleValue());
					entity.setMatrizNormalizada13(data.getMtz13().doubleValue());
					entity.setMatrizNormalizada14(data.getMtz14().doubleValue());
					entity.setMatrizNormalizada15(data.getMtz15().doubleValue());
					entity.setMatrizNormalizada16(data.getMtz16().doubleValue());
					entity.setMatrizNormalizada17(data.getMtz17().doubleValue());
					entity.setMatrizNormalizada18(data.getMtz18().doubleValue());
					entity.setMatrizNormalizada19(data.getMtz19().doubleValue());
					entity.setMatrizNormalizada20(data.getMtz20().doubleValue());
					entity.setVectorPromedio(0.0);
					entity.setRelacionConsistencia(0.0);

					entity.setSecuencia(data.getSecuencia().longValue());
					entity.setTipoValor(data.getTipoValor());
					businessDelegatorView.saveDatAnalisisJerarquicoEvalCriterio(entity);
					btnConsultarCriterio.setDisabled(true);
					//txtCriterioSeleccion.setDisabled(false);
				}
			}
		}

		

	}

	 public void cellEditCriterio(CellEditEvent event) throws Exception {
		selectedDetalleCriterio = (DatAnalisisJerarquicoEvalCriterioDTO) (event.getComponent().getAttributes()
				.get("selectedDetalleCriterio"));

		Long proyectoId = FacesUtils.checkLong(txtProyectoId2);
	//	Long criterioSeleccionid = FacesUtils.checkLong(txtCriterioSeleccion);
		Long datAnalisisJerarquicoEvalCriterioId = selectedDetalleCriterio.getDatAnalisisJerarquicoEvalCriterioId();
		Double suma = 0.0;
		Double matriz = 0.0;

		if (selectedDetalleCriterio != null) {

			String columnaCell = event.getColumn().getHeaderText();
			Object oldValue = event.getOldValue();
			Object newValue = event.getNewValue();

			DatAnalisisJerarquicoEvalCriterio detalleAnalisis = businessDelegatorView
					.getDatAnalisisJerarquicoEvalCriterio(datAnalisisJerarquicoEvalCriterioId);
			
			detalleAnalisis.setVariable1(selectedDetalleCriterio.getVariable1());
			detalleAnalisis.setVariable1(selectedDetalleCriterio.getVariable1().doubleValue());
			detalleAnalisis.setVariable2(selectedDetalleCriterio.getVariable2().doubleValue());
			detalleAnalisis.setVariable3(selectedDetalleCriterio.getVariable3().doubleValue());
			detalleAnalisis.setVariable4(selectedDetalleCriterio.getVariable4().doubleValue());
			detalleAnalisis.setVariable5(selectedDetalleCriterio.getVariable5().doubleValue());
			detalleAnalisis.setVariable6(selectedDetalleCriterio.getVariable6().doubleValue());
			detalleAnalisis.setVariable7(selectedDetalleCriterio.getVariable7().doubleValue());
			detalleAnalisis.setVariable8(selectedDetalleCriterio.getVariable8().doubleValue());
			detalleAnalisis.setVariable9(selectedDetalleCriterio.getVariable9().doubleValue());
			detalleAnalisis.setVariable10(selectedDetalleCriterio.getVariable10().doubleValue());
			detalleAnalisis.setVariable11(selectedDetalleCriterio.getVariable11().doubleValue());
			detalleAnalisis.setVariable12(selectedDetalleCriterio.getVariable12().doubleValue());
			detalleAnalisis.setVariable13(selectedDetalleCriterio.getVariable13().doubleValue());
			detalleAnalisis.setVariable14(selectedDetalleCriterio.getVariable14().doubleValue());
			detalleAnalisis.setVariable15(selectedDetalleCriterio.getVariable15().doubleValue());
			detalleAnalisis.setVariable16(selectedDetalleCriterio.getVariable16().doubleValue());
			detalleAnalisis.setVariable17(selectedDetalleCriterio.getVariable17().doubleValue());
			detalleAnalisis.setVariable18(selectedDetalleCriterio.getVariable18().doubleValue());
			detalleAnalisis.setVariable19(selectedDetalleCriterio.getVariable19().doubleValue());
			detalleAnalisis.setVariable20(selectedDetalleCriterio.getVariable20().doubleValue());
			
			// detalleAnalisis.setVectorPromedio(0.0);
			// detalleAnalisis.setRelacionConsistencia(0.0);

			businessDelegatorView.updateDatAnalisisJerarquicoEvalCriterio(detalleAnalisis);
			
			Double variableAcum1	=	0.0;
			Double variableAcum2	=	0.0;
			Double variableAcum3	=	0.0;
			Double variableAcum4	=	0.0;
			Double variableAcum5	=	0.0;
			Double variableAcum6	=	0.0;
			Double variableAcum7	=	0.0;
			Double variableAcum8	=	0.0;
			Double variableAcum9	=	0.0;
			Double variableAcum10	=	0.0;
			Double variableAcum11	=	0.0;
			Double variableAcum12	=	0.0;
			Double variableAcum13	=	0.0;
			Double variableAcum14	=	0.0;
			Double variableAcum15	=	0.0;
			Double variableAcum16	=	0.0;
			Double variableAcum17	=	0.0;
			Double variableAcum18	=	0.0;
			Double variableAcum19	=	0.0;
			Double variableAcum20	=	0.0;
			Double variableAcumMtz1	=	0.0;
			Double variableAcumMtz2	=	0.0;
			Double variableAcumMtz3	=	0.0;
			Double variableAcumMtz4	=	0.0;
			Double variableAcumMtz5	=	0.0;
			Double variableAcumMtz6	=	0.0;
			Double variableAcumMtz7	=	0.0;
			Double variableAcumMtz8	=	0.0;
			Double variableAcumMtz9	=	0.0;
			Double variableAcumMtz10	=	0.0;
			Double variableAcumMtz11	=	0.0;
			Double variableAcumMtz12	=	0.0;
			Double variableAcumMtz13	=	0.0;
			Double variableAcumMtz14	=	0.0;
			Double variableAcumMtz15	=	0.0;
			Double variableAcumMtz16	=	0.0;
			Double variableAcumMtz17	=	0.0;
			Double variableAcumMtz18	=	0.0;
			Double variableAcumMtz19	=	0.0;
			Double variableAcumMtz20	=	0.0;
			
			
			Object[] condicionAcumulado = { "proyecto.proyectoId", true, proyectoId, "=",
				//	"criterioSeleccion.criterioSeleccionId", true,
				//	criterioSeleccionid, "=" ,
					"tipoValor", true,  "ACUMULADO",	"=" 
			};
			List<DatAnalisisJerarquicoEvalCriterio> listaDet = businessDelegatorView
					.findByCriteriaInDatAnalisisJerarquicoEvalCriterio(condicionAcumulado, null, null);

			if (listaDet != null && listaDet.size() > 0) {
				DatAnalisisJerarquicoEvalCriterio entityAcumulado = listaDet.get(0);
				
				
				
					Object[] condicionDigitado = { "proyecto.proyectoId", true, proyectoId, "=",
						//	"criterioSeleccion.criterioSeleccionId", true,
						//	criterioSeleccionid, "=" ,
							"tipoValor", true,  "DIGITADO",	 "=" 
					};
					List<DatAnalisisJerarquicoEvalCriterio> listaDetDigitado = businessDelegatorView
							.findByCriteriaInDatAnalisisJerarquicoEvalCriterio(condicionDigitado, null, null);
						if (listaDetDigitado != null && listaDetDigitado.size() > 0) {
							for (DatAnalisisJerarquicoEvalCriterio valor : listaDetDigitado) {
								variableAcum1	+= valor.getVariable1();
								variableAcum2	+= valor.getVariable2();
								variableAcum3	+= valor.getVariable3();
								variableAcum4	+= valor.getVariable4();
								variableAcum5	+= valor.getVariable5();
								variableAcum6	+= valor.getVariable6();
								variableAcum7	+= valor.getVariable7();
								variableAcum8	+= valor.getVariable8();
								variableAcum9	+= valor.getVariable9();
								variableAcum10	+= valor.getVariable10();
								variableAcum11	+= valor.getVariable11();
								variableAcum12	+= valor.getVariable12();
								variableAcum13	+= valor.getVariable13();
								variableAcum14	+= valor.getVariable14();
								variableAcum15	+= valor.getVariable15();
								variableAcum16	+= valor.getVariable16();
								variableAcum17	+= valor.getVariable17();
								variableAcum18	+= valor.getVariable18();
								variableAcum19	+= valor.getVariable19();
								variableAcum20	+= valor.getVariable20();

							}
						}
					
					
						
					entityAcumulado.setVariable1(variableAcum1);
					entityAcumulado.setVariable2(variableAcum2);
					entityAcumulado.setVariable3(variableAcum3);
					entityAcumulado.setVariable4(variableAcum4);
					entityAcumulado.setVariable5(variableAcum5);
					entityAcumulado.setVariable6(variableAcum6);
					entityAcumulado.setVariable7(variableAcum7);
					entityAcumulado.setVariable8(variableAcum8);
					entityAcumulado.setVariable9(variableAcum9);
					entityAcumulado.setVariable10(variableAcum10);
					entityAcumulado.setVariable11(variableAcum11);
					entityAcumulado.setVariable12(variableAcum12);
					entityAcumulado.setVariable13(variableAcum13);
					entityAcumulado.setVariable14(variableAcum14);
					entityAcumulado.setVariable15(variableAcum15);
					entityAcumulado.setVariable16(variableAcum16);
					entityAcumulado.setVariable17(variableAcum17);
					entityAcumulado.setVariable18(variableAcum18);
					entityAcumulado.setVariable19(variableAcum19);
					entityAcumulado.setVariable20(variableAcum20);

					businessDelegatorView.updateDatAnalisisJerarquicoEvalCriterio(entityAcumulado);
				
			}
			
			
			Object[] condicionMatriz = { "proyecto.proyectoId", true, proyectoId, "=",
				//	"criterioSeleccion.criterioSeleccionId", true,
				//	criterioSeleccionid, "=" ,
					"tipoValor", true,  "DIGITADO",	 "=" 
			};
			List<DatAnalisisJerarquicoEvalCriterio> listaCalMatNormalizadora = businessDelegatorView
					.findByCriteriaInDatAnalisisJerarquicoEvalCriterio(condicionMatriz, null, null);
				if (listaCalMatNormalizadora != null && listaCalMatNormalizadora.size() > 0) {
					Double cantRegistos = (double) listaCalMatNormalizadora.size();
					for (DatAnalisisJerarquicoEvalCriterio valor : listaCalMatNormalizadora) {
						
						valor.setMatrizNormalizada1((double) Math.round( (valor.getVariable1().doubleValue() /variableAcum1)*100)/100);
						valor.setMatrizNormalizada2((double) Math.round( (valor.getVariable2().doubleValue()/variableAcum2)*100)/100);
						valor.setMatrizNormalizada3((double) Math.round( (valor.getVariable3().doubleValue()/variableAcum3)*100)/100);
						valor.setMatrizNormalizada4((double) Math.round( (valor.getVariable4().doubleValue()/variableAcum4)*100)/100);
						valor.setMatrizNormalizada5((double) Math.round( (valor.getVariable5().doubleValue()/variableAcum5)*100)/100);
						valor.setMatrizNormalizada6((double) Math.round( (valor.getVariable6().doubleValue()/variableAcum6)*100)/100);
						valor.setMatrizNormalizada7((double) Math.round( (valor.getVariable7().doubleValue()/variableAcum7)*100)/100);
						valor.setMatrizNormalizada8((double) Math.round( (valor.getVariable8().doubleValue()/variableAcum8)*100)/100);
						valor.setMatrizNormalizada9((double) Math.round( (valor.getVariable9().doubleValue()/variableAcum9)*100)/100);
						valor.setMatrizNormalizada10((double) Math.round( (valor.getVariable10().doubleValue()/variableAcum10)*100)/100);
						valor.setMatrizNormalizada11((double) Math.round( (valor.getVariable11().doubleValue()/variableAcum11)*100)/100);
						valor.setMatrizNormalizada12((double) Math.round( (valor.getVariable12().doubleValue()/variableAcum12)*100)/100);
						valor.setMatrizNormalizada13((double) Math.round( (valor.getVariable13().doubleValue()/variableAcum13)*100)/100);
						valor.setMatrizNormalizada14((double) Math.round( (valor.getVariable14().doubleValue()/variableAcum14)*100)/100);
						valor.setMatrizNormalizada15((double) Math.round( (valor.getVariable15().doubleValue()/variableAcum15)*100)/100);
						valor.setMatrizNormalizada16((double) Math.round( (valor.getVariable16().doubleValue()/variableAcum16)*100)/100);
						valor.setMatrizNormalizada17((double) Math.round( (valor.getVariable17().doubleValue()/variableAcum17)*100)/100);
						valor.setMatrizNormalizada18((double) Math.round( (valor.getVariable18().doubleValue()/variableAcum18)*100)/100);
						valor.setMatrizNormalizada19((double) Math.round( (valor.getVariable19().doubleValue()/variableAcum19)*100)/100);
						valor.setMatrizNormalizada20((double) Math.round( (valor.getVariable20().doubleValue()/variableAcum20)*100)/100);
						
					valor.setVectorPromedio(
							(double) Math.round( ((valor.getMatrizNormalizada1() + valor.getMatrizNormalizada2()
							+ valor.getMatrizNormalizada3() + valor.getMatrizNormalizada4()
							+ valor.getMatrizNormalizada5() + valor.getMatrizNormalizada6()
							+ valor.getMatrizNormalizada7() + valor.getMatrizNormalizada8()
							+ valor.getMatrizNormalizada9() + valor.getMatrizNormalizada10()
							+ valor.getMatrizNormalizada11() + valor.getMatrizNormalizada12()
							+ valor.getMatrizNormalizada13() + valor.getMatrizNormalizada14()
							+ valor.getMatrizNormalizada15() + valor.getMatrizNormalizada16()
							+ valor.getMatrizNormalizada17() + valor.getMatrizNormalizada18()
							+ valor.getMatrizNormalizada19() + valor.getMatrizNormalizada20()) / cantRegistos)*100)/100);
					
					businessDelegatorView.updateDatAnalisisJerarquicoEvalCriterio(valor);
					}
				}
				
				
				Object[] condicionAcumuladoMtz = { "proyecto.proyectoId", true, proyectoId, "=",
						"tipoValor", true,  "ACUMULADO",	"=" };
				List<DatAnalisisJerarquicoEvalCriterio> listaMtz = businessDelegatorView
						.findByCriteriaInDatAnalisisJerarquicoEvalCriterio(condicionAcumuladoMtz, null, null);

				if (listaMtz != null && listaMtz.size() > 0) {
					DatAnalisisJerarquicoEvalCriterio entityAcumuladoMtz = listaMtz.get(0);
					
						Object[] condicionDigitadoX = { "proyecto.proyectoId", true, proyectoId, "=",
								"tipoValor", true,  "DIGITADO",	 "=" 
						};
						List<DatAnalisisJerarquicoEvalCriterio> listaDetDigitadoX = businessDelegatorView
								.findByCriteriaInDatAnalisisJerarquicoEvalCriterio(condicionDigitadoX, null, null);
							if (listaDetDigitadoX != null && listaDetDigitadoX.size() > 0) {
								for (DatAnalisisJerarquicoEvalCriterio valor : listaDetDigitadoX) {
									variableAcumMtz1	+= valor.getMatrizNormalizada1();
									variableAcumMtz2	+= valor.getMatrizNormalizada2();
									variableAcumMtz3	+= valor.getMatrizNormalizada3();
									variableAcumMtz4	+= valor.getMatrizNormalizada4();
									variableAcumMtz5	+= valor.getMatrizNormalizada5();
									variableAcumMtz6	+= valor.getMatrizNormalizada6();
									variableAcumMtz7	+= valor.getMatrizNormalizada7();
									variableAcumMtz8	+= valor.getMatrizNormalizada8();
									variableAcumMtz9	+= valor.getMatrizNormalizada9();
									variableAcumMtz10	+= valor.getMatrizNormalizada10();
									variableAcumMtz11	+= valor.getMatrizNormalizada11();
									variableAcumMtz12	+= valor.getMatrizNormalizada12();
									variableAcumMtz13	+= valor.getMatrizNormalizada13();
									variableAcumMtz14	+= valor.getMatrizNormalizada14();
									variableAcumMtz15	+= valor.getMatrizNormalizada15();
									variableAcumMtz16	+= valor.getMatrizNormalizada16();
									variableAcumMtz17	+= valor.getMatrizNormalizada17();
									variableAcumMtz18	+= valor.getMatrizNormalizada18();
									variableAcumMtz19	+= valor.getMatrizNormalizada19();
									variableAcumMtz20	+= valor.getMatrizNormalizada20();

								}
							}
						
						
							
						entityAcumuladoMtz.setMatrizNormalizada1(variableAcumMtz1);
						entityAcumuladoMtz.setMatrizNormalizada2(variableAcumMtz2);
						entityAcumuladoMtz.setMatrizNormalizada3(variableAcumMtz3);
						entityAcumuladoMtz.setMatrizNormalizada4(variableAcumMtz4);
						entityAcumuladoMtz.setMatrizNormalizada5(variableAcumMtz5);
						entityAcumuladoMtz.setMatrizNormalizada6(variableAcumMtz6);
						entityAcumuladoMtz.setMatrizNormalizada7(variableAcumMtz7);
						entityAcumuladoMtz.setMatrizNormalizada8(variableAcumMtz8);
						entityAcumuladoMtz.setMatrizNormalizada9(variableAcumMtz9);
						entityAcumuladoMtz.setMatrizNormalizada10(variableAcumMtz10);
						entityAcumuladoMtz.setMatrizNormalizada11(variableAcumMtz11);
						entityAcumuladoMtz.setMatrizNormalizada12(variableAcumMtz12);
						entityAcumuladoMtz.setMatrizNormalizada13(variableAcumMtz13);
						entityAcumuladoMtz.setMatrizNormalizada14(variableAcumMtz14);
						entityAcumuladoMtz.setMatrizNormalizada15(variableAcumMtz15);
						entityAcumuladoMtz.setMatrizNormalizada16(variableAcumMtz16);
						entityAcumuladoMtz.setMatrizNormalizada17(variableAcumMtz17);
						entityAcumuladoMtz.setMatrizNormalizada18(variableAcumMtz18);
						entityAcumuladoMtz.setMatrizNormalizada19(variableAcumMtz19);
						entityAcumuladoMtz.setMatrizNormalizada20(variableAcumMtz20);

						businessDelegatorView.updateDatAnalisisJerarquicoEvalCriterio(entityAcumuladoMtz);
					
				}
				
		
			selectedDetalleCriterio = null;
			dataDetalleCriterio = null;
			dataDetalleCriterio = businessDelegatorView.getDataDatAnalisisJerarquicoEvalCriterioByProyecto(proyectoId );
			
			variableAcum1	=	0.0;
			variableAcum2	=	0.0;
			variableAcum3	=	0.0;
			variableAcum4	=	0.0;
			variableAcum5	=	0.0;
			variableAcum6	=	0.0;
			variableAcum7	=	0.0;
			variableAcum8	=	0.0;
			variableAcum9	=	0.0;
			variableAcum10	=	0.0;
			variableAcum11	=	0.0;
			variableAcum12	=	0.0;
			variableAcum13	=	0.0;
			variableAcum14	=	0.0;
			variableAcum15	=	0.0;
			variableAcum16	=	0.0;
			variableAcum17	=	0.0;
			variableAcum18	=	0.0;
			variableAcum19	=	0.0;
			variableAcum20	=	0.0;

			variableAcumMtz1	=	0.0;
			variableAcumMtz2	=	0.0;
			variableAcumMtz3	=	0.0;
			variableAcumMtz4	=	0.0;
			variableAcumMtz5	=	0.0;
			variableAcumMtz6	=	0.0;
			variableAcumMtz7	=	0.0;
			variableAcumMtz8	=	0.0;
			variableAcumMtz9	=	0.0;
			variableAcumMtz10	=	0.0;
			variableAcumMtz11	=	0.0;
			variableAcumMtz12	=	0.0;
			variableAcumMtz13	=	0.0;
			variableAcumMtz14	=	0.0;
			variableAcumMtz15	=	0.0;
			variableAcumMtz16	=	0.0;
			variableAcumMtz17	=	0.0;
			variableAcumMtz18	=	0.0;
			variableAcumMtz19	=	0.0;
			variableAcumMtz20	=	0.0;
		 
		}
	}
	

	public void cargarColumnasCriterio() {

		try {

			Long proyectoid = FacesUtils.checkLong(txtProyectoId2);

			Object[] condicionDigitadoX = { "proyecto.proyectoId", true, proyectoid, "=",
							"tipoValor", true,  "DIGITADO",	 "=" 
					};
					List<DatAnalisisJerarquicoEvalCriterio> listaDetDigitadoX = businessDelegatorView
							.findByCriteriaInDatAnalisisJerarquicoEvalCriterio(condicionDigitadoX, null, null);
					
			if (listaDetDigitadoX != null && listaDetDigitadoX.size() > 0) {
				for (int i = 1; i <= listaDetDigitadoX.size(); i++) {
					columnTemplateCriterio += "criterio" + i + " ";
					variableMatrizCriterio += "mtzNormalizada" + i + " ";
				}
			}

			String[] columnVarKeys = columnTemplateCriterio.split(" ");
			columnsVarCriterio = new ArrayList<ColumnModel>();

			for (String columnVarKey : columnVarKeys) {
				String key = columnVarKey.trim();

				if (VALID_COLUMN_KEYS1.contains(key)) {
					columnsVarCriterio.add(new ColumnModel(columnVarKey.toUpperCase(), columnVarKey));
				}
			}

			String[] columnMtzKeys = variableMatrizCriterio.split(" ");
			columnsMtzCriterio = new ArrayList<ColumnModel>();

			for (String columnMtzKey : columnMtzKeys) {
				String key = columnMtzKey.trim();

				if (VALID_COLUMN_KEYS1.contains(key)) {
					columnsMtzCriterio.add(new ColumnModel(columnMtzKey.toUpperCase(), columnMtzKey));
				}
			}

			columnTemplateCriterio = columnTemplateCriterio + variableMatrizCriterio;

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	
	public static List<String> getValidColumnKeys1() {
		return VALID_COLUMN_KEYS1;
	}

	public String borrarAnalisisJerarquicoEvalCriterio(ActionEvent evt) {
		selectedProyecto = (ProyectoDTO) (evt.getComponent().getAttributes().get("selectedProyecto"));
		try {

			Long id = selectedProyecto.getProyectoId();
			Object[] condicion = { "proyectoId", true, id, "=" };
			List<Proyecto> lista = (id != null) ? businessDelegatorView.findByCriteriaInProyecto(condicion, null, null)
					: null;
			if (lista != null && lista.size() > 0) {
				entity = lista.get(0);

				Object[] condicionDetalle = { "proyecto.proyectoId", true, id, "=" };
				List<DatAnalisisJerarquicoEvalCriterio> listaAnalisis = (id != null)
						? businessDelegatorView.findByCriteriaInDatAnalisisJerarquicoEvalCriterio(condicionDetalle, null,
								null)
						: null;

				if (listaAnalisis != null && listaAnalisis.size() > 0) {
					for (int i = 0; i < listaAnalisis.size(); i++) {
						DatAnalisisJerarquicoEvalCriterio entityDet = listaAnalisis.get(i);
						businessDelegatorView.deleteDatAnalisisJerarquicoEvalCriterio(entityDet);
					}

				}

			}
			FacesContext context = FacesContext.getCurrentInstance();
			context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO,
					"Fueron eliminados los datos de  análisis asociados al proyecto", " "));

		} catch (Exception e) {
			entity = null;
		}

		return "";
	}

	public List<ListaCostos> getCostos() {
		return costos;
	}

	public DatAnalisisJerarquicoSubcriterioDTO getSelectedDetalle() {
		return selectedDetalle;
	}

	public String getColumnTemplateCriterio() {
		return columnTemplateCriterio;
	}

	public String getVariableMatrizCriterio() {
		return variableMatrizCriterio;
	}

	public List<ColumnModel> getColumnsVarCriterio() {
		return columnsVarCriterio;
	}

	public List<ColumnModel> getColumnsMtzCriterio() {
		return columnsMtzCriterio;
	}

	public List<AnalisisJerarquicoEvalCriterioDTO> getFilteredDataCriterio() {
		return filteredDataCriterio;
	}

	public List<DatAnalisisJerarquicoEvalCriterioDTO> getDataDetalleCriterio() {
		return dataDetalleCriterio;
	}

	public DatAnalisisJerarquicoEvalCriterioDTO getSelectedDetalleCriterio() {
		return selectedDetalleCriterio;
	}

	 
	public StreamedContent getFileCriterio() {
		return fileCriterio;
	}

	public String getVisibleCriterio() {
		return visibleCriterio;
	}

	public String getDisableButtonCriterio() {
		return disableButtonCriterio;
	}

	public CommandButton getBtnConsultarCriterio() {
		return btnConsultarCriterio;
	}

	public void setCostos(List<ListaCostos> costos) {
		this.costos = costos;
	}

	public void setSelectedDetalle(DatAnalisisJerarquicoSubcriterioDTO selectedDetalle) {
		this.selectedDetalle = selectedDetalle;
	}

	public void setColumnTemplateCriterio(String columnTemplateCriterio) {
		this.columnTemplateCriterio = columnTemplateCriterio;
	}

	public void setVariableMatrizCriterio(String variableMatrizCriterio) {
		this.variableMatrizCriterio = variableMatrizCriterio;
	}

	public void setColumnsVarCriterio(List<ColumnModel> columnsVarCriterio) {
		this.columnsVarCriterio = columnsVarCriterio;
	}

	public void setColumnsMtzCriterio(List<ColumnModel> columnsMtzCriterio) {
		this.columnsMtzCriterio = columnsMtzCriterio;
	}

	public void setFilteredDataCriterio(List<AnalisisJerarquicoEvalCriterioDTO> filteredDataCriterio) {
		this.filteredDataCriterio = filteredDataCriterio;
	}

	public void setDataDetalleCriterio(List<DatAnalisisJerarquicoEvalCriterioDTO> dataDetalleCriterio) {
		this.dataDetalleCriterio = dataDetalleCriterio;
	}

	public void setSelectedDetalleCriterio(DatAnalisisJerarquicoEvalCriterioDTO selectedDetalleCriterio) {
		this.selectedDetalleCriterio = selectedDetalleCriterio;
	}

 

	public void setFileCriterio(StreamedContent fileCriterio) {
		this.fileCriterio = fileCriterio;
	}

	public void setVisibleCriterio(String visibleCriterio) {
		this.visibleCriterio = visibleCriterio;
	}

	public void setDisableButtonCriterio(String disableButtonCriterio) {
		this.disableButtonCriterio = disableButtonCriterio;
	}

	public void setBtnConsultarCriterio(CommandButton btnConsultarCriterio) {
		this.btnConsultarCriterio = btnConsultarCriterio;
	}

	public InputText getTxtProyectoId2() {
		return txtProyectoId2;
	}

	public InputTextarea getTxtNombre2() {
		return txtNombre2;
	}

	public void setTxtProyectoId2(InputText txtProyectoId2) {
		this.txtProyectoId2 = txtProyectoId2;
	}

	public void setTxtNombre2(InputTextarea txtNombre2) {
		this.txtNombre2 = txtNombre2;
	}

	public DatAnalisisJerarquicoEvalCriterio getEntityDetalleCriterio() {
		return entityDetalleCriterio;
	}

	public void setEntityDetalleCriterio(DatAnalisisJerarquicoEvalCriterio entityDetalleCriterio) {
		this.entityDetalleCriterio = entityDetalleCriterio;
	}

	public CommandButton getBtnListarCriterio() {
		return btnListarCriterio;
	}

	public void setBtnListarCriterio(CommandButton btnListarCriterio) {
		this.btnListarCriterio = btnListarCriterio;
	}

	public SelectOneMenu getTxtSubCriterioSeleccion() {
		return txtSubCriterioSeleccion;
	}

	public List<SubCriterioSeleccion> getSubCriterioSeleccion() {
		return subCriterioSeleccion;
	}

 

	public Long getNumeroRegistrosPagina() {
		return numeroRegistrosPagina;
	}

	public Long getNumeroPaginas() {
		return numeroPaginas;
	}

	public void setNumeroRegistrosPagina(Long numeroRegistrosPagina) {
		this.numeroRegistrosPagina = numeroRegistrosPagina;
	}

	public void setNumeroPaginas(Long numeroPaginas) {
		this.numeroPaginas = numeroPaginas;
	}

	public void setTxtSubCriterioSeleccion(SelectOneMenu txtSubCriterioSeleccion) {
		this.txtSubCriterioSeleccion = txtSubCriterioSeleccion;
	}

	public void setSubCriterioSeleccion(List<SubCriterioSeleccion> subCriterioSeleccion) {
		this.subCriterioSeleccion = subCriterioSeleccion;
	}

	public IBusinessDelegator2View getBusinessDelegator2View() {
		return businessDelegator2View;
	}

	public void setBusinessDelegator2View(IBusinessDelegator2View businessDelegator2View) {
		this.businessDelegator2View = businessDelegator2View;
	}

	public void setBusinessDelegatorView(IBusinessDelegatorView businessDelegatorView) {
		this.businessDelegatorView = businessDelegatorView;
	}

 
	
	
}
