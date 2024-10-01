package co.com.arcosoft.presentation.backingBeans;

 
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
/**
 * @author Zathura Code Generator http://zathuracode.org
 * www.zathuracode.org
 *
 */
@ManagedBean
@ViewScoped
public class AlternativaCostosView implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(AlternativaCostosView.class);
    private InputText txtUsuarioCreacion;
    private InputText txtUsuarioModificacion;
    private InputText txtValorTotalCostos;
    private InputText txtAlternativaStaId_AlternativaSta;
    private InputText txtListaCostosId_ListaCostos;
    private InputText txtAlternativaCostosId;
    private Calendar txtFechaCreacion;
    private Calendar txtFechaModificacion;
    private CommandButton btnSave;
    private CommandButton btnModify;
    private CommandButton btnDelete;
    private CommandButton btnClear;
    private List<AlternativaCostosDTO> data;
    private AlternativaCostosDTO selectedAlternativaCostos;
    private AlternativaCostos entity;
    private boolean showDialog;
    
    @ManagedProperty(value = "#{BusinessDelegatorView}")
    private IBusinessDelegatorView businessDelegatorView;
    public AlternativaCostosView() {
        super();
    }

    public String action_new() {
        action_clear();
        selectedAlternativaCostos = null;
        setShowDialog(true);

        return "";
    }

    public String action_clear() {
        entity = null;
        selectedAlternativaCostos = null;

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

        if (txtAlternativaStaId_AlternativaSta != null) {
            txtAlternativaStaId_AlternativaSta.setValue(null);
            txtAlternativaStaId_AlternativaSta.setDisabled(true);
        }

        if (txtListaCostosId_ListaCostos != null) {
            txtListaCostosId_ListaCostos.setValue(null);
            txtListaCostosId_ListaCostos.setDisabled(true);
        }

        if (txtFechaCreacion != null) {
            txtFechaCreacion.setValue(null);
            txtFechaCreacion.setDisabled(true);
        }

        if (txtFechaModificacion != null) {
            txtFechaModificacion.setValue(null);
            txtFechaModificacion.setDisabled(true);
        }

        if (txtAlternativaCostosId != null) {
            txtAlternativaCostosId.setValue(null);
            txtAlternativaCostosId.setDisabled(false);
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
            Long alternativaCostosId = FacesUtils.checkLong(txtAlternativaCostosId);
            entity = (alternativaCostosId != null)
                ? businessDelegatorView.getAlternativaCostos(alternativaCostosId)
                : null;
        } catch (Exception e) {
            entity = null;
        }

        if (entity == null) {
            txtUsuarioCreacion.setDisabled(false);
            txtUsuarioModificacion.setDisabled(false);
            txtValorTotalCostos.setDisabled(false);
            txtAlternativaStaId_AlternativaSta.setDisabled(false);
            txtListaCostosId_ListaCostos.setDisabled(false);
            txtFechaCreacion.setDisabled(false);
            txtFechaModificacion.setDisabled(false);
            txtAlternativaCostosId.setDisabled(false);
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
            txtAlternativaStaId_AlternativaSta.setValue(entity.getAlternativaSta()
                                                              .getAlternativaStaId());
            txtAlternativaStaId_AlternativaSta.setDisabled(false);
            txtListaCostosId_ListaCostos.setValue(entity.getListaCostos()
                                                         );
            txtListaCostosId_ListaCostos.setDisabled(false);
            txtAlternativaCostosId.setValue(entity.getAlternativaCostosId());
            txtAlternativaCostosId.setDisabled(true);
            btnSave.setDisabled(false);

            if (btnDelete != null) {
                btnDelete.setDisabled(false);
            }
        }
    }

    public String action_edit(ActionEvent evt) {
        selectedAlternativaCostos = (AlternativaCostosDTO) (evt.getComponent()
                                                               .getAttributes()
                                                               .get("selectedAlternativaCostos"));
        txtFechaCreacion.setValue(selectedAlternativaCostos.getFechaCreacion());
        txtFechaCreacion.setDisabled(false);
        txtFechaModificacion.setValue(selectedAlternativaCostos.getFechaModificacion());
        txtFechaModificacion.setDisabled(false);
        txtUsuarioCreacion.setValue(selectedAlternativaCostos.getUsuarioCreacion());
        txtUsuarioCreacion.setDisabled(false);
        txtUsuarioModificacion.setValue(selectedAlternativaCostos.getUsuarioModificacion());
        txtUsuarioModificacion.setDisabled(false);
        txtValorTotalCostos.setValue(selectedAlternativaCostos.getValorTotalCostos());
        txtValorTotalCostos.setDisabled(false);
        txtAlternativaStaId_AlternativaSta.setValue(selectedAlternativaCostos.getAlternativaStaId_AlternativaSta());
        txtAlternativaStaId_AlternativaSta.setDisabled(false);
        txtListaCostosId_ListaCostos.setValue(selectedAlternativaCostos.getListaCostosId_ListaCostos());
        txtListaCostosId_ListaCostos.setDisabled(false);
        txtAlternativaCostosId.setValue(selectedAlternativaCostos.getAlternativaCostosId());
        txtAlternativaCostosId.setDisabled(true);
        btnSave.setDisabled(false);
        setShowDialog(true);

        return "";
    }

    public String action_save() {
        try {
            if ((selectedAlternativaCostos == null) && (entity == null)) {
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
            entity = new AlternativaCostos();

            Long alternativaCostosId = FacesUtils.checkLong(txtAlternativaCostosId);

            entity.setAlternativaCostosId(alternativaCostosId);
            entity.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
            entity.setFechaModificacion(FacesUtils.checkDate(
                    txtFechaModificacion));
            entity.setUsuarioCreacion(FacesUtils.checkLong(txtUsuarioCreacion));
            entity.setUsuarioModificacion(FacesUtils.checkLong(
                    txtUsuarioModificacion));
            entity.setValorTotalCostos(FacesUtils.checkDouble(
                    txtValorTotalCostos));
            entity.setAlternativaSta((FacesUtils.checkLong(
                    txtAlternativaStaId_AlternativaSta) != null)
                ? businessDelegatorView.getAlternativaSta(FacesUtils.checkLong(
                        txtAlternativaStaId_AlternativaSta)) : null);
      
        	entity.setListaCostos(FacesUtils.checkLong(txtListaCostosId_ListaCostos));
			
        	
            businessDelegatorView.saveAlternativaCostos(entity);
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
                Long alternativaCostosId = new Long(selectedAlternativaCostos.getAlternativaCostosId());
                entity = businessDelegatorView.getAlternativaCostos(alternativaCostosId);
            }

            entity.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
            entity.setFechaModificacion(FacesUtils.checkDate(
                    txtFechaModificacion));
            entity.setUsuarioCreacion(FacesUtils.checkLong(txtUsuarioCreacion));
            entity.setUsuarioModificacion(FacesUtils.checkLong(
                    txtUsuarioModificacion));
            entity.setValorTotalCostos(FacesUtils.checkDouble(
                    txtValorTotalCostos));
            entity.setAlternativaSta((FacesUtils.checkLong(
                    txtAlternativaStaId_AlternativaSta) != null)
                ? businessDelegatorView.getAlternativaSta(FacesUtils.checkLong(
                        txtAlternativaStaId_AlternativaSta)) : null);
        	entity.setListaCostos(FacesUtils.checkLong(txtListaCostosId_ListaCostos));
			
            businessDelegatorView.updateAlternativaCostos(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            data = null;
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_datatable(ActionEvent evt) {
        try {
            selectedAlternativaCostos = (AlternativaCostosDTO) (evt.getComponent()
                                                                   .getAttributes()
                                                                   .get("selectedAlternativaCostos"));

            Long alternativaCostosId = new Long(selectedAlternativaCostos.getAlternativaCostosId());
            entity = businessDelegatorView.getAlternativaCostos(alternativaCostosId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_master() {
        try {
            Long alternativaCostosId = FacesUtils.checkLong(txtAlternativaCostosId);
            entity = businessDelegatorView.getAlternativaCostos(alternativaCostosId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public void action_delete() throws Exception {
        try {
            businessDelegatorView.deleteAlternativaCostos(entity);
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

    public String action_modifyWitDTO(Long alternativaCostosId,
        Date fechaCreacion, Date fechaModificacion, Long usuarioCreacion,
        Long usuarioModificacion, Double valorTotalCostos,
        Long alternativaStaId_AlternativaSta, Long listaCostosId_ListaCostos)
        throws Exception {
        try {
            entity.setFechaCreacion(FacesUtils.checkDate(fechaCreacion));
            entity.setFechaModificacion(FacesUtils.checkDate(fechaModificacion));
            entity.setUsuarioCreacion(FacesUtils.checkLong(usuarioCreacion));
            entity.setUsuarioModificacion(FacesUtils.checkLong(
                    usuarioModificacion));
            entity.setValorTotalCostos(FacesUtils.checkDouble(valorTotalCostos));
            businessDelegatorView.updateAlternativaCostos(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            //renderManager.getOnDemandRenderer("AlternativaCostosView").requestRender();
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

    public InputText getTxtAlternativaStaId_AlternativaSta() {
        return txtAlternativaStaId_AlternativaSta;
    }

    public void setTxtAlternativaStaId_AlternativaSta(
        InputText txtAlternativaStaId_AlternativaSta) {
        this.txtAlternativaStaId_AlternativaSta = txtAlternativaStaId_AlternativaSta;
    }

    public InputText getTxtListaCostosId_ListaCostos() {
        return txtListaCostosId_ListaCostos;
    }

    public void setTxtListaCostosId_ListaCostos(
        InputText txtListaCostosId_ListaCostos) {
        this.txtListaCostosId_ListaCostos = txtListaCostosId_ListaCostos;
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

    public InputText getTxtAlternativaCostosId() {
        return txtAlternativaCostosId;
    }

    public void setTxtAlternativaCostosId(InputText txtAlternativaCostosId) {
        this.txtAlternativaCostosId = txtAlternativaCostosId;
    }

    public List<AlternativaCostosDTO> getData() {
        try {
            if (data == null) {
                data = businessDelegatorView.getDataAlternativaCostos();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return data;
    }

    public void setData(List<AlternativaCostosDTO> alternativaCostosDTO) {
        this.data = alternativaCostosDTO;
    }

    public AlternativaCostosDTO getSelectedAlternativaCostos() {
        return selectedAlternativaCostos;
    }

    public void setSelectedAlternativaCostos(
        AlternativaCostosDTO alternativaCostos) {
        this.selectedAlternativaCostos = alternativaCostos;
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
