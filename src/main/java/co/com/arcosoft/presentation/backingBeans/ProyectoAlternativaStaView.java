package co.com.arcosoft.presentation.backingBeans;

 
import co.com.arcosoft.exceptions.ZMessManager;
import co.com.arcosoft.modelo.ProyectoAlternativaSta;
import co.com.arcosoft.modelo.dto.ProyectoAlternativaStaDTO;
import co.com.arcosoft.presentation.businessDelegate.IBusinessDelegatorView;
import co.com.arcosoft.presentation.businessDelegate2.IBusinessDelegator2View;
import co.com.arcosoft.utilities.FacesUtils;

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
 * @author Zathura Code Generator http://zathuracode.org
 * www.zathuracode.org
 *
 */
@ManagedBean
@ViewScoped
public class ProyectoAlternativaStaView implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(ProyectoAlternativaStaView.class);
    private InputText txtUsuarioCreacion;
    private InputText txtUsuarioModificacion;
    private InputText txtAlternativaStaId_AlternativaSta;
    private InputText txtProyectoId_Proyecto;
    private InputText txtProyectoAlternativaStaId;
    private Calendar txtFechaCreacion;
    private Calendar txtFechaModificacion;
    private CommandButton btnSave;
    private CommandButton btnModify;
    private CommandButton btnDelete;
    private CommandButton btnClear;
    private List<ProyectoAlternativaStaDTO> data;
    private ProyectoAlternativaStaDTO selectedProyectoAlternativaSta;
    private ProyectoAlternativaSta entity;
    private boolean showDialog;
    @ManagedProperty(value = "#{BusinessDelegatorView}")
    private IBusinessDelegatorView businessDelegatorView;
    
    @ManagedProperty(value = "#{BusinessDelegator2View}")
    private IBusinessDelegator2View businessDelegator2View;

    public ProyectoAlternativaStaView() {
        super();
    }

    public String action_new() {
        action_clear();
        selectedProyectoAlternativaSta = null;
        setShowDialog(true);

        return "";
    }

    public String action_clear() {
        entity = null;
        selectedProyectoAlternativaSta = null;

        if (txtUsuarioCreacion != null) {
            txtUsuarioCreacion.setValue(null);
            txtUsuarioCreacion.setDisabled(true);
        }

        if (txtUsuarioModificacion != null) {
            txtUsuarioModificacion.setValue(null);
            txtUsuarioModificacion.setDisabled(true);
        }

        if (txtAlternativaStaId_AlternativaSta != null) {
            txtAlternativaStaId_AlternativaSta.setValue(null);
            txtAlternativaStaId_AlternativaSta.setDisabled(true);
        }

        if (txtProyectoId_Proyecto != null) {
            txtProyectoId_Proyecto.setValue(null);
            txtProyectoId_Proyecto.setDisabled(true);
        }

        if (txtFechaCreacion != null) {
            txtFechaCreacion.setValue(null);
            txtFechaCreacion.setDisabled(true);
        }

        if (txtFechaModificacion != null) {
            txtFechaModificacion.setValue(null);
            txtFechaModificacion.setDisabled(true);
        }

        if (txtProyectoAlternativaStaId != null) {
            txtProyectoAlternativaStaId.setValue(null);
            txtProyectoAlternativaStaId.setDisabled(false);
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
        FacesContext.getCurrentInstance()
                    .addMessage("",
            new FacesMessage("Selected Date " + dateFormat.format(inputDate)));
    }

    public void listener_txtFechaModificacion() {
        Date inputDate = (Date) txtFechaModificacion.getValue();
        DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        FacesContext.getCurrentInstance()
                    .addMessage("",
            new FacesMessage("Selected Date " + dateFormat.format(inputDate)));
    }

    public void listener_txtId() {
        try {
            Long proyectoAlternativaStaId = FacesUtils.checkLong(txtProyectoAlternativaStaId);
            entity = (proyectoAlternativaStaId != null)
                ? businessDelegatorView.getProyectoAlternativaSta(proyectoAlternativaStaId)
                : null;
        } catch (Exception e) {
            entity = null;
        }

        if (entity == null) {
            txtUsuarioCreacion.setDisabled(false);
            txtUsuarioModificacion.setDisabled(false);
            txtAlternativaStaId_AlternativaSta.setDisabled(false);
            txtProyectoId_Proyecto.setDisabled(false);
            txtFechaCreacion.setDisabled(false);
            txtFechaModificacion.setDisabled(false);
            txtProyectoAlternativaStaId.setDisabled(false);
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
            txtAlternativaStaId_AlternativaSta.setValue(entity.getAlternativaSta());
            txtAlternativaStaId_AlternativaSta.setDisabled(false);
            txtProyectoId_Proyecto.setValue(entity.getProyecto().getProyectoId());
            txtProyectoId_Proyecto.setDisabled(false);
            txtProyectoAlternativaStaId.setValue(entity.getProyectoAlternativaStaId());
            txtProyectoAlternativaStaId.setDisabled(true);
            btnSave.setDisabled(false);

            if (btnDelete != null) {
                btnDelete.setDisabled(false);
            }
        }
    }

    public String action_edit(ActionEvent evt) {
        selectedProyectoAlternativaSta = (ProyectoAlternativaStaDTO) (evt.getComponent()
                                                                         .getAttributes()
                                                                         .get("selectedProyectoAlternativaSta"));
        txtFechaCreacion.setValue(selectedProyectoAlternativaSta.getFechaCreacion());
        txtFechaCreacion.setDisabled(false);
        txtFechaModificacion.setValue(selectedProyectoAlternativaSta.getFechaModificacion());
        txtFechaModificacion.setDisabled(false);
        txtUsuarioCreacion.setValue(selectedProyectoAlternativaSta.getUsuarioCreacion());
        txtUsuarioCreacion.setDisabled(false);
        txtUsuarioModificacion.setValue(selectedProyectoAlternativaSta.getUsuarioModificacion());
        txtUsuarioModificacion.setDisabled(false);
        txtAlternativaStaId_AlternativaSta.setValue(selectedProyectoAlternativaSta.getAlternativaStaId_AlternativaSta());
        txtAlternativaStaId_AlternativaSta.setDisabled(false);
        txtProyectoId_Proyecto.setValue(selectedProyectoAlternativaSta.getProyectoId_Proyecto());
        txtProyectoId_Proyecto.setDisabled(false);
        txtProyectoAlternativaStaId.setValue(selectedProyectoAlternativaSta.getProyectoAlternativaStaId());
        txtProyectoAlternativaStaId.setDisabled(true);
        btnSave.setDisabled(false);
        setShowDialog(true);

        return "";
    }

    public String action_save() {
        try {
            if ((selectedProyectoAlternativaSta == null) && (entity == null)) {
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
            entity = new ProyectoAlternativaSta();

            Long proyectoAlternativaStaId = FacesUtils.checkLong(txtProyectoAlternativaStaId);

            entity.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
            entity.setFechaModificacion(FacesUtils.checkDate(
                    txtFechaModificacion));
            entity.setProyectoAlternativaStaId(proyectoAlternativaStaId);
            entity.setUsuarioCreacion(FacesUtils.checkLong(txtUsuarioCreacion));
            entity.setUsuarioModificacion(FacesUtils.checkLong(
                    txtUsuarioModificacion));
            
            entity.setAlternativaSta(FacesUtils.checkLong(
            		txtAlternativaStaId_AlternativaSta));
            
            
            entity.setProyecto((FacesUtils.checkLong(txtProyectoId_Proyecto) != null)
                ? businessDelegatorView.getProyecto(FacesUtils.checkLong(
                        txtProyectoId_Proyecto)) : null);
            businessDelegatorView.saveProyectoAlternativaSta(entity);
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
                Long proyectoAlternativaStaId = new Long(selectedProyectoAlternativaSta.getProyectoAlternativaStaId());
                entity = businessDelegatorView.getProyectoAlternativaSta(proyectoAlternativaStaId);
            }

            entity.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
            entity.setFechaModificacion(FacesUtils.checkDate(
                    txtFechaModificacion));
            entity.setUsuarioCreacion(FacesUtils.checkLong(txtUsuarioCreacion));
            entity.setUsuarioModificacion(FacesUtils.checkLong(
                    txtUsuarioModificacion));

            entity.setAlternativaSta(FacesUtils.checkLong(
            		txtAlternativaStaId_AlternativaSta));
            
            entity.setProyecto((FacesUtils.checkLong(txtProyectoId_Proyecto) != null)
                ? businessDelegatorView.getProyecto(FacesUtils.checkLong(
                        txtProyectoId_Proyecto)) : null);
            businessDelegatorView.updateProyectoAlternativaSta(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            data = null;
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_datatable(ActionEvent evt) {
        try {
            selectedProyectoAlternativaSta = (ProyectoAlternativaStaDTO) (evt.getComponent()
                                                                             .getAttributes()
                                                                             .get("selectedProyectoAlternativaSta"));

            Long proyectoAlternativaStaId = new Long(selectedProyectoAlternativaSta.getProyectoAlternativaStaId());
            entity = businessDelegatorView.getProyectoAlternativaSta(proyectoAlternativaStaId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_master() {
        try {
            Long proyectoAlternativaStaId = FacesUtils.checkLong(txtProyectoAlternativaStaId);
            entity = businessDelegatorView.getProyectoAlternativaSta(proyectoAlternativaStaId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public void action_delete() throws Exception {
        try {
            businessDelegatorView.deleteProyectoAlternativaSta(entity);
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

    public String action_modifyWitDTO(Date fechaCreacion,
        Date fechaModificacion, Long proyectoAlternativaStaId,
        Long usuarioCreacion, Long usuarioModificacion,
        Long alternativaStaId_AlternativaSta, Long proyectoId_Proyecto)
        throws Exception {
        try {
            entity.setFechaCreacion(FacesUtils.checkDate(fechaCreacion));
            entity.setFechaModificacion(FacesUtils.checkDate(fechaModificacion));
            entity.setUsuarioCreacion(FacesUtils.checkLong(usuarioCreacion));
            entity.setUsuarioModificacion(FacesUtils.checkLong(
                    usuarioModificacion));
            businessDelegatorView.updateProyectoAlternativaSta(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            //renderManager.getOnDemandRenderer("ProyectoAlternativaStaView").requestRender();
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

    public InputText getTxtAlternativaStaId_AlternativaSta() {
        return txtAlternativaStaId_AlternativaSta;
    }

    public void setTxtAlternativaStaId_AlternativaSta(
        InputText txtAlternativaStaId_AlternativaSta) {
        this.txtAlternativaStaId_AlternativaSta = txtAlternativaStaId_AlternativaSta;
    }

    public InputText getTxtProyectoId_Proyecto() {
        return txtProyectoId_Proyecto;
    }

    public void setTxtProyectoId_Proyecto(InputText txtProyectoId_Proyecto) {
        this.txtProyectoId_Proyecto = txtProyectoId_Proyecto;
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

    public InputText getTxtProyectoAlternativaStaId() {
        return txtProyectoAlternativaStaId;
    }

    public void setTxtProyectoAlternativaStaId(
        InputText txtProyectoAlternativaStaId) {
        this.txtProyectoAlternativaStaId = txtProyectoAlternativaStaId;
    }

    public List<ProyectoAlternativaStaDTO> getData() {
        try {
            if (data == null) {
                data = businessDelegatorView.getDataProyectoAlternativaSta();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return data;
    }

    public void setData(
        List<ProyectoAlternativaStaDTO> proyectoAlternativaStaDTO) {
        this.data = proyectoAlternativaStaDTO;
    }

    public ProyectoAlternativaStaDTO getSelectedProyectoAlternativaSta() {
        return selectedProyectoAlternativaSta;
    }

    public void setSelectedProyectoAlternativaSta(
        ProyectoAlternativaStaDTO proyectoAlternativaSta) {
        this.selectedProyectoAlternativaSta = proyectoAlternativaSta;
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

	public IBusinessDelegator2View getBusinessDelegator2View() {
		return businessDelegator2View;
	}

	public void setBusinessDelegator2View(IBusinessDelegator2View businessDelegator2View) {
		this.businessDelegator2View = businessDelegator2View;
	}

	public boolean isShowDialog() {
        return showDialog;
    }

    public void setShowDialog(boolean showDialog) {
        this.showDialog = showDialog;
    }
}
