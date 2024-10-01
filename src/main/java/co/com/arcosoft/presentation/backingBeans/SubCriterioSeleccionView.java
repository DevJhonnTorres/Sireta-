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
public class SubCriterioSeleccionView implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Logger log = LoggerFactory.getLogger(SubCriterioSeleccionView.class);
    private InputText txtCampoAfectado;
    private InputText txtColor;
    private InputText txtCompania;
    private InputText txtEstado;
    private InputText txtInfoAdicional;
    private InputText txtInfoAdicional2;
    private InputText txtLargoMadAprov;
    private InputText txtNombre;
    private InputText txtObservacion;
    private InputText txtPeso;
    private InputText txtUnidadReal;
    private InputText txtUsuarioCreacion;
    private InputText txtUsuarioModificacion;
    private InputText txtValor;
    private InputText txtCriterioSeleccionId_CriterioSeleccion;
    private InputText txtSubCriterioSeleccionId;
    private Calendar txtFechaCreacion;
    private Calendar txtFechaModificacion;
    private CommandButton btnSave;
    private CommandButton btnModify;
    private CommandButton btnDelete;
    private CommandButton btnClear;
    private List<SubCriterioSeleccionDTO> data;
    private SubCriterioSeleccionDTO selectedSubCriterioSeleccion;
    private SubCriterioSeleccion entity;
    private boolean showDialog;
    @ManagedProperty(value = "#{BusinessDelegatorView}")
    private IBusinessDelegatorView businessDelegatorView;


    public SubCriterioSeleccionView() {
        super();
    }

    public String action_new() {
        action_clear();
        selectedSubCriterioSeleccion = null;
        setShowDialog(true);

        return "";
    }

    public String action_clear() {
        entity = null;
        selectedSubCriterioSeleccion = null;

        if (txtCampoAfectado != null) {
            txtCampoAfectado.setValue(null);
            txtCampoAfectado.setDisabled(true);
        }

        if (txtColor != null) {
            txtColor.setValue(null);
            txtColor.setDisabled(true);
        }

        if (txtCompania != null) {
            txtCompania.setValue(null);
            txtCompania.setDisabled(true);
        }

        if (txtEstado != null) {
            txtEstado.setValue(null);
            txtEstado.setDisabled(true);
        }

        if (txtInfoAdicional != null) {
            txtInfoAdicional.setValue(null);
            txtInfoAdicional.setDisabled(true);
        }

        if (txtInfoAdicional2 != null) {
            txtInfoAdicional2.setValue(null);
            txtInfoAdicional2.setDisabled(true);
        }

        if (txtLargoMadAprov != null) {
            txtLargoMadAprov.setValue(null);
            txtLargoMadAprov.setDisabled(true);
        }

        if (txtNombre != null) {
            txtNombre.setValue(null);
            txtNombre.setDisabled(true);
        }

        if (txtObservacion != null) {
            txtObservacion.setValue(null);
            txtObservacion.setDisabled(true);
        }

        if (txtPeso != null) {
            txtPeso.setValue(null);
            txtPeso.setDisabled(true);
        }

        if (txtUnidadReal != null) {
            txtUnidadReal.setValue(null);
            txtUnidadReal.setDisabled(true);
        }

        if (txtUsuarioCreacion != null) {
            txtUsuarioCreacion.setValue(null);
            txtUsuarioCreacion.setDisabled(true);
        }

        if (txtUsuarioModificacion != null) {
            txtUsuarioModificacion.setValue(null);
            txtUsuarioModificacion.setDisabled(true);
        }

        if (txtValor != null) {
            txtValor.setValue(null);
            txtValor.setDisabled(true);
        }

        if (txtCriterioSeleccionId_CriterioSeleccion != null) {
            txtCriterioSeleccionId_CriterioSeleccion.setValue(null);
            txtCriterioSeleccionId_CriterioSeleccion.setDisabled(true);
        }

        if (txtFechaCreacion != null) {
            txtFechaCreacion.setValue(null);
            txtFechaCreacion.setDisabled(true);
        }

        if (txtFechaModificacion != null) {
            txtFechaModificacion.setValue(null);
            txtFechaModificacion.setDisabled(true);
        }

        if (txtSubCriterioSeleccionId != null) {
            txtSubCriterioSeleccionId.setValue(null);
            txtSubCriterioSeleccionId.setDisabled(false);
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
            Long subCriterioSeleccionId = FacesUtils.checkLong(txtSubCriterioSeleccionId);
            entity = (subCriterioSeleccionId != null)
                ? businessDelegatorView.getSubCriterioSeleccion(subCriterioSeleccionId)
                : null;
        } catch (Exception e) {
            entity = null;
        }

        if (entity == null) {
            txtCampoAfectado.setDisabled(false);
            txtColor.setDisabled(false);
            txtCompania.setDisabled(false);
            txtEstado.setDisabled(false);
            txtInfoAdicional.setDisabled(false);
            txtInfoAdicional2.setDisabled(false);
            txtLargoMadAprov.setDisabled(false);
            txtNombre.setDisabled(false);
            txtObservacion.setDisabled(false);
            txtPeso.setDisabled(false);
            txtUnidadReal.setDisabled(false);
            txtUsuarioCreacion.setDisabled(false);
            txtUsuarioModificacion.setDisabled(false);
            txtValor.setDisabled(false);
            txtCriterioSeleccionId_CriterioSeleccion.setDisabled(false);
            txtFechaCreacion.setDisabled(false);
            txtFechaModificacion.setDisabled(false);
            txtSubCriterioSeleccionId.setDisabled(false);
            btnSave.setDisabled(false);
        } else {
            txtCampoAfectado.setValue(entity.getCampoAfectado());
            txtCampoAfectado.setDisabled(false);
            txtColor.setValue(entity.getColor());
            txtColor.setDisabled(false);
            txtCompania.setValue(entity.getCompania());
            txtCompania.setDisabled(false);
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
            txtLargoMadAprov.setValue(entity.getLargoMadAprov());
            txtLargoMadAprov.setDisabled(false);
            txtNombre.setValue(entity.getNombre());
            txtNombre.setDisabled(false);
            txtObservacion.setValue(entity.getObservacion());
            txtObservacion.setDisabled(false);
            txtPeso.setValue(entity.getPeso());
            txtPeso.setDisabled(false);
            txtUnidadReal.setValue(entity.getUnidadReal());
            txtUnidadReal.setDisabled(false);
            txtUsuarioCreacion.setValue(entity.getUsuarioCreacion());
            txtUsuarioCreacion.setDisabled(false);
            txtUsuarioModificacion.setValue(entity.getUsuarioModificacion());
            txtUsuarioModificacion.setDisabled(false);
            txtValor.setValue(entity.getValor());
            txtValor.setDisabled(false);
            txtCriterioSeleccionId_CriterioSeleccion.setValue(entity.getCriterioSeleccion()
                                                                    .getCriterioSeleccionId());
            txtCriterioSeleccionId_CriterioSeleccion.setDisabled(false);
            txtSubCriterioSeleccionId.setValue(entity.getSubCriterioSeleccionId());
            txtSubCriterioSeleccionId.setDisabled(true);
            btnSave.setDisabled(false);

            if (btnDelete != null) {
                btnDelete.setDisabled(false);
            }
        }
    }

    public String action_edit(ActionEvent evt) {
        selectedSubCriterioSeleccion = (SubCriterioSeleccionDTO) (evt.getComponent()
                                                                     .getAttributes()
                                                                     .get("selectedSubCriterioSeleccion"));
        txtCampoAfectado.setValue(selectedSubCriterioSeleccion.getCampoAfectado());
        txtCampoAfectado.setDisabled(false);
        txtColor.setValue(selectedSubCriterioSeleccion.getColor());
        txtColor.setDisabled(false);
        txtCompania.setValue(selectedSubCriterioSeleccion.getCompania());
        txtCompania.setDisabled(false);
        txtEstado.setValue(selectedSubCriterioSeleccion.getEstado());
        txtEstado.setDisabled(false);
        txtFechaCreacion.setValue(selectedSubCriterioSeleccion.getFechaCreacion());
        txtFechaCreacion.setDisabled(false);
        txtFechaModificacion.setValue(selectedSubCriterioSeleccion.getFechaModificacion());
        txtFechaModificacion.setDisabled(false);
        txtInfoAdicional.setValue(selectedSubCriterioSeleccion.getInfoAdicional());
        txtInfoAdicional.setDisabled(false);
        txtInfoAdicional2.setValue(selectedSubCriterioSeleccion.getInfoAdicional2());
        txtInfoAdicional2.setDisabled(false);
        txtLargoMadAprov.setValue(selectedSubCriterioSeleccion.getLargoMadAprov());
        txtLargoMadAprov.setDisabled(false);
        txtNombre.setValue(selectedSubCriterioSeleccion.getNombre());
        txtNombre.setDisabled(false);
        txtObservacion.setValue(selectedSubCriterioSeleccion.getObservacion());
        txtObservacion.setDisabled(false);
        txtPeso.setValue(selectedSubCriterioSeleccion.getPeso());
        txtPeso.setDisabled(false);
        txtUnidadReal.setValue(selectedSubCriterioSeleccion.getUnidadReal());
        txtUnidadReal.setDisabled(false);
        txtUsuarioCreacion.setValue(selectedSubCriterioSeleccion.getUsuarioCreacion());
        txtUsuarioCreacion.setDisabled(false);
        txtUsuarioModificacion.setValue(selectedSubCriterioSeleccion.getUsuarioModificacion());
        txtUsuarioModificacion.setDisabled(false);
        txtValor.setValue(selectedSubCriterioSeleccion.getValor());
        txtValor.setDisabled(false);
        txtCriterioSeleccionId_CriterioSeleccion.setValue(selectedSubCriterioSeleccion.getCriterioSeleccionId_CriterioSeleccion());
        txtCriterioSeleccionId_CriterioSeleccion.setDisabled(false);
        txtSubCriterioSeleccionId.setValue(selectedSubCriterioSeleccion.getSubCriterioSeleccionId());
        txtSubCriterioSeleccionId.setDisabled(true);
        btnSave.setDisabled(false);
        setShowDialog(true);

        return "";
    }

    public String action_save() {
        try {
            if ((selectedSubCriterioSeleccion == null) && (entity == null)) {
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
            entity = new SubCriterioSeleccion();

            Long subCriterioSeleccionId = FacesUtils.checkLong(txtSubCriterioSeleccionId);

            entity.setCampoAfectado(FacesUtils.checkString(txtCampoAfectado));
            entity.setColor(FacesUtils.checkString(txtColor));
            entity.setCompania(FacesUtils.checkLong(txtCompania));
            entity.setEstado(FacesUtils.checkString(txtEstado));
            entity.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
            entity.setFechaModificacion(FacesUtils.checkDate(
                    txtFechaModificacion));
            entity.setInfoAdicional(FacesUtils.checkString(txtInfoAdicional));
            entity.setInfoAdicional2(FacesUtils.checkString(txtInfoAdicional2));
            entity.setLargoMadAprov(FacesUtils.checkDouble(txtLargoMadAprov));
            entity.setNombre(FacesUtils.checkString(txtNombre));
            entity.setObservacion(FacesUtils.checkString(txtObservacion));
            entity.setPeso(FacesUtils.checkDouble(txtPeso));
            entity.setSubCriterioSeleccionId(subCriterioSeleccionId);
            entity.setUnidadReal(FacesUtils.checkDouble(txtUnidadReal));
            entity.setUsuarioCreacion(FacesUtils.checkLong(txtUsuarioCreacion));
            entity.setUsuarioModificacion(FacesUtils.checkLong(
                    txtUsuarioModificacion));
            entity.setValor(FacesUtils.checkDouble(txtValor));
            entity.setCriterioSeleccion((FacesUtils.checkLong(
                    txtCriterioSeleccionId_CriterioSeleccion) != null)
                ? businessDelegatorView.getCriterioSeleccion(
                    FacesUtils.checkLong(
                        txtCriterioSeleccionId_CriterioSeleccion)) : null);
            businessDelegatorView.saveSubCriterioSeleccion(entity);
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
                Long subCriterioSeleccionId = new Long(selectedSubCriterioSeleccion.getSubCriterioSeleccionId());
                entity = businessDelegatorView.getSubCriterioSeleccion(subCriterioSeleccionId);
            }

            entity.setCampoAfectado(FacesUtils.checkString(txtCampoAfectado));
            entity.setColor(FacesUtils.checkString(txtColor));
            entity.setCompania(FacesUtils.checkLong(txtCompania));
            entity.setEstado(FacesUtils.checkString(txtEstado));
            entity.setFechaCreacion(FacesUtils.checkDate(txtFechaCreacion));
            entity.setFechaModificacion(FacesUtils.checkDate(
                    txtFechaModificacion));
            entity.setInfoAdicional(FacesUtils.checkString(txtInfoAdicional));
            entity.setInfoAdicional2(FacesUtils.checkString(txtInfoAdicional2));
            entity.setLargoMadAprov(FacesUtils.checkDouble(txtLargoMadAprov));
            entity.setNombre(FacesUtils.checkString(txtNombre));
            entity.setObservacion(FacesUtils.checkString(txtObservacion));
            entity.setPeso(FacesUtils.checkDouble(txtPeso));
            entity.setUnidadReal(FacesUtils.checkDouble(txtUnidadReal));
            entity.setUsuarioCreacion(FacesUtils.checkLong(txtUsuarioCreacion));
            entity.setUsuarioModificacion(FacesUtils.checkLong(
                    txtUsuarioModificacion));
            entity.setValor(FacesUtils.checkDouble(txtValor));
            entity.setCriterioSeleccion((FacesUtils.checkLong(
                    txtCriterioSeleccionId_CriterioSeleccion) != null)
                ? businessDelegatorView.getCriterioSeleccion(
                    FacesUtils.checkLong(
                        txtCriterioSeleccionId_CriterioSeleccion)) : null);
            businessDelegatorView.updateSubCriterioSeleccion(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            data = null;
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_datatable(ActionEvent evt) {
        try {
            selectedSubCriterioSeleccion = (SubCriterioSeleccionDTO) (evt.getComponent()
                                                                         .getAttributes()
                                                                         .get("selectedSubCriterioSeleccion"));

            Long subCriterioSeleccionId = new Long(selectedSubCriterioSeleccion.getSubCriterioSeleccionId());
            entity = businessDelegatorView.getSubCriterioSeleccion(subCriterioSeleccionId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public String action_delete_master() {
        try {
            Long subCriterioSeleccionId = FacesUtils.checkLong(txtSubCriterioSeleccionId);
            entity = businessDelegatorView.getSubCriterioSeleccion(subCriterioSeleccionId);
            action_delete();
        } catch (Exception e) {
            FacesUtils.addErrorMessage(e.getMessage());
        }

        return "";
    }

    public void action_delete() throws Exception {
        try {
            businessDelegatorView.deleteSubCriterioSeleccion(entity);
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

    public String action_modifyWitDTO(String campoAfectado, String color,
        Long compania, String estado, Date fechaCreacion,
        Date fechaModificacion, String infoAdicional, String infoAdicional2,
        Double largoMadAprov, String nombre, String observacion, Double peso,
        Long subCriterioSeleccionId, Double unidadReal, Long usuarioCreacion,
        Long usuarioModificacion, Double valor,
        Long criterioSeleccionId_CriterioSeleccion) throws Exception {
        try {
            entity.setCampoAfectado(FacesUtils.checkString(campoAfectado));
            entity.setColor(FacesUtils.checkString(color));
            entity.setCompania(FacesUtils.checkLong(compania));
            entity.setEstado(FacesUtils.checkString(estado));
            entity.setFechaCreacion(FacesUtils.checkDate(fechaCreacion));
            entity.setFechaModificacion(FacesUtils.checkDate(fechaModificacion));
            entity.setInfoAdicional(FacesUtils.checkString(infoAdicional));
            entity.setInfoAdicional2(FacesUtils.checkString(infoAdicional2));
            entity.setLargoMadAprov(FacesUtils.checkDouble(largoMadAprov));
            entity.setNombre(FacesUtils.checkString(nombre));
            entity.setObservacion(FacesUtils.checkString(observacion));
            entity.setPeso(FacesUtils.checkDouble(peso));
            entity.setUnidadReal(FacesUtils.checkDouble(unidadReal));
            entity.setUsuarioCreacion(FacesUtils.checkLong(usuarioCreacion));
            entity.setUsuarioModificacion(FacesUtils.checkLong(
                    usuarioModificacion));
            entity.setValor(FacesUtils.checkDouble(valor));
            businessDelegatorView.updateSubCriterioSeleccion(entity);
            FacesUtils.addInfoMessage(ZMessManager.ENTITY_SUCCESFULLYMODIFIED);
        } catch (Exception e) {
            //renderManager.getOnDemandRenderer("SubCriterioSeleccionView").requestRender();
            FacesUtils.addErrorMessage(e.getMessage());
            throw e;
        }

        return "";
    }

    public InputText getTxtCampoAfectado() {
        return txtCampoAfectado;
    }

    public void setTxtCampoAfectado(InputText txtCampoAfectado) {
        this.txtCampoAfectado = txtCampoAfectado;
    }

    public InputText getTxtColor() {
        return txtColor;
    }

    public void setTxtColor(InputText txtColor) {
        this.txtColor = txtColor;
    }

    public InputText getTxtCompania() {
        return txtCompania;
    }

    public void setTxtCompania(InputText txtCompania) {
        this.txtCompania = txtCompania;
    }

    public InputText getTxtEstado() {
        return txtEstado;
    }

    public void setTxtEstado(InputText txtEstado) {
        this.txtEstado = txtEstado;
    }

    public InputText getTxtInfoAdicional() {
        return txtInfoAdicional;
    }

    public void setTxtInfoAdicional(InputText txtInfoAdicional) {
        this.txtInfoAdicional = txtInfoAdicional;
    }

    public InputText getTxtInfoAdicional2() {
        return txtInfoAdicional2;
    }

    public void setTxtInfoAdicional2(InputText txtInfoAdicional2) {
        this.txtInfoAdicional2 = txtInfoAdicional2;
    }

    public InputText getTxtLargoMadAprov() {
        return txtLargoMadAprov;
    }

    public void setTxtLargoMadAprov(InputText txtLargoMadAprov) {
        this.txtLargoMadAprov = txtLargoMadAprov;
    }

    public InputText getTxtNombre() {
        return txtNombre;
    }

    public void setTxtNombre(InputText txtNombre) {
        this.txtNombre = txtNombre;
    }

    public InputText getTxtObservacion() {
        return txtObservacion;
    }

    public void setTxtObservacion(InputText txtObservacion) {
        this.txtObservacion = txtObservacion;
    }

    public InputText getTxtPeso() {
        return txtPeso;
    }

    public void setTxtPeso(InputText txtPeso) {
        this.txtPeso = txtPeso;
    }

    public InputText getTxtUnidadReal() {
        return txtUnidadReal;
    }

    public void setTxtUnidadReal(InputText txtUnidadReal) {
        this.txtUnidadReal = txtUnidadReal;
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

    public InputText getTxtValor() {
        return txtValor;
    }

    public void setTxtValor(InputText txtValor) {
        this.txtValor = txtValor;
    }

    public InputText getTxtCriterioSeleccionId_CriterioSeleccion() {
        return txtCriterioSeleccionId_CriterioSeleccion;
    }

    public void setTxtCriterioSeleccionId_CriterioSeleccion(
        InputText txtCriterioSeleccionId_CriterioSeleccion) {
        this.txtCriterioSeleccionId_CriterioSeleccion = txtCriterioSeleccionId_CriterioSeleccion;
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

    public InputText getTxtSubCriterioSeleccionId() {
        return txtSubCriterioSeleccionId;
    }

    public void setTxtSubCriterioSeleccionId(
        InputText txtSubCriterioSeleccionId) {
        this.txtSubCriterioSeleccionId = txtSubCriterioSeleccionId;
    }

    public List<SubCriterioSeleccionDTO> getData() {
        try {
            if (data == null) {
                data = businessDelegatorView.getDataSubCriterioSeleccion();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return data;
    }

    public void setData(List<SubCriterioSeleccionDTO> subCriterioSeleccionDTO) {
        this.data = subCriterioSeleccionDTO;
    }

    public SubCriterioSeleccionDTO getSelectedSubCriterioSeleccion() {
        return selectedSubCriterioSeleccion;
    }

    public void setSelectedSubCriterioSeleccion(
        SubCriterioSeleccionDTO subCriterioSeleccion) {
        this.selectedSubCriterioSeleccion = subCriterioSeleccion;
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
