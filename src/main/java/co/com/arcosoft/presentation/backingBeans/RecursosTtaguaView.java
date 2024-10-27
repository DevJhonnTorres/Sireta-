package co.com.arcosoft.presentation.backingBeans;

import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.RecursosTtaguaDTO;
import co.com.arcosoft.presentation.businessDelegate.*;
import co.com.arcosoft.presentation.businessDelegate2.IBusinessDelegator2View;
import co.com.arcosoft.utilities.*;

import org.primefaces.component.calendar.*;
import org.primefaces.component.calendar.Calendar;
import org.primefaces.component.commandbutton.CommandButton;
import org.primefaces.component.inputtext.InputText;
import org.primefaces.component.inputtextarea.InputTextarea;
import org.primefaces.component.selectonemenu.SelectOneMenu;
import org.primefaces.component.selectoneradio.SelectOneRadio;
import org.primefaces.event.RowEditEvent;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.io.Serializable;

import java.sql.*;

import java.text.DateFormat;
import java.text.SimpleDateFormat;

import java.util.*;
import java.util.Date;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import javax.faces.event.ActionEvent;

/**
 * @author Zathura Code Generator http://code.google.com/p/zathura
 *         www.zathuracode.org
 *
 */
@ManagedBean
@ViewScoped
public class RecursosTtaguaView implements Serializable {
	private static final long serialVersionUID = 1L;
	private static final Logger log = LoggerFactory.getLogger(RecursosTtaguaView.class);
	private SelectOneMenu txtClasificacion;
	private InputText txtCodigo;
	private InputText txtCompania;
	private InputTextarea txtDescFormula;
	private SelectOneMenu txtDescUnidadMedida;
	private SelectOneRadio txtEstado;
	private SelectOneMenu txtInfoAdicional;
	private SelectOneMenu txtInfoAdicional2;
	private InputTextarea txtNombre;
	private InputText txtUsuarioDigitacion;
	private InputText txtValorUnitario;  //LAAT
	private InputText txtValorUnitario1;
	private InputText txtValorUnitario2;
	private InputText txtValorUnitario3;
	private InputText txtValorUnitario4;
	private InputText txtValorUnitario5;
	private InputText txtValorUnitario6;
	private InputText txtValorUnitario7;
	private InputText txtValorUnitario8;
	private InputText txtValorUnitario9;
	private InputText txtValorUnitario10;
	private InputText txtValorUnitario11;
	private InputText txtValorUnitario12;

	private InputText txtRecursosTtaguaId;
	private Calendar txtFechaCreacion;
	private Calendar txtFechaModificacion;

	private CommandButton btnSave;
	private CommandButton btnModify;
	private CommandButton btnDelete;
	private CommandButton btnClear;
	private List<RecursosTtaguaDTO> data;
	private RecursosTtaguaDTO selectedRecursosTtagua;
	private RecursosTtagua entity;
	private boolean showDialog;
	@ManagedProperty(value = "#{BusinessDelegatorView}")
	private IBusinessDelegatorView businessDelegatorView;
	@ManagedProperty(value = "#{BusinessDelegator2View}")
	private IBusinessDelegator2View businessDelegator2View;

	public RecursosTtaguaView() {
		super();
	}


