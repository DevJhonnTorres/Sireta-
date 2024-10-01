package co.com.arcosoft.presentation.backingBeans;
import co.com.arcosoft.modelo.DatAnalisisJerarquicoSubcriterio;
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
public class SubAlternativaBeneficiosView implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(SubAlternativaBeneficiosView.class);
    private InputText txtUsuarioCreacion;
    private InputText txtUsuarioModificacion;
    private InputText txtValorTotaBeneficios;
    private InputText txtListaBeneficiosId_ListaBeneficios;
    private InputText txtSubAlternativaStaId_SubAlternativaSta;
    private InputText txtSubAlternativaBeneficiosId;
    private Calendar txtFechaCreacion;
    private Calendar txtFechaModificacion;
    private CommandButton btnSave;
    private CommandButton btnModify;
    private CommandButton btnDelete;
    private CommandButton btnClear;
    private List<SubAlternativaBeneficiosDTO> data;
    private SubAlternativaBeneficiosDTO selectedSubAlternativaBeneficios;
    private SubAlternativaBeneficios entity;
    private boolean showDialog;
    @ManagedProperty(value = "#{BusinessDelegatorView}")
    private IBusinessDelegatorView businessDelegatorView;


    public SubAlternativaBeneficiosView() {
        super();
    }

    public String action_new() {
        action_clear();
        selectedSubAlternativaBeneficios = null;
        setShowDialog(true);

        return "";
    }

    public String action_clear() {
        entity = null;
        selectedSubAlternativaBeneficios = null;

        if (txtUsuarioCreacion != null) {
            txtUsuarioCreacion.setValue(null);
            txtUsuarioCreacion.setDisabled(true);
        }

        if (txtUsuarioModificacion != null) {
            txtUsuarioModificacion.setValue(null);
            txtUsuarioModificacion.setDisabled(true);
        }

        if (txtValorTotaBeneficios != null) {
            txtValorTotaBeneficios.setValue(null);
            txtValorTotaBeneficios.setDisabled(true);
        }

        if (txtListaBeneficiosId_ListaBeneficios != null) {
            txtListaBeneficiosId_ListaBeneficios.setValue(null);
            txtListaBeneficiosId_ListaBeneficios.setDisabled(true);
        }

        if (txtSubAlternativaStaId_SubAlternativaSta != null) {
            txtSubAlternativaStaId_SubAlternativaSta.setValue(null);
            txtSubAlternativaStaId_SubAlternativaSta.setDisabled(true);
        }

        if (txtFechaCreacion != null) {
            txtFechaCreacion.setValue(null);
            txtFechaCreacion.setDisabled(true);
        }

        if (txtFechaModificacion != null) {
            txtFechaModificacion.setValue(null);
            txtFechaModificacion.setDisabled(true);
        }

        if (txtSubAlternativaBeneficiosId != null) {
            txtSubAlternativaBeneficiosId.setValue(null);
            txtSubAlternativaBeneficiosId.setDisabled(false);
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
            Long subAlternativaBeneficiosId = FacesUtils.checkLong(txtSubAlternativaBeneficiosId);
            entity = (subAlternativaBeneficiosId != null)
                ? businessDelegatorView.getSubAlternativaBeneficios(subAlternativaBeneficiosId)
                : null;
        } catch (Exception e) {
            entity = null;
        }

        if (entity == null) {
            txtUsuarioCreacion.setDisabled(false);
            txtUsuarioModificacion.setDisabled(false);
            txtValorTotaBeneficios.setDisabled(false);
            txtListaBeneficiosId_ListaBeneficios.setDisabled(false);
            txtSubAlternativaStaId_SubAlternativaSta.setDisabled(false);
            txtFechaCreacion.setDisabled(false);
            txtFechaModificacion.setDisabled(false);
            txtSubAlternativaBeneficiosId.setDisabled(false);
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
            txtValorTotaBeneficios.setValue(entity.getValorTotaBeneficios());
            txtValorTotaBeneficios.setDisabled(false);
            txtListaBeneficiosId_ListaBeneficios.setValue(entity.getListaBeneficios()
                                                                .getListaBeneficiosId());
            txtListaBeneficiosId_ListaBeneficios.setDisabled(false);
            txtSubAlternativaStaId_SubAlternativaSta.setValue(entity.getSubAlternativaSta()
                                                                    .getSubAlternativaStaId());
            txtSubAlternativaStaId_SubAlternativaSta.setDisabled(false);
            txtSubAlternativaBeneficiosId.setValue(entity.getSubAlternativaBeneficiosId());
            txtSubAlternativaBeneficiosId.setDisabled(true);
            btnSave.setDisabled(false);

            if (btnDelete != null) {
                btnDelete.setDisabled(false);
            }
        }
    }

    public String action_edit(ActionEvent evt) {
        selectedSubAlternativaBeneficios = (SubAlternativaBeneficiosDTO) (evt.getComponent()
                                                                             .getAttributes()
                                                                             .get("selectedSubAlternativaBeneficios"));
        txtFechaCreacion.setValue(selectedSubAlternativaBeneficios.getFechaCreacion());
        txtFechaCreacion.setDisabled(false);
        txtFechaModificacion.setValue(selectedSubAlternativaBeneficios.getFechaModificacion());
        txtFechaModificacion.setDisabled(false);
        txtUsuarioCreacion.setValue(selectedSubAlternativaBeneficios.getUsuarioCreacion());
        txtUsuarioCreacion.setDisabled(false);
        txtUsuarioModificacion.setValue(selectedSubAlternativaBeneficios.getUsuarioModificacion());
        txtUsuarioModificacion.setDisabled(false);
        txtValorTotaBeneficios.setValue(selectedSubAlternativaBeneficios.getValorTotaBeneficios());
        txtValorTotaBeneficios.setDisabled(false);
        txtListaBeneficiosId_ListaBeneficios.setValue(selectedSubAlternativaBeneficios.getListaBeneficiosId_ListaBeneficios());
        txtListaBeneficiosId_ListaBeneficios.setDisabled(false);
        txtSubAlternativaStaId_SubAlternativaSta.setValue(selectedSubAlternativaBeneficios.getSubAlternativaStaId_SubAlternativaSta());
        txtSubAlternativaStaId_SubAlternativaSta.setDisabled(false);
        txtSubAlternativaBeneficiosId.setValue(selectedSubAlternativaBeneficios.getSubAlternativaBeneficiosId());
        txtSubAlternativaBeneficiosId.setDisabled(true);
        btnSave.setDisabled(false);
        setShowDialog(true);

        return "";
    }

    public String action_save() {
        try {
            if ((selectedSubAlternativaBeneficios == null) && (entity == null)) {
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
            entity = new SubAlternativaBeneficios();

            Long subAlternativaBeneficiosId = FacesUtils.checkLong(txtSubAlternativaBeneficiosId);

            entity.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
            entity.setFechaModificacion(FacesUtils.checkDate(
                    txtFechaModificacion));
            entity.setSubAlternativaBeneficiosId(subAlternativaBeneficiosId);
            entity.setUsuarioCreacion(FacesUtils.checkLong(txtUsuarioCreacion));
            entity.setUsuarioModificacion(FacesUtils.checkLong(
                    txtUsuarioModificacion));
            entity.setValorTotaBeneficios(FacesUtils.checkDouble(
                    txtValorTotaBeneficios));
            entity.setListaBeneficios((FacesUtils.checkLong(
                    txtListaBeneficiosId_ListaBeneficios) != null)
                ? businessDelegatorView.getListaBeneficios(FacesUtils.checkLong(
                        txtListaBeneficiosId_ListaBeneficios)) : null);
            entity.setSubAlternativaSta((FacesUtils.checkLong(
                    txtSubAlternativaStaId_SubAlternativaSta) != null)
                ? businessDelegatorView.getSubAlternativaSta(
                    FacesUtils.checkLong(
                        txtSubAlternativaStaId_SubAlternativaSta)) : null);
            businessDelegatorView.saveSubAlternativaBeneficios(entity);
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
                Long subAlternativaBeneficiosId = new Long(selectedSubAlternativaBeneficios.getSubAlternativaBeneficiosId());
                entity = businessDelegatorView.getSubAlternativaBeneficios(subAlternativaBeneficiosId);
            }

            entity.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
            entity.setFechaModificacion(FacesUtils.checkDate(
                    txtFechaModificacion));
            entity.setUsuarioCreacion(FacesUtils.checkLong(txtUsuarioCreacion));
            entity.setUsuarioModificacion(FacesUtils.checkLong(
                    txtUsuarioModificacion));
            entity.setValorTotaBeneficios(FacesUtils.checkDouble(
                    txtValorTotaBeneficios));
            entity.setListaBeneficios((FacesUtils.checkLong(
                    txtListaBeneficiosId_ListaBeneficios) != null)
                ? businessDelegatorView.getListaBeneficios(FacesUtils.checkLong(
                        txtListaBeneficiosId_ListaBeneficios)) : null);
            entity.setSubAlternativaSta((FacesUtils.checkLong(
                    txtSubAlternativaStaId_SubAlternativaSta) != null)
                ? businessDelegatorView.getSubAlternativaSta(
                    FacesUtils.checkLong(
                        txtSubAlternativaStaId_SubAlternativaSta)) : null);
            businessDelegatorView.updateSubAlternativaBeneficios(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            data = null;
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_datatable(ActionEvent evt) {
        try {
            selectedSubAlternativaBeneficios = (SubAlternativaBeneficiosDTO) (evt.getComponent()
                                                                                 .getAttributes()
                                                                                 .get("selectedSubAlternativaBeneficios"));

            Long subAlternativaBeneficiosId = new Long(selectedSubAlternativaBeneficios.getSubAlternativaBeneficiosId());
            entity = businessDelegatorView.getSubAlternativaBeneficios(subAlternativaBeneficiosId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_master() {
        try {
            Long subAlternativaBeneficiosId = FacesUtils.checkLong(txtSubAlternativaBeneficiosId);
            entity = businessDelegatorView.getSubAlternativaBeneficios(subAlternativaBeneficiosId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public void action_delete() throws Exception {
        try {
            businessDelegatorView.deleteSubAlternativaBeneficios(entity);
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
        Date fechaModificacion, Long subAlternativaBeneficiosId,
        Long usuarioCreacion, Long usuarioModificacion,
        Double valorTotaBeneficios, Long listaBeneficiosId_ListaBeneficios,
        Long subAlternativaStaId_SubAlternativaSta) throws Exception {
        try {
            entity.setFechaCreacion(FacesUtils.checkDate(fechaCreacion));
            entity.setFechaModificacion(FacesUtils.checkDate(fechaModificacion));
            entity.setUsuarioCreacion(FacesUtils.checkLong(usuarioCreacion));
            entity.setUsuarioModificacion(FacesUtils.checkLong(
                    usuarioModificacion));
            entity.setValorTotaBeneficios(FacesUtils.checkDouble(
                    valorTotaBeneficios));
            businessDelegatorView.updateSubAlternativaBeneficios(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            //renderManager.getOnDemandRenderer("SubAlternativaBeneficiosView").requestRender();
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

    public InputText getTxtValorTotaBeneficios() {
        return txtValorTotaBeneficios;
    }

    public void setTxtValorTotaBeneficios(InputText txtValorTotaBeneficios) {
        this.txtValorTotaBeneficios = txtValorTotaBeneficios;
    }

    public InputText getTxtListaBeneficiosId_ListaBeneficios() {
        return txtListaBeneficiosId_ListaBeneficios;
    }

    public void setTxtListaBeneficiosId_ListaBeneficios(
        InputText txtListaBeneficiosId_ListaBeneficios) {
        this.txtListaBeneficiosId_ListaBeneficios = txtListaBeneficiosId_ListaBeneficios;
    }

    public InputText getTxtSubAlternativaStaId_SubAlternativaSta() {
        return txtSubAlternativaStaId_SubAlternativaSta;
    }

    public void setTxtSubAlternativaStaId_SubAlternativaSta(
        InputText txtSubAlternativaStaId_SubAlternativaSta) {
        this.txtSubAlternativaStaId_SubAlternativaSta = txtSubAlternativaStaId_SubAlternativaSta;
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

    public InputText getTxtSubAlternativaBeneficiosId() {
        return txtSubAlternativaBeneficiosId;
    }

    public void setTxtSubAlternativaBeneficiosId(
        InputText txtSubAlternativaBeneficiosId) {
        this.txtSubAlternativaBeneficiosId = txtSubAlternativaBeneficiosId;
    }

    public List<SubAlternativaBeneficiosDTO> getData() {
        try {
            if (data == null) {
                data = businessDelegatorView.getDataSubAlternativaBeneficios();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return data;
    }

    public void setData(
        List<SubAlternativaBeneficiosDTO> subAlternativaBeneficiosDTO) {
        this.data = subAlternativaBeneficiosDTO;
    }

    public SubAlternativaBeneficiosDTO getSelectedSubAlternativaBeneficios() {
        return selectedSubAlternativaBeneficios;
    }

    public void setSelectedSubAlternativaBeneficios(
        SubAlternativaBeneficiosDTO subAlternativaBeneficios) {
        this.selectedSubAlternativaBeneficios = subAlternativaBeneficios;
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
