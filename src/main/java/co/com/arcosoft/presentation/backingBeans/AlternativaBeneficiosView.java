package co.com.arcosoft.presentation.backingBeans;

import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.AlternativaBeneficiosDTO;
import co.com.arcosoft.presentation.businessDelegate.*;
import co.com.arcosoft.utilities.*;

import org.primefaces.component.calendar.*;
import org.primefaces.component.commandbutton.CommandButton;
import org.primefaces.component.inputtext.InputText;

import org.primefaces.event.RowEditEvent;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.Serializable;

import java.sql.*;

import java.text.DateFormat;
import java.text.SimpleDateFormat;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import javax.faces.event.ActionEvent;

/**
 * @author Zathura Code Generator http://zathuracode.org www.zathuracode.org
 *
 */
@ManagedBean
@ViewScoped
public class AlternativaBeneficiosView implements Serializable {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LoggerFactory.getLogger(AlternativaBeneficiosView.class);
	private InputText txtUsuarioCreacion;
	private InputText txtUsuarioModificacion;
	private InputText txtValorTotalBeneficios;
	private InputText txtAlternativaStaId_AlternativaSta;
	private InputText txtListaBeneficiosId_ListaBeneficios;
	private InputText txtAlternativaBeneficiosId;
	private Calendar txtFechaCreacion;
	private Calendar txtFechaModificacion;
	private CommandButton btnSave;
	private CommandButton btnModify;
	private CommandButton btnDelete;
	private CommandButton btnClear;
	private List<AlternativaBeneficiosDTO> data;
	private AlternativaBeneficiosDTO selectedAlternativaBeneficios;
	private AlternativaBeneficios entity;
	private boolean showDialog;
	@ManagedProperty(value = "#{BusinessDelegatorView}")
	private IBusinessDelegatorView businessDelegatorView;

	public AlternativaBeneficiosView() {
		super();
	}

	public String action_new() {
		action_clear();
		selectedAlternativaBeneficios = null;
		setShowDialog(true);

		return "";
	}