	public void rowEventListener(RowEditEvent e) {
		try {
			RecursosTtaguaDTO recursosTtaguaDTO = (RecursosTtaguaDTO) e.getObject();

			if (txtClasificacion == null) {
				txtClasificacion = new SelectOneMenu();
			}

			txtClasificacion.setValue(recursosTtaguaDTO.getClasificacion());

			if (txtCodigo == null) {
				txtCodigo = new InputText();
			}

			txtCodigo.setValue(recursosTtaguaDTO.getCodigo());

			if (txtCompania == null) {
				txtCompania = new InputText();
			}

			txtCompania.setValue(recursosTtaguaDTO.getCompania());

			if (txtDescFormula == null) {
				txtDescFormula = new InputTextarea();
			}

			txtDescFormula.setValue(recursosTtaguaDTO.getDescFormula());

			if (txtDescUnidadMedida == null) {
				txtDescUnidadMedida = new SelectOneMenu();
			}

			txtDescUnidadMedida.setValue(recursosTtaguaDTO.getDescUnidadMedida());

			if (txtEstado == null) {
				txtEstado = new SelectOneRadio();
			}

			txtEstado.setValue(recursosTtaguaDTO.getEstado());

			if (txtInfoAdicional == null) {
				txtInfoAdicional = new SelectOneMenu();
			}

			txtInfoAdicional.setValue(recursosTtaguaDTO.getInfoAdicional());

			if (txtInfoAdicional2 == null) {
				txtInfoAdicional2 = new SelectOneMenu();
			}

			txtInfoAdicional2.setValue(recursosTtaguaDTO.getInfoAdicional2());

			if (txtNombre == null) {
				txtNombre = new InputTextarea();
			}

			txtNombre.setValue(recursosTtaguaDTO.getNombre());

			if (txtUsuarioDigitacion == null) {
				txtUsuarioDigitacion = new InputText();
			}

			txtUsuarioDigitacion.setValue(recursosTtaguaDTO.getUsuarioDigitacion());

			if (txtValorUnitario == null) {
				txtValorUnitario = new InputText();
			}

			txtValorUnitario.setValue(recursosTtaguaDTO.getValorUnitario());

			if (txtRecursosTtaguaId == null) {
				txtRecursosTtaguaId = new InputText();
			}

			txtRecursosTtaguaId.setValue(recursosTtaguaDTO.getRecursosTtaguaId());

			if (txtFechaCreacion == null) {
				txtFechaCreacion = new Calendar();
			}

			txtFechaCreacion.setValue(recursosTtaguaDTO.getFechaCreacion());

			if (txtFechaModificacion == null) {
				txtFechaModificacion = new Calendar();
			}

			txtFechaModificacion.setValue(recursosTtaguaDTO.getFechaModificacion());

			Long recursosTtaguaId = FacesUtils.checkLong(txtRecursosTtaguaId);
			entity = businessDelegator2View.getRecursosTtagua(recursosTtaguaId);

			action_modify();
		} catch (Exception ex) {
		}
	}

	public String action_new() {
		action_clear();
		selectedRecursosTtagua = null;
		setShowDialog(true);

		return "";
	}

