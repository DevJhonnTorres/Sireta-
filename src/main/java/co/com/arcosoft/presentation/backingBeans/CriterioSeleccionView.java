package co.com.arcosoft.presentation.backingBeans;
import java.io.Serializable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import javax.faces.event.ActionEvent;

import org.primefaces.PrimeFaces;
import org.primefaces.component.calendar.Calendar;
import org.primefaces.component.colorpicker.ColorPicker;
import org.primefaces.component.commandbutton.CommandButton;
import org.primefaces.component.inputtext.InputText;
import org.primefaces.component.inputtextarea.InputTextarea;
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
import org.primefaces.event.RowEditEvent;
import co.com.arcosoft.utilities.FacesUtils; 
import co.com.arcosoft.exceptions.ZMessManager;
import co.com.arcosoft.modelo.ListaBeneficios;
import co.com.arcosoft.modelo.SubAlternativaSta;
import co.com.arcosoft.modelo.Compania;
import co.com.arcosoft.modelo.DatAnalisisCostos;
import co.com.arcosoft.modelo.ListaCostos;
import co.com.arcosoft.modelo.DatAnalisisBeneficios;
import co.com.arcosoft.modelo.AlternativaSta;
import co.com.arcosoft.modelo.GroupAuthorities;
import co.com.arcosoft.modelo.Pais;
import co.com.arcosoft.modelo.SubCriterioSeleccion;
import co.com.arcosoft.modelo.GroupMembers;
import co.com.arcosoft.modelo.ProyectoAlternativaSta;
import co.com.arcosoft.modelo.CriterioSeleccion;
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

import co.com.arcosoft.utilities.FacesUtils; 
import co.com.arcosoft.exceptions.ZMessManager;

/**
 * @author Zathura Code Generator http://code.google.com/p/zathura
 *         www.zathuracode.org
 *
 */
@ManagedBean
@ViewScoped
public class CriterioSeleccionView implements Serializable {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LoggerFactory.getLogger(CriterioSeleccionView.class);
	private InputText txtCodigo;
	private InputText txtCompania;
	private SelectOneRadio txtEstado;
	private InputTextarea txtInfoAdicional;
	private InputTextarea txtInfoAdicional2;
	private InputTextarea txtNombre;
	private InputTextarea txtObservacion;
	private InputText txtPeso;
	private InputText txtUsuarioCreacion;
	private InputText txtUsuarioModificacion;
	private InputText txtCriterioSeleccionId;
	private Calendar txtFechaCreacion;
	private Calendar txtFechaModificacion;
	private CommandButton btnSave;
	private CommandButton btnModify;
	private CommandButton btnDelete;
	private CommandButton btnClear;
	private List<CriterioSeleccionDTO> data;
	private CriterioSeleccionDTO selectedCriterioSeleccion;
	private CriterioSeleccion entity;
	private boolean showDialog;
    @ManagedProperty(value = "#{BusinessDelegatorView}")
    private IBusinessDelegatorView businessDelegatorView;

	private InputTextarea txtSubCriterio;
	private InputText txtPesoSubCriterio;
	private CommandButton btnAgregarSubCriterio;
	private List<SubCriterioSeleccionDTO> dataSubCriterioSeleccion;
	private SubCriterioSeleccionDTO selectSubCriterioSeleccion;
	private ColorPicker txtColor;
	
	public CriterioSeleccionView() {
		super();
	}

	public String action_new() {
		action_clear();
		selectedCriterioSeleccion = null;
		setShowDialog(true);

		return "";
	}