	public String action_clear() {
		entity = null;
		selectedAlternativaBeneficios = null;

		if (txtUsuarioCreacion != null) {
			txtUsuarioCreacion.setValue(null);
			txtUsuarioCreacion.setDisabled(true);
		}

		if (txtUsuarioModificacion != null) {
			txtUsuarioModificacion.setValue(null);
			txtUsuarioModificacion.setDisabled(true);
		}

		if (txtValorTotalBeneficios != null) {
			txtValorTotalBeneficios.setValue(null);
			txtValorTotalBeneficios.setDisabled(true);
		}

		if (txtAlternativaStaId_AlternativaSta != null) {
			txtAlternativaStaId_AlternativaSta.setValue(null);
			txtAlternativaStaId_AlternativaSta.setDisabled(true);
		}

		if (txtListaBeneficiosId_ListaBeneficios != null) {
			txtListaBeneficiosId_ListaBeneficios.setValue(null);
			txtListaBeneficiosId_ListaBeneficios.setDisabled(true);
		}

		if (txtFechaCreacion != null) {
			txtFechaCreacion.setValue(null);
			txtFechaCreacion.setDisabled(true);
		}

		if (txtFechaModificacion != null) {
			txtFechaModificacion.setValue(null);
			txtFechaModificacion.setDisabled(true);
		}

		if (txtAlternativaBeneficiosId != null) {
			txtAlternativaBeneficiosId.setValue(null);
			txtAlternativaBeneficiosId.setDisabled(false);
		}

		if (btnSave != null) {
			btnSave.setDisabled(true);
		}

		if (btnDelete != null) {
			btnDelete.setDisabled(true);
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

	public void listener_txtId() {
		try {
			Long alternativaBeneficiosId = FacesUtils.checkLong(txtAlternativaBeneficiosId);
			entity = (alternativaBeneficiosId != null)
					? businessDelegatorView.getAlternativaBeneficios(alternativaBeneficiosId)
					: null;
		} catch (Exception e) {
			entity = null;
		}

		if (entity == null) {
			txtUsuarioCreacion.setDisabled(false);
			txtUsuarioModificacion.setDisabled(false);
			txtValorTotalBeneficios.setDisabled(false);
			txtAlternativaStaId_AlternativaSta.setDisabled(false);
			txtListaBeneficiosId_ListaBeneficios.setDisabled(false);
			txtFechaCreacion.setDisabled(false);
			txtFechaModificacion.setDisabled(false);
			txtAlternativaBeneficiosId.setDisabled(false);
			btnSave.setDisabled(false);
		} else {
			txtFechaCreacion.setValue(entity.getFechaCreacion());
			txtFechaCreacion.setDisabled(false);
			txtFechaModificacion.setValue(entity.getFechaModificacion());
			txtFechaModificacion.setDisabled(false);
			txtUsuarioCreacion.setValue(entity.getUsuarioCreacion());
			txtUsuarioCreacion.setDisabled(false);
			txtUsuarioModificacion.setValue(entity.getUsuarioModificacion());
			txtUsuarioModificacion.setDisabled(false);
			txtValorTotalBeneficios.setValue(entity.getValorTotalBeneficios());
			txtValorTotalBeneficios.setDisabled(false);
			txtAlternativaStaId_AlternativaSta.setValue(entity.getAlternativaSta().getAlternativaStaId());
			txtAlternativaStaId_AlternativaSta.setDisabled(false);
			txtListaBeneficiosId_ListaBeneficios.setValue(entity.getListaBeneficios());
			txtListaBeneficiosId_ListaBeneficios.setDisabled(false);
			txtAlternativaBeneficiosId.setValue(entity.getAlternativaBeneficiosId());
			txtAlternativaBeneficiosId.setDisabled(true);
			btnSave.setDisabled(false);

			if (btnDelete != null) {
				btnDelete.setDisabled(false);
			}
		}
	}

	public String action_edit(ActionEvent evt) {
		selectedAlternativaBeneficios = (AlternativaBeneficiosDTO) (evt.getComponent().getAttributes()
				.get("selectedAlternativaBeneficios"));
		txtFechaCreacion.setValue(selectedAlternativaBeneficios.getFechaCreacion());
		txtFechaCreacion.setDisabled(false);
		txtFechaModificacion.setValue(selectedAlternativaBeneficios.getFechaModificacion());
		txtFechaModificacion.setDisabled(false);
		txtUsuarioCreacion.setValue(selectedAlternativaBeneficios.getUsuarioCreacion());
		txtUsuarioCreacion.setDisabled(false);
		txtUsuarioModificacion.setValue(selectedAlternativaBeneficios.getUsuarioModificacion());
		txtUsuarioModificacion.setDisabled(false);
		txtValorTotalBeneficios.setValue(selectedAlternativaBeneficios.getValorTotalBeneficios());
		txtValorTotalBeneficios.setDisabled(false);
		txtAlternativaStaId_AlternativaSta.setValue(selectedAlternativaBeneficios.getAlternativaStaId_AlternativaSta());
		txtAlternativaStaId_AlternativaSta.setDisabled(false);
		txtListaBeneficiosId_ListaBeneficios
				.setValue(selectedAlternativaBeneficios.getListaBeneficiosId_ListaBeneficios());
		txtListaBeneficiosId_ListaBeneficios.setDisabled(false);
		txtAlternativaBeneficiosId.setValue(selectedAlternativaBeneficios.getAlternativaBeneficiosId());
		txtAlternativaBeneficiosId.setDisabled(true);
		btnSave.setDisabled(false);
		setShowDialog(true);

		return "";
	}

	public String action_save() {
		try {
			if ((selectedAlternativaBeneficios == null) && (entity == null)) {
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
			entity = new AlternativaBeneficios();

			Long alternativaBeneficiosId = FacesUtils.checkLong(txtAlternativaBeneficiosId);

			entity.setAlternativaBeneficiosId(alternativaBeneficiosId);
			entity.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
			entity.setFechaModificacion(FacesUtils.checkDate(txtFechaModificacion));
			entity.setUsuarioCreacion(FacesUtils.checkLong(txtUsuarioCreacion));
			entity.setUsuarioModificacion(FacesUtils.checkLong(txtUsuarioModificacion));
			entity.setValorTotalBeneficios(FacesUtils.checkDouble(txtValorTotalBeneficios));
			entity.setAlternativaSta((FacesUtils.checkLong(txtAlternativaStaId_AlternativaSta) != null)
					? businessDelegatorView.getAlternativaSta(FacesUtils.checkLong(txtAlternativaStaId_AlternativaSta))
					: null);
			entity.setListaBeneficios(FacesUtils.checkLong(txtListaBeneficiosId_ListaBeneficios));
			
			
			businessDelegatorView.saveAlternativaBeneficios(entity);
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
				Long alternativaBeneficiosId = new Long(selectedAlternativaBeneficios.getAlternativaBeneficiosId());
				entity = businessDelegatorView.getAlternativaBeneficios(alternativaBeneficiosId);
			}

			entity.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
			entity.setFechaModificacion(FacesUtils.checkDate(txtFechaModificacion));
			entity.setUsuarioCreacion(FacesUtils.checkLong(txtUsuarioCreacion));
			entity.setUsuarioModificacion(FacesUtils.checkLong(txtUsuarioModificacion));
			entity.setValorTotalBeneficios(FacesUtils.checkDouble(txtValorTotalBeneficios));
			entity.setAlternativaSta((FacesUtils.checkLong(txtAlternativaStaId_AlternativaSta) != null)
					? businessDelegatorView.getAlternativaSta(FacesUtils.checkLong(txtAlternativaStaId_AlternativaSta))
					: null);
			entity.setListaBeneficios(FacesUtils.checkLong(txtListaBeneficiosId_ListaBeneficios));
			
			businessDelegatorView.updateAlternativaBeneficios(entity);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
		} catch (Exception e) {
			data = null;
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_delete_datatable(ActionEvent evt) {
		try {
			selectedAlternativaBeneficios = (AlternativaBeneficiosDTO) (evt.getComponent().getAttributes()
					.get("selectedAlternativaBeneficios"));

			Long alternativaBeneficiosId = new Long(selectedAlternativaBeneficios.getAlternativaBeneficiosId());
			entity = businessDelegatorView.getAlternativaBeneficios(alternativaBeneficiosId);
			action_delete();
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_delete_master() {
		try {
			Long alternativaBeneficiosId = FacesUtils.checkLong(txtAlternativaBeneficiosId);
			entity = businessDelegatorView.getAlternativaBeneficios(alternativaBeneficiosId);
			action_delete();
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public void action_delete() throws Exception {
		try {
			businessDelegatorView.deleteAlternativaBeneficios(entity);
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

	public String action_modifyWitDTO(Long alternativaBeneficiosId, Date fechaCreacion, Date fechaModificacion,
			Long usuarioCreacion, Long usuarioModificacion, Double valorTotalBeneficios,
			Long alternativaStaId_AlternativaSta, Long listaBeneficiosId_ListaBeneficios) throws Exception {
		try {
			entity.setFechaCreacion(FacesUtils.checkDate(fechaCreacion));
			entity.setFechaModificacion(FacesUtils.checkDate(fechaModificacion));
			entity.setUsuarioCreacion(FacesUtils.checkLong(usuarioCreacion));
			entity.setUsuarioModificacion(FacesUtils.checkLong(usuarioModificacion));
			entity.setValorTotalBeneficios(FacesUtils.checkDouble(valorTotalBeneficios));
			businessDelegatorView.updateAlternativaBeneficios(entity);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
		} catch (Exception e) {
			// renderManager.getOnDemandRenderer("AlternativaBeneficiosView").requestRender();
			FacesUtils.addErrorMessage(e.getMessage());
			throw e;
		}

		return "";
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

	public InputText getTxtValorTotalBeneficios() {
		return txtValorTotalBeneficios;
	}

	public void setTxtValorTotalBeneficios(InputText txtValorTotalBeneficios) {
		this.txtValorTotalBeneficios = txtValorTotalBeneficios;
	}

	public InputText getTxtAlternativaStaId_AlternativaSta() {
		return txtAlternativaStaId_AlternativaSta;
	}

	public void setTxtAlternativaStaId_AlternativaSta(InputText txtAlternativaStaId_AlternativaSta) {
		this.txtAlternativaStaId_AlternativaSta = txtAlternativaStaId_AlternativaSta;
	}

	public InputText getTxtListaBeneficiosId_ListaBeneficios() {
		return txtListaBeneficiosId_ListaBeneficios;
	}

	public void setTxtListaBeneficiosId_ListaBeneficios(InputText txtListaBeneficiosId_ListaBeneficios) {
		this.txtListaBeneficiosId_ListaBeneficios = txtListaBeneficiosId_ListaBeneficios;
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

	public InputText getTxtAlternativaBeneficiosId() {
		return txtAlternativaBeneficiosId;
	}

	public void setTxtAlternativaBeneficiosId(InputText txtAlternativaBeneficiosId) {
		this.txtAlternativaBeneficiosId = txtAlternativaBeneficiosId;
	}

	public List<AlternativaBeneficiosDTO> getData() {
		try {
			if (data == null) {
				data = businessDelegatorView.getDataAlternativaBeneficios();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return data;
	}

	public void setData(List<AlternativaBeneficiosDTO> alternativaBeneficiosDTO) {
		this.data = alternativaBeneficiosDTO;
	}

	public AlternativaBeneficiosDTO getSelectedAlternativaBeneficios() {
		return selectedAlternativaBeneficios;
	}

	public void setSelectedAlternativaBeneficios(AlternativaBeneficiosDTO alternativaBeneficios) {
		this.selectedAlternativaBeneficios = alternativaBeneficios;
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

	public boolean isShowDialog() {
		return showDialog;
	}

	public void setShowDialog(boolean showDialog) {
		this.showDialog = showDialog;
	}
}
