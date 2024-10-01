package co.com.arcosoft.presentation.backingBeans;

import co.com.arcosoft.exceptions.*;
import co.com.arcosoft.modelo.*;
import co.com.arcosoft.modelo.dto.TecnologiaTratamientoAguaDetalleDTO;
import co.com.arcosoft.presentation.businessDelegate.*;
import co.com.arcosoft.presentation.businessDelegate2.IBusinessDelegator2View;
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
 * @author Zathura Code Generator http://code.google.com/p/zathura
 * www.zathuracode.org
 *
 */
@ManagedBean
@ViewScoped
public class TecnologiaTratamientoAguaDetalleView implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(TecnologiaTratamientoAguaDetalleView.class);
    private InputText txtCantidad;
    private InputText txtDescUnidadMedida;
    private InputText txtObservacion;
    private InputText txtValorTotal;
    private InputText txtValorUnitario;
    private InputText txtRecursosTtaguaId_RecursosTtagua;
    private InputText txtTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua;
    private InputText txtTecnologiaTratamientoAguaDetalleId;
    private InputText txtTecnologiaTratamientoAguaUASBCircu;
    private InputText txtTecnologiaTratamientoAguaFacultativa;
    private InputText txtTecnologiaTratamientoAguaSedimentador;
    private InputText txtTecnologiaTratamientoAguaAnaerobios;
    private CommandButton btnSave;
    private CommandButton btnModify;
    private CommandButton btnDelete;
    private CommandButton btnClear;
    private List<TecnologiaTratamientoAguaDetalleDTO> data;
    private TecnologiaTratamientoAguaDetalleDTO selectedTecnologiaTratamientoAguaDetalle;
    private TecnologiaTratamientoAguaDetalle entity;
    private boolean showDialog;
    @ManagedProperty(value = "#{BusinessDelegatorView}")
    private IBusinessDelegatorView businessDelegatorView;
    @ManagedProperty(value = "#{BusinessDelegator2View}")
    private IBusinessDelegator2View businessDelegator2View;

    public TecnologiaTratamientoAguaDetalleView() {
        super();
    }

    public void rowEventListener(RowEditEvent e) {
        try {
            TecnologiaTratamientoAguaDetalleDTO tecnologiaTratamientoAguaDetalleDTO =
                (TecnologiaTratamientoAguaDetalleDTO) e.getObject();

            if (txtCantidad == null) {
                txtCantidad = new InputText();
            }

            txtCantidad.setValue(tecnologiaTratamientoAguaDetalleDTO.getCantidad());

            if (txtDescUnidadMedida == null) {
                txtDescUnidadMedida = new InputText();
            }

            txtDescUnidadMedida.setValue(tecnologiaTratamientoAguaDetalleDTO.getDescUnidadMedida());

            if (txtObservacion == null) {
                txtObservacion = new InputText();
            }

            txtObservacion.setValue(tecnologiaTratamientoAguaDetalleDTO.getObservacion());

            if (txtValorTotal == null) {
                txtValorTotal = new InputText();
            }

            txtValorTotal.setValue(tecnologiaTratamientoAguaDetalleDTO.getValorTotal());

            if (txtValorUnitario == null) {
                txtValorUnitario = new InputText();
            }

            txtValorUnitario.setValue(tecnologiaTratamientoAguaDetalleDTO.getValorUnitario());

            if (txtRecursosTtaguaId_RecursosTtagua == null) {
                txtRecursosTtaguaId_RecursosTtagua = new InputText();
            }

            txtRecursosTtaguaId_RecursosTtagua.setValue(tecnologiaTratamientoAguaDetalleDTO.getRecursosTtaguaId_RecursosTtagua());

            if (txtTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua == null) {
                txtTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua = new InputText();
            }

            txtTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua.setValue(tecnologiaTratamientoAguaDetalleDTO.getTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua());

            if (txtTecnologiaTratamientoAguaDetalleId == null) {
                txtTecnologiaTratamientoAguaDetalleId = new InputText();
            }

            txtTecnologiaTratamientoAguaDetalleId.setValue(tecnologiaTratamientoAguaDetalleDTO.getTecnologiaTratamientoAguaDetalleId());

            Long tecnologiaTratamientoAguaDetalleId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaDetalleId);
            entity = businessDelegator2View.getTecnologiaTratamientoAguaDetalle(tecnologiaTratamientoAguaDetalleId);

            action_modify();
        } catch (Exception ex) {
        }
    }

    public String action_new() {
        action_clear();
        selectedTecnologiaTratamientoAguaDetalle = null;
        setShowDialog(true);

        return "";
    }

    public String action_clear() {
        entity = null;
        selectedTecnologiaTratamientoAguaDetalle = null;

        if (txtCantidad != null) {
            txtCantidad.setValue(null);
            txtCantidad.setDisabled(true);
        }

        if (txtDescUnidadMedida != null) {
            txtDescUnidadMedida.setValue(null);
            txtDescUnidadMedida.setDisabled(true);
        }

        if (txtObservacion != null) {
            txtObservacion.setValue(null);
            txtObservacion.setDisabled(true);
        }

        if (txtValorTotal != null) {
            txtValorTotal.setValue(null);
            txtValorTotal.setDisabled(true);
        }

        if (txtValorUnitario != null) {
            txtValorUnitario.setValue(null);
            txtValorUnitario.setDisabled(true);
        }

        if (txtRecursosTtaguaId_RecursosTtagua != null) {
            txtRecursosTtaguaId_RecursosTtagua.setValue(null);
            txtRecursosTtaguaId_RecursosTtagua.setDisabled(true);
        }

        if (txtTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua != null) {
            txtTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua.setValue(null);
            txtTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua.setDisabled(true);
        }

        if (txtTecnologiaTratamientoAguaDetalleId != null) {
            txtTecnologiaTratamientoAguaDetalleId.setValue(null);
            txtTecnologiaTratamientoAguaDetalleId.setDisabled(false);
        }

        if (btnSave != null) {
            btnSave.setDisabled(true);
        }

        if (btnDelete != null) {
            btnDelete.setDisabled(true);
        }

        return "";
    }

    public void listener_txtId() {
        try {
            Long tecnologiaTratamientoAguaDetalleId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaDetalleId);
            entity = (tecnologiaTratamientoAguaDetalleId != null)
                ? businessDelegator2View.getTecnologiaTratamientoAguaDetalle(tecnologiaTratamientoAguaDetalleId)
                : null;
        } catch (Exception e) {
            entity = null;
        }

        if (entity == null) {
            txtCantidad.setDisabled(false);
            txtDescUnidadMedida.setDisabled(false);
            txtObservacion.setDisabled(false);
            txtValorTotal.setDisabled(false);
            txtValorUnitario.setDisabled(false);
            txtRecursosTtaguaId_RecursosTtagua.setDisabled(false);
            txtTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua.setDisabled(false);
            txtTecnologiaTratamientoAguaDetalleId.setDisabled(false);
            btnSave.setDisabled(false);
        } else {
            txtCantidad.setValue(entity.getCantidad());
            txtCantidad.setDisabled(false);
            txtDescUnidadMedida.setValue(entity.getDescUnidadMedida());
            txtDescUnidadMedida.setDisabled(false);
            txtObservacion.setValue(entity.getObservacion());
            txtObservacion.setDisabled(false);
            txtValorTotal.setValue(entity.getValorTotal());
            txtValorTotal.setDisabled(false);
            txtValorUnitario.setValue(entity.getValorUnitario());
            txtValorUnitario.setDisabled(false);
            txtRecursosTtaguaId_RecursosTtagua.setValue(entity.getRecursosTtagua()
                                                              .getRecursosTtaguaId());
            txtRecursosTtaguaId_RecursosTtagua.setDisabled(false);
            txtTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua.setValue(entity.getTecnologiaTratamientoAgua()
                                                                                    .getTecnologiaTratamientoAguaId());
            txtTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua.setDisabled(false);
            txtTecnologiaTratamientoAguaDetalleId.setValue(entity.getTecnologiaTratamientoAguaDetalleId());
            txtTecnologiaTratamientoAguaDetalleId.setDisabled(true);
            btnSave.setDisabled(false);

            if (btnDelete != null) {
                btnDelete.setDisabled(false);
            }
        }
    }

    public String action_edit(ActionEvent evt) {
        selectedTecnologiaTratamientoAguaDetalle = (TecnologiaTratamientoAguaDetalleDTO) (evt.getComponent()
                                                                                             .getAttributes()
                                                                                             .get("selectedTecnologiaTratamientoAguaDetalle"));
        txtCantidad.setValue(selectedTecnologiaTratamientoAguaDetalle.getCantidad());
        txtCantidad.setDisabled(false);
        txtDescUnidadMedida.setValue(selectedTecnologiaTratamientoAguaDetalle.getDescUnidadMedida());
        txtDescUnidadMedida.setDisabled(false);
        txtObservacion.setValue(selectedTecnologiaTratamientoAguaDetalle.getObservacion());
        txtObservacion.setDisabled(false);
        txtValorTotal.setValue(selectedTecnologiaTratamientoAguaDetalle.getValorTotal());
        txtValorTotal.setDisabled(false);
        txtValorUnitario.setValue(selectedTecnologiaTratamientoAguaDetalle.getValorUnitario());
        txtValorUnitario.setDisabled(false);
        txtRecursosTtaguaId_RecursosTtagua.setValue(selectedTecnologiaTratamientoAguaDetalle.getRecursosTtaguaId_RecursosTtagua());
        txtRecursosTtaguaId_RecursosTtagua.setDisabled(false);
        txtTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua.setValue(selectedTecnologiaTratamientoAguaDetalle.getTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua());
        txtTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua.setDisabled(false);
        txtTecnologiaTratamientoAguaDetalleId.setValue(selectedTecnologiaTratamientoAguaDetalle.getTecnologiaTratamientoAguaDetalleId());
        txtTecnologiaTratamientoAguaDetalleId.setDisabled(true);
        btnSave.setDisabled(false);
        setShowDialog(true);

        return "";
    }

    public String action_save() {
        try {
            if ((selectedTecnologiaTratamientoAguaDetalle == null) &&
                    (entity == null)) {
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
            entity = new TecnologiaTratamientoAguaDetalle();

            Long tecnologiaTratamientoAguaDetalleId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaDetalleId);

            entity.setCantidad(FacesUtils.checkDouble(txtCantidad));
            entity.setDescUnidadMedida(FacesUtils.checkString(
                    txtDescUnidadMedida));
            entity.setObservacion(FacesUtils.checkString(txtObservacion));
            entity.setTecnologiaTratamientoAguaDetalleId(tecnologiaTratamientoAguaDetalleId);
            entity.setValorTotal(FacesUtils.checkDouble(txtValorTotal));
            entity.setValorUnitario(FacesUtils.checkDouble(txtValorUnitario));
            entity.setRecursosTtagua((FacesUtils.checkLong(
                    txtRecursosTtaguaId_RecursosTtagua) != null)
                ? businessDelegator2View.getRecursosTtagua(FacesUtils.checkLong(
                        txtRecursosTtaguaId_RecursosTtagua)) : null);
            entity.setTecnologiaTratamientoAgua((FacesUtils.checkLong(
                    txtTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua) != null)
                ? businessDelegator2View.getTecnologiaTratamientoAgua(
                    FacesUtils.checkLong(
                        txtTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua))
                : null);
            businessDelegator2View.saveTecnologiaTratamientoAguaDetalle(entity);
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
                Long tecnologiaTratamientoAguaDetalleId = new Long(selectedTecnologiaTratamientoAguaDetalle.getTecnologiaTratamientoAguaDetalleId());
                entity = businessDelegator2View.getTecnologiaTratamientoAguaDetalle(tecnologiaTratamientoAguaDetalleId);
            }

            entity.setCantidad(FacesUtils.checkDouble(txtCantidad));
            entity.setDescUnidadMedida(FacesUtils.checkString(
                    txtDescUnidadMedida));
            entity.setObservacion(FacesUtils.checkString(txtObservacion));
            entity.setValorTotal(FacesUtils.checkDouble(txtValorTotal));
            entity.setValorUnitario(FacesUtils.checkDouble(txtValorUnitario));
            entity.setRecursosTtagua((FacesUtils.checkLong(
                    txtRecursosTtaguaId_RecursosTtagua) != null)
                ? businessDelegator2View.getRecursosTtagua(FacesUtils.checkLong(
                        txtRecursosTtaguaId_RecursosTtagua)) : null);
            entity.setTecnologiaTratamientoAgua((FacesUtils.checkLong(
                    txtTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua) != null)
                ? businessDelegator2View.getTecnologiaTratamientoAgua(
                    FacesUtils.checkLong(
                        txtTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua))
                : null);
            businessDelegator2View.updateTecnologiaTratamientoAguaDetalle(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            data = null;
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_datatable(ActionEvent evt) {
        try {
            selectedTecnologiaTratamientoAguaDetalle = (TecnologiaTratamientoAguaDetalleDTO) (evt.getComponent()
                                                                                                 .getAttributes()
                                                                                                 .get("selectedTecnologiaTratamientoAguaDetalle"));

            Long tecnologiaTratamientoAguaDetalleId = new Long(selectedTecnologiaTratamientoAguaDetalle.getTecnologiaTratamientoAguaDetalleId());
            entity = businessDelegator2View.getTecnologiaTratamientoAguaDetalle(tecnologiaTratamientoAguaDetalleId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_master() {
        try {
            Long tecnologiaTratamientoAguaDetalleId = FacesUtils.checkLong(txtTecnologiaTratamientoAguaDetalleId);
            entity = businessDelegator2View.getTecnologiaTratamientoAguaDetalle(tecnologiaTratamientoAguaDetalleId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public void action_delete() throws Exception {
        try {
        	businessDelegator2View.deleteTecnologiaTratamientoAguaDetalle(entity);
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
            selectedTecnologiaTratamientoAguaDetalle = (TecnologiaTratamientoAguaDetalleDTO) (evt.getComponent()
                                                                                                 .getAttributes()
                                                                                                 .get("selectedTecnologiaTratamientoAguaDetalle"));

            Long tecnologiaTratamientoAguaDetalleId = new Long(selectedTecnologiaTratamientoAguaDetalle.getTecnologiaTratamientoAguaDetalleId());
            entity = businessDelegator2View.getTecnologiaTratamientoAguaDetalle(tecnologiaTratamientoAguaDetalleId);
            businessDelegator2View.deleteTecnologiaTratamientoAguaDetalle(entity);
            data.remove(selectedTecnologiaTratamientoAguaDetalle);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYDELETED);
            action_clear();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_modifyWitDTO(Double cantidad, String descUnidadMedida,
        String observacion, Long tecnologiaTratamientoAguaDetalleId,
        Double valorTotal, Double valorUnitario,
        Long recursosTtaguaId_RecursosTtagua,
        Long tecnologiaTratamientoAguaId_TecnologiaTratamientoAgua)
        throws Exception {
        try {
            entity.setCantidad(FacesUtils.checkDouble(cantidad));
            entity.setDescUnidadMedida(FacesUtils.checkString(descUnidadMedida));
            entity.setObservacion(FacesUtils.checkString(observacion));
            entity.setValorTotal(FacesUtils.checkDouble(valorTotal));
            entity.setValorUnitario(FacesUtils.checkDouble(valorUnitario));
            businessDelegator2View.updateTecnologiaTratamientoAguaDetalle(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            //renderManager.getOnDemandRenderer("TecnologiaTratamientoAguaDetalleView").requestRender();
            FacesUtils.addErrorMessage(e.getMessage());
            throw e;
        }

        return "";
    }

    public InputText getTxtCantidad() {
        return txtCantidad;
    }

    public void setTxtCantidad(InputText txtCantidad) {
        this.txtCantidad = txtCantidad;
    }

    public InputText getTxtDescUnidadMedida() {
        return txtDescUnidadMedida;
    }

    public void setTxtDescUnidadMedida(InputText txtDescUnidadMedida) {
        this.txtDescUnidadMedida = txtDescUnidadMedida;
    }

    public InputText getTxtObservacion() {
        return txtObservacion;
    }

    public void setTxtObservacion(InputText txtObservacion) {
        this.txtObservacion = txtObservacion;
    }

    public InputText getTxtValorTotal() {
        return txtValorTotal;
    }

    public void setTxtValorTotal(InputText txtValorTotal) {
        this.txtValorTotal = txtValorTotal;
    }

    public InputText getTxtValorUnitario() {
        return txtValorUnitario;
    }

    public void setTxtValorUnitario(InputText txtValorUnitario) {
        this.txtValorUnitario = txtValorUnitario;
    }

    public InputText getTxtRecursosTtaguaId_RecursosTtagua() {
        return txtRecursosTtaguaId_RecursosTtagua;
    }

    public void setTxtRecursosTtaguaId_RecursosTtagua(
        InputText txtRecursosTtaguaId_RecursosTtagua) {
        this.txtRecursosTtaguaId_RecursosTtagua = txtRecursosTtaguaId_RecursosTtagua;
    }

    public InputText getTxtTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua() {
        return txtTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua;
    }

    public void setTxtTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua(
        InputText txtTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua) {
        this.txtTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua = txtTecnologiaTratamientoAguaId_TecnologiaTratamientoAgua;
    }

    public InputText getTxtTecnologiaTratamientoAguaDetalleId() {
        return txtTecnologiaTratamientoAguaDetalleId;
    }

    public void setTxtTecnologiaTratamientoAguaDetalleId(
        InputText txtTecnologiaTratamientoAguaDetalleId) {
        this.txtTecnologiaTratamientoAguaDetalleId = txtTecnologiaTratamientoAguaDetalleId;
    }

    public List<TecnologiaTratamientoAguaDetalleDTO> getData() {
        try {
            if (data == null) {
                data = businessDelegator2View.getDataTecnologiaTratamientoAguaDetalle();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return data;
    }

    public void setData(
        List<TecnologiaTratamientoAguaDetalleDTO> tecnologiaTratamientoAguaDetalleDTO) {
        this.data = tecnologiaTratamientoAguaDetalleDTO;
    }

    public TecnologiaTratamientoAguaDetalleDTO getSelectedTecnologiaTratamientoAguaDetalle() {
        return selectedTecnologiaTratamientoAguaDetalle;
    }

    public void setSelectedTecnologiaTratamientoAguaDetalle(
        TecnologiaTratamientoAguaDetalleDTO tecnologiaTratamientoAguaDetalle) {
        this.selectedTecnologiaTratamientoAguaDetalle = tecnologiaTratamientoAguaDetalle;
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

    public void setBusinessDelegatorView(
        IBusinessDelegatorView businessDelegatorView) {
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

	public InputText getTxtTecnologiaTratamientoAguaUASBCircu() {
		return txtTecnologiaTratamientoAguaUASBCircu;
	}

	public void setTxtTecnologiaTratamientoAguaUASBCircu(InputText txtTecnologiaTratamientoAguaUASBCircu) {
		this.txtTecnologiaTratamientoAguaUASBCircu = txtTecnologiaTratamientoAguaUASBCircu;
	}

	public InputText getTxtTecnologiaTratamientoAguaFacultativa() {
		return txtTecnologiaTratamientoAguaFacultativa;
	}

	public void setTxtTecnologiaTratamientoAguaFacultativa(InputText txtTecnologiaTratamientoAguaFacultativa) {
		this.txtTecnologiaTratamientoAguaFacultativa = txtTecnologiaTratamientoAguaFacultativa;
	}

	public InputText getTxtTecnologiaTratamientoAguaSedimentador() {
		return txtTecnologiaTratamientoAguaSedimentador;
	}

	public void setTxtTecnologiaTratamientoAguaSedimentador(InputText txtTecnologiaTratamientoAguaSedimentador) {
		this.txtTecnologiaTratamientoAguaSedimentador = txtTecnologiaTratamientoAguaSedimentador;
	}

	public InputText getTxtTecnologiaTratamientoAguaAnaerobios() {
		return txtTecnologiaTratamientoAguaAnaerobios;
	}

	public void setTxtTecnologiaTratamientoAguaAnaerobios(InputText txtTecnologiaTratamientoAguaAnaerobios) {
		this.txtTecnologiaTratamientoAguaAnaerobios = txtTecnologiaTratamientoAguaAnaerobios;
	}
}