	public String action_clear() {
		entity = null;
		selectedRecursosTtagua = null;

		if (txtClasificacion != null) {
			txtClasificacion.setValue(null);
			txtClasificacion.setDisabled(false);
		}

		if (txtCodigo != null) {
			txtCodigo.setValue(null);
			txtCodigo.setDisabled(false);
		}

		if (txtCompania != null) {
			txtCompania.setValue(null);
			txtCompania.setDisabled(false);
		}

		if (txtDescFormula != null) {
			txtDescFormula.setValue(null);
			txtDescFormula.setDisabled(false);
		}

		if (txtDescUnidadMedida != null) {
			txtDescUnidadMedida.setValue(null);
			txtDescUnidadMedida.setDisabled(false);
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

		if (txtUsuarioDigitacion != null) {
			txtUsuarioDigitacion.setValue(null);
			txtUsuarioDigitacion.setDisabled(false);
		}

		if (txtValorUnitario != null) {
			txtValorUnitario.setValue(null);
			txtValorUnitario.setDisabled(false);
		}

		if (txtFechaCreacion != null) {
			txtFechaCreacion.setValue(null);
			txtFechaCreacion.setDisabled(false);
		}

		if (txtFechaModificacion != null) {
			txtFechaModificacion.setValue(null);
			txtFechaModificacion.setDisabled(false);
		}

		if (txtRecursosTtaguaId != null) {
			txtRecursosTtaguaId.setValue(null);
			txtRecursosTtaguaId.setDisabled(false);
		}

		if (btnSave != null) {
			btnSave.setDisabled(false);
		}

		if (btnDelete != null) {
			btnDelete.setDisabled(true);
		}

		return "";
	}

	public InputText getTxtValorUnitario1() {
		return txtValorUnitario1;
	}

	public void setTxtValorUnitario1(InputText txtValorUnitario1) {
		this.txtValorUnitario1 = txtValorUnitario1;
	}

	public InputText getTxtValorUnitario2() {
		return txtValorUnitario2;
	}

	public void setTxtValorUnitario2(InputText txtValorUnitario2) {
		this.txtValorUnitario2 = txtValorUnitario2;
	}

	public InputText getTxtValorUnitario3() {
		return txtValorUnitario3;
	}

	public void setTxtValorUnitario3(InputText txtValorUnitario3) {
		this.txtValorUnitario3 = txtValorUnitario3;
	}

	public InputText getTxtValorUnitario4() {
		return txtValorUnitario4;
	}

	public void setTxtValorUnitario4(InputText txtValorUnitario4) {
		this.txtValorUnitario4 = txtValorUnitario4;
	}

	public InputText getTxtValorUnitario5() {
		return txtValorUnitario5;
	}

	public void setTxtValorUnitario5(InputText txtValorUnitario5) {
		this.txtValorUnitario5 = txtValorUnitario5;
	}

	public InputText getTxtValorUnitario6() {
		return txtValorUnitario6;
	}

	public void setTxtValorUnitario6(InputText txtValorUnitario6) {
		this.txtValorUnitario6 = txtValorUnitario6;
	}

	public InputText getTxtValorUnitario7() {
		return txtValorUnitario7;
	}

	public void setTxtValorUnitario7(InputText txtValorUnitario7) {
		this.txtValorUnitario7 = txtValorUnitario7;
	}

	public InputText getTxtValorUnitario8() {
		return txtValorUnitario8;
	}

	public void setTxtValorUnitario8(InputText txtValorUnitario8) {
		this.txtValorUnitario8 = txtValorUnitario8;
	}

	public InputText getTxtValorUnitario9() {
		return txtValorUnitario9;
	}

	public void setTxtValorUnitario9(InputText txtValorUnitario9) {
		this.txtValorUnitario9 = txtValorUnitario9;
	}

	public InputText getTxtValorUnitario10() {
		return txtValorUnitario10;
	}

	public void setTxtValorUnitario10(InputText txtValorUnitario10) {
		this.txtValorUnitario10 = txtValorUnitario10;
	}

	public InputText getTxtValorUnitario11() {
		return txtValorUnitario11;
	}

	public void setTxtValorUnitario11(InputText txtValorUnitario11) {
		this.txtValorUnitario11 = txtValorUnitario11;
	}

	public InputText getTxtValorUnitario12() {
		return txtValorUnitario12;
	}

	public void setTxtValorUnitario12(InputText txtValorUnitario12) {
		this.txtValorUnitario12 = txtValorUnitario12;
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
			Long recursosTtaguaId = FacesUtils.checkLong(txtRecursosTtaguaId);
			entity = (recursosTtaguaId != null) ? businessDelegator2View.getRecursosTtagua(recursosTtaguaId) : null;
		} catch (Exception e) {
			entity = null;
		}

		if (entity == null) {
			txtClasificacion.setDisabled(false);
			txtCodigo.setDisabled(false);
			txtCompania.setDisabled(false);
			txtDescFormula.setDisabled(false);
			txtDescUnidadMedida.setDisabled(false);
			txtEstado.setDisabled(false);
			txtInfoAdicional.setDisabled(false);
			txtInfoAdicional2.setDisabled(false);
			txtNombre.setDisabled(false);
			txtUsuarioDigitacion.setDisabled(false);
			txtValorUnitario.setDisabled(false);
			txtFechaCreacion.setDisabled(false);
			txtFechaModificacion.setDisabled(false);
			txtRecursosTtaguaId.setDisabled(false);
			btnSave.setDisabled(false);
		} else {
			txtClasificacion.setValue(entity.getClasificacion());
			txtClasificacion.setDisabled(false);
			txtCodigo.setValue(entity.getCodigo());
			txtCodigo.setDisabled(false);
			txtCompania.setValue(entity.getCompania());
			txtCompania.setDisabled(false);
			txtDescFormula.setValue(entity.getDescFormula());
			txtDescFormula.setDisabled(false);
			txtDescUnidadMedida.setValue(entity.getDescUnidadMedida());
			txtDescUnidadMedida.setDisabled(false);
			txtEstado.setValue(entity.getEstado());
			txtEstado.setDisabled(false);
			txtFechaCreacion.setValue(entity.getFechaCreacion());
			txtFechaCreacion.setDisabled(false);
			txtFechaModificacion.setValue(entity.getFechaModificacion());
			txtFechaModificacion.setDisabled(false);
			txtInfoAdicional.setValue(entity.getInfoAdicional());
			txtInfoAdicional.setDisabled(false);
			txtInfoAdicional2.setValue(entity.getInfoAdicional2());
			txtInfoAdicional2.setDisabled(false);
			txtNombre.setValue(entity.getNombre());
			txtNombre.setDisabled(false);
			txtUsuarioDigitacion.setValue(entity.getUsuarioDigitacion());
			txtUsuarioDigitacion.setDisabled(false);
			txtValorUnitario.setValue(entity.getValorUnitario());
			txtValorUnitario.setDisabled(false);
			txtRecursosTtaguaId.setValue(entity.getRecursosTtaguaId());
			txtRecursosTtaguaId.setDisabled(true);
			btnSave.setDisabled(false);

			if (btnDelete != null) {
				btnDelete.setDisabled(false);
			}
		}
	}