	public String action_clear() {
		entity = null;
		selectedCriterioSeleccion = null;
        PrimeFaces.current().resetInputs(":dialogCriterioSeleccion");
        
		if (txtCodigo != null) {
			txtCodigo.setValue(null);
			txtCodigo.setDisabled(false);
		}

		if (txtCompania != null) {
			txtCompania.setValue(null);
			txtCompania.setDisabled(false);
		}

		if (btnAgregarSubCriterio != null) {
			btnAgregarSubCriterio.setDisabled(false);
		}
		if (dataSubCriterioSeleccion != null) {
			dataSubCriterioSeleccion = null;
		}
		if (txtColor != null) {
			txtColor.setValue(null);

		}

		
		if (txtEstado != null) {
			txtEstado.setValue("A");
			txtEstado.setDisabled(false);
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

		if (txtObservacion != null) {
			txtObservacion.setValue(null);
			txtObservacion.setDisabled(false);
		}

		if (txtPeso != null) {
			txtPeso.setValue(null);
			txtPeso.setDisabled(false);
		}

		if (txtUsuarioCreacion != null) {
			txtUsuarioCreacion.setValue(null);
			txtUsuarioCreacion.setDisabled(false);
		}

		if (txtUsuarioModificacion != null) {
			txtUsuarioModificacion.setValue(null);
			txtUsuarioModificacion.setDisabled(false);
		}

		if (txtFechaCreacion != null) {
			txtFechaCreacion.setValue(null);
			txtFechaCreacion.setDisabled(false);
		}

		if (txtFechaModificacion != null) {
			txtFechaModificacion.setValue(null);
			txtFechaModificacion.setDisabled(false);
		}

		if (txtCriterioSeleccionId != null) {
			txtCriterioSeleccionId.setValue(null);
			txtCriterioSeleccionId.setDisabled(false);
		}

		if (btnSave != null) {
			btnSave.setDisabled(false);
		}

		if (btnDelete != null) {
			btnDelete.setDisabled(false);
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
		selectedCriterioSeleccion = (CriterioSeleccionDTO) (evt.getComponent().getAttributes()
				.get("selectedCriterioSeleccion"));

		try {

			Long id = selectedCriterioSeleccion.getCriterioSeleccionId();
			Object[] condicion = { "criterioSeleccionId", true, id, "=" };
			List<CriterioSeleccion> lista = (id != null)
					? businessDelegatorView.findByCriteriaInCriterioSeleccion(condicion, null, null)
					: null;

			if (lista != null && lista.size() > 0) {
				entity = lista.get(0);

				txtEstado.setValue(entity.getEstado());
				txtEstado.setDisabled(false);
				txtNombre.setValue(entity.getNombre());
				txtNombre.setDisabled(false);
				txtObservacion.setValue(entity.getObservacion());
				txtObservacion.setDisabled(false);
				txtPeso.setValue(entity.getPeso());
				txtPeso.setDisabled(false);
				txtCriterioSeleccionId.setValue(entity.getCriterioSeleccionId());
				txtCriterioSeleccionId.setDisabled(true);

				txtPesoSubCriterio.setDisabled(false);
				txtSubCriterio.setDisabled(false);

				btnAgregarSubCriterio.setDisabled(false);

				Long idCriterioSeleccion = FacesUtils.checkLong(txtCriterioSeleccionId);
				dataSubCriterioSeleccion = null;
				dataSubCriterioSeleccion = businessDelegatorView
						.getDataSubCriterioSeleccionByCriterio(idCriterioSeleccion);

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
			if ((selectedCriterioSeleccion == null) && (entity == null)) {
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
			entity = new CriterioSeleccion();

			// Long criterioSeleccionId = FacesUtils.checkLong(txtCriterioSeleccionId);

			Long compania = new Long(getCompaniaIdSession());
			Long usuarioId = new Long(getUsuarioIdSession());
			Date date = new Date();
			String estado = "A";
			entity.setCompania(compania);
			entity.setEstado(estado);
			entity.setFechaCreacion(date);
			entity.setUsuarioCreacion(usuarioId);

			entity.setCodigo(FacesUtils.checkLong(txtCodigo));

			entity.setInfoAdicional(FacesUtils.checkString(txtInfoAdicional));
			entity.setInfoAdicional2(FacesUtils.checkString(txtInfoAdicional2));
			entity.setNombre(FacesUtils.checkString(txtNombre));
			entity.setObservacion(FacesUtils.checkString(txtObservacion));
			entity.setPeso(FacesUtils.checkDouble(txtPeso));

			businessDelegatorView.saveCriterioSeleccion(entity, dataSubCriterioSeleccion);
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
				Long criterioSeleccionId = new Long(selectedCriterioSeleccion.getCriterioSeleccionId());
				entity = businessDelegatorView.getCriterioSeleccion(criterioSeleccionId);
			}

			Long compania = new Long(getCompaniaIdSession());
			Long usuarioId = new Long(getUsuarioIdSession());
			Date date = new Date();
			String estado = "A";
			entity.setCompania(compania);

			entity.setFechaModificacion(date);
			entity.setUsuarioModificacion(usuarioId);

			entity.setCodigo(FacesUtils.checkLong(txtCodigo));
			entity.setEstado(FacesUtils.checkString(txtEstado));
			entity.setInfoAdicional(FacesUtils.checkString(txtInfoAdicional));
			entity.setInfoAdicional2(FacesUtils.checkString(txtInfoAdicional2));
			entity.setNombre(FacesUtils.checkString(txtNombre));
			entity.setObservacion(FacesUtils.checkString(txtObservacion));
			entity.setPeso(FacesUtils.checkDouble(txtPeso));

			businessDelegatorView.updateCriterioSeleccion(entity, dataSubCriterioSeleccion);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
		} catch (Exception e) {
			data = null;
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_delete_datatable(ActionEvent evt) {
		try {
			selectedCriterioSeleccion = (CriterioSeleccionDTO) (evt.getComponent().getAttributes()
					.get("selectedCriterioSeleccion"));

			Long criterioSeleccionId = new Long(selectedCriterioSeleccion.getCriterioSeleccionId());
			entity = businessDelegatorView.getCriterioSeleccion(criterioSeleccionId);
			action_delete();
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_delete_master() {
		try {
			Long criterioSeleccionId = FacesUtils.checkLong(txtCriterioSeleccionId);
			entity = businessDelegatorView.getCriterioSeleccion(criterioSeleccionId);
			action_delete();
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public void action_delete() throws Exception {
		try {
			businessDelegatorView.deleteCriterioSeleccion(entity);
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
			selectedCriterioSeleccion = (CriterioSeleccionDTO) (evt.getComponent().getAttributes()
					.get("selectedCriterioSeleccion"));

			Long criterioSeleccionId = new Long(selectedCriterioSeleccion.getCriterioSeleccionId());
			entity = businessDelegatorView.getCriterioSeleccion(criterioSeleccionId);
			businessDelegatorView.deleteCriterioSeleccion(entity);
			data.remove(selectedCriterioSeleccion);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYDELETED);
			action_clear();
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_modifyWitDTO(Long codigo, Long compania, Long criterioSeleccionId, String estado,
			Date fechaCreacion, Date fechaModificacion, String infoAdicional, String infoAdicional2, String nombre,
			String observacion, Double peso, Long usuarioCreacion, Long usuarioModificacion) throws Exception {
		try {
			entity.setCodigo(FacesUtils.checkLong(codigo));
			entity.setCompania(FacesUtils.checkLong(compania));
			entity.setEstado(FacesUtils.checkString(estado));
			entity.setFechaCreacion(FacesUtils.checkDate(fechaCreacion));
			entity.setFechaModificacion(FacesUtils.checkDate(fechaModificacion));
			entity.setInfoAdicional(FacesUtils.checkString(infoAdicional));
			entity.setInfoAdicional2(FacesUtils.checkString(infoAdicional2));
			entity.setNombre(FacesUtils.checkString(nombre));
			entity.setObservacion(FacesUtils.checkString(observacion));
			entity.setPeso(FacesUtils.checkDouble(peso));
			entity.setUsuarioCreacion(FacesUtils.checkLong(usuarioCreacion));
			entity.setUsuarioModificacion(FacesUtils.checkLong(usuarioModificacion));
			businessDelegatorView.updateCriterioSeleccion(entity, dataSubCriterioSeleccion);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
		} catch (Exception e) {
			// renderManager.getOnDemandRenderer("CriterioSeleccionView").requestRender();
			FacesUtils.addErrorMessage(e.getMessage());
			throw e;
		}

		return "";
	}

	public InputText getTxtCodigo() {
		return txtCodigo;
	}

	public void setTxtCodigo(InputText txtCodigo) {
		this.txtCodigo = txtCodigo;
	}

	public InputText getTxtCompania() {
		return txtCompania;
	}

	public void setTxtCompania(InputText txtCompania) {
		this.txtCompania = txtCompania;
	}

	public InputText getTxtPeso() {
		return txtPeso;
	}

	public void setTxtPeso(InputText txtPeso) {
		this.txtPeso = txtPeso;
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

	public InputText getTxtCriterioSeleccionId() {
		return txtCriterioSeleccionId;
	}

	public void setTxtCriterioSeleccionId(InputText txtCriterioSeleccionId) {
		this.txtCriterioSeleccionId = txtCriterioSeleccionId;
	}

	public List<CriterioSeleccionDTO> getData() {
		try {
			if (data == null) {
				Long compania = new Long(getCompaniaIdSession());
				Long usuarioId = new Long(getUsuarioIdSession());
				if (usuarioId == 1L) {
				data = businessDelegatorView.getDataCriterioSeleccion();
				}else {
					data = businessDelegatorView.getDataCriterioSeleccionByCompania(compania);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return data;
	}

	public void setData(List<CriterioSeleccionDTO> criterioSeleccionDTO) {
		this.data = criterioSeleccionDTO;
	}

	public CriterioSeleccionDTO getSelectedCriterioSeleccion() {
		return selectedCriterioSeleccion;
	}

	public void setSelectedCriterioSeleccion(CriterioSeleccionDTO criterioSeleccion) {
		this.selectedCriterioSeleccion = criterioSeleccion;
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

	public void setBusinessDelegatorView(IBusinessDelegatorView businessDelegatorView) {
		this.businessDelegatorView = businessDelegatorView;
	}

	public SubCriterioSeleccionDTO getSelectSubCriterioSeleccion() {
		return selectSubCriterioSeleccion;
	}

	public void setSelectSubCriterioSeleccion(SubCriterioSeleccionDTO selectSubCriterioSeleccion) {
		this.selectSubCriterioSeleccion = selectSubCriterioSeleccion;
	}

	public boolean isShowDialog() {
		return showDialog;
	}

	public void setShowDialog(boolean showDialog) {
		this.showDialog = showDialog;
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

	public InputTextarea getTxtSubCriterio() {
		return txtSubCriterio;
	}

	public void setTxtSubCriterio(InputTextarea txtSubCriterio) {
		this.txtSubCriterio = txtSubCriterio;
	}

	public InputText getTxtPesoSubCriterio() {
		return txtPesoSubCriterio;
	}

	public void setTxtPesoSubCriterio(InputText txtPesoSubCriterio) {
		this.txtPesoSubCriterio = txtPesoSubCriterio;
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

	public void setTxtObservacion(InputTextarea txtObservacion) {
		this.txtObservacion = txtObservacion;
	}

	/********** Agregar actuaciones ***/
	public List<SubCriterioSeleccionDTO> getSubCriterioSeleccion() {

		if (dataSubCriterioSeleccion == null || dataSubCriterioSeleccion.size() == 0) {
			return null;
		} else {
			return dataSubCriterioSeleccion;
		}

	}

	public void action_agregarSubCriterio() throws Exception {
		String nombreSubcriterio = FacesUtils.checkString(txtSubCriterio);

		if (nombreSubcriterio != null && !nombreSubcriterio.equals("")) {
			Double pesoSubCritio = FacesUtils.checkDouble(txtPesoSubCriterio);

			Date fechaCreacion = new Date();

			Long compania = new Long(getCompaniaIdSession());
			Long usuarioId = new Long(getUsuarioIdSession());
			//String color = 	FacesUtils.checkString(txtColor);

			boolean existeProducto = false;

			if (dataSubCriterioSeleccion == null) {
				dataSubCriterioSeleccion = new ArrayList<SubCriterioSeleccionDTO>();

			}
		 
			if (dataSubCriterioSeleccion.size() > 0) {

				for (SubCriterioSeleccionDTO d : dataSubCriterioSeleccion) {

					if (d.getNombre().equals(nombreSubcriterio)) {

						existeProducto = true;

						FacesContext.getCurrentInstance().addMessage(null,
								new FacesMessage(FacesMessage.SEVERITY_WARN, 
										"El  subcriterio " + nombreSubcriterio
												+ " ya fue agregado a la lista, por favor seleccione otro. ","Upps!"));
						break;
					}
				}

			}

			if (existeProducto == false) {
			SubCriterioSeleccionDTO subCriterioSeleccionDTO2 = new SubCriterioSeleccionDTO();
			subCriterioSeleccionDTO2.setFechaCreacion(fechaCreacion);
			//subCriterioSeleccionDTO2.setColor(color);
			subCriterioSeleccionDTO2.setUsuarioCreacion(usuarioId);
			subCriterioSeleccionDTO2.setFechaModificacion(fechaCreacion);
			subCriterioSeleccionDTO2.setPeso(pesoSubCritio);
			subCriterioSeleccionDTO2.setNombre(nombreSubcriterio);
			subCriterioSeleccionDTO2.setCompania(compania);
			dataSubCriterioSeleccion.add(subCriterioSeleccionDTO2);
			}
			//color =null;
			fechaCreacion = null;
			pesoSubCritio = null;
			nombreSubcriterio = null;
			txtSubCriterio.setValue(null);
			txtPesoSubCriterio.setValue(null);
		} else {
			FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN, "Upps!",
					"Verifique que el campo sub-criterios de selección tenga datos  "));

		}

	}
	
	

	public ColorPicker getTxtColor() {
		return txtColor;
	}

	public void setTxtColor(ColorPicker txtColor) {
		this.txtColor = txtColor;
	}

	public CriterioSeleccion getEntity() {
		return entity;
	}

	public void setEntity(CriterioSeleccion entity) {
		this.entity = entity;
	}

	public CommandButton getBtnAgregarSubCriterio() {
		return btnAgregarSubCriterio;
	}

	public void setBtnAgregarSubCriterio(CommandButton btnAgregarSubCriterio) {
		this.btnAgregarSubCriterio = btnAgregarSubCriterio;
	}

	public List<SubCriterioSeleccionDTO> getDataSubCriterioSeleccion() {
		return dataSubCriterioSeleccion;
	}

	public void setDataSubCriterioSeleccion(List<SubCriterioSeleccionDTO> dataSubCriterioSeleccion) {
		this.dataSubCriterioSeleccion = dataSubCriterioSeleccion;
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

	public InputTextarea getTxtObservacion() {
		return txtObservacion;
	}

	public String actionDeleteSubCriterioSeleccion(ActionEvent evt) {
		try {
			selectSubCriterioSeleccion = (SubCriterioSeleccionDTO) (evt.getComponent().getAttributes()
					.get("selectSubCriterioSeleccion"));

			if (selectSubCriterioSeleccion.getSubCriterioSeleccionId() == null) {
				dataSubCriterioSeleccion.remove(selectSubCriterioSeleccion);
			} else {
				Long id = new Long(selectSubCriterioSeleccion.getSubCriterioSeleccionId());
				SubCriterioSeleccion entity = businessDelegatorView.getSubCriterioSeleccion(id);
				businessDelegatorView.deleteSubCriterioSeleccion(entity);
				dataSubCriterioSeleccion.remove(selectSubCriterioSeleccion);
			}

		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

}
