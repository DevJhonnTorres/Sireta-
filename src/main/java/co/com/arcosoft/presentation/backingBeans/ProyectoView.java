package co.com.arcosoft.presentation.backingBeans;

import java.io.Serializable;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.TimeZone;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import javax.faces.event.ActionEvent;
import javax.faces.model.SelectItem;

import org.primefaces.PrimeFaces;
import org.primefaces.component.calendar.Calendar;
import org.primefaces.component.commandbutton.CommandButton;
import org.primefaces.component.inputtext.InputText;
import org.primefaces.component.inputtextarea.InputTextarea;
import org.primefaces.component.outputlabel.OutputLabel;
import org.primefaces.component.selectonemenu.SelectOneMenu;
import org.primefaces.component.selectoneradio.SelectOneRadio;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import co.com.arcosoft.modelo.DatAnalisisJerarquicoSubcriterio;
import co.com.arcosoft.modelo.ListaBeneficios;
import co.com.arcosoft.modelo.SubAlternativaSta;
import co.com.arcosoft.modelo.Compania;
import co.com.arcosoft.modelo.DatAnalisisCostos;
import co.com.arcosoft.modelo.DatAnalisisJerarquicoEvalCriterio;
import co.com.arcosoft.modelo.ListaCostos;
import co.com.arcosoft.modelo.DatAnalisisBeneficios;
import co.com.arcosoft.modelo.AlternativaSta;
import co.com.arcosoft.modelo.AnioFiscal;
import co.com.arcosoft.modelo.GroupAuthorities;
import co.com.arcosoft.modelo.Pais;
import co.com.arcosoft.modelo.SubCriterioSeleccion;
import co.com.arcosoft.modelo.GroupMembers;
import co.com.arcosoft.modelo.ProyectoAlternativaSta;
import co.com.arcosoft.modelo.CriterioSeleccion;
import co.com.arcosoft.exceptions.ZMessManager;
import co.com.arcosoft.modelo.AlternativaBeneficios;
import co.com.arcosoft.modelo.SubAlternativaBeneficios;
import co.com.arcosoft.modelo.DatMatrizComparacionPares;
import co.com.arcosoft.modelo.Ciudad;
import co.com.arcosoft.modelo.SubAlternativaCostos;
import co.com.arcosoft.modelo.ProyectoCriteriosSeleccion;
import co.com.arcosoft.modelo.Estado;
import co.com.arcosoft.modelo.Proyecto;
import co.com.arcosoft.modelo.AlternativaCostos;
import co.com.arcosoft.modelo.Groups;
import co.com.arcosoft.modelo.Usuarios; 
import co.com.arcosoft.modelo.dto.DatAnalisisJerarquicoSubcriterioDTO;
import co.com.arcosoft.modelo.dto.ListaBeneficiosDTO;
import co.com.arcosoft.modelo.dto.SubAlternativaStaDTO;
import co.com.arcosoft.modelo.dto.CompaniaDTO;
import co.com.arcosoft.modelo.dto.DatAnalisisCostosDTO;
import co.com.arcosoft.modelo.dto.ListaCostosDTO;
import co.com.arcosoft.modelo.dto.DatAnalisisBeneficiosDTO;
import co.com.arcosoft.modelo.dto.AlternativaStaDTO;
import co.com.arcosoft.modelo.dto.AnioFiscalDTO;
import co.com.arcosoft.modelo.dto.GroupAuthoritiesDTO;
import co.com.arcosoft.modelo.dto.PaisDTO;
import co.com.arcosoft.modelo.dto.SubCriterioSeleccionDTO;
import co.com.arcosoft.modelo.dto.GroupMembersDTO;
import co.com.arcosoft.modelo.dto.ProyectoAlternativaStaDTO;
import co.com.arcosoft.modelo.dto.CriterioSeleccionDTO;
import co.com.arcosoft.modelo.dto.AlternativaBeneficiosDTO;
import co.com.arcosoft.modelo.dto.SubAlternativaBeneficiosDTO;
import co.com.arcosoft.modelo.dto.DatMatrizComparacionParesDTO;
import co.com.arcosoft.modelo.dto.CiudadDTO;
import co.com.arcosoft.modelo.dto.SubAlternativaCostosDTO;
import co.com.arcosoft.modelo.dto.ProyectoCriteriosSeleccionDTO;
import co.com.arcosoft.modelo.dto.EstadoDTO;
import co.com.arcosoft.modelo.dto.ProyectoDTO;
import co.com.arcosoft.modelo.dto.AlternativaCostosDTO;
import co.com.arcosoft.modelo.dto.GroupsDTO;
import co.com.arcosoft.modelo.dto.UsuariosDTO;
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
public class ProyectoView implements Serializable {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LoggerFactory.getLogger(ProyectoView.class);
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
	
	//nuevos
	private Calendar txtDeFechaProyecto;
    private InputText txtCcAporteComercial;
    private InputText txtCcAporteIndustrial;
    private InputText txtCcAporteInstitucional;
    private InputText txtCcAporteMaximoCxErrada;
    private InputText txtCcAportePorInfiltracion;
    private InputText txtCcAreaAlcantarilladoInfluenciaPorInfiltracion;
    private InputText txtCcAreaComercial;
    private InputText txtCcAreaIndustrial;
    private InputText txtCcAreaInstitucional;
    private InputText txtCcAreaServidaCxErrada;
    private InputText txtCcCaudalAguaMedioDisenoLtdia;
    private InputText txtCcCaudalAguaMedioDisenoM3dia;
    private InputText txtCcCaudalAguaNoDomesticadasAporteComercial;
    private InputText txtCcCaudalAguaNoDomesticadasAporteIndustrial;
    private InputText txtCcCaudalAguaNoDomesticadasAporteInstitucional;
    private InputText txtCcCaudalAguaNoDomesticadasCaudalInfiltracion;
    private InputText txtCcCaudalAguaNoDomesticadasConexionesErradas;
    private InputText txtCcCaudalAguasResidualesDomesticasLts;
    private InputText txtCcCaudalAguasResidualesDomesticasM3dia;
    private InputText txtCcCaudalAguasResidualesGenOcuPermanentesLtdia;
    private InputText txtCcCaudalAguasResidualesGenOcuPermanentesM3dia;
    private InputText txtCcCaudalAguasResidualesGenOcuTemporalesLtdia;
    private InputText txtCcCaudalAguasResidualesGenOcuTemporalesM3dia;
    private InputText txtCcCaudalComercialLts;
    private InputText txtCcCaudalComercialM3dia;
    private InputText txtCcCaudalIndustrialLts;
    private InputText txtCcCaudalIndustrialM3dia;
    private InputText txtCcCaudalInfiltracionPorAreaAlcantarilladoLts;
    private InputText txtCcCaudalInfiltracionPorAreaAlcantarilladoM3dia;
    private InputText txtCcCaudalInfiltracionPorExtensionRedLts;
    private InputText txtCcCaudalInfiltracionPorExtensionRedM3dia;
    private InputText txtCcCaudalInstitucionalLts;
    private InputText txtCcCaudalInstitucionalM3dia;
    private InputText txtCcCaudalMedioIndustrialLts;
    private InputText txtCcCaudalMedioIndustrialM3dia;
    private InputText txtCcCaudalPorConexionErradaLts;
    private InputText txtCcCaudalPorConexionErradaM3dia;
    private InputText txtCcLongitudAlcantarillado;
    private InputText txtCcMetodoCalculoCaudalInfiltracion;
    private InputText txtCcTasaInfiltracion;
    private InputText txtCcTieneRegistrosMedicionCaudalesOrigenIndustrial;
    private InputText txtCiudadId;
    private InputText txtCmdCaudalMaximoDiarioLts;
    private InputText txtCmdCaudalMaximoDiarioM3dia;
    private InputText txtCmdCaudalMaximoDiarioM3s;
    private InputText txtCmdCaudalMedioDiarioLts;
    private InputText txtCmdCaudalMedioDiarioM3dia;
    private InputText txtCmdCaudalMedioDiarioM3s;
    private InputText txtCmdCaudalMinimoDiarioLts;
    private InputText txtCmdCaudalMinimoDiarioM3dia;
    private InputText txtCmdCaudalMinimoDiarioM3s;
    private InputText txtCmdCoeficienteHorarioMenorConsumo;
    private InputText txtCmdCoeficienteMayoracionVrh;
    private SelectOneMenu txtDeAnioCensoMasAntiguo;
    private SelectOneMenu txtDeAnioCensoMasReciente;
    private InputText txtDeAnioProyecto;
    private InputText txtDeCaudalMaximoDiarioLts;
    private InputText txtDeCaudalMaximoDiarioM3d;
    private InputText txtDeCaudalMaximoDiarioM3s;
    private InputText txtDeCaudalMedioDiarioLts;
    private InputText txtDeCaudalMedioDiarioM3d; 
    private InputText txtDeCaudalMedioDiarioM3s;
    private InputText txtDeCaudalMinimoDiarioLts;
    private InputText txtDeCaudalMinimoDiarioM3d;
    private InputText txtDeCaudalMinimoDiarioM3s;
    private InputText txtDeCoeficienteRetorno;
    private InputText txtDeContribuccionAguaResidualOcuPermanentes;
    private InputText txtDeContribuccionAguaResidualOcuTemporales;
    private InputText txtDeDotacionNetaAguaPotable;
    private InputText txtDeNumeroOcupantesPermanentes;
    private InputText txtDeNumeroOcupantesTemporales;
    private InputText txtDePeriodoDisenoAnios;
    private InputText txtDePoblacionCensoMasAntiguo;
    private InputText txtDePoblacionCensoMasReciente;
    private InputText txtDeTemperaturaMediaLocalidad;
    private SelectOneMenu txtDeTieneDatosCaudalesDiseno;
    private SelectOneMenu txtDeTipoProyecto;
    private InputText txtPpAnioCensoAdicional1;
    private InputText txtPpAnioCensoAdicional10;
    private InputText txtPpAnioCensoAdicional2;
    private InputText txtPpAnioCensoAdicional3;
    private InputText txtPpAnioCensoAdicional4;
    private InputText txtPpAnioCensoAdicional5;
    private InputText txtPpAnioCensoAdicional6;
    private InputText txtPpAnioCensoAdicional7;
    private InputText txtPpAnioCensoAdicional8;
    private InputText txtPpAnioCensoAdicional9;
    private InputText txtPpPoblacionCensoAdicional1;
    private InputText txtPpPoblacionCensoAdicional10;
    private InputText txtPpPoblacionCensoAdicional2;
    private InputText txtPpPoblacionCensoAdicional3;
    private InputText txtPpPoblacionCensoAdicional4;
    private InputText txtPpPoblacionCensoAdicional5;
    private InputText txtPpPoblacionCensoAdicional6;
    private InputText txtPpPoblacionCensoAdicional7;
    private InputText txtPpPoblacionCensoAdicional8;
    private InputText txtPpPoblacionCensoAdicional9;
    private InputText txtPpPoblacionProyectadaFuturaMetodoAritmetico;
    private InputText txtPpPoblacionProyectadaFuturaMetodoGeometrico;
    private InputText txtPpPoblacionProyectadaFuturaMetodoLogaritmico;
    private InputText txtPpPoblacionProyectadaFuturaPf;
    private InputText txtPpRegistrarCuartoCenso;
    private InputText txtPpRegistrarNovenoCenso;
    private InputText txtPpRegistrarOctavoCenso;
    private InputText txtPpRegistrarQuintoCenso;
    private InputText txtPpRegistrarSegundoCenso;
    private InputText txtPpRegistrarSeptimoCenso;
    private InputText txtPpRegistrarSextoCenso;
    private InputText txtPpRegistrarTdecimoCenso10;
    private InputText txtPpRegistrarTercerCenso;
    private InputText txtPpTasaCrecimientoPoblacionalK;
    private InputText txtPpTasaCrecimientoPoblacionalK1;
    private InputText txtPpTasaCrecimientoPoblacionalK2;
    private InputText txtPpTasaCrecimientoPoblacionalK3;
    private InputText txtPpTasaCrecimientoPoblacionalR;
    private SelectOneMenu txtPpTipoMetodoCalculoPoblacionFutura;
    private InputText txtSecuencia;
    private SelectOneMenu txtCensoAdicionales;
    private SelectOneMenu txtAnioFiscal;
    SelectItem[] selectAnioFiscal;
    private List <AnioFiscalDTO> anioFiscalId;
	
	//termina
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

	private InputText txtAnioBase;
	private InputText txtAnioProyeccion;

	private CommandButton agregarBeneficios;
	private CommandButton agregarCriterios;
	private CommandButton agregarCostos;
	private CommandButton agregarAlternativaSta;

	private SelectOneMenu txtEstadoId_Estado;
	SelectItem[] selectEstado;

	private InputText txtSecuenciaAlternativa;
	private InputText txtSecuenciaCriterio;

	private String visibleAlternativa;
	private String visibleCriterio;

	private String displayN = "";
	private String displayTipoProyectoOpcion1 = "display:none";
	private String displayTipoProyectoOpcion2 = "display:none";
	