	public String action_edit(ActionEvent evt) {
		selectedRecursosTtagua = (RecursosTtaguaDTO) (evt.getComponent().getAttributes().get("selectedRecursosTtagua"));
		try {
			txtClasificacion.setValue(selectedRecursosTtagua.getClasificacion());
			txtClasificacion.setDisabled(false);
			txtCodigo.setValue(selectedRecursosTtagua.getCodigo());
			txtCodigo.setDisabled(false);
			//txtCompania.setValue(selectedRecursosTtagua.getCompania());
			//txtCompania.setDisabled(false);
			txtDescFormula.setValue(selectedRecursosTtagua.getDescFormula());
			txtDescFormula.setDisabled(false);
			txtDescUnidadMedida.setValue(selectedRecursosTtagua.getDescUnidadMedida());
			txtDescUnidadMedida.setDisabled(false);
			txtEstado.setValue(selectedRecursosTtagua.getEstado());
			txtEstado.setDisabled(false);
			//txtFechaCreacion.setValue(selectedRecursosTtagua.getFechaCreacion());
			//txtFechaCreacion.setDisabled(false);
			//txtFechaModificacion.setValue(selectedRecursosTtagua.getFechaModificacion());
			//txtFechaModificacion.setDisabled(false);
			txtInfoAdicional.setValue(selectedRecursosTtagua.getInfoAdicional());
			txtInfoAdicional.setDisabled(false);
			txtInfoAdicional2.setValue(selectedRecursosTtagua.getInfoAdicional2());
			txtInfoAdicional2.setDisabled(false);
			txtNombre.setValue(selectedRecursosTtagua.getNombre());
			txtNombre.setDisabled(false);
			//txtUsuarioDigitacion.setValue(selectedRecursosTtagua.getUsuarioDigitacion());
			//txtUsuarioDigitacion.setDisabled(false);
			txtValorUnitario.setValue(selectedRecursosTtagua.getValorUnitario());
			txtValorUnitario.setDisabled(false);
			// txtRecursosTtaguaId.setValue(selectedRecursosTtagua.getRecursosTtaguaId());
			// txtRecursosTtaguaId.setDisabled(true);
			btnSave.setDisabled(false);
			setShowDialog(true);

		} catch (Exception e) {
			entity = null;
		}

		return "";
	}

