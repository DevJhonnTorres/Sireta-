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
public class SubAlternativaCostosView implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(SubAlternativaCostosView.class);
    private InputText txtUsuarioCreacion;
    private InputText txtUsuarioModificacion;
    private InputText txtValorTotalCostos;
    private InputText txtListaCostosId_ListaCostos;
    private InputText txtSubAlternativaStaId_SubAlternativaSta;
    private InputText txtSubAlternativaCostosId;
    private Calendar txtFechaCreacion;
    private Calendar txtFechaModificacion;
    private CommandButton btnSave;
    private CommandButton btnModify;
    private CommandButton btnDelete;
    private CommandButton btnClear;
    private List<SubAlternativaCostosDTO> data;
    private SubAlternativaCostosDTO selectedSubAlternativaCostos;
    private SubAlternativaCostos entity;
    private boolean showDialog;
    @ManagedProperty(value = "#{BusinessDelegatorView}")
    private IBusinessDelegatorView businessDelegatorView;


    public SubAlternativaCostosView() {
        super();
    }

    public String action_new() {
        action_clear();
        selectedSubAlternativaCostos = null;
        setShowDialog(true);

        return "";
    }

    public String action_clear() {
        entity = null;
        selectedSubAlternativaCostos = null;

        if (txtUsuarioCreacion != null) {
            txtUsuarioCreacion.setValue(null);
            txtUsuarioCreacion.setDisabled(true);
        }

        if (txtUsuarioModificacion != null) {
            txtUsuarioModificacion.setValue(null);
            txtUsuarioModificacion.setDisabled(true);
        }

        if (txtValorTotalCostos != null) {
            txtValorTotalCostos.setValue(null);
            txtValorTotalCostos.setDisabled(true);
        }

        if (txtListaCostosId_ListaCostos != null) {
            txtListaCostosId_ListaCostos.setValue(null);
            txtListaCostosId_ListaCostos.setDisabled(true);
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

        if (txtSubAlternativaCostosId != null) {
            txtSubAlternativaCostosId.setValue(null);
            txtSubAlternativaCostosId.setDisabled(false);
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
            Long subAlternativaCostosId = FacesUtils.checkLong(txtSubAlternativaCostosId);
            entity = (subAlternativaCostosId != null)
                ? businessDelegatorView.getSubAlternativaCostos(subAlternativaCostosId)
                : null;
        } catch (Exception e) {
            entity = null;
        }

        if (entity == null) {
            txtUsuarioCreacion.setDisabled(false);
            txtUsuarioModificacion.setDisabled(false);
            txtValorTotalCostos.setDisabled(false);
            txtListaCostosId_ListaCostos.setDisabled(false);
            txtSubAlternativaStaId_SubAlternativaSta.setDisabled(false);
            txtFechaCreacion.setDisabled(false);
            txtFechaModificacion.setDisabled(false);
            txtSubAlternativaCostosId.setDisabled(false);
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
            txtValorTotalCostos.setValue(entity.getValorTotalCostos());
            txtValorTotalCostos.setDisabled(false);
            txtListaCostosId_ListaCostos.setValue(entity.getListaCostos()
                                                        .getListaCostosId());
            txtListaCostosId_ListaCostos.setDisabled(false);
            txtSubAlternativaStaId_SubAlternativaSta.setValue(entity.getSubAlternativaSta()
                                                                    .getSubAlternativaStaId());
            txtSubAlternativaStaId_SubAlternativaSta.setDisabled(false);
            txtSubAlternativaCostosId.setValue(entity.getSubAlternativaCostosId());
            txtSubAlternativaCostosId.setDisabled(true);
            btnSave.setDisabled(false);

            if (btnDelete != null) {
                btnDelete.setDisabled(false);
            }
        }
    }

    public String action_edit(ActionEvent evt) {
        selectedSubAlternativaCostos = (SubAlternativaCostosDTO) (evt.getComponent()
                                                                     .getAttributes()
                                                                     .get("selectedSubAlternativaCostos"));
        txtFechaCreacion.setValue(selectedSubAlternativaCostos.getFechaCreacion());
        txtFechaCreacion.setDisabled(false);
        txtFechaModificacion.setValue(selectedSubAlternativaCostos.getFechaModificacion());
        txtFechaModificacion.setDisabled(false);
        txtUsuarioCreacion.setValue(selectedSubAlternativaCostos.getUsuarioCreacion());
        txtUsuarioCreacion.setDisabled(false);
        txtUsuarioModificacion.setValue(selectedSubAlternativaCostos.getUsuarioModificacion());
        txtUsuarioModificacion.setDisabled(false);
        txtValorTotalCostos.setValue(selectedSubAlternativaCostos.getValorTotalCostos());
        txtValorTotalCostos.setDisabled(false);
        txtListaCostosId_ListaCostos.setValue(selectedSubAlternativaCostos.getListaCostosId_ListaCostos());
        txtListaCostosId_ListaCostos.setDisabled(false);
        txtSubAlternativaStaId_SubAlternativaSta.setValue(selectedSubAlternativaCostos.getSubAlternativaStaId_SubAlternativaSta());
        txtSubAlternativaStaId_SubAlternativaSta.setDisabled(false);
        txtSubAlternativaCostosId.setValue(selectedSubAlternativaCostos.getSubAlternativaCostosId());
        txtSubAlternativaCostosId.setDisabled(true);
        btnSave.setDisabled(false);
        setShowDialog(true);

        return "";
    }

    public String action_save() {
        try {
            if ((selectedSubAlternativaCostos == null) && (entity == null)) {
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
            entity = new SubAlternativaCostos();

            Long subAlternativaCostosId = FacesUtils.checkLong(txtSubAlternativaCostosId);

            entity.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
            entity.setFechaModificacion(FacesUtils.checkDate(
                    txtFechaModificacion));
            entity.setSubAlternativaCostosId(subAlternativaCostosId);
            entity.setUsuarioCreacion(FacesUtils.checkLong(txtUsuarioCreacion));
            entity.setUsuarioModificacion(FacesUtils.checkLong(
                    txtUsuarioModificacion));
            entity.setValorTotalCostos(FacesUtils.checkDouble(
                    txtValorTotalCostos));
            entity.setListaCostos((FacesUtils.checkLong(
                    txtListaCostosId_ListaCostos) != null)
                ? businessDelegatorView.getListaCostos(FacesUtils.checkLong(
                        txtListaCostosId_ListaCostos)) : null);
            entity.setSubAlternativaSta((FacesUtils.checkLong(
                    txtSubAlternativaStaId_SubAlternativaSta) != null)
                ? businessDelegatorView.getSubAlternativaSta(
                    FacesUtils.checkLong(
                        txtSubAlternativaStaId_SubAlternativaSta)) : null);
            businessDelegatorView.saveSubAlternativaCostos(entity);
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
                Long subAlternativaCostosId = new Long(selectedSubAlternativaCostos.getSubAlternativaCostosId());
                entity = businessDelegatorView.getSubAlternativaCostos(subAlternativaCostosId);
            }

            entity.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
            entity.setFechaModificacion(FacesUtils.checkDate(
                    txtFechaModificacion));
            entity.setUsuarioCreacion(FacesUtils.checkLong(txtUsuarioCreacion));
            entity.setUsuarioModificacion(FacesUtils.checkLong(
                    txtUsuarioModificacion));
            entity.setValorTotalCostos(FacesUtils.checkDouble(
                    txtValorTotalCostos));
            entity.setListaCostos((FacesUtils.checkLong(
                    txtListaCostosId_ListaCostos) != null)
                ? businessDelegatorView.getListaCostos(FacesUtils.checkLong(
                        txtListaCostosId_ListaCostos)) : null);
            entity.setSubAlternativaSta((FacesUtils.checkLong(
                    txtSubAlternativaStaId_SubAlternativaSta) != null)
                ? businessDelegatorView.getSubAlternativaSta(
                    FacesUtils.checkLong(
                        txtSubAlternativaStaId_SubAlternativaSta)) : null);
            businessDelegatorView.updateSubAlternativaCostos(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            data = null;
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_datatable(ActionEvent evt) {
        try {
            selectedSubAlternativaCostos = (SubAlternativaCostosDTO) (evt.getComponent()
                                                                         .getAttributes()
                                                                         .get("selectedSubAlternativaCostos"));

            Long subAlternativaCostosId = new Long(selectedSubAlternativaCostos.getSubAlternativaCostosId());
            entity = businessDelegatorView.getSubAlternativaCostos(subAlternativaCostosId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_master() {
        try {
            Long subAlternativaCostosId = FacesUtils.checkLong(txtSubAlternativaCostosId);
            entity = businessDelegatorView.getSubAlternativaCostos(subAlternativaCostosId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public void action_delete() throws Exception {
        try {
            businessDelegatorView.deleteSubAlternativaCostos(entity);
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
        Date fechaModificacion, Long subAlternativaCostosId,
        Long usuarioCreacion, Long usuarioModificacion,
        Double valorTotalCostos, Long listaCostosId_ListaCostos,
        Long subAlternativaStaId_SubAlternativaSta) throws Exception {
        try {
            entity.setFechaCreacion(FacesUtils.checkDate(fechaCreacion));
            entity.setFechaModificacion(FacesUtils.checkDate(fechaModificacion));
            entity.setUsuarioCreacion(FacesUtils.checkLong(usuarioCreacion));
            entity.setUsuarioModificacion(FacesUtils.checkLong(
                    usuarioModificacion));
            entity.setValorTotalCostos(FacesUtils.checkDouble(valorTotalCostos));
            businessDelegatorView.updateSubAlternativaCostos(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            //renderManager.getOnDemandRenderer("SubAlternativaCostosView").requestRender();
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

    public InputText getTxtValorTotalCostos() {
        return txtValorTotalCostos;
    }

    public void setTxtValorTotalCostos(InputText txtValorTotalCostos) {
        this.txtValorTotalCostos = txtValorTotalCostos;
    }

    public InputText getTxtListaCostosId_ListaCostos() {
        return txtListaCostosId_ListaCostos;
    }

    public void setTxtListaCostosId_ListaCostos(
        InputText txtListaCostosId_ListaCostos) {
        this.txtListaCostosId_ListaCostos = txtListaCostosId_ListaCostos;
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

    public InputText getTxtSubAlternativaCostosId() {
        return txtSubAlternativaCostosId;
    }

    public void setTxtSubAlternativaCostosId(
        InputText txtSubAlternativaCostosId) {
        this.txtSubAlternativaCostosId = txtSubAlternativaCostosId;
    }

    public List<SubAlternativaCostosDTO> getData() {
        try {
            if (data == null) {
                data = businessDelegatorView.getDataSubAlternativaCostos();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return data;
    }

    public void setData(List<SubAlternativaCostosDTO> subAlternativaCostosDTO) {
        this.data = subAlternativaCostosDTO;
    }

    public SubAlternativaCostosDTO getSelectedSubAlternativaCostos() {
        return selectedSubAlternativaCostos;
    }

    public void setSelectedSubAlternativaCostos(
        SubAlternativaCostosDTO subAlternativaCostos) {
        this.selectedSubAlternativaCostos = subAlternativaCostos;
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