	private OutputLabel txtMensaje2;
	private OutputLabel txtMensaje4;
	private OutputLabel txtMensaje3;
	private OutputLabel txtMensaje5;
	private OutputLabel txtMensaje6;
	private OutputLabel txtMensaje7;
	private OutputLabel txtMensaje8;
	private OutputLabel txtMensaje9;
	private OutputLabel txtMensaje10;
	private OutputLabel txtMensaje11;
	private OutputLabel txtMensaje12;
	private OutputLabel txtMensaje13;
	private OutputLabel txtMensaje14;
	private OutputLabel txtMensaje15;
	public ProyectoView() {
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

		visibleAlternativa = "hidden";
		visibleCriterio = "hidden";
		
		//nuevos
		
		
		if (txtAnioFiscal != null) {
			txtAnioFiscal.setValue(null);
			txtAnioFiscal.setDisabled(false);
        }
		if (txtCensoAdicionales != null) {
			txtCensoAdicionales.setValue(null);
			txtCensoAdicionales.setDisabled(true);
        }
		
		
		 if (txtCcAporteComercial != null) {
	            txtCcAporteComercial.setValue(null);
	            txtCcAporteComercial.setDisabled(true);
	        }

	        if (txtCcAporteIndustrial != null) {
	            txtCcAporteIndustrial.setValue(null);
	            txtCcAporteIndustrial.setDisabled(true);
	        }

	        if (txtCcAporteInstitucional != null) {
	            txtCcAporteInstitucional.setValue(null);
	            txtCcAporteInstitucional.setDisabled(true);
	        }

	        if (txtCcAporteMaximoCxErrada != null) {
	            txtCcAporteMaximoCxErrada.setValue(null);
	            txtCcAporteMaximoCxErrada.setDisabled(true);
	        }

	        if (txtCcAportePorInfiltracion != null) {
	            txtCcAportePorInfiltracion.setValue(null);
	            txtCcAportePorInfiltracion.setDisabled(true);
	        }

	        if (txtCcAreaAlcantarilladoInfluenciaPorInfiltracion != null) {
	            txtCcAreaAlcantarilladoInfluenciaPorInfiltracion.setValue(null);
	            txtCcAreaAlcantarilladoInfluenciaPorInfiltracion.setDisabled(true);
	        }

	        if (txtCcAreaComercial != null) {
	            txtCcAreaComercial.setValue(null);
	            txtCcAreaComercial.setDisabled(true);
	        }

	        if (txtCcAreaIndustrial != null) {
	            txtCcAreaIndustrial.setValue(null);
	            txtCcAreaIndustrial.setDisabled(true);
	        }

	        if (txtCcAreaInstitucional != null) {
	            txtCcAreaInstitucional.setValue(null);
	            txtCcAreaInstitucional.setDisabled(true);
	        }

	        if (txtCcAreaServidaCxErrada != null) {
	            txtCcAreaServidaCxErrada.setValue(null);
	            txtCcAreaServidaCxErrada.setDisabled(true);
	        }

	        if (txtCcCaudalAguaMedioDisenoLtdia != null) {
	            txtCcCaudalAguaMedioDisenoLtdia.setValue(null);
	            txtCcCaudalAguaMedioDisenoLtdia.setDisabled(true);
	        }

	        if (txtCcCaudalAguaMedioDisenoM3dia != null) {
	            txtCcCaudalAguaMedioDisenoM3dia.setValue(null);
	            txtCcCaudalAguaMedioDisenoM3dia.setDisabled(true);
	        }

	        if (txtCcCaudalAguaNoDomesticadasAporteComercial != null) {
	            txtCcCaudalAguaNoDomesticadasAporteComercial.setValue(null);
	            txtCcCaudalAguaNoDomesticadasAporteComercial.setDisabled(true);
	        }

	        if (txtCcCaudalAguaNoDomesticadasAporteIndustrial != null) {
	            txtCcCaudalAguaNoDomesticadasAporteIndustrial.setValue(null);
	            txtCcCaudalAguaNoDomesticadasAporteIndustrial.setDisabled(true);
	        }

	        if (txtCcCaudalAguaNoDomesticadasAporteInstitucional != null) {
	            txtCcCaudalAguaNoDomesticadasAporteInstitucional.setValue(null);
	            txtCcCaudalAguaNoDomesticadasAporteInstitucional.setDisabled(true);
	        }

	        if (txtCcCaudalAguaNoDomesticadasCaudalInfiltracion != null) {
	            txtCcCaudalAguaNoDomesticadasCaudalInfiltracion.setValue(null);
	            txtCcCaudalAguaNoDomesticadasCaudalInfiltracion.setDisabled(true);
	        }

	        if (txtCcCaudalAguaNoDomesticadasConexionesErradas != null) {
	            txtCcCaudalAguaNoDomesticadasConexionesErradas.setValue(null);
	            txtCcCaudalAguaNoDomesticadasConexionesErradas.setDisabled(true);
	        }

	        if (txtCcCaudalAguasResidualesDomesticasLts != null) {
	            txtCcCaudalAguasResidualesDomesticasLts.setValue(null);
	            txtCcCaudalAguasResidualesDomesticasLts.setDisabled(true);
	        }

	        if (txtCcCaudalAguasResidualesDomesticasM3dia != null) {
	            txtCcCaudalAguasResidualesDomesticasM3dia.setValue(null);
	            txtCcCaudalAguasResidualesDomesticasM3dia.setDisabled(true);
	        }

	        if (txtCcCaudalAguasResidualesGenOcuPermanentesLtdia != null) {
	            txtCcCaudalAguasResidualesGenOcuPermanentesLtdia.setValue(null);
	            txtCcCaudalAguasResidualesGenOcuPermanentesLtdia.setDisabled(true);
	        }

	        if (txtCcCaudalAguasResidualesGenOcuPermanentesM3dia != null) {
	            txtCcCaudalAguasResidualesGenOcuPermanentesM3dia.setValue(null);
	            txtCcCaudalAguasResidualesGenOcuPermanentesM3dia.setDisabled(true);
	        }

	        if (txtCcCaudalAguasResidualesGenOcuTemporalesLtdia != null) {
	            txtCcCaudalAguasResidualesGenOcuTemporalesLtdia.setValue(null);
	            txtCcCaudalAguasResidualesGenOcuTemporalesLtdia.setDisabled(true);
	        }

	        if (txtCcCaudalAguasResidualesGenOcuTemporalesM3dia != null) {
	            txtCcCaudalAguasResidualesGenOcuTemporalesM3dia.setValue(null);
	            txtCcCaudalAguasResidualesGenOcuTemporalesM3dia.setDisabled(true);
	        }

	        if (txtCcCaudalComercialLts != null) {
	            txtCcCaudalComercialLts.setValue(null);
	            txtCcCaudalComercialLts.setDisabled(true);
	        }

	        if (txtCcCaudalComercialM3dia != null) {
	            txtCcCaudalComercialM3dia.setValue(null);
	            txtCcCaudalComercialM3dia.setDisabled(true);
	        }

	        if (txtCcCaudalIndustrialLts != null) {
	            txtCcCaudalIndustrialLts.setValue(null);
	            txtCcCaudalIndustrialLts.setDisabled(true);
	        }

	        if (txtCcCaudalIndustrialM3dia != null) {
	            txtCcCaudalIndustrialM3dia.setValue(null);
	            txtCcCaudalIndustrialM3dia.setDisabled(true);
	        }

	        if (txtCcCaudalInfiltracionPorAreaAlcantarilladoLts != null) {
	            txtCcCaudalInfiltracionPorAreaAlcantarilladoLts.setValue(null);
	            txtCcCaudalInfiltracionPorAreaAlcantarilladoLts.setDisabled(true);
	        }

	        if (txtCcCaudalInfiltracionPorAreaAlcantarilladoM3dia != null) {
	            txtCcCaudalInfiltracionPorAreaAlcantarilladoM3dia.setValue(null);
	            txtCcCaudalInfiltracionPorAreaAlcantarilladoM3dia.setDisabled(true);
	        }

	        if (txtCcCaudalInfiltracionPorExtensionRedLts != null) {
	            txtCcCaudalInfiltracionPorExtensionRedLts.setValue(null);
	            txtCcCaudalInfiltracionPorExtensionRedLts.setDisabled(true);
	        }

	        if (txtCcCaudalInfiltracionPorExtensionRedM3dia != null) {
	            txtCcCaudalInfiltracionPorExtensionRedM3dia.setValue(null);
	            txtCcCaudalInfiltracionPorExtensionRedM3dia.setDisabled(true);
	        }

	        if (txtCcCaudalInstitucionalLts != null) {
	            txtCcCaudalInstitucionalLts.setValue(null);
	            txtCcCaudalInstitucionalLts.setDisabled(true);
	        }

	        if (txtCcCaudalInstitucionalM3dia != null) {
	            txtCcCaudalInstitucionalM3dia.setValue(null);
	            txtCcCaudalInstitucionalM3dia.setDisabled(true);
	        }

	        if (txtCcCaudalMedioIndustrialLts != null) {
	            txtCcCaudalMedioIndustrialLts.setValue(null);
	            txtCcCaudalMedioIndustrialLts.setDisabled(true);
	        }

	        if (txtCcCaudalMedioIndustrialM3dia != null) {
	            txtCcCaudalMedioIndustrialM3dia.setValue(null);
	            txtCcCaudalMedioIndustrialM3dia.setDisabled(true);
	        }

	        if (txtCcCaudalPorConexionErradaLts != null) {
	            txtCcCaudalPorConexionErradaLts.setValue(null);
	            txtCcCaudalPorConexionErradaLts.setDisabled(true);
	        }

	        if (txtCcCaudalPorConexionErradaM3dia != null) {
	            txtCcCaudalPorConexionErradaM3dia.setValue(null);
	            txtCcCaudalPorConexionErradaM3dia.setDisabled(true);
	        }

	        if (txtCcLongitudAlcantarillado != null) {
	            txtCcLongitudAlcantarillado.setValue(null);
	            txtCcLongitudAlcantarillado.setDisabled(true);
	        }

	        if (txtCcMetodoCalculoCaudalInfiltracion != null) {
	            txtCcMetodoCalculoCaudalInfiltracion.setValue(null);
	            txtCcMetodoCalculoCaudalInfiltracion.setDisabled(true);
	        }

	        if (txtCcTasaInfiltracion != null) {
	            txtCcTasaInfiltracion.setValue(null);
	            txtCcTasaInfiltracion.setDisabled(true);
	        }

	        if (txtCcTieneRegistrosMedicionCaudalesOrigenIndustrial != null) {
	            txtCcTieneRegistrosMedicionCaudalesOrigenIndustrial.setValue(null);
	            txtCcTieneRegistrosMedicionCaudalesOrigenIndustrial.setDisabled(true);
	        }

	        

	        if (txtCmdCaudalMaximoDiarioLts != null) {
	            txtCmdCaudalMaximoDiarioLts.setValue(null);
	            txtCmdCaudalMaximoDiarioLts.setDisabled(true);
	        }

	        if (txtCmdCaudalMaximoDiarioM3dia != null) {
	            txtCmdCaudalMaximoDiarioM3dia.setValue(null);
	            txtCmdCaudalMaximoDiarioM3dia.setDisabled(true);
	        }

	        if (txtCmdCaudalMaximoDiarioM3s != null) {
	            txtCmdCaudalMaximoDiarioM3s.setValue(null);
	            txtCmdCaudalMaximoDiarioM3s.setDisabled(true);
	        }

	        if (txtCmdCaudalMedioDiarioLts != null) {
	            txtCmdCaudalMedioDiarioLts.setValue(null);
	            txtCmdCaudalMedioDiarioLts.setDisabled(true);
	        }

	        if (txtCmdCaudalMedioDiarioM3dia != null) {
	            txtCmdCaudalMedioDiarioM3dia.setValue(null);
	            txtCmdCaudalMedioDiarioM3dia.setDisabled(true);
	        }

	        if (txtCmdCaudalMedioDiarioM3s != null) {
	            txtCmdCaudalMedioDiarioM3s.setValue(null);
	            txtCmdCaudalMedioDiarioM3s.setDisabled(true);
	        }

	        if (txtCmdCaudalMinimoDiarioLts != null) {
	            txtCmdCaudalMinimoDiarioLts.setValue(null);
	            txtCmdCaudalMinimoDiarioLts.setDisabled(true);
	        }

	        if (txtCmdCaudalMinimoDiarioM3dia != null) {
	            txtCmdCaudalMinimoDiarioM3dia.setValue(null);
	            txtCmdCaudalMinimoDiarioM3dia.setDisabled(true);
	        }

	        if (txtCmdCaudalMinimoDiarioM3s != null) {
	            txtCmdCaudalMinimoDiarioM3s.setValue(null);
	            txtCmdCaudalMinimoDiarioM3s.setDisabled(true);
	        }

	        if (txtCmdCoeficienteHorarioMenorConsumo != null) {
	            txtCmdCoeficienteHorarioMenorConsumo.setValue(null);
	            txtCmdCoeficienteHorarioMenorConsumo.setDisabled(true);
	        }

	        if (txtCmdCoeficienteMayoracionVrh != null) {
	            txtCmdCoeficienteMayoracionVrh.setValue(null);
	            txtCmdCoeficienteMayoracionVrh.setDisabled(true);
	        }

	       

	        if (txtDeAnioCensoMasAntiguo != null) {
	            txtDeAnioCensoMasAntiguo.setValue(null);
	            txtDeAnioCensoMasAntiguo.setDisabled(true);
	        }

	        if (txtDeAnioCensoMasReciente != null) {
	            txtDeAnioCensoMasReciente.setValue(null);
	            txtDeAnioCensoMasReciente.setDisabled(true);
	        }

	        if (txtDeAnioProyecto != null) {
	            txtDeAnioProyecto.setValue(null);
	            txtDeAnioProyecto.setDisabled(true);
	        }

	        if (txtDeCaudalMaximoDiarioLts != null) {
	            txtDeCaudalMaximoDiarioLts.setValue(null);
	            txtDeCaudalMaximoDiarioLts.setDisabled(true);
	        }

	        if (txtDeCaudalMaximoDiarioM3d != null) {
	            txtDeCaudalMaximoDiarioM3d.setValue(null);
	            txtDeCaudalMaximoDiarioM3d.setDisabled(true);
	        }

	        if (txtDeCaudalMaximoDiarioM3s != null) {
	            txtDeCaudalMaximoDiarioM3s.setValue(null);
	            txtDeCaudalMaximoDiarioM3s.setDisabled(true);
	        }

	        if (txtDeCaudalMedioDiarioLts != null) {
	            txtDeCaudalMedioDiarioLts.setValue(null);
	            txtDeCaudalMedioDiarioLts.setDisabled(true);
	        }

	        if (txtDeCaudalMedioDiarioM3d != null) {
	            txtDeCaudalMedioDiarioM3d.setValue(null);
	            txtDeCaudalMedioDiarioM3d.setDisabled(true);
	        }

	        if (txtDeCaudalMedioDiarioM3s != null) {
	            txtDeCaudalMedioDiarioM3s.setValue(null);
	            txtDeCaudalMedioDiarioM3s.setDisabled(true);
	        }

	        if (txtDeCaudalMinimoDiarioLts != null) {
	            txtDeCaudalMinimoDiarioLts.setValue(null);
	            txtDeCaudalMinimoDiarioLts.setDisabled(true);
	        }

	        if (txtDeCaudalMinimoDiarioM3d != null) {
	            txtDeCaudalMinimoDiarioM3d.setValue(null);
	            txtDeCaudalMinimoDiarioM3d.setDisabled(true);
	        }

	        if (txtDeCaudalMinimoDiarioM3s != null) {
	            txtDeCaudalMinimoDiarioM3s.setValue(null);
	            txtDeCaudalMinimoDiarioM3s.setDisabled(true);
	        }

	        if (txtDeCoeficienteRetorno != null) {
	            txtDeCoeficienteRetorno.setValue(null);
	            txtDeCoeficienteRetorno.setDisabled(true);
	        }

	        if (txtDeContribuccionAguaResidualOcuPermanentes != null) {
	            txtDeContribuccionAguaResidualOcuPermanentes.setValue(null);
	            txtDeContribuccionAguaResidualOcuPermanentes.setDisabled(true);
	        }

	        if (txtDeContribuccionAguaResidualOcuTemporales != null) {
	            txtDeContribuccionAguaResidualOcuTemporales.setValue(null);
	            txtDeContribuccionAguaResidualOcuTemporales.setDisabled(true);
	        }

	        if (txtDeDotacionNetaAguaPotable != null) {
	            txtDeDotacionNetaAguaPotable.setValue(null);
	            txtDeDotacionNetaAguaPotable.setDisabled(true);
	        }

	        if (txtDeNumeroOcupantesPermanentes != null) {
	            txtDeNumeroOcupantesPermanentes.setValue(null);
	            txtDeNumeroOcupantesPermanentes.setDisabled(true);
	        }

	        if (txtDeNumeroOcupantesTemporales != null) {
	            txtDeNumeroOcupantesTemporales.setValue(null);
	            txtDeNumeroOcupantesTemporales.setDisabled(true);
	        }

	        if (txtDePeriodoDisenoAnios != null) {
	            txtDePeriodoDisenoAnios.setValue(null);
	            txtDePeriodoDisenoAnios.setDisabled(true);
	        }

	        if (txtDePoblacionCensoMasAntiguo != null) {
	            txtDePoblacionCensoMasAntiguo.setValue(null);
	            txtDePoblacionCensoMasAntiguo.setDisabled(true);
	        }

	        if (txtDePoblacionCensoMasReciente != null) {
	            txtDePoblacionCensoMasReciente.setValue(null);
	            txtDePoblacionCensoMasReciente.setDisabled(true);
	        }

	        if (txtDeTemperaturaMediaLocalidad != null) {
	            txtDeTemperaturaMediaLocalidad.setValue(null);
	            txtDeTemperaturaMediaLocalidad.setDisabled(false);
	        }

	        if (txtDeTieneDatosCaudalesDiseno != null) {
	            txtDeTieneDatosCaudalesDiseno.setValue(null);
	            txtDeTieneDatosCaudalesDiseno.setDisabled(true);
	        }

	        if (txtDeTipoProyecto != null) {
	            txtDeTipoProyecto.setValue(null);
	            txtDeTipoProyecto.setDisabled(false);
	        }


	        if (txtPpAnioCensoAdicional1 != null) {
	            txtPpAnioCensoAdicional1.setValue(null);
	            txtPpAnioCensoAdicional1.setDisabled(true);
	        }

	        if (txtPpAnioCensoAdicional10 != null) {
	            txtPpAnioCensoAdicional10.setValue(null);
	            txtPpAnioCensoAdicional10.setDisabled(true);
	        }

	        if (txtPpAnioCensoAdicional2 != null) {
	            txtPpAnioCensoAdicional2.setValue(null);
	            txtPpAnioCensoAdicional2.setDisabled(true);
	        }

	        if (txtPpAnioCensoAdicional3 != null) {
	            txtPpAnioCensoAdicional3.setValue(null);
	            txtPpAnioCensoAdicional3.setDisabled(true);
	        }

	        if (txtPpAnioCensoAdicional4 != null) {
	            txtPpAnioCensoAdicional4.setValue(null);
	            txtPpAnioCensoAdicional4.setDisabled(true);
	        }

	        if (txtPpAnioCensoAdicional5 != null) {
	            txtPpAnioCensoAdicional5.setValue(null);
	            txtPpAnioCensoAdicional5.setDisabled(true);
	        }

	        if (txtPpAnioCensoAdicional6 != null) {
	            txtPpAnioCensoAdicional6.setValue(null);
	            txtPpAnioCensoAdicional6.setDisabled(true);
	        }

	        if (txtPpAnioCensoAdicional7 != null) {
	            txtPpAnioCensoAdicional7.setValue(null);
	            txtPpAnioCensoAdicional7.setDisabled(true);
	        }

	        if (txtPpAnioCensoAdicional8 != null) {
	            txtPpAnioCensoAdicional8.setValue(null);
	            txtPpAnioCensoAdicional8.setDisabled(true);
	        }

	        if (txtPpAnioCensoAdicional9 != null) {
	            txtPpAnioCensoAdicional9.setValue(null);
	            txtPpAnioCensoAdicional9.setDisabled(true);
	        }

	        if (txtPpPoblacionCensoAdicional1 != null) {
	            txtPpPoblacionCensoAdicional1.setValue(null);
	            txtPpPoblacionCensoAdicional1.setDisabled(true);
	        }

	        if (txtPpPoblacionCensoAdicional10 != null) {
	            txtPpPoblacionCensoAdicional10.setValue(null);
	            txtPpPoblacionCensoAdicional10.setDisabled(true);
	        }

	        if (txtPpPoblacionCensoAdicional2 != null) {
	            txtPpPoblacionCensoAdicional2.setValue(null);
	            txtPpPoblacionCensoAdicional2.setDisabled(true);
	        }

	        if (txtPpPoblacionCensoAdicional3 != null) {
	            txtPpPoblacionCensoAdicional3.setValue(null);
	            txtPpPoblacionCensoAdicional3.setDisabled(true);
	        }

	        if (txtPpPoblacionCensoAdicional4 != null) {
	            txtPpPoblacionCensoAdicional4.setValue(null);
	            txtPpPoblacionCensoAdicional4.setDisabled(true);
	        }

	        if (txtPpPoblacionCensoAdicional5 != null) {
	            txtPpPoblacionCensoAdicional5.setValue(null);
	            txtPpPoblacionCensoAdicional5.setDisabled(true);
	        }

	        if (txtPpPoblacionCensoAdicional6 != null) {
	            txtPpPoblacionCensoAdicional6.setValue(null);
	            txtPpPoblacionCensoAdicional6.setDisabled(true);
	        }

	        if (txtPpPoblacionCensoAdicional7 != null) {
	            txtPpPoblacionCensoAdicional7.setValue(null);
	            txtPpPoblacionCensoAdicional7.setDisabled(true);
	        }

	        if (txtPpPoblacionCensoAdicional8 != null) {
	            txtPpPoblacionCensoAdicional8.setValue(null);
	            txtPpPoblacionCensoAdicional8.setDisabled(true);
	        }

	        if (txtPpPoblacionCensoAdicional9 != null) {
	            txtPpPoblacionCensoAdicional9.setValue(null);
	            txtPpPoblacionCensoAdicional9.setDisabled(true);
	        }

	        if (txtPpPoblacionProyectadaFuturaMetodoAritmetico != null) {
	            txtPpPoblacionProyectadaFuturaMetodoAritmetico.setValue(null);
	            txtPpPoblacionProyectadaFuturaMetodoAritmetico.setDisabled(true);
	        }

	        if (txtPpPoblacionProyectadaFuturaMetodoGeometrico != null) {
	            txtPpPoblacionProyectadaFuturaMetodoGeometrico.setValue(null);
	            txtPpPoblacionProyectadaFuturaMetodoGeometrico.setDisabled(true);
	        }

	        if (txtPpPoblacionProyectadaFuturaMetodoLogaritmico != null) {
	            txtPpPoblacionProyectadaFuturaMetodoLogaritmico.setValue(null);
	            txtPpPoblacionProyectadaFuturaMetodoLogaritmico.setDisabled(true);
	        }

	        if (txtPpPoblacionProyectadaFuturaPf != null) {
	            txtPpPoblacionProyectadaFuturaPf.setValue(null);
	            txtPpPoblacionProyectadaFuturaPf.setDisabled(true);
	        }

	        if (txtPpRegistrarCuartoCenso != null) {
	            txtPpRegistrarCuartoCenso.setValue(null);
	            txtPpRegistrarCuartoCenso.setDisabled(true);
	        }

	        if (txtPpRegistrarNovenoCenso != null) {
	            txtPpRegistrarNovenoCenso.setValue(null);
	            txtPpRegistrarNovenoCenso.setDisabled(true);
	        }

	        if (txtPpRegistrarOctavoCenso != null) {
	            txtPpRegistrarOctavoCenso.setValue(null);
	            txtPpRegistrarOctavoCenso.setDisabled(true);
	        }

	        if (txtPpRegistrarQuintoCenso != null) {
	            txtPpRegistrarQuintoCenso.setValue(null);
	            txtPpRegistrarQuintoCenso.setDisabled(true);
	        }

	        if (txtPpRegistrarSegundoCenso != null) {
	            txtPpRegistrarSegundoCenso.setValue(null);
	            txtPpRegistrarSegundoCenso.setDisabled(true);
	        }

	        if (txtPpRegistrarSeptimoCenso != null) {
	            txtPpRegistrarSeptimoCenso.setValue(null);
	            txtPpRegistrarSeptimoCenso.setDisabled(true);
	        }

	        if (txtPpRegistrarSextoCenso != null) {
	            txtPpRegistrarSextoCenso.setValue(null);
	            txtPpRegistrarSextoCenso.setDisabled(true);
	        }

	        if (txtPpRegistrarTdecimoCenso10 != null) {
	            txtPpRegistrarTdecimoCenso10.setValue(null);
	            txtPpRegistrarTdecimoCenso10.setDisabled(true);
	        }

	        if (txtPpRegistrarTercerCenso != null) {
	            txtPpRegistrarTercerCenso.setValue(null);
	            txtPpRegistrarTercerCenso.setDisabled(true);
	        }

	        if (txtPpTasaCrecimientoPoblacionalK != null) {
	            txtPpTasaCrecimientoPoblacionalK.setValue(null);
	            txtPpTasaCrecimientoPoblacionalK.setDisabled(true);
	        }

	        if (txtPpTasaCrecimientoPoblacionalK1 != null) {
	            txtPpTasaCrecimientoPoblacionalK1.setValue(null);
	            txtPpTasaCrecimientoPoblacionalK1.setDisabled(true);
	        }

	        if (txtPpTasaCrecimientoPoblacionalK2 != null) {
	            txtPpTasaCrecimientoPoblacionalK2.setValue(null);
	            txtPpTasaCrecimientoPoblacionalK2.setDisabled(true);
	        }

	        if (txtPpTasaCrecimientoPoblacionalK3 != null) {
	            txtPpTasaCrecimientoPoblacionalK3.setValue(null);
	            txtPpTasaCrecimientoPoblacionalK3.setDisabled(true);
	        }

	        if (txtPpTasaCrecimientoPoblacionalR != null) {
	            txtPpTasaCrecimientoPoblacionalR.setValue(null);
	            txtPpTasaCrecimientoPoblacionalR.setDisabled(true);
	        }

	        if (txtPpTipoMetodoCalculoPoblacionFutura != null) {
	            txtPpTipoMetodoCalculoPoblacionFutura.setValue(null);
	            txtPpTipoMetodoCalculoPoblacionFutura.setDisabled(true);
	        }
	      	        
	        if (txtDeFechaProyecto != null) {
	            txtDeFechaProyecto.setValue(null);
	            txtDeFechaProyecto.setDisabled(true);
	        }
		//termina

		if (txtCostos != null) {
			txtCostos.setValue(null);
			txtCostos.setDisabled(false);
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

		if (txtSecuenciaAlternativa != null) {
			txtSecuenciaAlternativa.setValue(null);
			txtSecuenciaAlternativa.setDisabled(false);
		}
		if (txtSecuenciaCriterio != null) {
			txtSecuenciaCriterio.setValue(null);
			txtSecuenciaCriterio.setDisabled(false);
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

	public String action_editDatosEntrada(ActionEvent evt) {
		selectedProyecto = (ProyectoDTO) (evt.getComponent().getAttributes().get("selectedProyecto"));
		try {
			
			txtAnioFiscal.setValue(selectedProyecto.getAnioFiscal());
	        txtAnioFiscal.setDisabled(false);
	        txtDeTemperaturaMediaLocalidad.setValue(selectedProyecto.getDeTemperaturaMediaLocalidad());
	        txtDeTemperaturaMediaLocalidad.setDisabled(false);
	        txtDeTipoProyecto.setValue(selectedProyecto.getDeTipoProyecto());
	        txtDeTipoProyecto.setDisabled(false);
	        txtDeNumeroOcupantesPermanentes.setValue(selectedProyecto.getDeNumeroOcupantesPermanentes());
	        txtDeNumeroOcupantesPermanentes.setDisabled(true);
	        txtDeNumeroOcupantesTemporales.setValue(selectedProyecto.getDeNumeroOcupantesTemporales());
	        txtDeNumeroOcupantesTemporales.setDisabled(true);
	        txtDeContribuccionAguaResidualOcuPermanentes.setValue(selectedProyecto.getDeContribuccionAguaResidualOcuPermanentes());
	        txtDeContribuccionAguaResidualOcuPermanentes.setDisabled(true);
	        txtDeContribuccionAguaResidualOcuTemporales.setValue(selectedProyecto.getDeContribuccionAguaResidualOcuTemporales());
	        txtDeContribuccionAguaResidualOcuTemporales.setDisabled(true);
	        txtDeTieneDatosCaudalesDiseno.setValue(selectedProyecto.getDeTieneDatosCaudalesDiseno());
	        txtDeTieneDatosCaudalesDiseno.setDisabled(true);
	        txtDeCaudalMaximoDiarioLts.setValue(selectedProyecto.getDeCaudalMaximoDiarioLts());
	        txtDeCaudalMaximoDiarioLts.setDisabled(true);
	        txtDeCaudalMaximoDiarioM3d.setValue(selectedProyecto.getDeCaudalMaximoDiarioM3d());
	        txtDeCaudalMaximoDiarioM3d.setDisabled(true);
	        txtDeCaudalMaximoDiarioM3s.setValue(selectedProyecto.getDeCaudalMaximoDiarioM3s());
	        txtDeCaudalMaximoDiarioM3s.setDisabled(true);
	        txtDeCaudalMedioDiarioLts.setValue(selectedProyecto.getDeCaudalMedioDiarioLts());
	        txtDeCaudalMedioDiarioLts.setDisabled(true);
	        txtDeCaudalMedioDiarioM3d.setValue(selectedProyecto.getDeCaudalMedioDiarioM3d());
	        txtDeCaudalMedioDiarioM3d.setDisabled(true);
	        txtDeCaudalMedioDiarioM3s.setValue(selectedProyecto.getDeCaudalMedioDiarioM3s());
	        txtDeCaudalMedioDiarioM3s.setDisabled(true);
	        txtDeCaudalMinimoDiarioLts.setValue(selectedProyecto.getDeCaudalMinimoDiarioLts());
	        txtDeCaudalMinimoDiarioLts.setDisabled(true);
	        txtDeCaudalMinimoDiarioM3d.setValue(selectedProyecto.getDeCaudalMinimoDiarioM3d());
	        txtDeCaudalMinimoDiarioM3d.setDisabled(true);
	        txtDeCaudalMinimoDiarioM3s.setValue(selectedProyecto.getDeCaudalMinimoDiarioM3s());
	        txtDeCaudalMinimoDiarioM3s.setDisabled(true);
	        txtDeDotacionNetaAguaPotable.setValue(selectedProyecto.getDeDotacionNetaAguaPotable());
	        txtDeDotacionNetaAguaPotable.setDisabled(true);
	        txtDePeriodoDisenoAnios.setValue(selectedProyecto.getDePeriodoDisenoAnios());
	        txtDePeriodoDisenoAnios.setDisabled(true);
	        txtDePoblacionCensoMasAntiguo.setValue(selectedProyecto.getDePoblacionCensoMasAntiguo());
	        txtDePoblacionCensoMasAntiguo.setDisabled(true);
	        txtDePoblacionCensoMasReciente.setValue(selectedProyecto.getDePoblacionCensoMasReciente());
	        txtDePoblacionCensoMasReciente.setDisabled(true);	        	
			txtDeAnioCensoMasAntiguo.setValue(selectedProyecto.getDeAnioCensoMasAntiguo().longValue());
	        txtDeAnioCensoMasAntiguo.setDisabled(true);
	        txtDeAnioCensoMasReciente.setValue(selectedProyecto.getDeAnioCensoMasReciente().longValue());
	        txtDeAnioCensoMasReciente.setDisabled(true);
	        txtDeCoeficienteRetorno.setValue(selectedProyecto.getDeCoeficienteRetorno());
	        txtDeCoeficienteRetorno.setDisabled(true);
			btnSave.setDisabled(false);
			setShowDialog(true);

		} catch (Exception e) {
			entity = null;
		}

		return "";
	}

	
	public String action_edit(ActionEvent evt) {
		selectedProyecto = (ProyectoDTO) (evt.getComponent().getAttributes().get("selectedProyecto"));
		try {

			Long id = selectedProyecto.getProyectoId();
			Object[] condicion = { "proyectoId", true, id, "=" };
			List<Proyecto> lista = (id != null) ? businessDelegatorView.findByCriteriaInProyecto(condicion, null, null)
					: null;

			if (lista != null && lista.size() > 0) {
				entity = lista.get(0);
				txtDescripcion.setValue(entity.getDescripcion());
				txtDescripcion.setDisabled(false);
				txtEstado.setValue(entity.getEstado());
				txtEstado.setDisabled(false);
				txtNombre.setValue(entity.getNombre());
				txtNombre.setDisabled(false);
				txtPoblacion.setValue(entity.getPoblacion());
				txtPoblacion.setDisabled(false);

				txtCiudadId_Ciudad.setValue(null);
				if (entity.getCiudad() != null) {
					txtCiudadId_Ciudad.setValue(entity.getCiudad().getCiudadId());
					Long ciudadId = entity.getCiudad().getCiudadId();
					Ciudad ciudad = businessDelegatorView.getCiudad(ciudadId);

					txtEstadoId_Estado.setValue(ciudad.getEstado().getEstadoId());
				}
				txtEstadoId_Estado.setDisabled(false);
				txtCiudadId_Ciudad.setDisabled(false);
				txtProyectoId.setValue(entity.getProyectoId());
				txtProyectoId.setDisabled(true);

				txtAlternativaSta.setDisabled(false);
				// txtCostos.setDisabled(false);
				// txtBeneficios.setDisabled(false);
				txtCriterioSeleccion.setDisabled(false);
				//txtSecuencia.setDisabled(false);
				// txtSecuenciaAlternativa.setDisabled(false);
				// txtSecuenciaCriterio.setDisabled(false);

				Long idProyecto = FacesUtils.checkLong(txtProyectoId);
				dataProyectoAlternativaSta = null;
				dataProyectoAlternativaSta = businessDelegatorView.getDataProyectoAlternativaStaByProyecto(idProyecto);
				if (dataProyectoAlternativaSta != null && dataProyectoAlternativaSta.size() > 0) {
					visibleAlternativa = "visible";
				} else {
					visibleAlternativa = "hidden";
				}

				dataProyectoCriteriosSeleccion = null;
				dataProyectoCriteriosSeleccion = businessDelegatorView
						.getDataProyectoCriteriosSeleccionByProyecto(idProyecto);
				if (dataProyectoCriteriosSeleccion != null && dataProyectoCriteriosSeleccion.size() > 0) {
					visibleCriterio = "visible";
				} else {
					visibleCriterio = "hidden";
				}

				
				
				//nuevos
				/* 	txtCcAporteComercial.setValue(selectedProyecto.getCcAporteComercial());
			        txtCcAporteComercial.setDisabled(false);
			        txtCcAporteIndustrial.setValue(selectedProyecto.getCcAporteIndustrial());
			        txtCcAporteIndustrial.setDisabled(false);
			        txtCcAporteInstitucional.setValue(selectedProyecto.getCcAporteInstitucional());
			        txtCcAporteInstitucional.setDisabled(false);
			        txtCcAporteMaximoCxErrada.setValue(selectedProyecto.getCcAporteMaximoCxErrada());
			        txtCcAporteMaximoCxErrada.setDisabled(false);
			        txtCcAportePorInfiltracion.setValue(selectedProyecto.getCcAportePorInfiltracion());
			        txtCcAportePorInfiltracion.setDisabled(false);
			        txtCcAreaAlcantarilladoInfluenciaPorInfiltracion.setValue(selectedProyecto.getCcAreaAlcantarilladoInfluenciaPorInfiltracion());
			        txtCcAreaAlcantarilladoInfluenciaPorInfiltracion.setDisabled(false);
			        txtCcAreaComercial.setValue(selectedProyecto.getCcAreaComercial());
			        txtCcAreaComercial.setDisabled(false);
			        txtCcAreaIndustrial.setValue(selectedProyecto.getCcAreaIndustrial());
			        txtCcAreaIndustrial.setDisabled(false);
			        txtCcAreaInstitucional.setValue(selectedProyecto.getCcAreaInstitucional());
			        txtCcAreaInstitucional.setDisabled(false);
			        txtCcAreaServidaCxErrada.setValue(selectedProyecto.getCcAreaServidaCxErrada());
			        txtCcAreaServidaCxErrada.setDisabled(false);
			        txtCcCaudalAguaMedioDisenoLtdia.setValue(selectedProyecto.getCcCaudalAguaMedioDisenoLtdia());
			        txtCcCaudalAguaMedioDisenoLtdia.setDisabled(false);
			        txtCcCaudalAguaMedioDisenoM3dia.setValue(selectedProyecto.getCcCaudalAguaMedioDisenoM3dia());
			        txtCcCaudalAguaMedioDisenoM3dia.setDisabled(false);
			        txtCcCaudalAguaNoDomesticadasAporteComercial.setValue(selectedProyecto.getCcCaudalAguaNoDomesticadasAporteComercial());
			        txtCcCaudalAguaNoDomesticadasAporteComercial.setDisabled(false);
			        txtCcCaudalAguaNoDomesticadasAporteIndustrial.setValue(selectedProyecto.getCcCaudalAguaNoDomesticadasAporteIndustrial());
			        txtCcCaudalAguaNoDomesticadasAporteIndustrial.setDisabled(false);
			        txtCcCaudalAguaNoDomesticadasAporteInstitucional.setValue(selectedProyecto.getCcCaudalAguaNoDomesticadasAporteInstitucional());
			        txtCcCaudalAguaNoDomesticadasAporteInstitucional.setDisabled(false);
			        txtCcCaudalAguaNoDomesticadasCaudalInfiltracion.setValue(selectedProyecto.getCcCaudalAguaNoDomesticadasCaudalInfiltracion());
			        txtCcCaudalAguaNoDomesticadasCaudalInfiltracion.setDisabled(false);
			        txtCcCaudalAguaNoDomesticadasConexionesErradas.setValue(selectedProyecto.getCcCaudalAguaNoDomesticadasConexionesErradas());
			        txtCcCaudalAguaNoDomesticadasConexionesErradas.setDisabled(false);
			        txtCcCaudalAguasResidualesDomesticasLts.setValue(selectedProyecto.getCcCaudalAguasResidualesDomesticasLts());
			        txtCcCaudalAguasResidualesDomesticasLts.setDisabled(false);
			        txtCcCaudalAguasResidualesDomesticasM3dia.setValue(selectedProyecto.getCcCaudalAguasResidualesDomesticasM3dia());
			        txtCcCaudalAguasResidualesDomesticasM3dia.setDisabled(false);
			        txtCcCaudalAguasResidualesGenOcuPermanentesLtdia.setValue(selectedProyecto.getCcCaudalAguasResidualesGenOcuPermanentesLtdia());
			        txtCcCaudalAguasResidualesGenOcuPermanentesLtdia.setDisabled(false);
			        txtCcCaudalAguasResidualesGenOcuPermanentesM3dia.setValue(selectedProyecto.getCcCaudalAguasResidualesGenOcuPermanentesM3dia());
			        txtCcCaudalAguasResidualesGenOcuPermanentesM3dia.setDisabled(false);
			        txtCcCaudalAguasResidualesGenOcuTemporalesLtdia.setValue(selectedProyecto.getCcCaudalAguasResidualesGenOcuTemporalesLtdia());
			        txtCcCaudalAguasResidualesGenOcuTemporalesLtdia.setDisabled(false);
			        txtCcCaudalAguasResidualesGenOcuTemporalesM3dia.setValue(selectedProyecto.getCcCaudalAguasResidualesGenOcuTemporalesM3dia());
			        txtCcCaudalAguasResidualesGenOcuTemporalesM3dia.setDisabled(false);
			        txtCcCaudalComercialLts.setValue(selectedProyecto.getCcCaudalComercialLts());
			        txtCcCaudalComercialLts.setDisabled(false);
			        txtCcCaudalComercialM3dia.setValue(selectedProyecto.getCcCaudalComercialM3dia());
			        txtCcCaudalComercialM3dia.setDisabled(false);
			        txtCcCaudalIndustrialLts.setValue(selectedProyecto.getCcCaudalIndustrialLts());
			        txtCcCaudalIndustrialLts.setDisabled(false);
			        txtCcCaudalIndustrialM3dia.setValue(selectedProyecto.getCcCaudalIndustrialM3dia());
			        txtCcCaudalIndustrialM3dia.setDisabled(false);
			        txtCcCaudalInfiltracionPorAreaAlcantarilladoLts.setValue(selectedProyecto.getCcCaudalInfiltracionPorAreaAlcantarilladoLts());
			        txtCcCaudalInfiltracionPorAreaAlcantarilladoLts.setDisabled(false);
			        txtCcCaudalInfiltracionPorAreaAlcantarilladoM3dia.setValue(selectedProyecto.getCcCaudalInfiltracionPorAreaAlcantarilladoM3dia());
			        txtCcCaudalInfiltracionPorAreaAlcantarilladoM3dia.setDisabled(false);
			        txtCcCaudalInfiltracionPorExtensionRedLts.setValue(selectedProyecto.getCcCaudalInfiltracionPorExtensionRedLts());
			        txtCcCaudalInfiltracionPorExtensionRedLts.setDisabled(false);
			        txtCcCaudalInfiltracionPorExtensionRedM3dia.setValue(selectedProyecto.getCcCaudalInfiltracionPorExtensionRedM3dia());
			        txtCcCaudalInfiltracionPorExtensionRedM3dia.setDisabled(false);
			        txtCcCaudalInstitucionalLts.setValue(selectedProyecto.getCcCaudalInstitucionalLts());
			        txtCcCaudalInstitucionalLts.setDisabled(false);
			        txtCcCaudalInstitucionalM3dia.setValue(selectedProyecto.getCcCaudalInstitucionalM3dia());
			        txtCcCaudalInstitucionalM3dia.setDisabled(false);
			        txtCcCaudalMedioIndustrialLts.setValue(selectedProyecto.getCcCaudalMedioIndustrialLts());
			        txtCcCaudalMedioIndustrialLts.setDisabled(false);
			        txtCcCaudalMedioIndustrialM3dia.setValue(selectedProyecto.getCcCaudalMedioIndustrialM3dia());
			        txtCcCaudalMedioIndustrialM3dia.setDisabled(false);
			        txtCcCaudalPorConexionErradaLts.setValue(selectedProyecto.getCcCaudalPorConexionErradaLts());
			        txtCcCaudalPorConexionErradaLts.setDisabled(false);
			        txtCcCaudalPorConexionErradaM3dia.setValue(selectedProyecto.getCcCaudalPorConexionErradaM3dia());
			        txtCcCaudalPorConexionErradaM3dia.setDisabled(false);
			        txtCcLongitudAlcantarillado.setValue(selectedProyecto.getCcLongitudAlcantarillado());
			        txtCcLongitudAlcantarillado.setDisabled(false);
			        txtCcMetodoCalculoCaudalInfiltracion.setValue(selectedProyecto.getCcMetodoCalculoCaudalInfiltracion());
			        txtCcMetodoCalculoCaudalInfiltracion.setDisabled(false);
			        txtCcTasaInfiltracion.setValue(selectedProyecto.getCcTasaInfiltracion());
			        txtCcTasaInfiltracion.setDisabled(false);
			        txtCcTieneRegistrosMedicionCaudalesOrigenIndustrial.setValue(selectedProyecto.getCcTieneRegistrosMedicionCaudalesOrigenIndustrial());
			        txtCcTieneRegistrosMedicionCaudalesOrigenIndustrial.setDisabled(false);
			        txtCmdCaudalMaximoDiarioLts.setValue(selectedProyecto.getCmdCaudalMaximoDiarioLts());
			        txtCmdCaudalMaximoDiarioLts.setDisabled(false);
			        txtCmdCaudalMaximoDiarioM3dia.setValue(selectedProyecto.getCmdCaudalMaximoDiarioM3dia());
			        txtCmdCaudalMaximoDiarioM3dia.setDisabled(false);
			        txtCmdCaudalMaximoDiarioM3s.setValue(selectedProyecto.getCmdCaudalMaximoDiarioM3s());
			        txtCmdCaudalMaximoDiarioM3s.setDisabled(false);
			        txtCmdCaudalMedioDiarioLts.setValue(selectedProyecto.getCmdCaudalMedioDiarioLts());
			        txtCmdCaudalMedioDiarioLts.setDisabled(false);
			        txtCmdCaudalMedioDiarioM3dia.setValue(selectedProyecto.getCmdCaudalMedioDiarioM3dia());
			        txtCmdCaudalMedioDiarioM3dia.setDisabled(false);
			        txtCmdCaudalMedioDiarioM3s.setValue(selectedProyecto.getCmdCaudalMedioDiarioM3s());
			        txtCmdCaudalMedioDiarioM3s.setDisabled(false);
			        txtCmdCaudalMinimoDiarioLts.setValue(selectedProyecto.getCmdCaudalMinimoDiarioLts());
			        txtCmdCaudalMinimoDiarioLts.setDisabled(false);
			        txtCmdCaudalMinimoDiarioM3dia.setValue(selectedProyecto.getCmdCaudalMinimoDiarioM3dia());
			        txtCmdCaudalMinimoDiarioM3dia.setDisabled(false);
			        txtCmdCaudalMinimoDiarioM3s.setValue(selectedProyecto.getCmdCaudalMinimoDiarioM3s());
			        txtCmdCaudalMinimoDiarioM3s.setDisabled(false);
			        txtCmdCoeficienteHorarioMenorConsumo.setValue(selectedProyecto.getCmdCoeficienteHorarioMenorConsumo());
			        txtCmdCoeficienteHorarioMenorConsumo.setDisabled(false);
			        txtCmdCoeficienteMayoracionVrh.setValue(selectedProyecto.getCmdCoeficienteMayoracionVrh());
			        txtCmdCoeficienteMayoracionVrh.setDisabled(false);
			        txtDeAnioCensoMasAntiguo.setValue(selectedProyecto.getDeAnioCensoMasAntiguo());
			        txtDeAnioCensoMasAntiguo.setDisabled(false);
			        txtDeAnioCensoMasReciente.setValue(selectedProyecto.getDeAnioCensoMasReciente());
			        txtDeAnioCensoMasReciente.setDisabled(false);
			        txtDeAnioProyecto.setValue(selectedProyecto.getDeAnioProyecto());
			        txtDeAnioProyecto.setDisabled(false);
			        txtDeCaudalMaximoDiarioLts.setValue(selectedProyecto.getDeCaudalMaximoDiarioLts());
			        txtDeCaudalMaximoDiarioLts.setDisabled(false);
			        txtDeCaudalMaximoDiarioM3d.setValue(selectedProyecto.getDeCaudalMaximoDiarioM3d());
			        txtDeCaudalMaximoDiarioM3d.setDisabled(false);
			        txtDeCaudalMaximoDiarioM3s.setValue(selectedProyecto.getDeCaudalMaximoDiarioM3s());
			        txtDeCaudalMaximoDiarioM3s.setDisabled(false);
			        txtDeCaudalMedioDiarioLts.setValue(selectedProyecto.getDeCaudalMedioDiarioLts());
			        txtDeCaudalMedioDiarioLts.setDisabled(false);
			        txtDeCaudalMedioDiarioM3d.setValue(selectedProyecto.getDeCaudalMedioDiarioM3d());
			        txtDeCaudalMedioDiarioM3d.setDisabled(false);
			        txtDeCaudalMedioDiarioM3s.setValue(selectedProyecto.getDeCaudalMedioDiarioM3s());
			        txtDeCaudalMedioDiarioM3s.setDisabled(false);
			        txtDeCaudalMinimoDiarioLts.setValue(selectedProyecto.getDeCaudalMinimoDiarioLts());
			        txtDeCaudalMinimoDiarioLts.setDisabled(false);
			        txtDeCaudalMinimoDiarioM3d.setValue(selectedProyecto.getDeCaudalMinimoDiarioM3d());
			        txtDeCaudalMinimoDiarioM3d.setDisabled(false);
			        txtDeCaudalMinimoDiarioM3s.setValue(selectedProyecto.getDeCaudalMinimoDiarioM3s());
			        txtDeCaudalMinimoDiarioM3s.setDisabled(false);
			        txtDeCoeficienteRetorno.setValue(selectedProyecto.getDeCoeficienteRetorno());
			        txtDeCoeficienteRetorno.setDisabled(false);
			        txtDeContribuccionAguaResidualOcuPermanentes.setValue(selectedProyecto.getDeContribuccionAguaResidualOcuPermanentes());
			        txtDeContribuccionAguaResidualOcuPermanentes.setDisabled(false);
			        txtDeContribuccionAguaResidualOcuTemporales.setValue(selectedProyecto.getDeContribuccionAguaResidualOcuTemporales());
			        txtDeContribuccionAguaResidualOcuTemporales.setDisabled(false);
			        txtDeDotacionNetaAguaPotable.setValue(selectedProyecto.getDeDotacionNetaAguaPotable());
			        txtDeDotacionNetaAguaPotable.setDisabled(false);
			        txtDeFechaProyecto.setValue(selectedProyecto.getDeFechaProyecto());
			        txtDeFechaProyecto.setDisabled(false);
			        txtDeNumeroOcupantesPermanentes.setValue(selectedProyecto.getDeNumeroOcupantesPermanentes());
			        txtDeNumeroOcupantesPermanentes.setDisabled(false);
			        txtDeNumeroOcupantesTemporales.setValue(selectedProyecto.getDeNumeroOcupantesTemporales());
			        txtDeNumeroOcupantesTemporales.setDisabled(false);
			        txtDePeriodoDisenoAnios.setValue(selectedProyecto.getDePeriodoDisenoAnios());
			        txtDePeriodoDisenoAnios.setDisabled(false);
			        txtDePoblacionCensoMasAntiguo.setValue(selectedProyecto.getDePoblacionCensoMasAntiguo());
			        txtDePoblacionCensoMasAntiguo.setDisabled(false);
			        txtDePoblacionCensoMasReciente.setValue(selectedProyecto.getDePoblacionCensoMasReciente());
			        txtDePoblacionCensoMasReciente.setDisabled(false);
			        txtDeTemperaturaMediaLocalidad.setValue(selectedProyecto.getDeTemperaturaMediaLocalidad());
			        txtDeTemperaturaMediaLocalidad.setDisabled(false);
			        txtDeTieneDatosCaudalesDiseno.setValue(selectedProyecto.getDeTieneDatosCaudalesDiseno());
			        txtDeTieneDatosCaudalesDiseno.setDisabled(false);
			        txtDeTipoProyecto.setValue(selectedProyecto.getDeTipoProyecto());
			        txtDeTipoProyecto.setDisabled(false);
			        txtPpAnioCensoAdicional1.setValue(selectedProyecto.getPpAnioCensoAdicional1());
			        txtPpAnioCensoAdicional1.setDisabled(false);
			        txtPpAnioCensoAdicional10.setValue(selectedProyecto.getPpAnioCensoAdicional10());
			        txtPpAnioCensoAdicional10.setDisabled(false);
			        txtPpAnioCensoAdicional2.setValue(selectedProyecto.getPpAnioCensoAdicional2());
			        txtPpAnioCensoAdicional2.setDisabled(false);
			        txtPpAnioCensoAdicional3.setValue(selectedProyecto.getPpAnioCensoAdicional3());
			        txtPpAnioCensoAdicional3.setDisabled(false);
			        txtPpAnioCensoAdicional4.setValue(selectedProyecto.getPpAnioCensoAdicional4());
			        txtPpAnioCensoAdicional4.setDisabled(false);
			        txtPpAnioCensoAdicional5.setValue(selectedProyecto.getPpAnioCensoAdicional5());
			        txtPpAnioCensoAdicional5.setDisabled(false);
			        txtPpAnioCensoAdicional6.setValue(selectedProyecto.getPpAnioCensoAdicional6());
			        txtPpAnioCensoAdicional6.setDisabled(false);
			        txtPpAnioCensoAdicional7.setValue(selectedProyecto.getPpAnioCensoAdicional7());
			        txtPpAnioCensoAdicional7.setDisabled(false);
			        txtPpAnioCensoAdicional8.setValue(selectedProyecto.getPpAnioCensoAdicional8());
			        txtPpAnioCensoAdicional8.setDisabled(false);
			        txtPpAnioCensoAdicional9.setValue(selectedProyecto.getPpAnioCensoAdicional9());
			        txtPpAnioCensoAdicional9.setDisabled(false);
			        txtPpPoblacionCensoAdicional1.setValue(selectedProyecto.getPpPoblacionCensoAdicional1());
			        txtPpPoblacionCensoAdicional1.setDisabled(true);
			        txtPpPoblacionCensoAdicional10.setValue(selectedProyecto.getPpPoblacionCensoAdicional10());
			        txtPpPoblacionCensoAdicional10.setDisabled(true);
			        txtPpPoblacionCensoAdicional2.setValue(selectedProyecto.getPpPoblacionCensoAdicional2());
			        txtPpPoblacionCensoAdicional2.setDisabled(true);
			        txtPpPoblacionCensoAdicional3.setValue(selectedProyecto.getPpPoblacionCensoAdicional3());
			        txtPpPoblacionCensoAdicional3.setDisabled(true);
			        txtPpPoblacionCensoAdicional4.setValue(selectedProyecto.getPpPoblacionCensoAdicional4());
			        txtPpPoblacionCensoAdicional4.setDisabled(true);
			        txtPpPoblacionCensoAdicional5.setValue(selectedProyecto.getPpPoblacionCensoAdicional5());
			        txtPpPoblacionCensoAdicional5.setDisabled(true);
			        txtPpPoblacionCensoAdicional6.setValue(selectedProyecto.getPpPoblacionCensoAdicional6());
			        txtPpPoblacionCensoAdicional6.setDisabled(true);
			        txtPpPoblacionCensoAdicional7.setValue(selectedProyecto.getPpPoblacionCensoAdicional7());
			        txtPpPoblacionCensoAdicional7.setDisabled(true);
			        txtPpPoblacionCensoAdicional8.setValue(selectedProyecto.getPpPoblacionCensoAdicional8());
			        txtPpPoblacionCensoAdicional8.setDisabled(true);
			        txtPpPoblacionCensoAdicional9.setValue(selectedProyecto.getPpPoblacionCensoAdicional9());
			        txtPpPoblacionCensoAdicional9.setDisabled(true);
			        txtPpPoblacionProyectadaFuturaMetodoAritmetico.setValue(selectedProyecto.getPpPoblacionProyectadaFuturaMetodoAritmetico());
			        txtPpPoblacionProyectadaFuturaMetodoAritmetico.setDisabled(false);
			        txtPpPoblacionProyectadaFuturaMetodoGeometrico.setValue(selectedProyecto.getPpPoblacionProyectadaFuturaMetodoGeometrico());
			        txtPpPoblacionProyectadaFuturaMetodoGeometrico.setDisabled(false);
			        txtPpPoblacionProyectadaFuturaMetodoLogaritmico.setValue(selectedProyecto.getPpPoblacionProyectadaFuturaMetodoLogaritmico());
			        txtPpPoblacionProyectadaFuturaMetodoLogaritmico.setDisabled(false);
			        txtPpPoblacionProyectadaFuturaPf.setValue(selectedProyecto.getPpPoblacionProyectadaFuturaPf());
			        txtPpPoblacionProyectadaFuturaPf.setDisabled(false);
			        txtPpRegistrarCuartoCenso.setValue(selectedProyecto.getPpRegistrarCuartoCenso());
			        txtPpRegistrarCuartoCenso.setDisabled(false);
			        txtPpRegistrarNovenoCenso.setValue(selectedProyecto.getPpRegistrarNovenoCenso());
			        txtPpRegistrarNovenoCenso.setDisabled(false);
			        txtPpRegistrarOctavoCenso.setValue(selectedProyecto.getPpRegistrarOctavoCenso());
			        txtPpRegistrarOctavoCenso.setDisabled(false);
			        txtPpRegistrarQuintoCenso.setValue(selectedProyecto.getPpRegistrarQuintoCenso());
			        txtPpRegistrarQuintoCenso.setDisabled(false);
			        txtPpRegistrarSegundoCenso.setValue(selectedProyecto.getPpRegistrarSegundoCenso());
			        txtPpRegistrarSegundoCenso.setDisabled(false);
			        txtPpRegistrarSeptimoCenso.setValue(selectedProyecto.getPpRegistrarSeptimoCenso());
			        txtPpRegistrarSeptimoCenso.setDisabled(false);
			        txtPpRegistrarSextoCenso.setValue(selectedProyecto.getPpRegistrarSextoCenso());
			        txtPpRegistrarSextoCenso.setDisabled(false);
			        txtPpRegistrarTdecimoCenso10.setValue(selectedProyecto.getPpRegistrarTdecimoCenso10());
			        txtPpRegistrarTdecimoCenso10.setDisabled(false);
			        txtPpRegistrarTercerCenso.setValue(selectedProyecto.getPpRegistrarTercerCenso());
			        txtPpRegistrarTercerCenso.setDisabled(false);
			        txtPpTasaCrecimientoPoblacionalK.setValue(selectedProyecto.getPpTasaCrecimientoPoblacionalK());
			        txtPpTasaCrecimientoPoblacionalK.setDisabled(false);
			        txtPpTasaCrecimientoPoblacionalK1.setValue(selectedProyecto.getPpTasaCrecimientoPoblacionalK1());
			        txtPpTasaCrecimientoPoblacionalK1.setDisabled(false);
			        txtPpTasaCrecimientoPoblacionalK2.setValue(selectedProyecto.getPpTasaCrecimientoPoblacionalK2());
			        txtPpTasaCrecimientoPoblacionalK2.setDisabled(false);
			        txtPpTasaCrecimientoPoblacionalK3.setValue(selectedProyecto.getPpTasaCrecimientoPoblacionalK3());
			        txtPpTasaCrecimientoPoblacionalK3.setDisabled(false);
			        txtPpTasaCrecimientoPoblacionalR.setValue(selectedProyecto.getPpTasaCrecimientoPoblacionalR());
			        txtPpTasaCrecimientoPoblacionalR.setDisabled(false);
			        txtPpTipoMetodoCalculoPoblacionFutura.setValue(selectedProyecto.getPpTipoMetodoCalculoPoblacionFutura());
			        txtPpTipoMetodoCalculoPoblacionFutura.setDisabled(false);
			        txtAnioFiscal.setValue(selectedProyecto.getAnioFiscal());
			        txtAnioFiscal.setDisabled(false);*/
				//termina
			        
			        btnSave.setDisabled(false);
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
			String secuencia = "SecuenciaDatos";
			entity.setSecuencia(secuencia);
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
			entity.setCensoAdicionales(FacesUtils.checkDouble(txtCensoAdicionales));
			//nuevos
			 entity.setCcAporteComercial(FacesUtils.checkDouble(txtCcAporteComercial));
	            entity.setCcAporteIndustrial(FacesUtils.checkDouble(txtCcAporteIndustrial));
	            entity.setCcAporteInstitucional(FacesUtils.checkDouble(txtCcAporteInstitucional));
	            entity.setCcAporteMaximoCxErrada(FacesUtils.checkDouble(
	                    txtCcAporteMaximoCxErrada));
	            entity.setCcAportePorInfiltracion(FacesUtils.checkDouble(
	                    txtCcAportePorInfiltracion));
	            entity.setCcAreaAlcantarilladoInfluenciaPorInfiltracion(FacesUtils.checkDouble(
	                    txtCcAreaAlcantarilladoInfluenciaPorInfiltracion));
	            entity.setCcAreaComercial(FacesUtils.checkDouble(txtCcAreaComercial));
	            entity.setCcAreaIndustrial(FacesUtils.checkDouble(
	                    txtCcAreaIndustrial));
	            entity.setCcAreaInstitucional(FacesUtils.checkDouble(
	                    txtCcAreaInstitucional));
	            entity.setCcAreaServidaCxErrada(FacesUtils.checkDouble(
	                    txtCcAreaServidaCxErrada));
	            entity.setCcCaudalAguaMedioDisenoLtdia(FacesUtils.checkDouble(
	                    txtCcCaudalAguaMedioDisenoLtdia));
	            entity.setCcCaudalAguaMedioDisenoM3dia(FacesUtils.checkDouble(
	                    txtCcCaudalAguaMedioDisenoM3dia));
	            entity.setCcCaudalAguaNoDomesticadasAporteComercial(FacesUtils.checkString(
	                    txtCcCaudalAguaNoDomesticadasAporteComercial));
	            entity.setCcCaudalAguaNoDomesticadasAporteIndustrial(FacesUtils.checkString(
	                    txtCcCaudalAguaNoDomesticadasAporteIndustrial));
	            entity.setCcCaudalAguaNoDomesticadasAporteInstitucional(FacesUtils.checkString(
	                    txtCcCaudalAguaNoDomesticadasAporteInstitucional));
	            entity.setCcCaudalAguaNoDomesticadasCaudalInfiltracion(FacesUtils.checkString(
	                    txtCcCaudalAguaNoDomesticadasCaudalInfiltracion));
	            entity.setCcCaudalAguaNoDomesticadasConexionesErradas(FacesUtils.checkString(
	                    txtCcCaudalAguaNoDomesticadasConexionesErradas));
	            entity.setCcCaudalAguasResidualesDomesticasLts(FacesUtils.checkDouble(
	                    txtCcCaudalAguasResidualesDomesticasLts));
	            entity.setCcCaudalAguasResidualesDomesticasM3dia(FacesUtils.checkDouble(
	                    txtCcCaudalAguasResidualesDomesticasM3dia));
	            entity.setCcCaudalAguasResidualesGenOcuPermanentesLtdia(FacesUtils.checkDouble(
	                    txtCcCaudalAguasResidualesGenOcuPermanentesLtdia));
	            entity.setCcCaudalAguasResidualesGenOcuPermanentesM3dia(FacesUtils.checkDouble(
	                    txtCcCaudalAguasResidualesGenOcuPermanentesM3dia));
	            entity.setCcCaudalAguasResidualesGenOcuTemporalesLtdia(FacesUtils.checkDouble(
	                    txtCcCaudalAguasResidualesGenOcuTemporalesLtdia));
	            entity.setCcCaudalAguasResidualesGenOcuTemporalesM3dia(FacesUtils.checkDouble(
	                    txtCcCaudalAguasResidualesGenOcuTemporalesM3dia));
	            entity.setCcCaudalComercialLts(FacesUtils.checkDouble(
	                    txtCcCaudalComercialLts));
	            entity.setCcCaudalComercialM3dia(FacesUtils.checkDouble(
	                    txtCcCaudalComercialM3dia));
	            entity.setCcCaudalIndustrialLts(FacesUtils.checkDouble(
	                    txtCcCaudalIndustrialLts));
	            entity.setCcCaudalIndustrialM3dia(FacesUtils.checkDouble(
	                    txtCcCaudalIndustrialM3dia));
	            entity.setCcCaudalInfiltracionPorAreaAlcantarilladoLts(FacesUtils.checkDouble(
	                    txtCcCaudalInfiltracionPorAreaAlcantarilladoLts));
	            entity.setCcCaudalInfiltracionPorAreaAlcantarilladoM3dia(FacesUtils.checkDouble(
	                    txtCcCaudalInfiltracionPorAreaAlcantarilladoM3dia));
	            entity.setCcCaudalInfiltracionPorExtensionRedLts(FacesUtils.checkDouble(
	                    txtCcCaudalInfiltracionPorExtensionRedLts));
	            entity.setCcCaudalInfiltracionPorExtensionRedM3dia(FacesUtils.checkDouble(
	                    txtCcCaudalInfiltracionPorExtensionRedM3dia));
	            entity.setCcCaudalInstitucionalLts(FacesUtils.checkDouble(
	                    txtCcCaudalInstitucionalLts));
	            entity.setCcCaudalInstitucionalM3dia(FacesUtils.checkDouble(
	                    txtCcCaudalInstitucionalM3dia));
	            entity.setCcCaudalMedioIndustrialLts(FacesUtils.checkDouble(
	                    txtCcCaudalMedioIndustrialLts));
	            entity.setCcCaudalMedioIndustrialM3dia(FacesUtils.checkDouble(
	                    txtCcCaudalMedioIndustrialM3dia));
	            entity.setCcCaudalPorConexionErradaLts(FacesUtils.checkDouble(
	                    txtCcCaudalPorConexionErradaLts));
	            entity.setCcCaudalPorConexionErradaM3dia(FacesUtils.checkDouble(
	                    txtCcCaudalPorConexionErradaM3dia));
	            entity.setCcLongitudAlcantarillado(FacesUtils.checkDouble(
	                    txtCcLongitudAlcantarillado));
	            entity.setCcMetodoCalculoCaudalInfiltracion(FacesUtils.checkString(
	                    txtCcMetodoCalculoCaudalInfiltracion));
	            entity.setCcTasaInfiltracion(FacesUtils.checkDouble(
	                    txtCcTasaInfiltracion));
	            entity.setCcTieneRegistrosMedicionCaudalesOrigenIndustrial(FacesUtils.checkString(
	                    txtCcTieneRegistrosMedicionCaudalesOrigenIndustrial));
	            entity.setCmdCaudalMaximoDiarioLts(FacesUtils.checkDouble(
	                    txtCmdCaudalMaximoDiarioLts));
	            entity.setCmdCaudalMaximoDiarioM3dia(FacesUtils.checkDouble(
	                    txtCmdCaudalMaximoDiarioM3dia));
	            entity.setCmdCaudalMaximoDiarioM3s(FacesUtils.checkDouble(
	                    txtCmdCaudalMaximoDiarioM3s));
	            entity.setCmdCaudalMedioDiarioLts(FacesUtils.checkDouble(
	                    txtCmdCaudalMedioDiarioLts));
	            entity.setCmdCaudalMedioDiarioM3dia(FacesUtils.checkDouble(
	                    txtCmdCaudalMedioDiarioM3dia));
	            entity.setCmdCaudalMedioDiarioM3s(FacesUtils.checkDouble(
	                    txtCmdCaudalMedioDiarioM3s));
	            entity.setCmdCaudalMinimoDiarioLts(FacesUtils.checkDouble(
	                    txtCmdCaudalMinimoDiarioLts));
	            entity.setCmdCaudalMinimoDiarioM3dia(FacesUtils.checkDouble(
	                    txtCmdCaudalMinimoDiarioM3dia));
	            entity.setCmdCaudalMinimoDiarioM3s(FacesUtils.checkDouble(
	                    txtCmdCaudalMinimoDiarioM3s));
	            entity.setCmdCoeficienteHorarioMenorConsumo(FacesUtils.checkDouble(
	                    txtCmdCoeficienteHorarioMenorConsumo));
	            entity.setCmdCoeficienteMayoracionVrh(FacesUtils.checkDouble(
	                    txtCmdCoeficienteMayoracionVrh));
	            entity.setDeAnioCensoMasAntiguo(FacesUtils.checkDouble(
	                    txtDeAnioCensoMasAntiguo));
	            entity.setDeAnioCensoMasReciente(FacesUtils.checkDouble(
	                    txtDeAnioCensoMasReciente));
	            entity.setDeAnioProyecto(FacesUtils.checkLong(txtDeAnioProyecto));
	            entity.setDeCaudalMaximoDiarioLts(FacesUtils.checkDouble(
	                    txtDeCaudalMaximoDiarioLts));
	            entity.setDeCaudalMaximoDiarioM3d(FacesUtils.checkDouble(
	                    txtDeCaudalMaximoDiarioM3d));
	            entity.setDeCaudalMaximoDiarioM3s(FacesUtils.checkDouble(
	                    txtDeCaudalMaximoDiarioM3s));
	            entity.setDeCaudalMedioDiarioLts(FacesUtils.checkDouble(
	                    txtDeCaudalMedioDiarioLts));
	            entity.setDeCaudalMedioDiarioM3d(FacesUtils.checkDouble(
	                    txtDeCaudalMedioDiarioM3d));
	            entity.setDeCaudalMedioDiarioM3s(FacesUtils.checkDouble(
	                    txtDeCaudalMedioDiarioM3s));
	            entity.setDeCaudalMinimoDiarioLts(FacesUtils.checkDouble(
	                    txtDeCaudalMinimoDiarioLts));
	            entity.setDeCaudalMinimoDiarioM3d(FacesUtils.checkDouble(
	                    txtDeCaudalMinimoDiarioM3d));
	            entity.setDeCaudalMinimoDiarioM3s(FacesUtils.checkDouble(
	                    txtDeCaudalMinimoDiarioM3s));
	            entity.setDeCoeficienteRetorno(FacesUtils.checkDouble(
	                    txtDeCoeficienteRetorno));
	            entity.setDeContribuccionAguaResidualOcuPermanentes(FacesUtils.checkDouble(
	                    txtDeContribuccionAguaResidualOcuPermanentes));
	            entity.setDeContribuccionAguaResidualOcuTemporales(FacesUtils.checkDouble(
	                    txtDeContribuccionAguaResidualOcuTemporales));
	            entity.setDeDotacionNetaAguaPotable(FacesUtils.checkDouble(
	                    txtDeDotacionNetaAguaPotable));
	            entity.setDeFechaProyecto(FacesUtils.checkDate(txtDeFechaProyecto));
	            entity.setDeNumeroOcupantesPermanentes(FacesUtils.checkDouble(
	                    txtDeNumeroOcupantesPermanentes));
	            entity.setDeNumeroOcupantesTemporales(FacesUtils.checkDouble(
	                    txtDeNumeroOcupantesTemporales));
	            entity.setDePeriodoDisenoAnios(FacesUtils.checkDouble(
	                    txtDePeriodoDisenoAnios));
	            entity.setDePoblacionCensoMasAntiguo(FacesUtils.checkDouble(
	                    txtDePoblacionCensoMasAntiguo));
	            entity.setDePoblacionCensoMasReciente(FacesUtils.checkDouble(
	                    txtDePoblacionCensoMasReciente));
	            entity.setDeTemperaturaMediaLocalidad(FacesUtils.checkDouble(
	                    txtDeTemperaturaMediaLocalidad));
	            entity.setDeTieneDatosCaudalesDiseno(FacesUtils.checkString(
	                    txtDeTieneDatosCaudalesDiseno));
	            entity.setDeTipoProyecto(FacesUtils.checkString(txtDeTipoProyecto));
	            entity.setInfoAdicional(FacesUtils.checkString(txtInfoAdicional));
	            entity.setInfoAdicional2(FacesUtils.checkString(txtInfoAdicional2));
	            entity.setNombre(FacesUtils.checkString(txtNombre));
	            entity.setPoblacion(FacesUtils.checkDouble(txtPoblacion));
	            entity.setPpAnioCensoAdicional1(FacesUtils.checkDouble(
	                    txtPpAnioCensoAdicional1));
	            entity.setPpAnioCensoAdicional10(FacesUtils.checkDouble(
	                    txtPpAnioCensoAdicional10));
	            entity.setPpAnioCensoAdicional2(FacesUtils.checkDouble(
	                    txtPpAnioCensoAdicional2));
	            entity.setPpAnioCensoAdicional3(FacesUtils.checkDouble(
	                    txtPpAnioCensoAdicional3));
	            entity.setPpAnioCensoAdicional4(FacesUtils.checkDouble(
	                    txtPpAnioCensoAdicional4));
	            entity.setPpAnioCensoAdicional5(FacesUtils.checkDouble(
	                    txtPpAnioCensoAdicional5));
	            entity.setPpAnioCensoAdicional6(FacesUtils.checkDouble(
	                    txtPpAnioCensoAdicional6));
	            entity.setPpAnioCensoAdicional7(FacesUtils.checkDouble(
	                    txtPpAnioCensoAdicional7));
	            entity.setPpAnioCensoAdicional8(FacesUtils.checkDouble(
	                    txtPpAnioCensoAdicional8));
	            entity.setPpAnioCensoAdicional9(FacesUtils.checkDouble(
	                    txtPpAnioCensoAdicional9));
	            entity.setPpPoblacionCensoAdicional1(FacesUtils.checkDouble(
	                    txtPpPoblacionCensoAdicional1));
	            entity.setPpPoblacionCensoAdicional10(FacesUtils.checkDouble(
	                    txtPpPoblacionCensoAdicional10));
	            entity.setPpPoblacionCensoAdicional2(FacesUtils.checkDouble(
	                    txtPpPoblacionCensoAdicional2));
	            entity.setPpPoblacionCensoAdicional3(FacesUtils.checkDouble(
	                    txtPpPoblacionCensoAdicional3));
	            entity.setPpPoblacionCensoAdicional4(FacesUtils.checkDouble(
	                    txtPpPoblacionCensoAdicional4));
	            entity.setPpPoblacionCensoAdicional5(FacesUtils.checkDouble(
	                    txtPpPoblacionCensoAdicional5));
	            entity.setPpPoblacionCensoAdicional6(FacesUtils.checkDouble(
	                    txtPpPoblacionCensoAdicional6));
	            entity.setPpPoblacionCensoAdicional7(FacesUtils.checkDouble(
	                    txtPpPoblacionCensoAdicional7));
	            entity.setPpPoblacionCensoAdicional8(FacesUtils.checkDouble(
	                    txtPpPoblacionCensoAdicional8));
	            entity.setPpPoblacionCensoAdicional9(FacesUtils.checkDouble(
	                    txtPpPoblacionCensoAdicional9));
	            entity.setPpPoblacionProyectadaFuturaMetodoAritmetico(FacesUtils.checkDouble(
	                    txtPpPoblacionProyectadaFuturaMetodoAritmetico));
	            entity.setPpPoblacionProyectadaFuturaMetodoGeometrico(FacesUtils.checkDouble(
	                    txtPpPoblacionProyectadaFuturaMetodoGeometrico));
	            entity.setPpPoblacionProyectadaFuturaMetodoLogaritmico(FacesUtils.checkDouble(
	                    txtPpPoblacionProyectadaFuturaMetodoLogaritmico));
	            entity.setPpPoblacionProyectadaFuturaPf(FacesUtils.checkDouble(
	                    txtPpPoblacionProyectadaFuturaPf));
	            entity.setPpRegistrarCuartoCenso(FacesUtils.checkString(
	                    txtPpRegistrarCuartoCenso));
	            entity.setPpRegistrarNovenoCenso(FacesUtils.checkString(
	                    txtPpRegistrarNovenoCenso));
	            entity.setPpRegistrarOctavoCenso(FacesUtils.checkString(
	                    txtPpRegistrarOctavoCenso));
	            entity.setPpRegistrarQuintoCenso(FacesUtils.checkString(
	                    txtPpRegistrarQuintoCenso));
	            entity.setPpRegistrarSegundoCenso(FacesUtils.checkString(
	                    txtPpRegistrarSegundoCenso));
	            entity.setPpRegistrarSeptimoCenso(FacesUtils.checkString(
	                    txtPpRegistrarSeptimoCenso));
	            entity.setPpRegistrarSextoCenso(FacesUtils.checkString(
	                    txtPpRegistrarSextoCenso));
	            entity.setPpRegistrarTdecimoCenso10(FacesUtils.checkString(
	                    txtPpRegistrarTdecimoCenso10));
	            entity.setPpRegistrarTercerCenso(FacesUtils.checkString(
	                    txtPpRegistrarTercerCenso));
	            entity.setPpTasaCrecimientoPoblacionalK(FacesUtils.checkDouble(
	                    txtPpTasaCrecimientoPoblacionalK));
	            entity.setPpTasaCrecimientoPoblacionalK1(FacesUtils.checkDouble(
	                    txtPpTasaCrecimientoPoblacionalK1));
	            entity.setPpTasaCrecimientoPoblacionalK2(FacesUtils.checkDouble(
	                    txtPpTasaCrecimientoPoblacionalK2));
	            entity.setPpTasaCrecimientoPoblacionalK3(FacesUtils.checkDouble(
	                    txtPpTasaCrecimientoPoblacionalK3));
	            entity.setPpTasaCrecimientoPoblacionalR(FacesUtils.checkDouble(
	                    txtPpTasaCrecimientoPoblacionalR));
	            entity.setPpTipoMetodoCalculoPoblacionFutura(FacesUtils.checkString(txtPpTipoMetodoCalculoPoblacionFutura));
			//termina
			entity.setCiudad((FacesUtils.checkLong(txtCiudadId_Ciudad) != null)
					? businessDelegatorView.getCiudad(FacesUtils.checkLong(txtCiudadId_Ciudad))
					: null);
			entity.setAnioFiscal (FacesUtils.checkLong(txtAnioFiscal));

			Long secuenciaCriterio = 0l;
			if (dataProyectoCriteriosSeleccion != null && dataProyectoCriteriosSeleccion.size() > 0) {

				for (ProyectoCriteriosSeleccionDTO d : dataProyectoCriteriosSeleccion) {
					secuenciaCriterio += 1L;
					d.setSecuencia(secuenciaCriterio);

				}

			}
			Long secuenciaAlternativa = 0l;
			if (dataProyectoAlternativaSta != null && dataProyectoAlternativaSta.size() > 0) {

				for (ProyectoAlternativaStaDTO d : dataProyectoAlternativaSta) {
					secuenciaAlternativa += 1L;
					d.setSecuencia(secuenciaAlternativa);

				}

			}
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
			String secuencia = "SecuenciaProyeccion";
			if(entity.getSecuencia()!=null) {
				if(entity.getSecuencia().equals("SecuenciaDatos") ) {
				entity.setSecuencia("SecuenciaDatos");
				}
			}else {
				entity.setSecuencia("SecuenciaDatos");
			}
			entity.setCompania(compania);
			entity.setEstado(FacesUtils.checkString(txtEstado));
			entity.setFechaModificacion(date);
			entity.setUsuarioModificacion(usuarioId);
			entity.setCodigo(FacesUtils.checkString(txtCodigo));
			entity.setDescripcion(FacesUtils.checkString(txtDescripcion));
			entity.setInfoAdicional(FacesUtils.checkString(txtInfoAdicional));
			entity.setInfoAdicional2(FacesUtils.checkString(txtInfoAdicional2));
			entity.setNombre(FacesUtils.checkString(txtNombre));
			entity.setPoblacion(FacesUtils.checkDouble(txtPoblacion));
			//nuevos
			 entity.setCcAporteComercial(FacesUtils.checkDouble(
	                    txtCcAporteComercial));
	            entity.setCcAporteIndustrial(FacesUtils.checkDouble(
	                    txtCcAporteIndustrial));
	            entity.setCcAporteInstitucional(FacesUtils.checkDouble(
	                    txtCcAporteInstitucional));
	            entity.setCcAporteMaximoCxErrada(FacesUtils.checkDouble(
	                    txtCcAporteMaximoCxErrada));
	            entity.setCcAportePorInfiltracion(FacesUtils.checkDouble(
	                    txtCcAportePorInfiltracion));
	            entity.setCcAreaAlcantarilladoInfluenciaPorInfiltracion(FacesUtils.checkDouble(
	                    txtCcAreaAlcantarilladoInfluenciaPorInfiltracion));
	            entity.setCcAreaComercial(FacesUtils.checkDouble(txtCcAreaComercial));
	            entity.setCcAreaIndustrial(FacesUtils.checkDouble(
	                    txtCcAreaIndustrial));
	            entity.setCcAreaInstitucional(FacesUtils.checkDouble(
	                    txtCcAreaInstitucional));
	            entity.setCcAreaServidaCxErrada(FacesUtils.checkDouble(
	                    txtCcAreaServidaCxErrada));
	            entity.setCcCaudalAguaMedioDisenoLtdia(FacesUtils.checkDouble(
	                    txtCcCaudalAguaMedioDisenoLtdia));
	            entity.setCcCaudalAguaMedioDisenoM3dia(FacesUtils.checkDouble(
	                    txtCcCaudalAguaMedioDisenoM3dia));
	            entity.setCcCaudalAguaNoDomesticadasAporteComercial(FacesUtils.checkString(
	                    txtCcCaudalAguaNoDomesticadasAporteComercial));
	            entity.setCcCaudalAguaNoDomesticadasAporteIndustrial(FacesUtils.checkString(
	                    txtCcCaudalAguaNoDomesticadasAporteIndustrial));
	            entity.setCcCaudalAguaNoDomesticadasAporteInstitucional(FacesUtils.checkString(
	                    txtCcCaudalAguaNoDomesticadasAporteInstitucional));
	            entity.setCcCaudalAguaNoDomesticadasCaudalInfiltracion(FacesUtils.checkString(
	                    txtCcCaudalAguaNoDomesticadasCaudalInfiltracion));
	            entity.setCcCaudalAguaNoDomesticadasConexionesErradas(FacesUtils.checkString(
	                    txtCcCaudalAguaNoDomesticadasConexionesErradas));
	            entity.setCcCaudalAguasResidualesDomesticasLts(FacesUtils.checkDouble(
	                    txtCcCaudalAguasResidualesDomesticasLts));
	            entity.setCcCaudalAguasResidualesDomesticasM3dia(FacesUtils.checkDouble(
	                    txtCcCaudalAguasResidualesDomesticasM3dia));
	            entity.setCcCaudalAguasResidualesGenOcuPermanentesLtdia(FacesUtils.checkDouble(
	                    txtCcCaudalAguasResidualesGenOcuPermanentesLtdia));
	            entity.setCcCaudalAguasResidualesGenOcuPermanentesM3dia(FacesUtils.checkDouble(
	                    txtCcCaudalAguasResidualesGenOcuPermanentesM3dia));
	            entity.setCcCaudalAguasResidualesGenOcuTemporalesLtdia(FacesUtils.checkDouble(
	                    txtCcCaudalAguasResidualesGenOcuTemporalesLtdia));
	            entity.setCcCaudalAguasResidualesGenOcuTemporalesM3dia(FacesUtils.checkDouble(
	                    txtCcCaudalAguasResidualesGenOcuTemporalesM3dia));
	            entity.setCcCaudalComercialLts(FacesUtils.checkDouble(
	                    txtCcCaudalComercialLts));
	            entity.setCcCaudalComercialM3dia(FacesUtils.checkDouble(
	                    txtCcCaudalComercialM3dia));
	            entity.setCcCaudalIndustrialLts(FacesUtils.checkDouble(
	                    txtCcCaudalIndustrialLts));
	            entity.setCcCaudalIndustrialM3dia(FacesUtils.checkDouble(
	                    txtCcCaudalIndustrialM3dia));
	            entity.setCcCaudalInfiltracionPorAreaAlcantarilladoLts(FacesUtils.checkDouble(
	                    txtCcCaudalInfiltracionPorAreaAlcantarilladoLts));
	            entity.setCcCaudalInfiltracionPorAreaAlcantarilladoM3dia(FacesUtils.checkDouble(
	                    txtCcCaudalInfiltracionPorAreaAlcantarilladoM3dia));
	            entity.setCcCaudalInfiltracionPorExtensionRedLts(FacesUtils.checkDouble(
	                    txtCcCaudalInfiltracionPorExtensionRedLts));
	            entity.setCcCaudalInfiltracionPorExtensionRedM3dia(FacesUtils.checkDouble(
	                    txtCcCaudalInfiltracionPorExtensionRedM3dia));
	            entity.setCcCaudalInstitucionalLts(FacesUtils.checkDouble(
	                    txtCcCaudalInstitucionalLts));
	            entity.setCcCaudalInstitucionalM3dia(FacesUtils.checkDouble(
	                    txtCcCaudalInstitucionalM3dia));
	            entity.setCcCaudalMedioIndustrialLts(FacesUtils.checkDouble(
	                    txtCcCaudalMedioIndustrialLts));
	            entity.setCcCaudalMedioIndustrialM3dia(FacesUtils.checkDouble(
	                    txtCcCaudalMedioIndustrialM3dia));
	            entity.setCcCaudalPorConexionErradaLts(FacesUtils.checkDouble(
	                    txtCcCaudalPorConexionErradaLts));
	            entity.setCcCaudalPorConexionErradaM3dia(FacesUtils.checkDouble(
	                    txtCcCaudalPorConexionErradaM3dia));
	            entity.setCcLongitudAlcantarillado(FacesUtils.checkDouble(
	                    txtCcLongitudAlcantarillado));
	            entity.setCcMetodoCalculoCaudalInfiltracion(FacesUtils.checkString(
	                    txtCcMetodoCalculoCaudalInfiltracion));
	            entity.setCcTasaInfiltracion(FacesUtils.checkDouble(
	                    txtCcTasaInfiltracion));
	            entity.setCcTieneRegistrosMedicionCaudalesOrigenIndustrial(FacesUtils.checkString(
	                    txtCcTieneRegistrosMedicionCaudalesOrigenIndustrial));
	            entity.setCmdCaudalMaximoDiarioLts(FacesUtils.checkDouble(
	                    txtCmdCaudalMaximoDiarioLts));
	            entity.setCmdCaudalMaximoDiarioM3dia(FacesUtils.checkDouble(
	                    txtCmdCaudalMaximoDiarioM3dia));
	            entity.setCmdCaudalMaximoDiarioM3s(FacesUtils.checkDouble(
	                    txtCmdCaudalMaximoDiarioM3s));
	            entity.setCmdCaudalMedioDiarioLts(FacesUtils.checkDouble(
	                    txtCmdCaudalMedioDiarioLts));
	            entity.setCmdCaudalMedioDiarioM3dia(FacesUtils.checkDouble(
	                    txtCmdCaudalMedioDiarioM3dia));
	            entity.setCmdCaudalMedioDiarioM3s(FacesUtils.checkDouble(
	                    txtCmdCaudalMedioDiarioM3s));
	            entity.setCmdCaudalMinimoDiarioLts(FacesUtils.checkDouble(
	                    txtCmdCaudalMinimoDiarioLts));
	            entity.setCmdCaudalMinimoDiarioM3dia(FacesUtils.checkDouble(
	                    txtCmdCaudalMinimoDiarioM3dia));
	            entity.setCmdCaudalMinimoDiarioM3s(FacesUtils.checkDouble(
	                    txtCmdCaudalMinimoDiarioM3s));
	            entity.setCmdCoeficienteHorarioMenorConsumo(FacesUtils.checkDouble(
	                    txtCmdCoeficienteHorarioMenorConsumo));
	            entity.setCmdCoeficienteMayoracionVrh(FacesUtils.checkDouble(
	                    txtCmdCoeficienteMayoracionVrh));
	            entity.setDeAnioCensoMasAntiguo(FacesUtils.checkDouble(
	                    txtDeAnioCensoMasAntiguo));
	            entity.setDeAnioCensoMasReciente(FacesUtils.checkDouble(
	                    txtDeAnioCensoMasReciente));
	            entity.setDeAnioProyecto(FacesUtils.checkLong(txtDeAnioProyecto));
	            entity.setDeCaudalMaximoDiarioLts(FacesUtils.checkDouble(
	                    txtDeCaudalMaximoDiarioLts));
	            entity.setDeCaudalMaximoDiarioM3d(FacesUtils.checkDouble(
	                    txtDeCaudalMaximoDiarioM3d));
	            entity.setDeCaudalMaximoDiarioM3s(FacesUtils.checkDouble(
	                    txtDeCaudalMaximoDiarioM3s));
	            entity.setDeCaudalMedioDiarioLts(FacesUtils.checkDouble(
	                    txtDeCaudalMedioDiarioLts));
	            entity.setDeCaudalMedioDiarioM3d(FacesUtils.checkDouble(
	                    txtDeCaudalMedioDiarioM3d));
	            entity.setDeCaudalMedioDiarioM3s(FacesUtils.checkDouble(
	                    txtDeCaudalMedioDiarioM3s));
	            entity.setDeCaudalMinimoDiarioLts(FacesUtils.checkDouble(
	                    txtDeCaudalMinimoDiarioLts));
	            entity.setDeCaudalMinimoDiarioM3d(FacesUtils.checkDouble(
	                    txtDeCaudalMinimoDiarioM3d));
	            entity.setDeCaudalMinimoDiarioM3s(FacesUtils.checkDouble(
	                    txtDeCaudalMinimoDiarioM3s));
	            entity.setDeCoeficienteRetorno(FacesUtils.checkDouble(
	                    txtDeCoeficienteRetorno));
	            entity.setDeContribuccionAguaResidualOcuPermanentes(FacesUtils.checkDouble(
	                    txtDeContribuccionAguaResidualOcuPermanentes));
	            entity.setDeContribuccionAguaResidualOcuTemporales(FacesUtils.checkDouble(
	                    txtDeContribuccionAguaResidualOcuTemporales));
	            entity.setDeDotacionNetaAguaPotable(FacesUtils.checkDouble(
	                    txtDeDotacionNetaAguaPotable));
	            entity.setDeFechaProyecto(FacesUtils.checkDate(txtDeFechaProyecto));
	            entity.setDeNumeroOcupantesPermanentes(FacesUtils.checkDouble(
	                    txtDeNumeroOcupantesPermanentes));
	            entity.setDeNumeroOcupantesTemporales(FacesUtils.checkDouble(
	                    txtDeNumeroOcupantesTemporales));
	            entity.setDePeriodoDisenoAnios(FacesUtils.checkDouble(
	                    txtDePeriodoDisenoAnios));
	            entity.setDePoblacionCensoMasAntiguo(FacesUtils.checkDouble(
	                    txtDePoblacionCensoMasAntiguo));
	            entity.setDePoblacionCensoMasReciente(FacesUtils.checkDouble(
	                    txtDePoblacionCensoMasReciente));
	            entity.setDeTemperaturaMediaLocalidad(FacesUtils.checkDouble(
	                    txtDeTemperaturaMediaLocalidad));
	            entity.setDeTieneDatosCaudalesDiseno(FacesUtils.checkString(
	                    txtDeTieneDatosCaudalesDiseno));
	            entity.setDeTipoProyecto(FacesUtils.checkString(txtDeTipoProyecto));
	            entity.setPpAnioCensoAdicional1(FacesUtils.checkDouble(
	                    txtPpAnioCensoAdicional1));
	            entity.setPpAnioCensoAdicional10(FacesUtils.checkDouble(
	                    txtPpAnioCensoAdicional10));
	            entity.setPpAnioCensoAdicional2(FacesUtils.checkDouble(
	                    txtPpAnioCensoAdicional2));
	            entity.setPpAnioCensoAdicional3(FacesUtils.checkDouble(
	                    txtPpAnioCensoAdicional3));
	            entity.setPpAnioCensoAdicional4(FacesUtils.checkDouble(
	                    txtPpAnioCensoAdicional4));
	            entity.setPpAnioCensoAdicional5(FacesUtils.checkDouble(
	                    txtPpAnioCensoAdicional5));
	            entity.setPpAnioCensoAdicional6(FacesUtils.checkDouble(
	                    txtPpAnioCensoAdicional6));
	            entity.setPpAnioCensoAdicional7(FacesUtils.checkDouble(
	                    txtPpAnioCensoAdicional7));
	            entity.setPpAnioCensoAdicional8(FacesUtils.checkDouble(
	                    txtPpAnioCensoAdicional8));
	            entity.setPpAnioCensoAdicional9(FacesUtils.checkDouble(
	                    txtPpAnioCensoAdicional9));
	            entity.setPpPoblacionCensoAdicional1(FacesUtils.checkDouble(
	                    txtPpPoblacionCensoAdicional1));
	            entity.setPpPoblacionCensoAdicional10(FacesUtils.checkDouble(
	                    txtPpPoblacionCensoAdicional10));
	            entity.setPpPoblacionCensoAdicional2(FacesUtils.checkDouble(
	                    txtPpPoblacionCensoAdicional2));
	            entity.setPpPoblacionCensoAdicional3(FacesUtils.checkDouble(
	                    txtPpPoblacionCensoAdicional3));
	            entity.setPpPoblacionCensoAdicional4(FacesUtils.checkDouble(
	                    txtPpPoblacionCensoAdicional4));
	            entity.setPpPoblacionCensoAdicional5(FacesUtils.checkDouble(
	                    txtPpPoblacionCensoAdicional5));
	            entity.setPpPoblacionCensoAdicional6(FacesUtils.checkDouble(
	                    txtPpPoblacionCensoAdicional6));
	            entity.setPpPoblacionCensoAdicional7(FacesUtils.checkDouble(
	                    txtPpPoblacionCensoAdicional7));
	            entity.setPpPoblacionCensoAdicional8(FacesUtils.checkDouble(
	                    txtPpPoblacionCensoAdicional8));
	            entity.setPpPoblacionCensoAdicional9(FacesUtils.checkDouble(
	                    txtPpPoblacionCensoAdicional9));
	            entity.setPpPoblacionProyectadaFuturaMetodoAritmetico(FacesUtils.checkDouble(
	                    txtPpPoblacionProyectadaFuturaMetodoAritmetico));
	            entity.setPpPoblacionProyectadaFuturaMetodoGeometrico(FacesUtils.checkDouble(
	                    txtPpPoblacionProyectadaFuturaMetodoGeometrico));
	            entity.setPpPoblacionProyectadaFuturaMetodoLogaritmico(FacesUtils.checkDouble(
	                    txtPpPoblacionProyectadaFuturaMetodoLogaritmico));
	            entity.setPpPoblacionProyectadaFuturaPf(FacesUtils.checkDouble(
	                    txtPpPoblacionProyectadaFuturaPf));
	            entity.setPpRegistrarCuartoCenso(FacesUtils.checkString(
	                    txtPpRegistrarCuartoCenso));
	            entity.setPpRegistrarNovenoCenso(FacesUtils.checkString(
	                    txtPpRegistrarNovenoCenso));
	            entity.setPpRegistrarOctavoCenso(FacesUtils.checkString(
	                    txtPpRegistrarOctavoCenso));
	            entity.setPpRegistrarQuintoCenso(FacesUtils.checkString(
	                    txtPpRegistrarQuintoCenso));
	            entity.setPpRegistrarSegundoCenso(FacesUtils.checkString(
	                    txtPpRegistrarSegundoCenso));
	            entity.setPpRegistrarSeptimoCenso(FacesUtils.checkString(
	                    txtPpRegistrarSeptimoCenso));
	            entity.setPpRegistrarSextoCenso(FacesUtils.checkString(
	                    txtPpRegistrarSextoCenso));
	            entity.setPpRegistrarTdecimoCenso10(FacesUtils.checkString(
	                    txtPpRegistrarTdecimoCenso10));
	            entity.setPpRegistrarTercerCenso(FacesUtils.checkString(
	                    txtPpRegistrarTercerCenso));
	            entity.setPpTasaCrecimientoPoblacionalK(FacesUtils.checkDouble(
	                    txtPpTasaCrecimientoPoblacionalK));
	            entity.setPpTasaCrecimientoPoblacionalK1(FacesUtils.checkDouble(
	                    txtPpTasaCrecimientoPoblacionalK1));
	            entity.setPpTasaCrecimientoPoblacionalK2(FacesUtils.checkDouble(
	                    txtPpTasaCrecimientoPoblacionalK2));
	            entity.setPpTasaCrecimientoPoblacionalK3(FacesUtils.checkDouble(
	                    txtPpTasaCrecimientoPoblacionalK3));
	            entity.setPpTasaCrecimientoPoblacionalR(FacesUtils.checkDouble(
	                    txtPpTasaCrecimientoPoblacionalR));
	            entity.setPpTipoMetodoCalculoPoblacionFutura(FacesUtils.checkString(
	                    txtPpTipoMetodoCalculoPoblacionFutura));
			//termina
			entity.setCiudad((FacesUtils.checkLong(txtCiudadId_Ciudad) != null)
					? businessDelegatorView.getCiudad(FacesUtils.checkLong(txtCiudadId_Ciudad))
					: null);
			Long secuenciaCriterio = 0l;
			if (dataProyectoCriteriosSeleccion != null && dataProyectoCriteriosSeleccion.size() > 0) {

				for (ProyectoCriteriosSeleccionDTO d : dataProyectoCriteriosSeleccion) {
					secuenciaCriterio += 1L;
					d.setSecuencia(secuenciaCriterio);

				}

			}
			Long secuenciaAlternativa = 0l;
			if (dataProyectoAlternativaSta != null && dataProyectoAlternativaSta.size() > 0) {

				for (ProyectoAlternativaStaDTO d : dataProyectoAlternativaSta) {
					secuenciaAlternativa += 1L;
					d.setSecuencia(secuenciaAlternativa);

				}

			}

			businessDelegatorView.updateProyecto(entity, dataProyectoAlternativaSta, dataProyectoCriteriosSeleccion);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
			action_clear();
		} catch (Exception e) {
			data = null;
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}
	

	public String action_editProyeccionPoblacional(ActionEvent evt) {
		selectedProyecto = (ProyectoDTO) (evt.getComponent().getAttributes().get("selectedProyecto"));
		try {
			txtDePeriodoDisenoAnios.setValue(selectedProyecto.getDePeriodoDisenoAnios());
	        txtDePeriodoDisenoAnios.setDisabled(true);
			txtAnioFiscal.setValue(selectedProyecto.getAnioFiscal());
	        txtAnioFiscal.setDisabled(true);
	        txtDeTipoProyecto.setValue(selectedProyecto.getDeTipoProyecto());
	        txtDeTipoProyecto.setDisabled(true);
	        txtDeNumeroOcupantesPermanentes.setValue(selectedProyecto.getDeNumeroOcupantesPermanentes());
	        txtDeNumeroOcupantesPermanentes.setDisabled(true);
	        txtDeNumeroOcupantesTemporales.setValue(selectedProyecto.getDeNumeroOcupantesTemporales());
	        txtDeNumeroOcupantesTemporales.setDisabled(true);
	        txtDePoblacionCensoMasAntiguo.setValue(selectedProyecto.getDePoblacionCensoMasAntiguo());
	        txtDePoblacionCensoMasAntiguo.setDisabled(true);
	        txtDePoblacionCensoMasReciente.setValue(selectedProyecto.getDePoblacionCensoMasReciente());
	        txtDePoblacionCensoMasReciente.setDisabled(true);	        	
			txtDeAnioCensoMasAntiguo.setValue(selectedProyecto.getDeAnioCensoMasAntiguo().longValue());
	        txtDeAnioCensoMasAntiguo.setDisabled(true);
	        txtDeAnioCensoMasReciente.setValue(selectedProyecto.getDeAnioCensoMasReciente().longValue());
	        txtDeAnioCensoMasReciente.setDisabled(true);
	        if(selectedProyecto.getDeTipoProyecto()!= null && selectedProyecto.getDeTipoProyecto().equals("Tratamiento in situ")){
	        txtPpTipoMetodoCalculoPoblacionFutura.setValue(selectedProyecto.getPpTipoMetodoCalculoPoblacionFutura());
	        txtPpTipoMetodoCalculoPoblacionFutura.setDisabled(true);
	        }else{
	        	txtPpTipoMetodoCalculoPoblacionFutura.setValue(selectedProyecto.getPpTipoMetodoCalculoPoblacionFutura());
		        txtPpTipoMetodoCalculoPoblacionFutura.setDisabled(false);
	        }
	        txtPpPoblacionProyectadaFuturaMetodoAritmetico.setValue(selectedProyecto.getPpPoblacionProyectadaFuturaMetodoAritmetico());
	        txtPpPoblacionProyectadaFuturaMetodoAritmetico.setDisabled(true);
	        txtPpPoblacionProyectadaFuturaMetodoGeometrico.setValue(selectedProyecto.getPpPoblacionProyectadaFuturaMetodoGeometrico());
	        txtPpPoblacionProyectadaFuturaMetodoGeometrico.setDisabled(true);
	        txtPpPoblacionProyectadaFuturaPf.setValue(selectedProyecto.getPpPoblacionProyectadaFuturaPf());
	        txtPpPoblacionProyectadaFuturaPf.setDisabled(true);
	        txtPpTasaCrecimientoPoblacionalR.setValue(selectedProyecto.getPpTasaCrecimientoPoblacionalR());
	        txtPpTasaCrecimientoPoblacionalR.setDisabled(true);
	        txtPpTasaCrecimientoPoblacionalK.setValue(selectedProyecto.getPpTasaCrecimientoPoblacionalK());
	        txtPpTasaCrecimientoPoblacionalK.setDisabled(true);
	        txtPpTasaCrecimientoPoblacionalK1.setValue(selectedProyecto.getPpTasaCrecimientoPoblacionalK1());
	        txtPpTasaCrecimientoPoblacionalK1.setDisabled(true);
	        txtPpTasaCrecimientoPoblacionalK2.setValue(selectedProyecto.getPpTasaCrecimientoPoblacionalK2());
	        txtPpTasaCrecimientoPoblacionalK2.setDisabled(true);
	        txtPpTasaCrecimientoPoblacionalK3.setValue(selectedProyecto.getPpTasaCrecimientoPoblacionalK3());
	        txtPpTasaCrecimientoPoblacionalK3.setDisabled(true);
	        txtPpAnioCensoAdicional1.setValue(selectedProyecto.getPpAnioCensoAdicional1());
	        txtPpAnioCensoAdicional1.setDisabled(true);
	        txtPpAnioCensoAdicional10.setValue(selectedProyecto.getPpAnioCensoAdicional10());
	        txtPpAnioCensoAdicional10.setDisabled(true);
	        txtPpAnioCensoAdicional2.setValue(selectedProyecto.getPpAnioCensoAdicional2());
	        txtPpAnioCensoAdicional2.setDisabled(true);
	        txtPpAnioCensoAdicional3.setValue(selectedProyecto.getPpAnioCensoAdicional3());
	        txtPpAnioCensoAdicional3.setDisabled(true);
	        txtPpAnioCensoAdicional4.setValue(selectedProyecto.getPpAnioCensoAdicional4());
	        txtPpAnioCensoAdicional4.setDisabled(true);
	        txtPpAnioCensoAdicional5.setValue(selectedProyecto.getPpAnioCensoAdicional5());
	        txtPpAnioCensoAdicional5.setDisabled(true);
	        txtPpAnioCensoAdicional6.setValue(selectedProyecto.getPpAnioCensoAdicional6());
	        txtPpAnioCensoAdicional6.setDisabled(true);
	        txtPpAnioCensoAdicional7.setValue(selectedProyecto.getPpAnioCensoAdicional7());
	        txtPpAnioCensoAdicional7.setDisabled(true);
	        txtPpAnioCensoAdicional8.setValue(selectedProyecto.getPpAnioCensoAdicional8());
	        txtPpAnioCensoAdicional8.setDisabled(true);
	        txtPpAnioCensoAdicional9.setValue(selectedProyecto.getPpAnioCensoAdicional9());
	        txtPpAnioCensoAdicional9.setDisabled(true);
	        txtPpPoblacionCensoAdicional1.setValue(selectedProyecto.getPpPoblacionCensoAdicional1());
	        txtPpPoblacionCensoAdicional1.setDisabled(true);
	        txtPpPoblacionCensoAdicional10.setValue(selectedProyecto.getPpPoblacionCensoAdicional10());
	        txtPpPoblacionCensoAdicional10.setDisabled(true);
	        txtPpPoblacionCensoAdicional2.setValue(selectedProyecto.getPpPoblacionCensoAdicional2());
	        txtPpPoblacionCensoAdicional2.setDisabled(true);
	        txtPpPoblacionCensoAdicional3.setValue(selectedProyecto.getPpPoblacionCensoAdicional3());
	        txtPpPoblacionCensoAdicional3.setDisabled(true);
	        txtPpPoblacionCensoAdicional4.setValue(selectedProyecto.getPpPoblacionCensoAdicional4());
	        txtPpPoblacionCensoAdicional4.setDisabled(true);
	        txtPpPoblacionCensoAdicional5.setValue(selectedProyecto.getPpPoblacionCensoAdicional5());
	        txtPpPoblacionCensoAdicional5.setDisabled(true);
	        txtPpPoblacionCensoAdicional6.setValue(selectedProyecto.getPpPoblacionCensoAdicional6());
	        txtPpPoblacionCensoAdicional6.setDisabled(true);
	        txtPpPoblacionCensoAdicional7.setValue(selectedProyecto.getPpPoblacionCensoAdicional7());
	        txtPpPoblacionCensoAdicional7.setDisabled(true);
	        txtPpPoblacionCensoAdicional8.setValue(selectedProyecto.getPpPoblacionCensoAdicional8());
	        txtPpPoblacionCensoAdicional8.setDisabled(true);
	        txtPpPoblacionCensoAdicional9.setValue(selectedProyecto.getPpPoblacionCensoAdicional9());
	        txtPpPoblacionCensoAdicional9.setDisabled(true);
	        txtPpPoblacionProyectadaFuturaMetodoLogaritmico.setValue(selectedProyecto.getPpPoblacionProyectadaFuturaMetodoLogaritmico());
	        txtPpPoblacionProyectadaFuturaMetodoLogaritmico.setDisabled(true);
	        txtCensoAdicionales.setValue(selectedProyecto.getCensoAdicionales());
	        txtCensoAdicionales.setDisabled(true);
			btnSave.setDisabled(false);
			setShowDialog(true);

		} catch (Exception e) {
			entity = null;
		}

		return "";
	}
	
	public String action_modify_proyeccion() {
		try {
			if (entity == null) {
				Long proyectoId = new Long(selectedProyecto.getProyectoId());
				entity = businessDelegatorView.getProyecto(proyectoId);
			}
			Long compania = new Long(getCompaniaIdSession());
			Long usuarioId = new Long(getUsuarioIdSession());
			Date date = new Date();
			String estado = "A";
			String secuencia = "SecuenciaProyeccion";
			if(entity.getSecuencia()!=null) {
				if(entity.getSecuencia().equals("SecuenciaProyeccion")||entity.getSecuencia().equals("SecuenciaDatos") ) {
					entity.setSecuencia("SecuenciaProyeccion");
				}
			}
			entity.setSecuencia(secuencia);
			entity.setCompania(compania);
			entity.setEstado(FacesUtils.checkString(txtEstado));
			entity.setFechaModificacion(date);
			entity.setUsuarioModificacion(usuarioId);
			entity.setCodigo(FacesUtils.checkString(txtCodigo));
			entity.setDescripcion(FacesUtils.checkString(txtDescripcion));
			entity.setInfoAdicional(FacesUtils.checkString(txtInfoAdicional));
			entity.setInfoAdicional2(FacesUtils.checkString(txtInfoAdicional2));
			entity.setNombre(FacesUtils.checkString(txtNombre));
			entity.setPoblacion(FacesUtils.checkDouble(txtPoblacion));
			//nuevos
				entity.setCensoAdicionales(FacesUtils.checkDouble(txtCensoAdicionales));
	            entity.setDeAnioCensoMasAntiguo(FacesUtils.checkDouble(txtDeAnioCensoMasAntiguo));
	            entity.setDeAnioCensoMasReciente(FacesUtils.checkDouble(txtDeAnioCensoMasReciente));
	            entity.setDeFechaProyecto(FacesUtils.checkDate(txtDeFechaProyecto));
	            entity.setDeNumeroOcupantesPermanentes(FacesUtils.checkDouble(txtDeNumeroOcupantesPermanentes));
	            entity.setDeNumeroOcupantesTemporales(FacesUtils.checkDouble(txtDeNumeroOcupantesTemporales));
	            entity.setDePoblacionCensoMasAntiguo(FacesUtils.checkDouble(txtDePoblacionCensoMasAntiguo));
	            entity.setDePoblacionCensoMasReciente(FacesUtils.checkDouble(txtDePoblacionCensoMasReciente));
	            entity.setDeTipoProyecto(FacesUtils.checkString(txtDeTipoProyecto));
	            entity.setPpAnioCensoAdicional1(FacesUtils.checkDouble(txtPpAnioCensoAdicional1));
	            entity.setPpAnioCensoAdicional10(FacesUtils.checkDouble(txtPpAnioCensoAdicional10));
	            entity.setPpAnioCensoAdicional2(FacesUtils.checkDouble(txtPpAnioCensoAdicional2));
	            entity.setPpAnioCensoAdicional3(FacesUtils.checkDouble(txtPpAnioCensoAdicional3));
	            entity.setPpAnioCensoAdicional4(FacesUtils.checkDouble(txtPpAnioCensoAdicional4));
	            entity.setPpAnioCensoAdicional5(FacesUtils.checkDouble(txtPpAnioCensoAdicional5));
	            entity.setPpAnioCensoAdicional6(FacesUtils.checkDouble(txtPpAnioCensoAdicional6));
	            entity.setPpAnioCensoAdicional7(FacesUtils.checkDouble(txtPpAnioCensoAdicional7));
	            entity.setPpAnioCensoAdicional8(FacesUtils.checkDouble(txtPpAnioCensoAdicional8));
	            entity.setPpAnioCensoAdicional9(FacesUtils.checkDouble(txtPpAnioCensoAdicional9));
	            entity.setPpPoblacionCensoAdicional1(FacesUtils.checkDouble(txtPpPoblacionCensoAdicional1));
	            entity.setPpPoblacionCensoAdicional10(FacesUtils.checkDouble(txtPpPoblacionCensoAdicional10));
	            entity.setPpPoblacionCensoAdicional2(FacesUtils.checkDouble(txtPpPoblacionCensoAdicional2));
	            entity.setPpPoblacionCensoAdicional3(FacesUtils.checkDouble(txtPpPoblacionCensoAdicional3));
	            entity.setPpPoblacionCensoAdicional4(FacesUtils.checkDouble(txtPpPoblacionCensoAdicional4));
	            entity.setPpPoblacionCensoAdicional5(FacesUtils.checkDouble(txtPpPoblacionCensoAdicional5));
	            entity.setPpPoblacionCensoAdicional6(FacesUtils.checkDouble(txtPpPoblacionCensoAdicional6));
	            entity.setPpPoblacionCensoAdicional7(FacesUtils.checkDouble(txtPpPoblacionCensoAdicional7));
	            entity.setPpPoblacionCensoAdicional8(FacesUtils.checkDouble(txtPpPoblacionCensoAdicional8));
	            entity.setPpPoblacionCensoAdicional9(FacesUtils.checkDouble(txtPpPoblacionCensoAdicional9));
	            entity.setPpPoblacionProyectadaFuturaMetodoAritmetico(FacesUtils.checkDouble(txtPpPoblacionProyectadaFuturaMetodoAritmetico));
	            entity.setPpPoblacionProyectadaFuturaMetodoGeometrico(FacesUtils.checkDouble(txtPpPoblacionProyectadaFuturaMetodoGeometrico));
	            entity.setPpPoblacionProyectadaFuturaMetodoLogaritmico(FacesUtils.checkDouble(txtPpPoblacionProyectadaFuturaMetodoLogaritmico));
	            //entity.setPpPoblacionProyectadaFuturaPf(FacesUtils.checkDouble(txtPpPoblacionProyectadaFuturaPf));
	            //entity.setPpRegistrarCuartoCenso(FacesUtils.checkString(txtPpRegistrarCuartoCenso));
	            //entity.setPpRegistrarNovenoCenso(FacesUtils.checkString(txtPpRegistrarNovenoCenso));
	            //entity.setPpRegistrarOctavoCenso(FacesUtils.checkString(txtPpRegistrarOctavoCenso));
	            //entity.setPpRegistrarQuintoCenso(FacesUtils.checkString(txtPpRegistrarQuintoCenso));
	            //entity.setPpRegistrarSegundoCenso(FacesUtils.checkString(txtPpRegistrarSegundoCenso));
	            //entity.setPpRegistrarSeptimoCenso(FacesUtils.checkString(txtPpRegistrarSeptimoCenso));
	            //entity.setPpRegistrarSextoCenso(FacesUtils.checkString(txtPpRegistrarSextoCenso));
	            //entity.setPpRegistrarTdecimoCenso10(FacesUtils.checkString(txtPpRegistrarTdecimoCenso10));
	            //entity.setPpRegistrarTercerCenso(FacesUtils.checkString(txtPpRegistrarTercerCenso));
	            entity.setPpTasaCrecimientoPoblacionalK(FacesUtils.checkDouble(txtPpTasaCrecimientoPoblacionalK));
	            entity.setPpTasaCrecimientoPoblacionalK1(FacesUtils.checkDouble(txtPpTasaCrecimientoPoblacionalK1));
	            entity.setPpTasaCrecimientoPoblacionalK2(FacesUtils.checkDouble(txtPpTasaCrecimientoPoblacionalK2));
	            entity.setPpTasaCrecimientoPoblacionalK3(FacesUtils.checkDouble(txtPpTasaCrecimientoPoblacionalK3));
	            entity.setPpTasaCrecimientoPoblacionalR(FacesUtils.checkDouble(txtPpTasaCrecimientoPoblacionalR));
	            entity.setPpTipoMetodoCalculoPoblacionFutura(FacesUtils.checkString(txtPpTipoMetodoCalculoPoblacionFutura));
			//termina
			entity.setCiudad((FacesUtils.checkLong(txtCiudadId_Ciudad) != null)
					? businessDelegatorView.getCiudad(FacesUtils.checkLong(txtCiudadId_Ciudad))
					: null);
			Long secuenciaCriterio = 0l;
			if (dataProyectoCriteriosSeleccion != null && dataProyectoCriteriosSeleccion.size() > 0) {

				for (ProyectoCriteriosSeleccionDTO d : dataProyectoCriteriosSeleccion) {
					secuenciaCriterio += 1L;
					d.setSecuencia(secuenciaCriterio);

				}

			}
			Long secuenciaAlternativa = 0l;
			if (dataProyectoAlternativaSta != null && dataProyectoAlternativaSta.size() > 0) {

				for (ProyectoAlternativaStaDTO d : dataProyectoAlternativaSta) {
					secuenciaAlternativa += 1L;
					d.setSecuencia(secuenciaAlternativa);

				}

			}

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
				} else {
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

 

	public IBusinessDelegatorView getBusinessDelegatorView() {
		return businessDelegatorView;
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
				Object[] condicion = { "estado_1", true, "A", "=", "estado.estadoId", true, idEstadoResidencia,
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
				Long idProyecto = entity.getProyecto().getProyectoId();
				Long idAlternativa = entity.getAlternativaSta();

				Object[] condicion = { "alternativaSta.alternativaStaId", true, idAlternativa, "=",
						"proyecto.proyectoId", true, idProyecto, "=", };
				List<DatAnalisisJerarquicoSubcriterio> listaDet = (condicion != null)
						? businessDelegatorView.findByCriteriaInDatAnalisisJerarquicoSubcriterio(condicion, null, null)
						: null;
				if (listaDet != null && listaDet.size() > 0) {
					FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN,
							"No se puede borrar la alternativa, ya está asociada a un análisis jerárquico almacenado en la base de datos",
							"Upps!"));
				} else {

					businessDelegatorView.deleteProyectoAlternativaSta(entity);
					dataProyectoAlternativaSta.remove(selectProyectoAlternativaSta);

					Long secuenciaAlternativa = 0l;
					if (dataProyectoAlternativaSta != null && dataProyectoAlternativaSta.size() > 0) {

						for (ProyectoAlternativaStaDTO d : dataProyectoAlternativaSta) {
							secuenciaAlternativa += 1L;
							// d.setSecuencia(secuenciaAlternativa);
							ProyectoAlternativaSta entityDet = businessDelegatorView
									.getProyectoAlternativaSta(d.getProyectoAlternativaStaId());
							entityDet.setSecuencia(secuenciaAlternativa);
							businessDelegatorView.updateProyectoAlternativaSta(entityDet);

						}

					}

				}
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

				Long idProyecto = entity.getProyecto().getProyectoId();
				Long idCriterio = entity.getCriterioSeleccion();

				Object[] condicion = { "criterioSeleccion.criterioSeleccionId", true, idCriterio, "=",
						"proyecto.proyectoId", true, idProyecto, "=", };
				List<DatAnalisisJerarquicoSubcriterio> listaDet = (condicion != null)
						? businessDelegatorView.findByCriteriaInDatAnalisisJerarquicoSubcriterio(condicion, null, null)
						: null;
				if (listaDet != null && listaDet.size() > 0) {
					FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN,
							"No se puede borrar el criterio, ya está asociada a un análisis jerárquico de criterios almacenado en la base de datos",
							"Upps!"));
				} else {

					Object[] condicion2 = { "criterioSeleccionId.criterioSeleccionId", true, idCriterio, "=",
							"proyecto.proyectoId", true, idProyecto, "=", };
					List<DatAnalisisJerarquicoEvalCriterio> listaDet2 = (condicion2 != null)
							? businessDelegatorView.findByCriteriaInDatAnalisisJerarquicoEvalCriterio(condicion2, null,
									null)
							: null;
					if (listaDet2 != null && listaDet2.size() > 0) {
						FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN,
								"No se puede borrar el criterio, ya está asociada a un análisis jerárquico de criterios almacenado en la base de datos",
								"Upps!"));
					} else {

						businessDelegatorView.deleteProyectoCriteriosSeleccion(entity);
						dataProyectoCriteriosSeleccion.remove(selectProyectoCriteriosSeleccion);

						Long secuenciaCriterio = 0l;
						if (dataProyectoCriteriosSeleccion != null && dataProyectoCriteriosSeleccion.size() > 0) {

							for (ProyectoCriteriosSeleccionDTO d : dataProyectoCriteriosSeleccion) {
								secuenciaCriterio += 1L;
								// d.setSecuencia(secuenciaAlternativa);
								ProyectoCriteriosSeleccion entityDet = businessDelegatorView
										.getProyectoCriteriosSeleccion(d.getProyectoCriteriosId());
								entityDet.setSecuencia(secuenciaCriterio);
								businessDelegatorView.updateProyectoCriteriosSeleccion(entityDet);

							}
						}

					}
				}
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
			Long secuencia = 1L;

			Long usuarioId = new Long(getUsuarioIdSession());

			if (dataProyectoCriteriosSeleccion == null) {
				dataProyectoCriteriosSeleccion = new ArrayList<ProyectoCriteriosSeleccionDTO>();

			}

			boolean existeProducto = false;
			if (dataProyectoCriteriosSeleccion.size() > 0) {

				for (ProyectoCriteriosSeleccionDTO d : dataProyectoCriteriosSeleccion) {

					secuencia = d.getSecuencia() + 1L;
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
				ProyectoCriteriosSeleccionDTO2.setSecuencia(secuencia);

				ProyectoCriteriosSeleccionDTO2.setFechaCreacion(fechaCreacion);
				ProyectoCriteriosSeleccionDTO2.setUsuarioCreacion(usuarioId);
				ProyectoCriteriosSeleccionDTO2.setNombreCriterio(nombreCriterio);
				ProyectoCriteriosSeleccionDTO2.setFechaModificacion(fechaCreacion);
				ProyectoCriteriosSeleccionDTO2.setCriterioSeleccionId_CriterioSeleccion(CriteriosSeleccionId);

				if (dataProyectoCriteriosSeleccion.size() < 10) {
					dataProyectoCriteriosSeleccion.add(ProyectoCriteriosSeleccionDTO2);
					visibleCriterio = "visible";
				} else {
					FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN,
							"No se pueden agregar más de 10 criterios de selección ", "Upps!"));
				}

			}
			secuencia = null;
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
			Long secuencia = 1L;
			Long usuarioId = new Long(getUsuarioIdSession());

			if (dataProyectoAlternativaSta == null) {
				dataProyectoAlternativaSta = new ArrayList<ProyectoAlternativaStaDTO>();

			}

			boolean existeProducto = false;
			if (dataProyectoAlternativaSta.size() > 0) {

				for (ProyectoAlternativaStaDTO d : dataProyectoAlternativaSta) {
					secuencia = d.getSecuencia() + 1L;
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
				ProyectoAlternativaStaDTO2.setSecuencia(secuencia);

				if (dataProyectoAlternativaSta.size() < 10) {
					dataProyectoAlternativaSta.add(ProyectoAlternativaStaDTO2);
					visibleAlternativa = "visible";
				} else {
					FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN,
							"No se pueden agregar más de 10 alternativas de selección ", "Upps!"));
				}

			}
			secuencia = null;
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
				Long compania = new Long(getCompaniaIdSession());
				Long usuarioId = new Long(getUsuarioIdSession());
				List<AlternativaSta> lista = null;
				if (usuarioId == 1L) {
					Object[] condicion = { "estado", true, "A", "=" };
					lista = businessDelegatorView.findByCriteriaInAlternativaSta(condicion, null, null);
				} else {
					Object[] condicion = { "estado", true, "A", "=", "compania", true, compania, "=" };
					lista = businessDelegatorView.findByCriteriaInAlternativaSta(condicion, null, null);
				}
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
				Long compania = new Long(getCompaniaIdSession());
				Long usuarioId = new Long(getUsuarioIdSession());
				List<ListaCostos> lista = null;
				if (usuarioId == 1L) {
					Object[] condicion = { "estado", true, "A", "=" };
					lista = businessDelegatorView.findByCriteriaInListaCostos(condicion, null, null);
					selectItemCostos = new SelectItem[lista.size()];
				} else {
					Object[] condicion = { "estado", true, "A", "=", "compania", true, compania, "=" };
					lista = businessDelegatorView.findByCriteriaInListaCostos(condicion, null, null);
					selectItemCostos = new SelectItem[lista.size()];
				}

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
				Long compania = new Long(getCompaniaIdSession());
				Long usuarioId = new Long(getUsuarioIdSession());
				List<ListaBeneficios> lista = null;
				if (usuarioId == 1L) {
					Object[] condicion = { "estado", true, "A", "=" };
					lista = businessDelegatorView.findByCriteriaInListaBeneficios(condicion, null, null);
				} else {
					Object[] condicion = { "estado", true, "A", "=", "compania", true, compania, "=" };
					lista = businessDelegatorView.findByCriteriaInListaBeneficios(condicion, null, null);
				}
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
				List<CriterioSeleccion> lista = null;
				Long compania = new Long(getCompaniaIdSession());
				Long usuarioId = new Long(getUsuarioIdSession());
				if (usuarioId == 1L) {
					Object[] condicion = { "estado", true, "A", "=" };
					lista = businessDelegatorView.findByCriteriaInCriterioSeleccion(condicion, null, null);
				} else {
					Object[] condicion = { "estado", true, "A", "=", "compania", true, compania, "=" };
					lista = businessDelegatorView.findByCriteriaInCriterioSeleccion(condicion, null, null);
				}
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

	public InputText getTxtSecuenciaAlternativa() {
		return txtSecuenciaAlternativa;
	}

	public InputText getTxtSecuenciaCriterio() {
		return txtSecuenciaCriterio;
	}

	public void setTxtSecuenciaAlternativa(InputText txtSecuenciaAlternativa) {
		this.txtSecuenciaAlternativa = txtSecuenciaAlternativa;
	}

	public void setTxtSecuenciaCriterio(InputText txtSecuenciaCriterio) {
		this.txtSecuenciaCriterio = txtSecuenciaCriterio;
	}

	public String getVisibleAlternativa() {
		return visibleAlternativa;
	}

	public String getVisibleCriterio() {
		return visibleCriterio;
	}

	public void setVisibleAlternativa(String visibleAlternativa) {
		this.visibleAlternativa = visibleAlternativa;
	}

	public void setVisibleCriterio(String visibleCriterio) {
		this.visibleCriterio = visibleCriterio;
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

	public InputText getTxtCcAporteComercial() {
		return txtCcAporteComercial;
	}

	public void setTxtCcAporteComercial(InputText txtCcAporteComercial) {
		this.txtCcAporteComercial = txtCcAporteComercial;
	}

	public InputText getTxtCcAporteIndustrial() {
		return txtCcAporteIndustrial;
	}

	public void setTxtCcAporteIndustrial(InputText txtCcAporteIndustrial) {
		this.txtCcAporteIndustrial = txtCcAporteIndustrial;
	}

	public InputText getTxtCcAporteInstitucional() {
		return txtCcAporteInstitucional;
	}

	public void setTxtCcAporteInstitucional(InputText txtCcAporteInstitucional) {
		this.txtCcAporteInstitucional = txtCcAporteInstitucional;
	}

	public InputText getTxtCcAporteMaximoCxErrada() {
		return txtCcAporteMaximoCxErrada;
	}

	public void setTxtCcAporteMaximoCxErrada(InputText txtCcAporteMaximoCxErrada) {
		this.txtCcAporteMaximoCxErrada = txtCcAporteMaximoCxErrada;
	}

	public InputText getTxtCcAportePorInfiltracion() {
		return txtCcAportePorInfiltracion;
	}

	public void setTxtCcAportePorInfiltracion(InputText txtCcAportePorInfiltracion) {
		this.txtCcAportePorInfiltracion = txtCcAportePorInfiltracion;
	}

	public InputText getTxtCcAreaAlcantarilladoInfluenciaPorInfiltracion() {
		return txtCcAreaAlcantarilladoInfluenciaPorInfiltracion;
	}

	public void setTxtCcAreaAlcantarilladoInfluenciaPorInfiltracion(
			InputText txtCcAreaAlcantarilladoInfluenciaPorInfiltracion) {
		this.txtCcAreaAlcantarilladoInfluenciaPorInfiltracion = txtCcAreaAlcantarilladoInfluenciaPorInfiltracion;
	}

	public InputText getTxtCcAreaComercial() {
		return txtCcAreaComercial;
	}

	public void setTxtCcAreaComercial(InputText txtCcAreaComercial) {
		this.txtCcAreaComercial = txtCcAreaComercial;
	}

	public InputText getTxtCcAreaIndustrial() {
		return txtCcAreaIndustrial;
	}

	public void setTxtCcAreaIndustrial(InputText txtCcAreaIndustrial) {
		this.txtCcAreaIndustrial = txtCcAreaIndustrial;
	}

	public InputText getTxtCcAreaInstitucional() {
		return txtCcAreaInstitucional;
	}

	public void setTxtCcAreaInstitucional(InputText txtCcAreaInstitucional) {
		this.txtCcAreaInstitucional = txtCcAreaInstitucional;
	}

	public InputText getTxtCcAreaServidaCxErrada() {
		return txtCcAreaServidaCxErrada;
	}

	public void setTxtCcAreaServidaCxErrada(InputText txtCcAreaServidaCxErrada) {
		this.txtCcAreaServidaCxErrada = txtCcAreaServidaCxErrada;
	}

	public InputText getTxtCcCaudalAguaMedioDisenoLtdia() {
		return txtCcCaudalAguaMedioDisenoLtdia;
	}

	public void setTxtCcCaudalAguaMedioDisenoLtdia(InputText txtCcCaudalAguaMedioDisenoLtdia) {
		this.txtCcCaudalAguaMedioDisenoLtdia = txtCcCaudalAguaMedioDisenoLtdia;
	}

	public InputText getTxtCcCaudalAguaMedioDisenoM3dia() {
		return txtCcCaudalAguaMedioDisenoM3dia;
	}

	public void setTxtCcCaudalAguaMedioDisenoM3dia(InputText txtCcCaudalAguaMedioDisenoM3dia) {
		this.txtCcCaudalAguaMedioDisenoM3dia = txtCcCaudalAguaMedioDisenoM3dia;
	}

	public InputText getTxtCcCaudalAguaNoDomesticadasAporteComercial() {
		return txtCcCaudalAguaNoDomesticadasAporteComercial;
	}

	public void setTxtCcCaudalAguaNoDomesticadasAporteComercial(InputText txtCcCaudalAguaNoDomesticadasAporteComercial) {
		this.txtCcCaudalAguaNoDomesticadasAporteComercial = txtCcCaudalAguaNoDomesticadasAporteComercial;
	}

	public InputText getTxtCcCaudalAguaNoDomesticadasAporteIndustrial() {
		return txtCcCaudalAguaNoDomesticadasAporteIndustrial;
	}

	public void setTxtCcCaudalAguaNoDomesticadasAporteIndustrial(InputText txtCcCaudalAguaNoDomesticadasAporteIndustrial) {
		this.txtCcCaudalAguaNoDomesticadasAporteIndustrial = txtCcCaudalAguaNoDomesticadasAporteIndustrial;
	}

	public InputText getTxtCcCaudalAguaNoDomesticadasAporteInstitucional() {
		return txtCcCaudalAguaNoDomesticadasAporteInstitucional;
	}

	public void setTxtCcCaudalAguaNoDomesticadasAporteInstitucional(
			InputText txtCcCaudalAguaNoDomesticadasAporteInstitucional) {
		this.txtCcCaudalAguaNoDomesticadasAporteInstitucional = txtCcCaudalAguaNoDomesticadasAporteInstitucional;
	}

	public InputText getTxtCcCaudalAguaNoDomesticadasCaudalInfiltracion() {
		return txtCcCaudalAguaNoDomesticadasCaudalInfiltracion;
	}

	public void setTxtCcCaudalAguaNoDomesticadasCaudalInfiltracion(
			InputText txtCcCaudalAguaNoDomesticadasCaudalInfiltracion) {
		this.txtCcCaudalAguaNoDomesticadasCaudalInfiltracion = txtCcCaudalAguaNoDomesticadasCaudalInfiltracion;
	}

	public InputText getTxtCcCaudalAguaNoDomesticadasConexionesErradas() {
		return txtCcCaudalAguaNoDomesticadasConexionesErradas;
	}

	public void setTxtCcCaudalAguaNoDomesticadasConexionesErradas(
			InputText txtCcCaudalAguaNoDomesticadasConexionesErradas) {
		this.txtCcCaudalAguaNoDomesticadasConexionesErradas = txtCcCaudalAguaNoDomesticadasConexionesErradas;
	}

	public InputText getTxtCcCaudalAguasResidualesDomesticasLts() {
		return txtCcCaudalAguasResidualesDomesticasLts;
	}

	public void setTxtCcCaudalAguasResidualesDomesticasLts(InputText txtCcCaudalAguasResidualesDomesticasLts) {
		this.txtCcCaudalAguasResidualesDomesticasLts = txtCcCaudalAguasResidualesDomesticasLts;
	}

	public InputText getTxtCcCaudalAguasResidualesDomesticasM3dia() {
		return txtCcCaudalAguasResidualesDomesticasM3dia;
	}

	public void setTxtCcCaudalAguasResidualesDomesticasM3dia(InputText txtCcCaudalAguasResidualesDomesticasM3dia) {
		this.txtCcCaudalAguasResidualesDomesticasM3dia = txtCcCaudalAguasResidualesDomesticasM3dia;
	}

	public InputText getTxtCcCaudalAguasResidualesGenOcuPermanentesLtdia() {
		return txtCcCaudalAguasResidualesGenOcuPermanentesLtdia;
	}

	public void setTxtCcCaudalAguasResidualesGenOcuPermanentesLtdia(
			InputText txtCcCaudalAguasResidualesGenOcuPermanentesLtdia) {
		this.txtCcCaudalAguasResidualesGenOcuPermanentesLtdia = txtCcCaudalAguasResidualesGenOcuPermanentesLtdia;
	}

	public InputText getTxtCcCaudalAguasResidualesGenOcuPermanentesM3dia() {
		return txtCcCaudalAguasResidualesGenOcuPermanentesM3dia;
	}

	public void setTxtCcCaudalAguasResidualesGenOcuPermanentesM3dia(
			InputText txtCcCaudalAguasResidualesGenOcuPermanentesM3dia) {
		this.txtCcCaudalAguasResidualesGenOcuPermanentesM3dia = txtCcCaudalAguasResidualesGenOcuPermanentesM3dia;
	}

	public InputText getTxtCcCaudalAguasResidualesGenOcuTemporalesLtdia() {
		return txtCcCaudalAguasResidualesGenOcuTemporalesLtdia;
	}

	public void setTxtCcCaudalAguasResidualesGenOcuTemporalesLtdia(
			InputText txtCcCaudalAguasResidualesGenOcuTemporalesLtdia) {
		this.txtCcCaudalAguasResidualesGenOcuTemporalesLtdia = txtCcCaudalAguasResidualesGenOcuTemporalesLtdia;
	}

	public InputText getTxtCcCaudalAguasResidualesGenOcuTemporalesM3dia() {
		return txtCcCaudalAguasResidualesGenOcuTemporalesM3dia;
	}

	public void setTxtCcCaudalAguasResidualesGenOcuTemporalesM3dia(
			InputText txtCcCaudalAguasResidualesGenOcuTemporalesM3dia) {
		this.txtCcCaudalAguasResidualesGenOcuTemporalesM3dia = txtCcCaudalAguasResidualesGenOcuTemporalesM3dia;
	}

	public InputText getTxtCcCaudalComercialLts() {
		return txtCcCaudalComercialLts;
	}

	public void setTxtCcCaudalComercialLts(InputText txtCcCaudalComercialLts) {
		this.txtCcCaudalComercialLts = txtCcCaudalComercialLts;
	}

	public InputText getTxtCcCaudalComercialM3dia() {
		return txtCcCaudalComercialM3dia;
	}

	public void setTxtCcCaudalComercialM3dia(InputText txtCcCaudalComercialM3dia) {
		this.txtCcCaudalComercialM3dia = txtCcCaudalComercialM3dia;
	}

	public InputText getTxtCcCaudalIndustrialLts() {
		return txtCcCaudalIndustrialLts;
	}

	public void setTxtCcCaudalIndustrialLts(InputText txtCcCaudalIndustrialLts) {
		this.txtCcCaudalIndustrialLts = txtCcCaudalIndustrialLts;
	}

	public InputText getTxtCcCaudalIndustrialM3dia() {
		return txtCcCaudalIndustrialM3dia;
	}

	public void setTxtCcCaudalIndustrialM3dia(InputText txtCcCaudalIndustrialM3dia) {
		this.txtCcCaudalIndustrialM3dia = txtCcCaudalIndustrialM3dia;
	}

	public InputText getTxtCcCaudalInfiltracionPorAreaAlcantarilladoLts() {
		return txtCcCaudalInfiltracionPorAreaAlcantarilladoLts;
	}

	public void setTxtCcCaudalInfiltracionPorAreaAlcantarilladoLts(
			InputText txtCcCaudalInfiltracionPorAreaAlcantarilladoLts) {
		this.txtCcCaudalInfiltracionPorAreaAlcantarilladoLts = txtCcCaudalInfiltracionPorAreaAlcantarilladoLts;
	}

	public InputText getTxtCcCaudalInfiltracionPorAreaAlcantarilladoM3dia() {
		return txtCcCaudalInfiltracionPorAreaAlcantarilladoM3dia;
	}

	public void setTxtCcCaudalInfiltracionPorAreaAlcantarilladoM3dia(
			InputText txtCcCaudalInfiltracionPorAreaAlcantarilladoM3dia) {
		this.txtCcCaudalInfiltracionPorAreaAlcantarilladoM3dia = txtCcCaudalInfiltracionPorAreaAlcantarilladoM3dia;
	}

	public InputText getTxtCcCaudalInfiltracionPorExtensionRedLts() {
		return txtCcCaudalInfiltracionPorExtensionRedLts;
	}

	public void setTxtCcCaudalInfiltracionPorExtensionRedLts(InputText txtCcCaudalInfiltracionPorExtensionRedLts) {
		this.txtCcCaudalInfiltracionPorExtensionRedLts = txtCcCaudalInfiltracionPorExtensionRedLts;
	}

	public InputText getTxtCcCaudalInfiltracionPorExtensionRedM3dia() {
		return txtCcCaudalInfiltracionPorExtensionRedM3dia;
	}

	public void setTxtCcCaudalInfiltracionPorExtensionRedM3dia(InputText txtCcCaudalInfiltracionPorExtensionRedM3dia) {
		this.txtCcCaudalInfiltracionPorExtensionRedM3dia = txtCcCaudalInfiltracionPorExtensionRedM3dia;
	}

	public InputText getTxtCcCaudalInstitucionalLts() {
		return txtCcCaudalInstitucionalLts;
	}

	public void setTxtCcCaudalInstitucionalLts(InputText txtCcCaudalInstitucionalLts) {
		this.txtCcCaudalInstitucionalLts = txtCcCaudalInstitucionalLts;
	}

	public InputText getTxtCcCaudalInstitucionalM3dia() {
		return txtCcCaudalInstitucionalM3dia;
	}

	public void setTxtCcCaudalInstitucionalM3dia(InputText txtCcCaudalInstitucionalM3dia) {
		this.txtCcCaudalInstitucionalM3dia = txtCcCaudalInstitucionalM3dia;
	}

	public InputText getTxtCcCaudalMedioIndustrialLts() {
		return txtCcCaudalMedioIndustrialLts;
	}

	public void setTxtCcCaudalMedioIndustrialLts(InputText txtCcCaudalMedioIndustrialLts) {
		this.txtCcCaudalMedioIndustrialLts = txtCcCaudalMedioIndustrialLts;
	}

	public InputText getTxtCcCaudalMedioIndustrialM3dia() {
		return txtCcCaudalMedioIndustrialM3dia;
	}

	public void setTxtCcCaudalMedioIndustrialM3dia(InputText txtCcCaudalMedioIndustrialM3dia) {
		this.txtCcCaudalMedioIndustrialM3dia = txtCcCaudalMedioIndustrialM3dia;
	}

	public InputText getTxtCcCaudalPorConexionErradaLts() {
		return txtCcCaudalPorConexionErradaLts;
	}

	public void setTxtCcCaudalPorConexionErradaLts(InputText txtCcCaudalPorConexionErradaLts) {
		this.txtCcCaudalPorConexionErradaLts = txtCcCaudalPorConexionErradaLts;
	}

	public InputText getTxtCcCaudalPorConexionErradaM3dia() {
		return txtCcCaudalPorConexionErradaM3dia;
	}

	public void setTxtCcCaudalPorConexionErradaM3dia(InputText txtCcCaudalPorConexionErradaM3dia) {
		this.txtCcCaudalPorConexionErradaM3dia = txtCcCaudalPorConexionErradaM3dia;
	}

	public InputText getTxtCcLongitudAlcantarillado() {
		return txtCcLongitudAlcantarillado;
	}

	public void setTxtCcLongitudAlcantarillado(InputText txtCcLongitudAlcantarillado) {
		this.txtCcLongitudAlcantarillado = txtCcLongitudAlcantarillado;
	}

	public InputText getTxtCcMetodoCalculoCaudalInfiltracion() {
		return txtCcMetodoCalculoCaudalInfiltracion;
	}

	public void setTxtCcMetodoCalculoCaudalInfiltracion(InputText txtCcMetodoCalculoCaudalInfiltracion) {
		this.txtCcMetodoCalculoCaudalInfiltracion = txtCcMetodoCalculoCaudalInfiltracion;
	}

	public InputText getTxtCcTasaInfiltracion() {
		return txtCcTasaInfiltracion;
	}

	public void setTxtCcTasaInfiltracion(InputText txtCcTasaInfiltracion) {
		this.txtCcTasaInfiltracion = txtCcTasaInfiltracion;
	}

	public InputText getTxtCcTieneRegistrosMedicionCaudalesOrigenIndustrial() {
		return txtCcTieneRegistrosMedicionCaudalesOrigenIndustrial;
	}

	public void setTxtCcTieneRegistrosMedicionCaudalesOrigenIndustrial(
			InputText txtCcTieneRegistrosMedicionCaudalesOrigenIndustrial) {
		this.txtCcTieneRegistrosMedicionCaudalesOrigenIndustrial = txtCcTieneRegistrosMedicionCaudalesOrigenIndustrial;
	}

	public InputText getTxtCiudadId() {
		return txtCiudadId;
	}

	public void setTxtCiudadId(InputText txtCiudadId) {
		this.txtCiudadId = txtCiudadId;
	}

	public InputText getTxtCmdCaudalMaximoDiarioLts() {
		return txtCmdCaudalMaximoDiarioLts;
	}

	public void setTxtCmdCaudalMaximoDiarioLts(InputText txtCmdCaudalMaximoDiarioLts) {
		this.txtCmdCaudalMaximoDiarioLts = txtCmdCaudalMaximoDiarioLts;
	}

	public InputText getTxtCmdCaudalMaximoDiarioM3dia() {
		return txtCmdCaudalMaximoDiarioM3dia;
	}

	public void setTxtCmdCaudalMaximoDiarioM3dia(InputText txtCmdCaudalMaximoDiarioM3dia) {
		this.txtCmdCaudalMaximoDiarioM3dia = txtCmdCaudalMaximoDiarioM3dia;
	}

	public InputText getTxtCmdCaudalMaximoDiarioM3s() {
		return txtCmdCaudalMaximoDiarioM3s;
	}

	public void setTxtCmdCaudalMaximoDiarioM3s(InputText txtCmdCaudalMaximoDiarioM3s) {
		this.txtCmdCaudalMaximoDiarioM3s = txtCmdCaudalMaximoDiarioM3s;
	}

	public InputText getTxtCmdCaudalMedioDiarioLts() {
		return txtCmdCaudalMedioDiarioLts;
	}

	public void setTxtCmdCaudalMedioDiarioLts(InputText txtCmdCaudalMedioDiarioLts) {
		this.txtCmdCaudalMedioDiarioLts = txtCmdCaudalMedioDiarioLts;
	}

	public InputText getTxtCmdCaudalMedioDiarioM3dia() {
		return txtCmdCaudalMedioDiarioM3dia;
	}

	public void setTxtCmdCaudalMedioDiarioM3dia(InputText txtCmdCaudalMedioDiarioM3dia) {
		this.txtCmdCaudalMedioDiarioM3dia = txtCmdCaudalMedioDiarioM3dia;
	}

	public InputText getTxtCmdCaudalMedioDiarioM3s() {
		return txtCmdCaudalMedioDiarioM3s;
	}

	public void setTxtCmdCaudalMedioDiarioM3s(InputText txtCmdCaudalMedioDiarioM3s) {
		this.txtCmdCaudalMedioDiarioM3s = txtCmdCaudalMedioDiarioM3s;
	}

	public InputText getTxtCmdCaudalMinimoDiarioLts() {
		return txtCmdCaudalMinimoDiarioLts;
	}

	public void setTxtCmdCaudalMinimoDiarioLts(InputText txtCmdCaudalMinimoDiarioLts) {
		this.txtCmdCaudalMinimoDiarioLts = txtCmdCaudalMinimoDiarioLts;
	}

	public InputText getTxtCmdCaudalMinimoDiarioM3dia() {
		return txtCmdCaudalMinimoDiarioM3dia;
	}

	public void setTxtCmdCaudalMinimoDiarioM3dia(InputText txtCmdCaudalMinimoDiarioM3dia) {
		this.txtCmdCaudalMinimoDiarioM3dia = txtCmdCaudalMinimoDiarioM3dia;
	}

	public InputText getTxtCmdCaudalMinimoDiarioM3s() {
		return txtCmdCaudalMinimoDiarioM3s;
	}

	public void setTxtCmdCaudalMinimoDiarioM3s(InputText txtCmdCaudalMinimoDiarioM3s) {
		this.txtCmdCaudalMinimoDiarioM3s = txtCmdCaudalMinimoDiarioM3s;
	}

	public InputText getTxtCmdCoeficienteHorarioMenorConsumo() {
		return txtCmdCoeficienteHorarioMenorConsumo;
	}

	public void setTxtCmdCoeficienteHorarioMenorConsumo(InputText txtCmdCoeficienteHorarioMenorConsumo) {
		this.txtCmdCoeficienteHorarioMenorConsumo = txtCmdCoeficienteHorarioMenorConsumo;
	}

	public InputText getTxtCmdCoeficienteMayoracionVrh() {
		return txtCmdCoeficienteMayoracionVrh;
	}

	public void setTxtCmdCoeficienteMayoracionVrh(InputText txtCmdCoeficienteMayoracionVrh) {
		this.txtCmdCoeficienteMayoracionVrh = txtCmdCoeficienteMayoracionVrh;
	}

	public SelectOneMenu getTxtDeAnioCensoMasAntiguo() {
		return txtDeAnioCensoMasAntiguo;
	}

	public void setTxtDeAnioCensoMasAntiguo(SelectOneMenu txtDeAnioCensoMasAntiguo) {
		this.txtDeAnioCensoMasAntiguo = txtDeAnioCensoMasAntiguo;
	}

	public SelectOneMenu getTxtDeAnioCensoMasReciente() {
		return txtDeAnioCensoMasReciente;
	}

	public void setTxtDeAnioCensoMasReciente(SelectOneMenu txtDeAnioCensoMasReciente) {
		this.txtDeAnioCensoMasReciente = txtDeAnioCensoMasReciente;
	}

	public InputText getTxtDeAnioProyecto() {
		return txtDeAnioProyecto;
	}

	public void setTxtDeAnioProyecto(InputText txtDeAnioProyecto) {
		this.txtDeAnioProyecto = txtDeAnioProyecto;
	}

	public InputText getTxtDeCaudalMaximoDiarioLts() {
		return txtDeCaudalMaximoDiarioLts;
	}

	public void setTxtDeCaudalMaximoDiarioLts(InputText txtDeCaudalMaximoDiarioLts) {
		this.txtDeCaudalMaximoDiarioLts = txtDeCaudalMaximoDiarioLts;
	}

	public InputText getTxtDeCaudalMaximoDiarioM3d() {
		return txtDeCaudalMaximoDiarioM3d;
	}

	public void setTxtDeCaudalMaximoDiarioM3d(InputText txtDeCaudalMaximoDiarioM3d) {
		this.txtDeCaudalMaximoDiarioM3d = txtDeCaudalMaximoDiarioM3d;
	}

	public InputText getTxtDeCaudalMaximoDiarioM3s() {
		return txtDeCaudalMaximoDiarioM3s;
	}

	public void setTxtDeCaudalMaximoDiarioM3s(InputText txtDeCaudalMaximoDiarioM3s) {
		this.txtDeCaudalMaximoDiarioM3s = txtDeCaudalMaximoDiarioM3s;
	}

	public InputText getTxtDeCaudalMedioDiarioLts() {
		return txtDeCaudalMedioDiarioLts;
	}

	public void setTxtDeCaudalMedioDiarioLts(InputText txtDeCaudalMedioDiarioLts) {
		this.txtDeCaudalMedioDiarioLts = txtDeCaudalMedioDiarioLts;
	}

	public InputText getTxtDeCaudalMedioDiarioM3d() {
		return txtDeCaudalMedioDiarioM3d;
	}

	public void setTxtDeCaudalMedioDiarioM3d(InputText txtDeCaudalMedioDiarioM3d) {
		this.txtDeCaudalMedioDiarioM3d = txtDeCaudalMedioDiarioM3d;
	}

	public InputText getTxtDeCaudalMedioDiarioM3s() {
		return txtDeCaudalMedioDiarioM3s;
	}

	public void setTxtDeCaudalMedioDiarioM3s(InputText txtDeCaudalMedioDiarioM3s) {
		this.txtDeCaudalMedioDiarioM3s = txtDeCaudalMedioDiarioM3s;
	}

	public InputText getTxtDeCaudalMinimoDiarioLts() {
		return txtDeCaudalMinimoDiarioLts;
	}

	public void setTxtDeCaudalMinimoDiarioLts(InputText txtDeCaudalMinimoDiarioLts) {
		this.txtDeCaudalMinimoDiarioLts = txtDeCaudalMinimoDiarioLts;
	}

	public InputText getTxtDeCaudalMinimoDiarioM3d() {
		return txtDeCaudalMinimoDiarioM3d;
	}

	public void setTxtDeCaudalMinimoDiarioM3d(InputText txtDeCaudalMinimoDiarioM3d) {
		this.txtDeCaudalMinimoDiarioM3d = txtDeCaudalMinimoDiarioM3d;
	}

	public InputText getTxtDeCaudalMinimoDiarioM3s() {
		return txtDeCaudalMinimoDiarioM3s;
	}

	public void setTxtDeCaudalMinimoDiarioM3s(InputText txtDeCaudalMinimoDiarioM3s) {
		this.txtDeCaudalMinimoDiarioM3s = txtDeCaudalMinimoDiarioM3s;
	}

	public InputText getTxtDeCoeficienteRetorno() {
		return txtDeCoeficienteRetorno;
	}

	public void setTxtDeCoeficienteRetorno(InputText txtDeCoeficienteRetorno) {
		this.txtDeCoeficienteRetorno = txtDeCoeficienteRetorno;
	}

	public InputText getTxtDeContribuccionAguaResidualOcuPermanentes() {
		return txtDeContribuccionAguaResidualOcuPermanentes;
	}

	public void setTxtDeContribuccionAguaResidualOcuPermanentes(InputText txtDeContribuccionAguaResidualOcuPermanentes) {
		this.txtDeContribuccionAguaResidualOcuPermanentes = txtDeContribuccionAguaResidualOcuPermanentes;
	}

	public InputText getTxtDeContribuccionAguaResidualOcuTemporales() {
		return txtDeContribuccionAguaResidualOcuTemporales;
	}

	public void setTxtDeContribuccionAguaResidualOcuTemporales(InputText txtDeContribuccionAguaResidualOcuTemporales) {
		this.txtDeContribuccionAguaResidualOcuTemporales = txtDeContribuccionAguaResidualOcuTemporales;
	}

	public InputText getTxtDeDotacionNetaAguaPotable() {
		return txtDeDotacionNetaAguaPotable;
	}

	public void setTxtDeDotacionNetaAguaPotable(InputText txtDeDotacionNetaAguaPotable) {
		this.txtDeDotacionNetaAguaPotable = txtDeDotacionNetaAguaPotable;
	}

	public InputText getTxtDeNumeroOcupantesPermanentes() {
		return txtDeNumeroOcupantesPermanentes;
	}

	public void setTxtDeNumeroOcupantesPermanentes(InputText txtDeNumeroOcupantesPermanentes) {
		this.txtDeNumeroOcupantesPermanentes = txtDeNumeroOcupantesPermanentes;
	}

	public InputText getTxtDeNumeroOcupantesTemporales() {
		return txtDeNumeroOcupantesTemporales;
	}

	public void setTxtDeNumeroOcupantesTemporales(InputText txtDeNumeroOcupantesTemporales) {
		this.txtDeNumeroOcupantesTemporales = txtDeNumeroOcupantesTemporales;
	}

	public InputText getTxtDePeriodoDisenoAnios() {
		return txtDePeriodoDisenoAnios;
	}

	public void setTxtDePeriodoDisenoAnios(InputText txtDePeriodoDisenoAnios) {
		this.txtDePeriodoDisenoAnios = txtDePeriodoDisenoAnios;
	}

	public InputText getTxtDePoblacionCensoMasAntiguo() {
		return txtDePoblacionCensoMasAntiguo;
	}

	public void setTxtDePoblacionCensoMasAntiguo(InputText txtDePoblacionCensoMasAntiguo) {
		this.txtDePoblacionCensoMasAntiguo = txtDePoblacionCensoMasAntiguo;
	}

	public InputText getTxtDePoblacionCensoMasReciente() {
		return txtDePoblacionCensoMasReciente;
	}

	public void setTxtDePoblacionCensoMasReciente(InputText txtDePoblacionCensoMasReciente) {
		this.txtDePoblacionCensoMasReciente = txtDePoblacionCensoMasReciente;
	}

	public InputText getTxtDeTemperaturaMediaLocalidad() {
		return txtDeTemperaturaMediaLocalidad;
	}

	public void setTxtDeTemperaturaMediaLocalidad(InputText txtDeTemperaturaMediaLocalidad) {
		this.txtDeTemperaturaMediaLocalidad = txtDeTemperaturaMediaLocalidad;
	}

	public SelectOneMenu getTxtDeTieneDatosCaudalesDiseno() {
		return txtDeTieneDatosCaudalesDiseno;
	}

	public void setTxtDeTieneDatosCaudalesDiseno(SelectOneMenu txtDeTieneDatosCaudalesDiseno) {
		this.txtDeTieneDatosCaudalesDiseno = txtDeTieneDatosCaudalesDiseno;
	}

	public SelectOneMenu getTxtDeTipoProyecto() {
		return txtDeTipoProyecto;
	}

	public void setTxtDeTipoProyecto(SelectOneMenu txtDeTipoProyecto) {
		this.txtDeTipoProyecto = txtDeTipoProyecto;
	}

	public InputText getTxtPpAnioCensoAdicional1() {
		return txtPpAnioCensoAdicional1;
	}

	public void setTxtPpAnioCensoAdicional1(InputText txtPpAnioCensoAdicional1) {
		this.txtPpAnioCensoAdicional1 = txtPpAnioCensoAdicional1;
	}

	public InputText getTxtPpAnioCensoAdicional10() {
		return txtPpAnioCensoAdicional10;
	}

	public void setTxtPpAnioCensoAdicional10(InputText txtPpAnioCensoAdicional10) {
		this.txtPpAnioCensoAdicional10 = txtPpAnioCensoAdicional10;
	}

	public InputText getTxtPpAnioCensoAdicional2() {
		return txtPpAnioCensoAdicional2;
	}

	public void setTxtPpAnioCensoAdicional2(InputText txtPpAnioCensoAdicional2) {
		this.txtPpAnioCensoAdicional2 = txtPpAnioCensoAdicional2;
	}

	public InputText getTxtPpAnioCensoAdicional3() {
		return txtPpAnioCensoAdicional3;
	}

	public void setTxtPpAnioCensoAdicional3(InputText txtPpAnioCensoAdicional3) {
		this.txtPpAnioCensoAdicional3 = txtPpAnioCensoAdicional3;
	}

	public InputText getTxtPpAnioCensoAdicional4() {
		return txtPpAnioCensoAdicional4;
	}

	public void setTxtPpAnioCensoAdicional4(InputText txtPpAnioCensoAdicional4) {
		this.txtPpAnioCensoAdicional4 = txtPpAnioCensoAdicional4;
	}

	public InputText getTxtPpAnioCensoAdicional5() {
		return txtPpAnioCensoAdicional5;
	}

	public void setTxtPpAnioCensoAdicional5(InputText txtPpAnioCensoAdicional5) {
		this.txtPpAnioCensoAdicional5 = txtPpAnioCensoAdicional5;
	}

	public InputText getTxtPpAnioCensoAdicional6() {
		return txtPpAnioCensoAdicional6;
	}

	public void setTxtPpAnioCensoAdicional6(InputText txtPpAnioCensoAdicional6) {
		this.txtPpAnioCensoAdicional6 = txtPpAnioCensoAdicional6;
	}

	public InputText getTxtPpAnioCensoAdicional7() {
		return txtPpAnioCensoAdicional7;
	}

	public void setTxtPpAnioCensoAdicional7(InputText txtPpAnioCensoAdicional7) {
		this.txtPpAnioCensoAdicional7 = txtPpAnioCensoAdicional7;
	}

	public InputText getTxtPpAnioCensoAdicional8() {
		return txtPpAnioCensoAdicional8;
	}

	public void setTxtPpAnioCensoAdicional8(InputText txtPpAnioCensoAdicional8) {
		this.txtPpAnioCensoAdicional8 = txtPpAnioCensoAdicional8;
	}

	public InputText getTxtPpAnioCensoAdicional9() {
		return txtPpAnioCensoAdicional9;
	}

	public void setTxtPpAnioCensoAdicional9(InputText txtPpAnioCensoAdicional9) {
		this.txtPpAnioCensoAdicional9 = txtPpAnioCensoAdicional9;
	}

	public InputText getTxtPpPoblacionCensoAdicional1() {
		return txtPpPoblacionCensoAdicional1;
	}

	public void setTxtPpPoblacionCensoAdicional1(InputText txtPpPoblacionCensoAdicional1) {
		this.txtPpPoblacionCensoAdicional1 = txtPpPoblacionCensoAdicional1;
	}

	public InputText getTxtPpPoblacionCensoAdicional10() {
		return txtPpPoblacionCensoAdicional10;
	}

	public void setTxtPpPoblacionCensoAdicional10(InputText txtPpPoblacionCensoAdicional10) {
		this.txtPpPoblacionCensoAdicional10 = txtPpPoblacionCensoAdicional10;
	}

	public InputText getTxtPpPoblacionCensoAdicional2() {
		return txtPpPoblacionCensoAdicional2;
	}

	public void setTxtPpPoblacionCensoAdicional2(InputText txtPpPoblacionCensoAdicional2) {
		this.txtPpPoblacionCensoAdicional2 = txtPpPoblacionCensoAdicional2;
	}

	public InputText getTxtPpPoblacionCensoAdicional3() {
		return txtPpPoblacionCensoAdicional3;
	}

	public void setTxtPpPoblacionCensoAdicional3(InputText txtPpPoblacionCensoAdicional3) {
		this.txtPpPoblacionCensoAdicional3 = txtPpPoblacionCensoAdicional3;
	}

	public InputText getTxtPpPoblacionCensoAdicional4() {
		return txtPpPoblacionCensoAdicional4;
	}

	public void setTxtPpPoblacionCensoAdicional4(InputText txtPpPoblacionCensoAdicional4) {
		this.txtPpPoblacionCensoAdicional4 = txtPpPoblacionCensoAdicional4;
	}

	public InputText getTxtPpPoblacionCensoAdicional5() {
		return txtPpPoblacionCensoAdicional5;
	}

	public void setTxtPpPoblacionCensoAdicional5(InputText txtPpPoblacionCensoAdicional5) {
		this.txtPpPoblacionCensoAdicional5 = txtPpPoblacionCensoAdicional5;
	}

	public InputText getTxtPpPoblacionCensoAdicional6() {
		return txtPpPoblacionCensoAdicional6;
	}

	public void setTxtPpPoblacionCensoAdicional6(InputText txtPpPoblacionCensoAdicional6) {
		this.txtPpPoblacionCensoAdicional6 = txtPpPoblacionCensoAdicional6;
	}

	public InputText getTxtPpPoblacionCensoAdicional7() {
		return txtPpPoblacionCensoAdicional7;
	}

	public void setTxtPpPoblacionCensoAdicional7(InputText txtPpPoblacionCensoAdicional7) {
		this.txtPpPoblacionCensoAdicional7 = txtPpPoblacionCensoAdicional7;
	}

	public InputText getTxtPpPoblacionCensoAdicional8() {
		return txtPpPoblacionCensoAdicional8;
	}

	public void setTxtPpPoblacionCensoAdicional8(InputText txtPpPoblacionCensoAdicional8) {
		this.txtPpPoblacionCensoAdicional8 = txtPpPoblacionCensoAdicional8;
	}

	public InputText getTxtPpPoblacionCensoAdicional9() {
		return txtPpPoblacionCensoAdicional9;
	}

	public void setTxtPpPoblacionCensoAdicional9(InputText txtPpPoblacionCensoAdicional9) {
		this.txtPpPoblacionCensoAdicional9 = txtPpPoblacionCensoAdicional9;
	}

	public InputText getTxtPpPoblacionProyectadaFuturaMetodoAritmetico() {
		return txtPpPoblacionProyectadaFuturaMetodoAritmetico;
	}

	public void setTxtPpPoblacionProyectadaFuturaMetodoAritmetico(
			InputText txtPpPoblacionProyectadaFuturaMetodoAritmetico) {
		this.txtPpPoblacionProyectadaFuturaMetodoAritmetico = txtPpPoblacionProyectadaFuturaMetodoAritmetico;
	}

	public InputText getTxtPpPoblacionProyectadaFuturaMetodoGeometrico() {
		return txtPpPoblacionProyectadaFuturaMetodoGeometrico;
	}

	public void setTxtPpPoblacionProyectadaFuturaMetodoGeometrico(
			InputText txtPpPoblacionProyectadaFuturaMetodoGeometrico) {
		this.txtPpPoblacionProyectadaFuturaMetodoGeometrico = txtPpPoblacionProyectadaFuturaMetodoGeometrico;
	}

	public InputText getTxtPpPoblacionProyectadaFuturaMetodoLogaritmico() {
		return txtPpPoblacionProyectadaFuturaMetodoLogaritmico;
	}

	public void setTxtPpPoblacionProyectadaFuturaMetodoLogaritmico(
			InputText txtPpPoblacionProyectadaFuturaMetodoLogaritmico) {
		this.txtPpPoblacionProyectadaFuturaMetodoLogaritmico = txtPpPoblacionProyectadaFuturaMetodoLogaritmico;
	}

	public InputText getTxtPpPoblacionProyectadaFuturaPf() {
		return txtPpPoblacionProyectadaFuturaPf;
	}

	public void setTxtPpPoblacionProyectadaFuturaPf(InputText txtPpPoblacionProyectadaFuturaPf) {
		this.txtPpPoblacionProyectadaFuturaPf = txtPpPoblacionProyectadaFuturaPf;
	}

	public InputText getTxtPpRegistrarCuartoCenso() {
		return txtPpRegistrarCuartoCenso;
	}

	public void setTxtPpRegistrarCuartoCenso(InputText txtPpRegistrarCuartoCenso) {
		this.txtPpRegistrarCuartoCenso = txtPpRegistrarCuartoCenso;
	}

	public InputText getTxtPpRegistrarNovenoCenso() {
		return txtPpRegistrarNovenoCenso;
	}

	public void setTxtPpRegistrarNovenoCenso(InputText txtPpRegistrarNovenoCenso) {
		this.txtPpRegistrarNovenoCenso = txtPpRegistrarNovenoCenso;
	}

	public InputText getTxtPpRegistrarOctavoCenso() {
		return txtPpRegistrarOctavoCenso;
	}

	public void setTxtPpRegistrarOctavoCenso(InputText txtPpRegistrarOctavoCenso) {
		this.txtPpRegistrarOctavoCenso = txtPpRegistrarOctavoCenso;
	}

	public InputText getTxtPpRegistrarQuintoCenso() {
		return txtPpRegistrarQuintoCenso;
	}

	public void setTxtPpRegistrarQuintoCenso(InputText txtPpRegistrarQuintoCenso) {
		this.txtPpRegistrarQuintoCenso = txtPpRegistrarQuintoCenso;
	}

	public InputText getTxtPpRegistrarSegundoCenso() {
		return txtPpRegistrarSegundoCenso;
	}

	public void setTxtPpRegistrarSegundoCenso(InputText txtPpRegistrarSegundoCenso) {
		this.txtPpRegistrarSegundoCenso = txtPpRegistrarSegundoCenso;
	}

	public InputText getTxtPpRegistrarSeptimoCenso() {
		return txtPpRegistrarSeptimoCenso;
	}

	public void setTxtPpRegistrarSeptimoCenso(InputText txtPpRegistrarSeptimoCenso) {
		this.txtPpRegistrarSeptimoCenso = txtPpRegistrarSeptimoCenso;
	}

	public InputText getTxtPpRegistrarSextoCenso() {
		return txtPpRegistrarSextoCenso;
	}

	public void setTxtPpRegistrarSextoCenso(InputText txtPpRegistrarSextoCenso) {
		this.txtPpRegistrarSextoCenso = txtPpRegistrarSextoCenso;
	}

	public InputText getTxtPpRegistrarTdecimoCenso10() {
		return txtPpRegistrarTdecimoCenso10;
	}

	public void setTxtPpRegistrarTdecimoCenso10(InputText txtPpRegistrarTdecimoCenso10) {
		this.txtPpRegistrarTdecimoCenso10 = txtPpRegistrarTdecimoCenso10;
	}

	public InputText getTxtPpRegistrarTercerCenso() {
		return txtPpRegistrarTercerCenso;
	}

	public void setTxtPpRegistrarTercerCenso(InputText txtPpRegistrarTercerCenso) {
		this.txtPpRegistrarTercerCenso = txtPpRegistrarTercerCenso;
	}

	public InputText getTxtPpTasaCrecimientoPoblacionalK() {
		return txtPpTasaCrecimientoPoblacionalK;
	}

	public void setTxtPpTasaCrecimientoPoblacionalK(InputText txtPpTasaCrecimientoPoblacionalK) {
		this.txtPpTasaCrecimientoPoblacionalK = txtPpTasaCrecimientoPoblacionalK;
	}

	public InputText getTxtPpTasaCrecimientoPoblacionalK1() {
		return txtPpTasaCrecimientoPoblacionalK1;
	}

	public void setTxtPpTasaCrecimientoPoblacionalK1(InputText txtPpTasaCrecimientoPoblacionalK1) {
		this.txtPpTasaCrecimientoPoblacionalK1 = txtPpTasaCrecimientoPoblacionalK1;
	}

	public InputText getTxtPpTasaCrecimientoPoblacionalK2() {
		return txtPpTasaCrecimientoPoblacionalK2;
	}

	public void setTxtPpTasaCrecimientoPoblacionalK2(InputText txtPpTasaCrecimientoPoblacionalK2) {
		this.txtPpTasaCrecimientoPoblacionalK2 = txtPpTasaCrecimientoPoblacionalK2;
	}

	public InputText getTxtPpTasaCrecimientoPoblacionalK3() {
		return txtPpTasaCrecimientoPoblacionalK3;
	}

	public void setTxtPpTasaCrecimientoPoblacionalK3(InputText txtPpTasaCrecimientoPoblacionalK3) {
		this.txtPpTasaCrecimientoPoblacionalK3 = txtPpTasaCrecimientoPoblacionalK3;
	}

	public InputText getTxtPpTasaCrecimientoPoblacionalR() {
		return txtPpTasaCrecimientoPoblacionalR;
	}

	public void setTxtPpTasaCrecimientoPoblacionalR(InputText txtPpTasaCrecimientoPoblacionalR) {
		this.txtPpTasaCrecimientoPoblacionalR = txtPpTasaCrecimientoPoblacionalR;
	}

	public SelectOneMenu getTxtPpTipoMetodoCalculoPoblacionFutura() {
		return txtPpTipoMetodoCalculoPoblacionFutura;
	}

	public void setTxtPpTipoMetodoCalculoPoblacionFutura(SelectOneMenu txtPpTipoMetodoCalculoPoblacionFutura) {
		this.txtPpTipoMetodoCalculoPoblacionFutura = txtPpTipoMetodoCalculoPoblacionFutura;
	}

	public Calendar getTxtDeFechaProyecto() {
		return txtDeFechaProyecto;
	}

	public void setTxtDeFechaProyecto(Calendar txtDeFechaProyecto) {
		this.txtDeFechaProyecto = txtDeFechaProyecto;
	}

	public SelectItem[] getSelectAnioFiscal() {
		try {

			// Criteria
			Object[] condicion = { "estado", true, "A", "=" };
			List<AnioFiscal> lista = businessDelegatorView.findByCriteriaInAnioFiscal(condicion, null, null);
			selectAnioFiscal = new SelectItem[lista.size()];

			int i = 0;
			for (AnioFiscal c : lista) {

				selectAnioFiscal
				
				[i] = new SelectItem(c.getAnioFiscalId(), c.getNombre());
				i++;
			}

		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
			e.printStackTrace();
		}

		
		return selectAnioFiscal;
	}

	public void setSelectAnioFiscal(SelectItem[] selectAnioFiscal) {
		this.selectAnioFiscal = selectAnioFiscal;
	}

	public SelectOneMenu getTxtAnioFiscal() {
		return txtAnioFiscal;
	}

	public void setTxtAnioFiscal(SelectOneMenu txtAnioFiscal) {
		this.txtAnioFiscal = txtAnioFiscal;
	}
	
 

	public String getDisplayTipoProyectoOpcion1() {
		return displayTipoProyectoOpcion1;
	}

	public void setDisplayTipoProyectoOpcion1(String displayTipoProyectoOpcion1) {
		this.displayTipoProyectoOpcion1 = displayTipoProyectoOpcion1;
	}

	public String getDisplayTipoProyectoOpcion2() {
		return displayTipoProyectoOpcion2;
	}

	public void setDisplayTipoProyectoOpcion2(String displayTipoProyectoOpcion2) {
		this.displayTipoProyectoOpcion2 = displayTipoProyectoOpcion2;
	}
	

	public OutputLabel getTxtMensaje2() {
		return txtMensaje2;
	}

	public void setTxtMensaje2(OutputLabel txtMensaje2) {
		this.txtMensaje2 = txtMensaje2;
	}
	
	public OutputLabel getTxtMensaje4() {
		return txtMensaje4;
	}

	public void setTxtMensaje4(OutputLabel txtMensaje4) {
		this.txtMensaje4 = txtMensaje4;
	}

	public OutputLabel getTxtMensaje3() {
		return txtMensaje3;
	}

	public void setTxtMensaje3(OutputLabel txtMensaje3) {
		this.txtMensaje3 = txtMensaje3;
	}
	

	public OutputLabel getTxtMensaje5() {
		return txtMensaje5;
	}

	public void setTxtMensaje5(OutputLabel txtMensaje5) {
		this.txtMensaje5 = txtMensaje5;
	}

	public OutputLabel getTxtMensaje6() {
		return txtMensaje6;
	}

	public void setTxtMensaje6(OutputLabel txtMensaje6) {
		this.txtMensaje6 = txtMensaje6;
	}

	public OutputLabel getTxtMensaje7() {
		return txtMensaje7;
	}

	public void setTxtMensaje7(OutputLabel txtMensaje7) {
		this.txtMensaje7 = txtMensaje7;
	}

	public OutputLabel getTxtMensaje8() {
		return txtMensaje8;
	}

	public void setTxtMensaje8(OutputLabel txtMensaje8) {
		this.txtMensaje8 = txtMensaje8;
	}

	public OutputLabel getTxtMensaje9() {
		return txtMensaje9;
	}

	public void setTxtMensaje9(OutputLabel txtMensaje9) {
		this.txtMensaje9 = txtMensaje9;
	}
	
	public OutputLabel getTxtMensaje10() {
		return txtMensaje10;
	}

	public void setTxtMensaje10(OutputLabel txtMensaje10) {
		this.txtMensaje10 = txtMensaje10;
	}

	public OutputLabel getTxtMensaje11() {
		return txtMensaje11;
	}

	public void setTxtMensaje11(OutputLabel txtMensaje11) {
		this.txtMensaje11 = txtMensaje11;
	}

	public OutputLabel getTxtMensaje12() {
		return txtMensaje12;
	}

	public void setTxtMensaje12(OutputLabel txtMensaje12) {
		this.txtMensaje12 = txtMensaje12;
	}

	public OutputLabel getTxtMensaje13() {
		return txtMensaje13;
	}

	public void setTxtMensaje13(OutputLabel txtMensaje13) {
		this.txtMensaje13 = txtMensaje13;
	}

	public OutputLabel getTxtMensaje14() {
		return txtMensaje14;
	}

	public void setTxtMensaje14(OutputLabel txtMensaje14) {
		this.txtMensaje14 = txtMensaje14;
	}
	
	
	public OutputLabel getTxtMensaje15() {
		return txtMensaje15;
	}

	public void setTxtMensaje15(OutputLabel txtMensaje15) {
		this.txtMensaje15 = txtMensaje15;
	}

	public InputText getTxtSecuencia() {
		return txtSecuencia;
	}

	public void setTxtSecuencia(InputText txtSecuencia) {
		this.txtSecuencia = txtSecuencia;
	}
	
	public SelectOneMenu getTxtCensoAdicionales() {
		return txtCensoAdicionales;
	}

	public void setTxtCensoAdicionales(SelectOneMenu txtCensoAdicionales) {
		this.txtCensoAdicionales = txtCensoAdicionales;
	}

	public void tipoProyecto() {
		if(txtDeTipoProyecto.getValue()!=null) {
			String tipoProyecto = FacesUtils.checkString(txtDeTipoProyecto);
			if(tipoProyecto.equals("Tratamiento in situ")) {
				
				txtDeNumeroOcupantesPermanentes.setDisabled(false);
				txtDeNumeroOcupantesPermanentes.setValue(null);
				txtDeNumeroOcupantesTemporales.setDisabled(false);
				txtDeNumeroOcupantesTemporales.setValue(null);
				txtDeContribuccionAguaResidualOcuPermanentes.setDisabled(false);
				txtDeContribuccionAguaResidualOcuPermanentes.setValue(null);
				txtDeContribuccionAguaResidualOcuTemporales.setDisabled(false);
				txtDeContribuccionAguaResidualOcuTemporales.setValue(null);
				
				 txtDeTieneDatosCaudalesDiseno.setDisabled(true);
				 txtDeTieneDatosCaudalesDiseno.setValue(null);
				 txtDeCaudalMedioDiarioLts.setDisabled(true);
				 txtDeCaudalMedioDiarioLts.setValue(null);
				 txtDeCaudalMedioDiarioM3s.setDisabled(true);
				 txtDeCaudalMedioDiarioM3s.setValue(null);
				 txtDeCaudalMedioDiarioM3d.setDisabled(true);
				 txtDeCaudalMedioDiarioM3d.setValue(null);
				 txtDeCaudalMaximoDiarioLts.setDisabled(true);
				 txtDeCaudalMaximoDiarioLts.setValue(null);
				 txtDeCaudalMaximoDiarioM3s.setDisabled(true);
				 txtDeCaudalMaximoDiarioM3s.setValue(null);
				 txtDeCaudalMaximoDiarioM3d.setDisabled(true);
				 txtDeCaudalMaximoDiarioM3d.setValue(null);
				 txtDeCaudalMinimoDiarioLts.setDisabled(true);
				 txtDeCaudalMinimoDiarioLts.setValue(null);
				 txtDeCaudalMinimoDiarioM3s.setDisabled(true);
				 txtDeCaudalMinimoDiarioM3s.setValue(null);
				 txtDeCaudalMinimoDiarioM3d.setDisabled(true);
				 txtDeCaudalMinimoDiarioM3d.setValue(null);
				 txtDePoblacionCensoMasAntiguo.setDisabled(true);
				 txtDePoblacionCensoMasAntiguo.setValue(null);
				 txtDeAnioCensoMasAntiguo.setDisabled(true);
				 txtDeAnioCensoMasAntiguo.setValue(null);
				 txtDePoblacionCensoMasReciente.setDisabled(true);
				 txtDePoblacionCensoMasReciente.setValue(null);
				 txtDeAnioCensoMasReciente.setDisabled(true);
				 txtDeAnioCensoMasReciente.setValue(null);
				 txtDePeriodoDisenoAnios.setDisabled(true);
				 txtDePeriodoDisenoAnios.setValue(null);
				 txtDeCoeficienteRetorno.setDisabled(true);
				 txtDeCoeficienteRetorno.setValue(null);
				 txtDeDotacionNetaAguaPotable.setDisabled(true);
				 txtDeDotacionNetaAguaPotable.setValue(null);
			}
			
			if(tipoProyecto.equals("Descentralizado/Centralizado")) {
				
				txtDeNumeroOcupantesPermanentes.setDisabled(true);
				txtDeNumeroOcupantesTemporales.setDisabled(true);
				txtDeContribuccionAguaResidualOcuPermanentes.setDisabled(true);
				txtDeContribuccionAguaResidualOcuTemporales.setDisabled(true);
				
				 txtDeTieneDatosCaudalesDiseno.setDisabled(false);
				 txtDeCaudalMedioDiarioLts.setDisabled(true);
				 txtDeCaudalMedioDiarioM3s.setDisabled(true);
				 txtDeCaudalMedioDiarioM3d.setDisabled(true);
				 txtDeCaudalMaximoDiarioLts.setDisabled(true);
				 txtDeCaudalMaximoDiarioM3s.setDisabled(true);
				 txtDeCaudalMaximoDiarioM3d.setDisabled(true);
				 txtDeCaudalMinimoDiarioLts.setDisabled(true);
				 txtDeCaudalMinimoDiarioM3s.setDisabled(true);
				 txtDeCaudalMinimoDiarioM3d.setDisabled(true);
				 txtDePoblacionCensoMasAntiguo.setDisabled(true);
				 txtDeAnioCensoMasAntiguo.setDisabled(true);
				 txtDePoblacionCensoMasReciente.setDisabled(true);
				 txtDeAnioCensoMasReciente.setDisabled(true);
				 txtDePeriodoDisenoAnios.setDisabled(true);
				 txtDeCoeficienteRetorno.setDisabled(true);
				 txtDeDotacionNetaAguaPotable.setDisabled(true);
				 
				 txtDeNumeroOcupantesPermanentes.setValue(null);
				 txtDeNumeroOcupantesTemporales.setValue(null);
				 txtDeContribuccionAguaResidualOcuPermanentes.setValue(null);
				 txtDeContribuccionAguaResidualOcuTemporales.setValue(null);

				 txtDeTieneDatosCaudalesDiseno.setValue(null);
				 txtDeCaudalMedioDiarioLts.setValue(null);
				 txtDeCaudalMedioDiarioM3s.setValue(null);
				 txtDeCaudalMedioDiarioM3d.setValue(null);
				 txtDeCaudalMaximoDiarioLts.setValue(null);
				 txtDeCaudalMaximoDiarioM3s.setValue(null);
				 txtDeCaudalMaximoDiarioM3d.setValue(null);
				 txtDeCaudalMinimoDiarioLts.setValue(null);
				 txtDeCaudalMinimoDiarioM3s.setValue(null);
				 txtDeCaudalMinimoDiarioM3d.setValue(null);
				 txtDePoblacionCensoMasAntiguo.setValue(null);
				 txtDeAnioCensoMasAntiguo.setValue(null);
				 txtDePoblacionCensoMasReciente.setValue(null);
				 txtDeAnioCensoMasReciente.setValue(null);
				 txtDePeriodoDisenoAnios.setValue(null);
				 txtDeCoeficienteRetorno.setValue(null);
				 txtDeDotacionNetaAguaPotable.setValue(null);

			 
			}
		}
	}
	
	public void metodoProyectoProyeccionPobla() throws Exception {
		
			if (txtPpTipoMetodoCalculoPoblacionFutura.getValue() != null) {
				String tipoMetodo = FacesUtils.checkString(txtPpTipoMetodoCalculoPoblacionFutura);
				
				if (txtAnioFiscal.getValue() != null) {
					Long anioFiscalId = null;
					anioFiscalId = FacesUtils.checkLong(txtAnioFiscal);
					AnioFiscal anioFiscal = businessDelegatorView.getAnioFiscal(anioFiscalId);
					Date fechaInicial = anioFiscal.getFechaInicial();

					GregorianCalendar calendario = new GregorianCalendar();
					calendario.setTime(fechaInicial);
					long anioFiscalInicial = calendario.get(java.util.Calendar.YEAR);

					Double anioCensoReciente = FacesUtils.checkDouble(txtDeAnioCensoMasReciente);
					Double anioCensoAntiguo = FacesUtils.checkDouble(txtDeAnioCensoMasAntiguo);
					Double periodoDisenioEnAnios = FacesUtils.checkDouble(txtDePeriodoDisenoAnios);
					Double poblacionReciente = FacesUtils.checkDouble(txtDePoblacionCensoMasReciente);
					Double poblacionAntigua = FacesUtils.checkDouble(txtDePoblacionCensoMasAntiguo);

				if (tipoMetodo.equals("Metodo Aritmetico")) {
					txtPpPoblacionProyectadaFuturaPf.setValue(null);
					txtPpPoblacionProyectadaFuturaMetodoGeometrico.setValue(null);
					txtCensoAdicionales.setDisabled(true);
					
					if (anioCensoReciente != null && anioCensoAntiguo != null && periodoDisenioEnAnios != null
							&& poblacionReciente != null && poblacionAntigua != null) {

						Double resultado =  poblacionReciente+(poblacionReciente - poblacionAntigua / anioCensoReciente - anioCensoAntiguo)*(anioFiscalInicial + periodoDisenioEnAnios)-anioCensoReciente;
						int resultadoEntero =  (int)(Math.round(resultado));
						txtPpPoblacionProyectadaFuturaMetodoAritmetico.setValue(resultadoEntero);
					}
				}

				if (tipoMetodo.equals("Metodo Geometrico")&& anioCensoReciente != null && anioCensoAntiguo != null && poblacionReciente != null && poblacionAntigua != null ) {
					
					txtPpPoblacionProyectadaFuturaMetodoAritmetico.setValue(null);
					
					Double resultadoDeR = Math.pow((poblacionReciente/poblacionAntigua),1/anioCensoReciente-anioCensoAntiguo)-1;
					double resultadoLimitado = Math.round(resultadoDeR * 10000.0) / 10000.0;
					txtPpPoblacionProyectadaFuturaPf.setValue(resultadoLimitado);
					
					Double resultadoDos = Math.pow(poblacionReciente*(1+resultadoDeR),((anioFiscalInicial+periodoDisenioEnAnios)-anioCensoReciente))-1;
					int resultadoEntero = (int) Math.round(resultadoDos);
					txtPpPoblacionProyectadaFuturaMetodoGeometrico.setValue(resultadoEntero);
					
					
					txtCensoAdicionales.setDisabled(true);
				}

				if (tipoMetodo.equals("Metodo Exponencial/logaritmico")) {
					
					txtCensoAdicionales.setDisabled(false);
					
					Double resultado = 0.0;

				}

			}
		}
	}
	
	public void tieneDatosCuadal() {
		if(txtDeTieneDatosCaudalesDiseno.getValue()!=null) {
			String tieneDatosCuadal = FacesUtils.checkString(txtDeTieneDatosCaudalesDiseno);
			if(tieneDatosCuadal.equals("Se cuenta")) {
				
				
				
				 
				 txtDeCaudalMedioDiarioLts.setDisabled(false);
				 txtDeCaudalMedioDiarioM3s.setDisabled(true);
				 txtDeCaudalMedioDiarioM3d.setDisabled(true);
				 txtDeCaudalMaximoDiarioLts.setDisabled(false);
				 txtDeCaudalMaximoDiarioM3s.setDisabled(true);
				 txtDeCaudalMaximoDiarioM3d.setDisabled(true);
				 txtDeCaudalMinimoDiarioLts.setDisabled(false);
				 txtDeCaudalMinimoDiarioM3s.setDisabled(true);
				 txtDeCaudalMinimoDiarioM3d.setDisabled(true);
				 
				 txtDeCaudalMedioDiarioLts.setValue(null);
				 txtDeCaudalMedioDiarioM3s.setValue(null);
				 txtDeCaudalMedioDiarioM3d.setValue(null);
				 txtDeCaudalMaximoDiarioLts.setValue(null);
				 txtDeCaudalMaximoDiarioM3s.setValue(null);
				 txtDeCaudalMaximoDiarioM3d.setValue(null);
				 txtDeCaudalMinimoDiarioLts.setValue(null);
				 txtDeCaudalMinimoDiarioM3s.setValue(null);
				 txtDeCaudalMinimoDiarioM3d.setValue(null);
				 
				 txtDePoblacionCensoMasAntiguo.setDisabled(true);
				 txtDeAnioCensoMasAntiguo.setDisabled(true);
				 txtDePoblacionCensoMasReciente.setDisabled(true);
				 txtDeAnioCensoMasReciente.setDisabled(true);
				 txtDePeriodoDisenoAnios.setDisabled(true);
				 txtDeCoeficienteRetorno.setDisabled(true);
				 txtDeDotacionNetaAguaPotable.setDisabled(true);
				 
				 txtDePoblacionCensoMasAntiguo.setValue(null);
				 txtDeAnioCensoMasAntiguo.setValue(null);
				 txtDePoblacionCensoMasReciente.setValue(null);
				 txtDeAnioCensoMasReciente.setValue(null);
				 txtDePeriodoDisenoAnios.setValue(null);
				 txtDeCoeficienteRetorno.setValue(null);
				 txtDeDotacionNetaAguaPotable.setValue(null);
			}
			if(tieneDatosCuadal.equals("No se cuenta")) {
				
				
				
				
				 txtDeCaudalMedioDiarioLts.setDisabled(true);
				 txtDeCaudalMedioDiarioM3s.setDisabled(true);
				 txtDeCaudalMedioDiarioM3d.setDisabled(true);
				 txtDeCaudalMaximoDiarioLts.setDisabled(true);
				 txtDeCaudalMaximoDiarioM3s.setDisabled(true);
				 txtDeCaudalMaximoDiarioM3d.setDisabled(true);
				 txtDeCaudalMinimoDiarioLts.setDisabled(true);
				 txtDeCaudalMinimoDiarioM3s.setDisabled(true);
				 txtDeCaudalMinimoDiarioM3d.setDisabled(true);
				 
				 txtDeCaudalMedioDiarioLts.setValue(null);
				 txtDeCaudalMedioDiarioM3s.setValue(null);
				 txtDeCaudalMedioDiarioM3d.setValue(null);
				 txtDeCaudalMaximoDiarioLts.setValue(null);
				 txtDeCaudalMaximoDiarioM3s.setValue(null);
				 txtDeCaudalMaximoDiarioM3d.setValue(null);
				 txtDeCaudalMinimoDiarioLts.setValue(null);
				 txtDeCaudalMinimoDiarioM3s.setValue(null);
				 txtDeCaudalMinimoDiarioM3d.setValue(null);
				 
				 txtDePoblacionCensoMasAntiguo.setDisabled(false);
				 txtDeAnioCensoMasAntiguo.setDisabled(false);
				 txtDePoblacionCensoMasReciente.setDisabled(false);
				 txtDeAnioCensoMasReciente.setDisabled(false);
				 txtDePeriodoDisenoAnios.setDisabled(false);
				 txtDeCoeficienteRetorno.setDisabled(false);
				 txtDeDotacionNetaAguaPotable.setDisabled(false);
				 
				 txtDePoblacionCensoMasAntiguo.setValue(null);
				 txtDeAnioCensoMasAntiguo.setValue(null);
				 txtDePoblacionCensoMasReciente.setValue(null);
				 txtDeAnioCensoMasReciente.setValue(null);
				 txtDePeriodoDisenoAnios.setValue(null);
				 txtDeCoeficienteRetorno.setValue(null);
				 txtDeDotacionNetaAguaPotable.setValue(null);
			 
			}
		}
	}
	
	public void calculosDatosEntrada(){
		
		
		//Se cuenta con datos de los caudales de diseño
		Double caudalMedioDiarioLts = FacesUtils.checkDouble(txtDeCaudalMedioDiarioLts);
		Double caudalMaximoDiarioLts = FacesUtils.checkDouble(txtDeCaudalMaximoDiarioLts);
		Double caudalMinimoDiarioLts = FacesUtils.checkDouble(txtDeCaudalMinimoDiarioLts);
		
		//Caudal medio diario (Qmd) m3/s
		if(caudalMedioDiarioLts != null) {
			Double constante = 1000.0;
			Double comprobacion = caudalMedioDiarioLts/constante;
			txtDeCaudalMedioDiarioM3s.setValue(comprobacion);
			txtDeCaudalMedioDiarioM3s.setDisabled(true);
			txtDeCaudalMedioDiarioM3s.setReadonly(true);
		}
		
		//Caudal medio diario (Qmd) m3/d
				if(caudalMedioDiarioLts != null) {
					Double constante = 1000.0;
					Double constante0 = 86400.0;
					Double comprobacion = (caudalMedioDiarioLts*constante0)/constante;
					txtDeCaudalMedioDiarioM3d.setValue(comprobacion);
					txtDeCaudalMedioDiarioM3d.setDisabled(true);
					txtDeCaudalMedioDiarioM3d.setReadonly(true);
				}
		//Caudal máximo (QMax)m3/s
				if(caudalMaximoDiarioLts != null) {
					Double constante = 1000.0;
					Double comprobacion = caudalMaximoDiarioLts/constante;
					txtDeCaudalMaximoDiarioM3s.setValue(comprobacion);
					txtDeCaudalMaximoDiarioM3s.setDisabled(true);
					txtDeCaudalMaximoDiarioM3s.setReadonly(true);
				}
		//Caudal máximo (QMax)m3/d
				if(caudalMaximoDiarioLts != null) {
					Double constante = 1000.0;
					Double constante0 = 86400.0;
					Double comprobacion = (caudalMaximoDiarioLts*constante0)/constante;
					txtDeCaudalMaximoDiarioM3d.setValue(comprobacion);
					txtDeCaudalMaximoDiarioM3d.setDisabled(true);
					txtDeCaudalMaximoDiarioM3d.setReadonly(true);
				}
		//Caudal mínimo (Qmin)m3/s
				if(caudalMinimoDiarioLts != null) {
					Double constante = 1000.0;
					Double comprobacion = caudalMinimoDiarioLts/constante;
					txtDeCaudalMinimoDiarioM3s.setValue(comprobacion);
					txtDeCaudalMinimoDiarioM3s.setDisabled(true);
					txtDeCaudalMinimoDiarioM3s.setReadonly(true);
				}
		//Caudal mínimo (Qmin)m3/d
				if(caudalMinimoDiarioLts != null) {
					Double constante = 1000.0;
					Double constante0 = 86400.0;
					Double comprobacion = (caudalMinimoDiarioLts*constante0)/constante;
					txtDeCaudalMinimoDiarioM3d.setValue(comprobacion);
					txtDeCaudalMinimoDiarioM3d.setDisabled(true);
					txtDeCaudalMinimoDiarioM3d.setReadonly(true);
				}
				
				
		
	}
	
	public void rangoTemperatura() {

		Double valorVariable = FacesUtils.checkDouble(txtDeTemperaturaMediaLocalidad);
		Double rangoInicial = 0.5;
		Double rangoFinal = 70.0;
		String mensaje = "";
		if (valorVariable >= rangoInicial && valorVariable <= rangoFinal) {
			btnSave.setDisabled(false);
			
		} else {
			mensaje = "El valor, digitado esta por fuera del rango " + "Rango inicial: " + rangoInicial
					+ " Rango final " + rangoFinal;

			btnSave.setDisabled(true);
			
		}
		txtMensaje2.setValue(mensaje);

	}
	
	public void rangoHabitantesPermanentes() {

		Double valorVariable = FacesUtils.checkDouble(txtDeNumeroOcupantesPermanentes);
		Double rangoInicial = 1.0;
		Double rangoFinal = 500.0;
		String mensaje = "";
		if (valorVariable >= rangoInicial && valorVariable <= rangoFinal) {
			btnSave.setDisabled(false);
			
		} else {
			mensaje = "El valor, digitado esta por fuera del rango " + "Rango inicial: " + rangoInicial
					+ " Rango final " + rangoFinal;

			btnSave.setDisabled(true);
			
		}
		txtMensaje3.setValue(mensaje);

	}
	
	public void rangoHabitantesTemporales() {

		Double valorVariable = FacesUtils.checkDouble(txtDeNumeroOcupantesTemporales);
		Double rangoInicial = 1.0;
		Double rangoFinal = 500.0;
		String mensaje = "";
		if (valorVariable >= rangoInicial && valorVariable <= rangoFinal) {
			btnSave.setDisabled(false);
			
		} else {
			mensaje = "El valor, digitado esta por fuera del rango " + "Rango inicial: " + rangoInicial
					+ " Rango final " + rangoFinal;

			btnSave.setDisabled(true);
			
		}
		txtMensaje4.setValue(mensaje);

	}
	
	public void rangoHabitantesTemporales2() {

		Double valorVariable = FacesUtils.checkDouble(txtDeNumeroOcupantesTemporales);
		Double rangoInicial = 1.0;
		Double rangoFinal = 500.0;
		String mensaje = "";
		if (valorVariable >= rangoInicial && valorVariable <= rangoFinal) {
			btnSave.setDisabled(false);
			
		} else {
			mensaje = "El valor, digitado esta por fuera del rango " + "Rango inicial: " + rangoInicial
					+ " Rango final " + rangoFinal;

			btnSave.setDisabled(true);
			
		}
		txtMensaje4.setValue(mensaje);

	}
	
	public void rangoContribuciondeaguaresidualdeocupantespermanentes () {

		Double valorVariable = FacesUtils.checkDouble(txtDeContribuccionAguaResidualOcuPermanentes);
		Double rangoInicial = 1.0;
		Double rangoFinal = 800.0;
		String mensaje = "";
		if (valorVariable >= rangoInicial && valorVariable <= rangoFinal) {
			btnSave.setDisabled(false);
			
		} else {
			mensaje = "El valor, digitado esta por fuera del rango " + "Rango inicial: " + rangoInicial
					+ " Rango final " + rangoFinal;

			btnSave.setDisabled(true);
			
		}
		txtMensaje5.setValue(mensaje);

	}
	
	public void rangoContribuciondeaguaresidualdeocupantestemporales () {

		Double valorVariable = FacesUtils.checkDouble(txtDeContribuccionAguaResidualOcuTemporales);
		Double rangoInicial = 1.0;
		Double rangoFinal = 1000.0;
		String mensaje = "";
		if (valorVariable >= rangoInicial && valorVariable <= rangoFinal) {
			btnSave.setDisabled(false);
			
		} else {
			mensaje = "El valor, digitado esta por fuera del rango " + "Rango inicial: " + rangoInicial
					+ " Rango final " + rangoFinal;

			btnSave.setDisabled(true);
			
		}
		txtMensaje6.setValue(mensaje);

	}
	public void rangoCaudalmediodiarioQmd () {

		Double valorVariable = FacesUtils.checkDouble(txtDeCaudalMedioDiarioLts);
		Double rangoInicial = 0.05;
		Double rangoFinal = 50000.0;
		String mensaje = "";
		if (valorVariable >= rangoInicial && valorVariable <= rangoFinal) {
			btnSave.setDisabled(false);
			
		} else {
			mensaje = "El valor, digitado esta por fuera del rango " + "Rango inicial: " + rangoInicial
					+ " Rango final " + rangoFinal;

			btnSave.setDisabled(true);
			
		}
		txtMensaje7.setValue(mensaje);

	}
	
	public void rangoCaudalMaximodiarioQmd () {

		Double valorVariable = FacesUtils.checkDouble(txtDeCaudalMaximoDiarioLts);
		Double rangoInicial = 0.05;
		Double rangoFinal = 50000.0;
		String mensaje = "";
		if (valorVariable >= rangoInicial && valorVariable <= rangoFinal) {
			btnSave.setDisabled(false);
			
		} else {
			mensaje = "El valor, digitado esta por fuera del rango " + "Rango inicial: " + rangoInicial
					+ " Rango final " + rangoFinal;

			btnSave.setDisabled(true);
			
		}
		txtMensaje8.setValue(mensaje);

	}
	
	public void rangoCaudalMinimodiarioQmd () {

		Double valorVariable = FacesUtils.checkDouble(txtDeCaudalMinimoDiarioLts);
		Double rangoInicial = 0.001;
		Double rangoFinal = 50000.0;
		String mensaje = "";
		if (valorVariable >= rangoInicial && valorVariable <= rangoFinal) {
			btnSave.setDisabled(false);
			
		} else {
			mensaje = "El valor, digitado esta por fuera del rango " + "Rango inicial: " + rangoInicial
					+ " Rango final " + rangoFinal;

			btnSave.setDisabled(true);
			
		}
		txtMensaje9.setValue(mensaje);

	}
	
	public void rangooblaciondelcensomasantiguoPci () {
		
		Double valorVariable = FacesUtils.checkDouble(txtDePoblacionCensoMasAntiguo);
		Double rangoInicial = 50.0;
		Double rangoFinal = 200000000.0;
		String mensaje = "";
		if (valorVariable >= rangoInicial && valorVariable <= rangoFinal) {
			btnSave.setDisabled(false);
			
		} else {
			mensaje = "El valor, digitado esta por fuera del rango " + "Rango inicial: " + rangoInicial
					+ " Rango final " + rangoFinal;

			btnSave.setDisabled(true);
			
		}
		txtMensaje10.setValue(mensaje);

	}
	
	public void rangoPoblaciondelcensomasrecientePuc () {

		Double valorVariable = FacesUtils.checkDouble(txtDePoblacionCensoMasReciente);
		Double rangoInicial = 51.0;
		Double rangoFinal = 500000000.0;
		String mensaje = "";
		if (valorVariable >= rangoInicial && valorVariable <= rangoFinal) {
			btnSave.setDisabled(false);
			
		} else {
			mensaje = "El valor, digitado esta por fuera del rango " + "Rango inicial: " + rangoInicial
					+ " Rango final " + rangoFinal;

			btnSave.setDisabled(true);
			
		}
		txtMensaje11.setValue(mensaje);

	}
	public void rangoPeriododedisenioanios () {

		Double valorVariable = FacesUtils.checkDouble(txtDePeriodoDisenoAnios);
		Double rangoInicial = 5.0;
		Double rangoFinal = 50.0;
		String mensaje = "";
		if (valorVariable >= rangoInicial && valorVariable <= rangoFinal) {
			btnSave.setDisabled(false);
			
		} else {
			mensaje = "El valor, digitado esta por fuera del rango " + "Rango inicial: " + rangoInicial
					+ " Rango final " + rangoFinal;

			btnSave.setDisabled(true);
			
		}
		txtMensaje12.setValue(mensaje);

	}
	public void rangoCoeficientederetornoCR () {

		Double valorVariable = FacesUtils.checkDouble(txtDeCoeficienteRetorno);
		Double rangoInicial = 0.6;
		Double rangoFinal = 0.9;
		String mensaje = "";
		if (valorVariable >= rangoInicial && valorVariable <= rangoFinal) {
			btnSave.setDisabled(false);
			txtDeCoeficienteRetorno.setValue(null);
		} else {
			mensaje = "El valor, digitado esta por fuera del rango " + "Rango inicial: " + rangoInicial
					+ " Rango final " + rangoFinal;

			btnSave.setDisabled(true);
			
		}
		txtMensaje13.setValue(mensaje);

	}
	public void rangoDotacionnetadeaguapotableDneta () {

		Double valorVariable = FacesUtils.checkDouble(txtDeDotacionNetaAguaPotable);
		Double rangoInicial = 20.0;
		Double rangoFinal = 500.0;
		String mensaje = "";
		if (valorVariable >= rangoInicial && valorVariable <= rangoFinal) {
			btnSave.setDisabled(false);
			
			
		} else {
			mensaje = "El valor, digitado esta por fuera del rango " + "Rango inicial: " + rangoInicial
					+ " Rango final " + rangoFinal;

			btnSave.setDisabled(true);
			
		}
		txtMensaje14.setValue(mensaje);

	}
	public void rangoAniodelcensomasreciente  () {

		Double valorVariable = FacesUtils.checkDouble(txtDeAnioCensoMasReciente);
		Double rangoInicial = FacesUtils.checkDouble(txtDeAnioCensoMasAntiguo);
		String mensaje = "";
		if (valorVariable >= rangoInicial) {
			btnSave.setDisabled(false);
			
			
		} else {
			mensaje = "El valor, digitado esta por fuera del rango " + "Rango inicial: " + rangoInicial;

			btnSave.setDisabled(true);
			
		}
		txtMensaje15.setValue(mensaje);

	}
	
	public void calculoMetodoAritmetico() throws Exception {
		if(txtAnioFiscal.getValue()!=null) {
		Long anioFiscalId =null;
		anioFiscalId = FacesUtils.checkLong(txtAnioFiscal);
		AnioFiscal anioFiscal = businessDelegatorView.getAnioFiscal(anioFiscalId);
		Date fechaInicial = anioFiscal.getFechaInicial();
		
		GregorianCalendar calendario = new GregorianCalendar();
		calendario.setTime(fechaInicial);
		long anioFiscalInicial = calendario.get(java.util.Calendar.YEAR);
		
		Double anioCensoReciente = FacesUtils.checkDouble(txtDeAnioCensoMasReciente);
		Double anioCensoAntiguo = FacesUtils.checkDouble(txtDeAnioCensoMasAntiguo);
		Double periodoDisenioEnAnios = FacesUtils.checkDouble(txtDePeriodoDisenoAnios);
		Double poblacionReciente = FacesUtils.checkDouble(txtDePoblacionCensoMasReciente);
		Double poblacionAntigua = FacesUtils.checkDouble(txtDePoblacionCensoMasAntiguo);
		
		if(anioCensoReciente != null && anioCensoAntiguo != null && periodoDisenioEnAnios != null && poblacionReciente != null && poblacionAntigua != null ){
			
			Double resultado = poblacionReciente+(poblacionReciente-poblacionAntigua/anioCensoReciente-anioCensoAntiguo)*(anioFiscalInicial+periodoDisenioEnAnios)-anioCensoReciente;
			
		}
	}
	}
	
	public void cuantosCensosAdicionales() {
		if(txtCensoAdicionales.getValue()!=null) {
			String censoAdicional = FacesUtils.checkString(txtCensoAdicionales);
			if(censoAdicional.equals("1")) {
				 
				txtPpPoblacionCensoAdicional1.setDisabled(false);
				txtPpAnioCensoAdicional1.setDisabled(false); 

				txtPpAnioCensoAdicional2.setDisabled(true);
				txtPpAnioCensoAdicional2.setValue(null);
				txtPpPoblacionCensoAdicional2.setDisabled(true);
				txtPpPoblacionCensoAdicional2.setValue(null);
							
				txtPpAnioCensoAdicional3.setDisabled(true); 
				txtPpAnioCensoAdicional3.setValue(null);
				txtPpPoblacionCensoAdicional3.setDisabled(true);
				txtPpPoblacionCensoAdicional3.setValue(null);
				
				txtPpAnioCensoAdicional4.setDisabled(true); 
				txtPpAnioCensoAdicional4.setValue(null);
				txtPpPoblacionCensoAdicional4.setDisabled(true);
				txtPpPoblacionCensoAdicional4.setValue(null);
				
				txtPpAnioCensoAdicional5.setDisabled(true); 
				txtPpAnioCensoAdicional5.setValue(null);
				txtPpPoblacionCensoAdicional5.setDisabled(true);
				txtPpPoblacionCensoAdicional5.setValue(null);
				
				txtPpAnioCensoAdicional6.setDisabled(true); 
				txtPpAnioCensoAdicional6.setValue(null);
				txtPpPoblacionCensoAdicional6.setDisabled(true);
				txtPpPoblacionCensoAdicional6.setValue(null);
				
				txtPpAnioCensoAdicional7.setDisabled(true); 
				txtPpAnioCensoAdicional7.setValue(null);
				txtPpPoblacionCensoAdicional7.setDisabled(true);
				txtPpPoblacionCensoAdicional7.setValue(null);
				
				txtPpAnioCensoAdicional8.setDisabled(true); 
				txtPpAnioCensoAdicional8.setValue(null);
				txtPpPoblacionCensoAdicional8.setDisabled(true);
				txtPpPoblacionCensoAdicional8.setValue(null);
				
				txtPpAnioCensoAdicional9.setDisabled(true); 
				txtPpAnioCensoAdicional9.setValue(null);
				txtPpPoblacionCensoAdicional9.setDisabled(true);
				txtPpPoblacionCensoAdicional9.setValue(null);
				
				txtPpAnioCensoAdicional10.setDisabled(true); 
				txtPpAnioCensoAdicional10.setValue(null);
				txtPpPoblacionCensoAdicional10.setDisabled(true);
				txtPpPoblacionCensoAdicional10.setValue(null);
			}
			if(censoAdicional.equals("2")) {
				
				txtPpPoblacionCensoAdicional1.setDisabled(false);
				txtPpAnioCensoAdicional1.setDisabled(false); 
				
				txtPpAnioCensoAdicional2.setDisabled(false);
				txtPpPoblacionCensoAdicional2.setDisabled(false);
							
				txtPpAnioCensoAdicional3.setDisabled(true); 
				txtPpAnioCensoAdicional3.setValue(null);
				txtPpPoblacionCensoAdicional3.setDisabled(true);
				txtPpPoblacionCensoAdicional3.setValue(null);
				
				txtPpAnioCensoAdicional4.setDisabled(true); 
				txtPpAnioCensoAdicional4.setValue(null);
				txtPpPoblacionCensoAdicional4.setDisabled(true);
				txtPpPoblacionCensoAdicional4.setValue(null);
				
				txtPpAnioCensoAdicional5.setDisabled(true); 
				txtPpAnioCensoAdicional5.setValue(null);
				txtPpPoblacionCensoAdicional5.setDisabled(true);
				txtPpPoblacionCensoAdicional5.setValue(null);
				
				txtPpAnioCensoAdicional6.setDisabled(true); 
				txtPpAnioCensoAdicional6.setValue(null);
				txtPpPoblacionCensoAdicional6.setDisabled(true);
				txtPpPoblacionCensoAdicional6.setValue(null);
				
				txtPpAnioCensoAdicional7.setDisabled(true); 
				txtPpAnioCensoAdicional7.setValue(null);
				txtPpPoblacionCensoAdicional7.setDisabled(true);
				txtPpPoblacionCensoAdicional7.setValue(null);
				
				txtPpAnioCensoAdicional8.setDisabled(true); 
				txtPpAnioCensoAdicional8.setValue(null);
				txtPpPoblacionCensoAdicional8.setDisabled(true);
				txtPpPoblacionCensoAdicional8.setValue(null);
				
				txtPpAnioCensoAdicional9.setDisabled(true); 
				txtPpAnioCensoAdicional9.setValue(null);
				txtPpPoblacionCensoAdicional9.setDisabled(true);
				txtPpPoblacionCensoAdicional9.setValue(null);
				
				txtPpAnioCensoAdicional10.setDisabled(true); 
				txtPpAnioCensoAdicional10.setValue(null);
				txtPpPoblacionCensoAdicional10.setDisabled(true);
				txtPpPoblacionCensoAdicional10.setValue(null);
			}
			if(censoAdicional.equals("3")) {
				
				txtPpPoblacionCensoAdicional1.setDisabled(false);
				txtPpAnioCensoAdicional1.setDisabled(false); 
				
				txtPpAnioCensoAdicional2.setDisabled(false);
				txtPpPoblacionCensoAdicional2.setDisabled(false);
							
				txtPpAnioCensoAdicional3.setDisabled(false); 
				txtPpPoblacionCensoAdicional3.setDisabled(false);
				
				txtPpAnioCensoAdicional4.setDisabled(true); 
				txtPpAnioCensoAdicional4.setValue(null);
				txtPpPoblacionCensoAdicional4.setDisabled(true);
				txtPpPoblacionCensoAdicional4.setValue(null);
				
				txtPpAnioCensoAdicional5.setDisabled(true); 
				txtPpAnioCensoAdicional5.setValue(null);
				txtPpPoblacionCensoAdicional5.setDisabled(true);
				txtPpPoblacionCensoAdicional5.setValue(null);
				
				txtPpAnioCensoAdicional6.setDisabled(true); 
				txtPpAnioCensoAdicional6.setValue(null);
				txtPpPoblacionCensoAdicional6.setDisabled(true);
				txtPpPoblacionCensoAdicional6.setValue(null);
				
				txtPpAnioCensoAdicional7.setDisabled(true); 
				txtPpAnioCensoAdicional7.setValue(null);
				txtPpPoblacionCensoAdicional7.setDisabled(true);
				txtPpPoblacionCensoAdicional7.setValue(null);
				
				txtPpAnioCensoAdicional8.setDisabled(true); 
				txtPpAnioCensoAdicional8.setValue(null);
				txtPpPoblacionCensoAdicional8.setDisabled(true);
				txtPpPoblacionCensoAdicional8.setValue(null);
				
				txtPpAnioCensoAdicional9.setDisabled(true); 
				txtPpAnioCensoAdicional9.setValue(null);
				txtPpPoblacionCensoAdicional9.setDisabled(true);
				txtPpPoblacionCensoAdicional9.setValue(null);
				
				txtPpAnioCensoAdicional10.setDisabled(true); 
				txtPpAnioCensoAdicional10.setValue(null);
				txtPpPoblacionCensoAdicional10.setDisabled(true);
				txtPpPoblacionCensoAdicional10.setValue(null);
			}
			if(censoAdicional.equals("4")) {
				
				txtPpPoblacionCensoAdicional1.setDisabled(false);
				txtPpAnioCensoAdicional1.setDisabled(false); 
				
				txtPpAnioCensoAdicional2.setDisabled(false);
				txtPpPoblacionCensoAdicional2.setDisabled(false);
							
				txtPpAnioCensoAdicional3.setDisabled(false); 
				txtPpPoblacionCensoAdicional3.setDisabled(false);
				
				txtPpAnioCensoAdicional4.setDisabled(false); 
				txtPpPoblacionCensoAdicional4.setDisabled(false);
				
				txtPpAnioCensoAdicional5.setDisabled(true); 
				txtPpAnioCensoAdicional5.setValue(null);
				txtPpPoblacionCensoAdicional5.setDisabled(true);
				txtPpPoblacionCensoAdicional5.setValue(null);
				
				txtPpAnioCensoAdicional6.setDisabled(true); 
				txtPpAnioCensoAdicional6.setValue(null);
				txtPpPoblacionCensoAdicional6.setDisabled(true);
				txtPpPoblacionCensoAdicional6.setValue(null);
				
				txtPpAnioCensoAdicional7.setDisabled(true); 
				txtPpAnioCensoAdicional7.setValue(null);
				txtPpPoblacionCensoAdicional7.setDisabled(true);
				txtPpPoblacionCensoAdicional7.setValue(null);
				
				txtPpAnioCensoAdicional8.setDisabled(true); 
				txtPpAnioCensoAdicional8.setValue(null);
				txtPpPoblacionCensoAdicional8.setDisabled(true);
				txtPpPoblacionCensoAdicional8.setValue(null);
				
				txtPpAnioCensoAdicional9.setDisabled(true); 
				txtPpAnioCensoAdicional9.setValue(null);
				txtPpPoblacionCensoAdicional9.setDisabled(true);
				txtPpPoblacionCensoAdicional9.setValue(null);
				
				txtPpAnioCensoAdicional10.setDisabled(true); 
				txtPpAnioCensoAdicional10.setValue(null);
				txtPpPoblacionCensoAdicional10.setDisabled(true);
				txtPpPoblacionCensoAdicional10.setValue(null);
			}
			if(censoAdicional.equals("5")) {
				
				txtPpPoblacionCensoAdicional1.setDisabled(false);
				txtPpAnioCensoAdicional1.setDisabled(false); 
				
				txtPpAnioCensoAdicional2.setDisabled(false);
				txtPpPoblacionCensoAdicional2.setDisabled(false);
							
				txtPpAnioCensoAdicional3.setDisabled(false); 
				txtPpPoblacionCensoAdicional3.setDisabled(false);
				
				txtPpAnioCensoAdicional4.setDisabled(false); 
				txtPpPoblacionCensoAdicional4.setDisabled(false);
				
				txtPpAnioCensoAdicional5.setDisabled(false); 
				txtPpPoblacionCensoAdicional5.setDisabled(false);
				
				txtPpAnioCensoAdicional6.setDisabled(true); 
				txtPpAnioCensoAdicional6.setValue(null);
				txtPpPoblacionCensoAdicional6.setDisabled(true);
				txtPpPoblacionCensoAdicional6.setValue(null);
				
				txtPpAnioCensoAdicional7.setDisabled(true); 
				txtPpAnioCensoAdicional7.setValue(null);
				txtPpPoblacionCensoAdicional7.setDisabled(true);
				txtPpPoblacionCensoAdicional7.setValue(null);
				
				txtPpAnioCensoAdicional8.setDisabled(true); 
				txtPpAnioCensoAdicional8.setValue(null);
				txtPpPoblacionCensoAdicional8.setDisabled(true);
				txtPpPoblacionCensoAdicional8.setValue(null);
				
				txtPpAnioCensoAdicional9.setDisabled(true); 
				txtPpAnioCensoAdicional9.setValue(null);
				txtPpPoblacionCensoAdicional9.setDisabled(true);
				txtPpPoblacionCensoAdicional9.setValue(null);
				
				txtPpAnioCensoAdicional10.setDisabled(true); 
				txtPpAnioCensoAdicional10.setValue(null);
				txtPpPoblacionCensoAdicional10.setDisabled(true);
				txtPpPoblacionCensoAdicional10.setValue(null);
			}
			if(censoAdicional.equals("6")) {
				
				txtPpPoblacionCensoAdicional1.setDisabled(false);
				txtPpAnioCensoAdicional1.setDisabled(false); 
				
				txtPpAnioCensoAdicional2.setDisabled(false);
				txtPpPoblacionCensoAdicional2.setDisabled(false);
							
				txtPpAnioCensoAdicional3.setDisabled(false); 
				txtPpPoblacionCensoAdicional3.setDisabled(false);
				
				txtPpAnioCensoAdicional4.setDisabled(false); 
				txtPpPoblacionCensoAdicional4.setDisabled(false);
				
				txtPpAnioCensoAdicional5.setDisabled(false); 
				txtPpPoblacionCensoAdicional5.setDisabled(false);
				
				txtPpAnioCensoAdicional6.setDisabled(false); 
				txtPpPoblacionCensoAdicional6.setDisabled(false);
				
				txtPpAnioCensoAdicional7.setDisabled(true); 
				txtPpAnioCensoAdicional7.setValue(null);
				txtPpPoblacionCensoAdicional7.setDisabled(true);
				txtPpPoblacionCensoAdicional7.setValue(null);
				
				txtPpAnioCensoAdicional8.setDisabled(true); 
				txtPpAnioCensoAdicional8.setValue(null);
				txtPpPoblacionCensoAdicional8.setDisabled(true);
				txtPpPoblacionCensoAdicional8.setValue(null);
				
				txtPpAnioCensoAdicional9.setDisabled(true); 
				txtPpAnioCensoAdicional9.setValue(null);
				txtPpPoblacionCensoAdicional9.setDisabled(true);
				txtPpPoblacionCensoAdicional9.setValue(null);
				
				txtPpAnioCensoAdicional10.setDisabled(true); 
				txtPpAnioCensoAdicional10.setValue(null);
				txtPpPoblacionCensoAdicional10.setDisabled(true);
				txtPpPoblacionCensoAdicional10.setValue(null);
			}
			if(censoAdicional.equals("7")) {
				
				txtPpPoblacionCensoAdicional1.setDisabled(false);
				txtPpAnioCensoAdicional1.setDisabled(false); 
				
				txtPpAnioCensoAdicional2.setDisabled(false);
				txtPpPoblacionCensoAdicional2.setDisabled(false);
							
				txtPpAnioCensoAdicional3.setDisabled(false); 
				txtPpPoblacionCensoAdicional3.setDisabled(false);
				
				txtPpAnioCensoAdicional4.setDisabled(false); 
				txtPpPoblacionCensoAdicional4.setDisabled(false);
				
				txtPpAnioCensoAdicional5.setDisabled(false); 
				txtPpPoblacionCensoAdicional5.setDisabled(false);
				
				txtPpAnioCensoAdicional6.setDisabled(false); 
				txtPpPoblacionCensoAdicional6.setDisabled(false);
				
				txtPpAnioCensoAdicional7.setDisabled(false); 
				txtPpPoblacionCensoAdicional7.setDisabled(false);
				
				txtPpAnioCensoAdicional8.setDisabled(true); 
				txtPpAnioCensoAdicional8.setValue(null);
				txtPpPoblacionCensoAdicional8.setDisabled(true);
				txtPpPoblacionCensoAdicional8.setValue(null);
				
				txtPpAnioCensoAdicional9.setDisabled(true); 
				txtPpAnioCensoAdicional9.setValue(null);
				txtPpPoblacionCensoAdicional9.setDisabled(true);
				txtPpPoblacionCensoAdicional9.setValue(null);
				
				txtPpAnioCensoAdicional10.setDisabled(true); 
				txtPpAnioCensoAdicional10.setValue(null);
				txtPpPoblacionCensoAdicional10.setDisabled(true);
				txtPpPoblacionCensoAdicional10.setValue(null);
			}
			if(censoAdicional.equals("8")) {
				
				txtPpPoblacionCensoAdicional1.setDisabled(false);
				txtPpAnioCensoAdicional1.setDisabled(false); 
				
				txtPpAnioCensoAdicional2.setDisabled(false);
				txtPpPoblacionCensoAdicional2.setDisabled(false);
							
				txtPpAnioCensoAdicional3.setDisabled(false); 
				txtPpPoblacionCensoAdicional3.setDisabled(false);
				
				txtPpAnioCensoAdicional4.setDisabled(false); 
				txtPpPoblacionCensoAdicional4.setDisabled(false);
				
				txtPpAnioCensoAdicional5.setDisabled(false); 
				txtPpPoblacionCensoAdicional5.setDisabled(false);
				
				txtPpAnioCensoAdicional6.setDisabled(false); 
				txtPpPoblacionCensoAdicional6.setDisabled(false);
				
				txtPpAnioCensoAdicional7.setDisabled(false); 
				txtPpPoblacionCensoAdicional7.setDisabled(false);
				
				txtPpAnioCensoAdicional8.setDisabled(false); 
				txtPpPoblacionCensoAdicional8.setDisabled(false);
				
				txtPpAnioCensoAdicional9.setDisabled(true); 
				txtPpAnioCensoAdicional9.setValue(null);
				txtPpPoblacionCensoAdicional9.setDisabled(true);
				txtPpPoblacionCensoAdicional9.setValue(null);
				
				txtPpAnioCensoAdicional10.setDisabled(true); 
				txtPpAnioCensoAdicional10.setValue(null);
				txtPpPoblacionCensoAdicional10.setDisabled(true);
				txtPpPoblacionCensoAdicional10.setValue(null);
			}
			if(censoAdicional.equals("9")) {
				
				txtPpPoblacionCensoAdicional1.setDisabled(false);
				txtPpAnioCensoAdicional1.setDisabled(false); 
				
				txtPpAnioCensoAdicional2.setDisabled(false);
				txtPpPoblacionCensoAdicional2.setDisabled(false);
							
				txtPpAnioCensoAdicional3.setDisabled(false); 
				txtPpPoblacionCensoAdicional3.setDisabled(false);
				
				txtPpAnioCensoAdicional4.setDisabled(false); 
				txtPpPoblacionCensoAdicional4.setDisabled(false);
				
				txtPpAnioCensoAdicional5.setDisabled(false); 
				txtPpPoblacionCensoAdicional5.setDisabled(false);
				
				txtPpAnioCensoAdicional6.setDisabled(false); 
				txtPpPoblacionCensoAdicional6.setDisabled(false);
				
				txtPpAnioCensoAdicional7.setDisabled(false); 
				txtPpPoblacionCensoAdicional7.setDisabled(false);
				
				txtPpAnioCensoAdicional8.setDisabled(false); 
				txtPpPoblacionCensoAdicional8.setDisabled(false);
				
				txtPpAnioCensoAdicional9.setDisabled(false); 
				txtPpPoblacionCensoAdicional9.setDisabled(false);
				
				txtPpAnioCensoAdicional10.setDisabled(true); 
				txtPpAnioCensoAdicional10.setValue(null);
				txtPpPoblacionCensoAdicional10.setDisabled(true);
				txtPpPoblacionCensoAdicional10.setValue(null);
			}
			if(censoAdicional.equals("10")) {
				
				txtPpPoblacionCensoAdicional1.setDisabled(false);
				txtPpAnioCensoAdicional1.setDisabled(false); 
				
				txtPpAnioCensoAdicional2.setDisabled(false);
				txtPpPoblacionCensoAdicional2.setDisabled(false);
							
				txtPpAnioCensoAdicional3.setDisabled(false); 
				txtPpPoblacionCensoAdicional3.setDisabled(false);
				
				txtPpAnioCensoAdicional4.setDisabled(false); 
				txtPpPoblacionCensoAdicional4.setDisabled(false);
				
				txtPpAnioCensoAdicional5.setDisabled(false); 
				txtPpPoblacionCensoAdicional5.setDisabled(false);
				
				txtPpAnioCensoAdicional6.setDisabled(false); 
				txtPpPoblacionCensoAdicional6.setDisabled(false);
				
				txtPpAnioCensoAdicional7.setDisabled(false); 
				txtPpPoblacionCensoAdicional7.setDisabled(false);
				
				txtPpAnioCensoAdicional8.setDisabled(false); 
				txtPpPoblacionCensoAdicional8.setDisabled(false);
				
				txtPpAnioCensoAdicional9.setDisabled(false); 
				txtPpPoblacionCensoAdicional9.setDisabled(false);
				
				txtPpAnioCensoAdicional10.setDisabled(true); 
				txtPpPoblacionCensoAdicional10.setDisabled(true);
			}
		}
	}
	
	public void metodoProyectoProyeccionPoblaDesbloqueo() throws Exception {
		
		if (txtPpTipoMetodoCalculoPoblacionFutura.getValue() != null) {
			String tipoMetodo = FacesUtils.checkString(txtPpTipoMetodoCalculoPoblacionFutura);
			
			

			if (tipoMetodo.equals("Metodo Aritmetico")) {
				
				txtCensoAdicionales.setDisabled(true);
			}

			if (tipoMetodo.equals("Metodo Geometrico")){
				txtCensoAdicionales.setDisabled(true);
			}

			if (tipoMetodo.equals("Metodo Exponencial/logaritmico")) {
				
				txtCensoAdicionales.setDisabled(false);
			}

		}
	}
}
	