	public String action_save() {
		try {
			if ((selectedRecursosTtagua == null) && (entity == null)) {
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
			entity = new RecursosTtagua();

			Long recursosTtaguaId = FacesUtils.checkLong(txtRecursosTtaguaId);
			Long companiaId = Long.parseLong(getCompaniaIdSession());
			Date date = new Date();
			Long usuarioId = Long.parseLong(getUsuarioIdSession());

			entity.setCompania(companiaId);
			entity.setUsuarioDigitacion(usuarioId);
			entity.setClasificacion(FacesUtils.checkString(txtClasificacion));
			entity.setCodigo(FacesUtils.checkString(txtCodigo));
			//entity.setCompania(FacesUtils.checkLong(txtCompania));
			entity.setDescFormula(FacesUtils.checkString(txtDescFormula));
			entity.setDescUnidadMedida(FacesUtils.checkString(txtDescUnidadMedida));
			entity.setEstado(FacesUtils.checkString(txtEstado));
			entity.setFechaCreacion(date);
			// Valores Unitarios
			//entity.setFechaModificacion(FacesUtils.checkDate(txtFechaModificacion));
			entity.setInfoAdicional(FacesUtils.checkString(txtInfoAdicional));
			entity.setInfoAdicional2(FacesUtils.checkString(txtInfoAdicional2));
			entity.setNombre(FacesUtils.checkString(txtNombre));
			entity.setRecursosTtaguaId(recursosTtaguaId);
			//entity.setUsuarioDigitacion(FacesUtils.checkLong(txtUsuarioDigitacion));
			entity.setValorUnitario(FacesUtils.checkDouble(txtValorUnitario)); // Valor Unitario Global

			entity.setValorUniSediPrima(FacesUtils.checkDouble(txtValorUnitario1));
			entity.setValorUniLagunaAlta(FacesUtils.checkDouble(txtValorUnitario2));
			entity.setValorUniTanqueSeptico(FacesUtils.checkDouble(txtValorUnitario3));
			entity.setValorUniUasb(FacesUtils.checkDouble(txtValorUnitario4));
			entity.setValorUniSediSecundario(FacesUtils.checkDouble(txtValorUnitario5));
			entity.setValorUniLodosActivados(FacesUtils.checkDouble(txtValorUnitario6));
			entity.setValorUniBiodigestor(FacesUtils.checkDouble(txtValorUnitario7));
			entity.setValorUniColectores(FacesUtils.checkDouble(txtValorUnitario8));
			entity.setValorUniFpercolador(FacesUtils.checkDouble(txtValorUnitario9));
			entity.setValorUniFiltroAnaerobio(FacesUtils.checkDouble(txtValorUnitario10));
			entity.setValorUniHumedal(FacesUtils.checkDouble(txtValorUnitario11));
			entity.setValorUniLagunaFacultativaBafles(FacesUtils.checkDouble(txtValorUnitario12));

			businessDelegator2View.saveRecursosTtagua(entity);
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
				Long recursosTtaguaId = new Long(selectedRecursosTtagua.getRecursosTtaguaId());
				entity = businessDelegator2View.getRecursosTtagua(recursosTtaguaId);
			}

			Long companiaId = Long.parseLong(getCompaniaIdSession());
			Date date = new Date();
			Long usuarioId = Long.parseLong(getUsuarioIdSession());

			entity.setCompania(companiaId);
			entity.setUsuarioDigitacion(usuarioId);
			entity.setClasificacion(FacesUtils.checkString(txtClasificacion));
			entity.setCodigo(FacesUtils.checkString(txtCodigo));
			//entity.setCompania(FacesUtils.checkLong(txtCompania));
			entity.setDescFormula(FacesUtils.checkString(txtDescFormula));
			entity.setDescUnidadMedida(FacesUtils.checkString(txtDescUnidadMedida));
			entity.setEstado(FacesUtils.checkString(txtEstado));
			//entity.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
			entity.setFechaModificacion(date);
			entity.setInfoAdicional(FacesUtils.checkString(txtInfoAdicional));
			entity.setInfoAdicional2(FacesUtils.checkString(txtInfoAdicional2));
			entity.setNombre(FacesUtils.checkString(txtNombre));
			// entity.setUsuarioDigitacion(FacesUtils.checkLong(txtUsuarioDigitacion));
			entity.setValorUnitario(FacesUtils.checkDouble(txtValorUnitario));

			entity.setValorUniSediPrima(FacesUtils.checkDouble(txtValorUnitario1));
			entity.setValorUniLagunaAlta(FacesUtils.checkDouble(txtValorUnitario2));
			entity.setValorUniTanqueSeptico(FacesUtils.checkDouble(txtValorUnitario3));
			entity.setValorUniUasb(FacesUtils.checkDouble(txtValorUnitario4));
			entity.setValorUniSediSecundario(FacesUtils.checkDouble(txtValorUnitario5));
			entity.setValorUniLodosActivados(FacesUtils.checkDouble(txtValorUnitario6));
			entity.setValorUniBiodigestor(FacesUtils.checkDouble(txtValorUnitario7));
			entity.setValorUniColectores(FacesUtils.checkDouble(txtValorUnitario8));
			entity.setValorUniFpercolador(FacesUtils.checkDouble(txtValorUnitario9));
			entity.setValorUniFiltroAnaerobio(FacesUtils.checkDouble(txtValorUnitario10));
			entity.setValorUniHumedal(FacesUtils.checkDouble(txtValorUnitario11));
			entity.setValorUniLagunaFacultativaBafles(FacesUtils.checkDouble(txtValorUnitario12));


			businessDelegator2View.updateRecursosTtagua(entity);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
		} catch (Exception e) {
			data = null;
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_delete_datatable(ActionEvent evt) {
		try {
			selectedRecursosTtagua = (RecursosTtaguaDTO) (evt.getComponent().getAttributes()
					.get("selectedRecursosTtagua"));

			Long recursosTtaguaId = new Long(selectedRecursosTtagua.getRecursosTtaguaId());
			entity = businessDelegator2View.getRecursosTtagua(recursosTtaguaId);
			action_delete();
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_delete_master() {
		try {
			Long recursosTtaguaId = FacesUtils.checkLong(txtRecursosTtaguaId);
			entity = businessDelegator2View.getRecursosTtagua(recursosTtaguaId);
			action_delete();
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public void action_delete() throws Exception {
		try {
			businessDelegator2View.deleteRecursosTtagua(entity);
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
			selectedRecursosTtagua = (RecursosTtaguaDTO) (evt.getComponent().getAttributes()
					.get("selectedRecursosTtagua"));

			Long recursosTtaguaId = new Long(selectedRecursosTtagua.getRecursosTtaguaId());
			entity = businessDelegator2View.getRecursosTtagua(recursosTtaguaId);
			businessDelegator2View.deleteRecursosTtagua(entity);
			data.remove(selectedRecursosTtagua);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYDELETED);
			action_clear();
		} catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}

		return "";
	}

	public String action_modifyWitDTO(String clasificacion, String codigo, Long compania, String descFormula,
			String descUnidadMedida, String estado, Date fechaCreacion, Date fechaModificacion, String infoAdicional,
			String infoAdicional2, String nombre, Long recursosTtaguaId, Long usuarioDigitacion, Double valorUnitario)
			throws Exception {
		try {
			entity.setClasificacion(FacesUtils.checkString(clasificacion));
			entity.setCodigo(FacesUtils.checkString(codigo));
			entity.setCompania(FacesUtils.checkLong(compania));
			entity.setDescFormula(FacesUtils.checkString(descFormula));
			entity.setDescUnidadMedida(FacesUtils.checkString(descUnidadMedida));
			entity.setEstado(FacesUtils.checkString(estado));
			entity.setFechaCreacion(FacesUtils.checkDate(fechaCreacion));
			entity.setFechaModificacion(FacesUtils.checkDate(fechaModificacion));
			entity.setInfoAdicional(FacesUtils.checkString(infoAdicional));
			entity.setInfoAdicional2(FacesUtils.checkString(infoAdicional2));
			entity.setNombre(FacesUtils.checkString(nombre));
			entity.setUsuarioDigitacion(FacesUtils.checkLong(usuarioDigitacion));
			entity.setValorUnitario(FacesUtils.checkDouble(valorUnitario));
			businessDelegator2View.updateRecursosTtagua(entity);
			FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
		} catch (Exception e) {
			// renderManager.getOnDemandRenderer("RecursosTtaguaView").requestRender();
			FacesUtils.addErrorMessage(e.getMessage());
			throw e;
		}

		return "";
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

	public SelectOneMenu getTxtClasificacion() {
		return txtClasificacion;
	}

	public void setTxtClasificacion(SelectOneMenu txtClasificacion) {
		this.txtClasificacion = txtClasificacion;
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

	public InputTextarea getTxtDescFormula() {
		return txtDescFormula;
	}

	public void setTxtDescFormula(InputTextarea txtDescFormula) {
		this.txtDescFormula = txtDescFormula;
	}

	public SelectOneMenu getTxtDescUnidadMedida() {
		return txtDescUnidadMedida;
	}

	public void setTxtDescUnidadMedida(SelectOneMenu txtDescUnidadMedida) {
		this.txtDescUnidadMedida = txtDescUnidadMedida;
	}

	public SelectOneRadio getTxtEstado() {
		return txtEstado;
	}

	public void setTxtEstado(SelectOneRadio txtEstado) {
		this.txtEstado = txtEstado;
	}

	public SelectOneMenu getTxtInfoAdicional() {
		return txtInfoAdicional;
	}

	public void setTxtInfoAdicional(SelectOneMenu txtInfoAdicional) {
		this.txtInfoAdicional = txtInfoAdicional;
	}

	public SelectOneMenu getTxtInfoAdicional2() {
		return txtInfoAdicional2;
	}

	public void setTxtInfoAdicional2(SelectOneMenu txtInfoAdicional2) {
		this.txtInfoAdicional2 = txtInfoAdicional2;
	}

	public InputTextarea getTxtNombre() {
		return txtNombre;
	}

	public void setTxtNombre(InputTextarea txtNombre) {
		this.txtNombre = txtNombre;
	}

	public InputText getTxtUsuarioDigitacion() {
		return txtUsuarioDigitacion;
	}

	public void setTxtUsuarioDigitacion(InputText txtUsuarioDigitacion) {
		this.txtUsuarioDigitacion = txtUsuarioDigitacion;
	}

	public InputText getTxtValorUnitario() {
		return txtValorUnitario;
	}

	public void setTxtValorUnitario(InputText txtValorUnitario) {
		this.txtValorUnitario = txtValorUnitario;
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

	public InputText getTxtRecursosTtaguaId() {
		return txtRecursosTtaguaId;
	}

	public void setTxtRecursosTtaguaId(InputText txtRecursosTtaguaId) {
		this.txtRecursosTtaguaId = txtRecursosTtaguaId;
	}

	public List<RecursosTtaguaDTO> getData() {
		try {
			if (data == null) {
				data = businessDelegator2View.getDataRecursosTtagua();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return data;
	}

	public void setData(List<RecursosTtaguaDTO> recursosTtaguaDTO) {
		this.data = recursosTtaguaDTO;
	}

	public RecursosTtaguaDTO getSelectedRecursosTtagua() {
		return selectedRecursosTtagua;
	}

	public void setSelectedRecursosTtagua(RecursosTtaguaDTO recursosTtagua) {
		this.selectedRecursosTtagua = recursosTtagua;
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

	public IBusinessDelegator2View getBusinessDelegator2View() {
		return businessDelegator2View;
	}

	public void setBusinessDelegator2View(IBusinessDelegator2View businessDelegator2View) {
		this.businessDelegator2View = businessDelegator2View;
	}

}
