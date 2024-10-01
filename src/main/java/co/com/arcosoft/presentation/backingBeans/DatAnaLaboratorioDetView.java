package co.com.arcosoft.presentation.backingBeans;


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
import co.com.arcosoft.modelo.DatAnaLaboratorioDet;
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
import co.com.arcosoft.modelo.dto.DatAnaLaboratorioDetDTO;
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
import co.com.arcosoft.modelo.AnaLaboratorio;
import co.com.arcosoft.modelo.AnaLaboratorioVariable;
 
import co.com.arcosoft.modelo.dto.AnaLaboratorioDTO;
import co.com.arcosoft.modelo.dto.AnaLaboratorioVariableDTO;
import co.com.arcosoft.modelo.VariableLab;	 
import co.com.arcosoft.utilities.FacesUtils; 
import co.com.arcosoft.exceptions.ZMessManager;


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
public class DatAnaLaboratorioDetView implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(DatAnaLaboratorioDetView.class);
    private InputText txtValorVariable;
    private InputText txtValorVariableTexto;
    private InputText txtDatAnaLabId_DatAnaLaboratorio;
    private InputText txtVariableLabId_VariableLab;
    private InputText txtDatAnaLaboratorioDetId;
    private CommandButton btnSave;
    private CommandButton btnModify;
    private CommandButton btnDelete;
    private CommandButton btnClear;
    private List<DatAnaLaboratorioDetDTO> data;
    private DatAnaLaboratorioDetDTO selectedDatAnaLaboratorioDet;
    private DatAnaLaboratorioDet entity;
    private boolean showDialog;
 
    @ManagedProperty(value = "#{BusinessDelegatorView}")
    private IBusinessDelegatorView businessDelegatorView;
    
    public DatAnaLaboratorioDetView() {
        super();
    }

    public String action_new() {
        action_clear();
        selectedDatAnaLaboratorioDet = null;
        setShowDialog(true);

        return "";
    }

    public String action_clear() {
        entity = null;
        selectedDatAnaLaboratorioDet = null;

        if (txtValorVariable != null) {
            txtValorVariable.setValue(null);
            txtValorVariable.setDisabled(true);
        }

        if (txtValorVariableTexto != null) {
            txtValorVariableTexto.setValue(null);
            txtValorVariableTexto.setDisabled(true);
        }

        if (txtDatAnaLabId_DatAnaLaboratorio != null) {
            txtDatAnaLabId_DatAnaLaboratorio.setValue(null);
            txtDatAnaLabId_DatAnaLaboratorio.setDisabled(true);
        }

        if (txtVariableLabId_VariableLab != null) {
            txtVariableLabId_VariableLab.setValue(null);
            txtVariableLabId_VariableLab.setDisabled(true);
        }

        if (txtDatAnaLaboratorioDetId != null) {
            txtDatAnaLaboratorioDetId.setValue(null);
            txtDatAnaLaboratorioDetId.setDisabled(false);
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
            Long datAnaLaboratorioDetId = FacesUtils.checkLong(txtDatAnaLaboratorioDetId);
            entity = (datAnaLaboratorioDetId != null)
                ? businessDelegatorView.getDatAnaLaboratorioDet(datAnaLaboratorioDetId)
                : null;
        } catch (Exception e) {
            entity = null;
        }

        if (entity == null) {
            txtValorVariable.setDisabled(false);
            txtValorVariableTexto.setDisabled(false);
            txtDatAnaLabId_DatAnaLaboratorio.setDisabled(false);
            txtVariableLabId_VariableLab.setDisabled(false);
            txtDatAnaLaboratorioDetId.setDisabled(false);
            btnSave.setDisabled(false);
        } else {
            txtValorVariable.setValue(entity.getValorVariable());
            txtValorVariable.setDisabled(false);
          //  txtValorVariableTexto.setValue(entity.getValorVariableTexto());
            txtValorVariableTexto.setDisabled(false);
            txtDatAnaLabId_DatAnaLaboratorio.setValue(entity.getDatAnaLaboratorio()
                                                            .getDatAnaLabId());
            txtDatAnaLabId_DatAnaLaboratorio.setDisabled(false);
            txtVariableLabId_VariableLab.setValue(entity.getVariableLab()
                                                        .getVariableLabId());
            txtVariableLabId_VariableLab.setDisabled(false);
            txtDatAnaLaboratorioDetId.setValue(entity.getDatAnaLaboratorioDetId());
            txtDatAnaLaboratorioDetId.setDisabled(true);
            btnSave.setDisabled(false);

            if (btnDelete != null) {
                btnDelete.setDisabled(false);
            }
        }
    }

    public String action_edit(ActionEvent evt) {
        selectedDatAnaLaboratorioDet = (DatAnaLaboratorioDetDTO) (evt.getComponent()
                                                                     .getAttributes()
                                                                     .get("selectedDatAnaLaboratorioDet"));
        txtValorVariable.setValue(selectedDatAnaLaboratorioDet.getValorVariable());
        txtValorVariable.setDisabled(false);
      //  txtValorVariableTexto.setValue(selectedDatAnaLaboratorioDet.getValorVariableTexto());
      //  txtValorVariableTexto.setDisabled(false);
        txtDatAnaLabId_DatAnaLaboratorio.setValue(selectedDatAnaLaboratorioDet.getDatAnaLabId_DatAnaLaboratorio());
        txtDatAnaLabId_DatAnaLaboratorio.setDisabled(false);
        txtVariableLabId_VariableLab.setValue(selectedDatAnaLaboratorioDet.getVariableLabId_VariableLab());
        txtVariableLabId_VariableLab.setDisabled(false);
        txtDatAnaLaboratorioDetId.setValue(selectedDatAnaLaboratorioDet.getDatAnaLaboratorioDetId());
        txtDatAnaLaboratorioDetId.setDisabled(true);
        btnSave.setDisabled(false);
        setShowDialog(true);

        return "";
    }

    public String action_save() {
        try {
            if ((selectedDatAnaLaboratorioDet == null) && (entity == null)) {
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
            entity = new DatAnaLaboratorioDet();

            Long datAnaLaboratorioDetId = FacesUtils.checkLong(txtDatAnaLaboratorioDetId);

            entity.setDatAnaLaboratorioDetId(datAnaLaboratorioDetId);
            entity.setValorVariable(FacesUtils.checkDouble(txtValorVariable));
          //  entity.setValorVariableTexto(FacesUtils.checkString(
           //         txtValorVariableTexto));
            entity.setDatAnaLaboratorio((FacesUtils.checkLong(
                    txtDatAnaLabId_DatAnaLaboratorio) != null)
                ? businessDelegatorView.getDatAnaLaboratorio(
                    FacesUtils.checkLong(txtDatAnaLabId_DatAnaLaboratorio)) : null);
            entity.setVariableLab((FacesUtils.checkLong(
                    txtVariableLabId_VariableLab) != null)
                ? businessDelegatorView.getVariableLab(FacesUtils.checkLong(
                        txtVariableLabId_VariableLab)) : null);
            businessDelegatorView.saveDatAnaLaboratorioDet(entity);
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
                Long datAnaLaboratorioDetId = new Long(selectedDatAnaLaboratorioDet.getDatAnaLaboratorioDetId());
                entity = businessDelegatorView.getDatAnaLaboratorioDet(datAnaLaboratorioDetId);
            }

            entity.setValorVariable(FacesUtils.checkDouble(txtValorVariable));
         //   entity.setValorVariableTexto(FacesUtils.checkString(
           //         txtValorVariableTexto));
            entity.setDatAnaLaboratorio((FacesUtils.checkLong(
                    txtDatAnaLabId_DatAnaLaboratorio) != null)
                ? businessDelegatorView.getDatAnaLaboratorio(
                    FacesUtils.checkLong(txtDatAnaLabId_DatAnaLaboratorio)) : null);
            entity.setVariableLab((FacesUtils.checkLong(
                    txtVariableLabId_VariableLab) != null)
                ? businessDelegatorView.getVariableLab(FacesUtils.checkLong(
                        txtVariableLabId_VariableLab)) : null);
            businessDelegatorView.updateDatAnaLaboratorioDet(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            data = null;
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_datatable(ActionEvent evt) {
        try {
            selectedDatAnaLaboratorioDet = (DatAnaLaboratorioDetDTO) (evt.getComponent()
                                                                         .getAttributes()
                                                                         .get("selectedDatAnaLaboratorioDet"));

            Long datAnaLaboratorioDetId = new Long(selectedDatAnaLaboratorioDet.getDatAnaLaboratorioDetId());
            entity = businessDelegatorView.getDatAnaLaboratorioDet(datAnaLaboratorioDetId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_master() {
        try {
            Long datAnaLaboratorioDetId = FacesUtils.checkLong(txtDatAnaLaboratorioDetId);
            entity = businessDelegatorView.getDatAnaLaboratorioDet(datAnaLaboratorioDetId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public void action_delete() throws Exception {
        try {
            businessDelegatorView.deleteDatAnaLaboratorioDet(entity);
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

    public String action_modifyWitDTO(Long datAnaLaboratorioDetId,
        Double valorVariable, String valorVariableTexto,
        Long datAnaLabId_DatAnaLaboratorio, Long variableLabId_VariableLab)
        throws Exception {
        try {
            entity.setValorVariable(FacesUtils.checkDouble(valorVariable));
        //    entity.setValorVariableTexto(FacesUtils.checkString(
         //           valorVariableTexto));
            businessDelegatorView.updateDatAnaLaboratorioDet(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            //renderManager.getOnDemandRenderer("DatAnaLaboratorioDetView").requestRender();
            FacesUtils.addErrorMessage(e.getMessage());
            throw e;
        }

        return "";
    }

    public InputText getTxtValorVariable() {
        return txtValorVariable;
    }

    public void setTxtValorVariable(InputText txtValorVariable) {
        this.txtValorVariable = txtValorVariable;
    }

    public InputText getTxtValorVariableTexto() {
        return txtValorVariableTexto;
    }

    public void setTxtValorVariableTexto(InputText txtValorVariableTexto) {
        this.txtValorVariableTexto = txtValorVariableTexto;
    }

    public InputText getTxtDatAnaLabId_DatAnaLaboratorio() {
        return txtDatAnaLabId_DatAnaLaboratorio;
    }

    public void setTxtDatAnaLabId_DatAnaLaboratorio(
        InputText txtDatAnaLabId_DatAnaLaboratorio) {
        this.txtDatAnaLabId_DatAnaLaboratorio = txtDatAnaLabId_DatAnaLaboratorio;
    }

    public InputText getTxtVariableLabId_VariableLab() {
        return txtVariableLabId_VariableLab;
    }

    public void setTxtVariableLabId_VariableLab(
        InputText txtVariableLabId_VariableLab) {
        this.txtVariableLabId_VariableLab = txtVariableLabId_VariableLab;
    }

    public InputText getTxtDatAnaLaboratorioDetId() {
        return txtDatAnaLaboratorioDetId;
    }

    public void setTxtDatAnaLaboratorioDetId(
        InputText txtDatAnaLaboratorioDetId) {
        this.txtDatAnaLaboratorioDetId = txtDatAnaLaboratorioDetId;
    }

    public List<DatAnaLaboratorioDetDTO> getData() {
        try {
            if (data == null) {
                data = businessDelegatorView.getDataDatAnaLaboratorioDet();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return data;
    }

    public void setData(List<DatAnaLaboratorioDetDTO> datAnaLaboratorioDetDTO) {
        this.data = datAnaLaboratorioDetDTO;
    }

    public DatAnaLaboratorioDetDTO getSelectedDatAnaLaboratorioDet() {
        return selectedDatAnaLaboratorioDet;
    }

    public void setSelectedDatAnaLaboratorioDet(
        DatAnaLaboratorioDetDTO datAnaLaboratorioDet) {
        this.selectedDatAnaLaboratorioDet = datAnaLaboratorioDet;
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
